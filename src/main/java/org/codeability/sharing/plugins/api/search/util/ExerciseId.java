// Modified for the Sharing Platform API fork.
package org.codeability.sharing.plugins.api.search.util;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

import java.text.ParseException;
import java.util.Objects;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * represents an exercise id. Also provides some utility methods to parse and
 * unparse exercise Ids
 * 
 * @author Michael Breu
 *
 */
public record ExerciseId(String projectId, String path, String gitUrl) {

	public ExerciseId(String projectId, String path) {
		this(projectId, path, null);
	}

	public ExerciseId {
		if (projectId == null && gitUrl == null) {
			throw new IllegalArgumentException("project id and gitUrl must not be both null");
		}
		if (projectId != null && (projectId.isEmpty() || !projectId.chars().allMatch(Character::isDigit))) {
			throw new IllegalArgumentException("project id must be numeric");
		}

		path = isEmpty(path) ? null : path.trim();
		gitUrl = isEmpty(gitUrl) ? null : gitUrl.trim();
	}

	/**
	 * returns the root project Id.
	 * 
	 * @return the root project Id
	 */
	public ExerciseId getRootExerciseId() {
		return new ExerciseId(projectId, "", gitUrl);
	}

	/**
	 * adds an extra path to existing path
	 * 
	 * @param extraPath path to append
	 * @return the extended path
	 */
	public String extendPath(String extraPath) {
		if (path == null || path == "")
			return extraPath;
		if (extraPath == null || extraPath == "")
			return path;
		if (extraPath.startsWith("/"))
			return "/" + path + extraPath;
		else
			return path + "/" + extraPath;
	}

	// private static final Pattern ExerciseIdPattern =
	// Pattern.compile("^(http[^[]+)?(\\[(\\d*)\\])?(.+)?$");
	private static final Pattern ExerciseIdPattern = Pattern
			.compile("^(http[^\\[]+)?(\\[(\\d*)\\])?(.+)?$");
	private static final Pattern ExerciseIdPatternOld = Pattern
			.compile("(\\d+)(:(.*))?");

	@Override
	@JsonValue
	public String toString() {
		if (!isEmpty(gitUrl)) {
			if (isEmpty(path))
				return gitUrl;
			else
				return gitUrl + "[]" + path;
		}
		if (isEmpty(path))
			return "[" + projectId + "]";
		return "[" + projectId + "]" + path;
	}

	public boolean isDescendantOf(ExerciseId parent) {
		if (parent.gitUrl != null && !parent.gitUrl.equals(this.gitUrl))
			return false;
		if (parent.gitUrl == null && this.gitUrl != null)
			return false;
		// we are in same repository
		if (!Objects.equals(parent.projectId, this.projectId))
			return false;
		if (parent.path == null)
			return true;
		if (this.path == null)
			return false;
		return this.path.startsWith(parent.path);
	}

	private static boolean isEmpty(String value) {
		return value == null || value.isEmpty();
	}

	/**
	 * Reads the scalar JSON representation, including legacy numeric project IDs.
	 *
	 * @param value the JSON string or number
	 * @return the parsed exercise ID
	 * @throws ParseException if the value is not an exercise ID
	 */
	@JsonCreator(mode = JsonCreator.Mode.DELEGATING)
	public static ExerciseId fromWireValue(Object value) throws ParseException {
		if (value == null) {
			return null;
		}
		if (value instanceof String || value instanceof Number) {
			return fromString(value.toString());
		}
		throw new ParseException("Expected an exercise ID string or number", 0);
	}

	/**
	 * parses the external representation of an ExerciseId.
	 * 
	 * @param externalRepresentation
	 * @return
	 * @throws ParseException
	 */
	public static ExerciseId fromString(String externalRepresentation)
			throws ParseException {
		final Matcher ma = ExerciseIdPattern.matcher(externalRepresentation);
		if (!ma.matches()) {
			return fromStringOld(externalRepresentation);
		}
		final MatchResult matchResult = ma.toMatchResult();
		String gitUrl = matchResult.group(1);
		String projectId = matchResult.group(3);
		if (projectId == null) {
			return fromStringOld(externalRepresentation);
		}
		if ("".equals(projectId)) {
			projectId = null;
		}
		String path = matchResult.group(4);

		while (path != null && path.startsWith("/")) {
			path = path.substring(1);
		}

		return new ExerciseId(projectId, path, gitUrl);
	}

	/**
	 * parses the external representation of an ExerciseId (old format without
	 * brackets).
	 * 
	 * @param externalRepresentation
	 * @return
	 * @throws ParseException
	 */
	public static ExerciseId fromStringOld(String externalRepresentation)
			throws ParseException {
		final Matcher ma = ExerciseIdPatternOld.matcher(externalRepresentation);
		if (!ma.matches())
			throw new ParseException("Cannot parse " + externalRepresentation,
					0);
		final MatchResult matchResult = ma.toMatchResult();

		String projectId = matchResult.group(1);
		String path = matchResult.group(3);

		while (path != null && path.startsWith("/")) {
			path = path.substring(1);
		}

		return new ExerciseId(projectId, path);
	}

}
