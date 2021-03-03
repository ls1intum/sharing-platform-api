package org.codeability.sharing.plugins.api;

public class ShoppingBasket {
	private UserInfo userInfo;
	private ExerciseInfo[] exerciseInfo;

	public ShoppingBasket(UserInfo userInfo, ExerciseInfo[] exerciseInfo) {
		super();
		this.userInfo = userInfo;
		this.exerciseInfo = exerciseInfo;
	}

	public ShoppingBasket() {
		// JSON
	}
	/**
	 * @return the userInfo
	 */
	public UserInfo getUserInfo() {
		return userInfo;
	}

	/**
	 * @param userInfo the userInfo to set
	 */
	public void setUserInfo(UserInfo userInfo) {
		this.userInfo = userInfo;
	}

	/**
	 * @return the exerciseInfo
	 */
	public ExerciseInfo[] getExerciseInfo() {
		return exerciseInfo;
	}

	/**
	 * @param exerciseInfo the exerciseInfo to set
	 */
	public void setExerciseInfo(ExerciseInfo[] exerciseInfo) {
		this.exerciseInfo = exerciseInfo;
	}

	public static class UserInfo {
		String email;

		public UserInfo(String email) {
			super();
			this.email = email;
		}

		public UserInfo() {
			// JSON
		}
		/**
		 * @return the email
		 */
		public String getEmail() {
			return email;
		}

		/**
		 * @param email the email to set
		 */
		public void setEmail(String email) {
			this.email = email;
		}
	}

	public static class ExerciseInfo {
		private String gitLabURI;
		private int gitLabProjectId;
		private String title;

		public ExerciseInfo(String title, int gitLabProjectId, String gitLabURI) {
			super();
			this.title = title;
			this.setGitLabProjectId(gitLabProjectId);
			this.gitLabURI = gitLabURI;
		}

		public ExerciseInfo() {
			// JSON
		}

		/**
		 * @return the title
		 */
		public String getTitle() {
			return title;
		}

		/**
		 * @param title the title to set
		 */
		public void setTitle(String title) {
			this.title = title;
		}

		/**
		 * @return the gitLabURI
		 */
		public String getGitLabURI() {
			return gitLabURI;
		}

		/**
		 * @param gitLabURI the gitLabURI to set
		 */
		public void setGitLabURI(String gitLabURI) {
			this.gitLabURI = gitLabURI;
		}

		public int getGitLabProjectId() {
			return gitLabProjectId;
		}

		public void setGitLabProjectId(int gitLabProjectId) {
			this.gitLabProjectId = gitLabProjectId;
		}
	}
}
