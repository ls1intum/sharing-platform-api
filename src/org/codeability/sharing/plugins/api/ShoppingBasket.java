package org.codeability.sharing.plugins.api;

import java.util.List;

/**
 * represents a collection of exercise items.
 * It is combined with some basic user information, to identify the user by its email.
 * @author Michael Breu
 *
 */
public class ShoppingBasket {
	
	/**
	 * the user information
	 */
	public UserInfo userInfo;
	/**
	 * the list of selected exercises in the basket.
	 */
	public ExerciseInfo[] exerciseInfo;

	public ShoppingBasket(UserInfo userInfo, ExerciseInfo[] exerciseInfo) {
		super();
		this.userInfo = userInfo;
		this.exerciseInfo = exerciseInfo;
	}

	public ShoppingBasket() {
		// JSON
	}
	

	/**
	 * infos about the user that invoked this action
	 * @author Michael Breu
	 *
	 */
	public static class UserInfo {
		/**
		 * the email of the user that checked out this shopping basket.
		 */
		public String email;

		/**
		 * convenience constructor.
		 * @param email
		 */
		public UserInfo(String email) {
			super();
			this.email = email;
		}

		/**
		 * JSON constructor.
		 */
		public UserInfo() {
			// JSON
		}
	}

	/**
	 * info about exercise in shopping basket.
	 * @author Michael Breu
	 *
	 */
	public static class ExerciseInfo {
		
		/**
		 * the title of the exercise.
		 */
		public String title;
		/**
		 * the keywords of the exercise.
		 */
		public List<String> keywords;
		/**
		 * the URI of the gitlab repository (not necessary the clone URI).
		 */
		public String gitLabURI;
		/**
		 * the project id in gitlab.
		 */
		public int gitLabProjectId;

		/**
		 * convenience constructor.
		 * @param title
		 * @param gitLabProjectId
		 * @param gitLabURI
		 * @param keywords
		 */
		public ExerciseInfo(String title, int gitLabProjectId, String gitLabURI, List<String> keywords) {
			super();
			this.title = title;
			this.gitLabProjectId = gitLabProjectId;
			this.gitLabURI = gitLabURI;
			this.keywords = keywords;
		}

		/**
		 * JSON constructor
		 */
		public ExerciseInfo() {
			// JSON
		}

	}
}
