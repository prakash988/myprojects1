package com.bcpraha.prj.psafs.bl.facade.common.job;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.util.mdc.BCsMDC;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionInternalFacade;

/**
 * <p>
 * Title: {@link BCcCommonSessionScheduledJob}
 * </p>
 * <p>
 * Description: Common session scheduled job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 30.09.2019 15:35
 */
public abstract class BCcCommonSessionScheduledJob extends BCcCommonScheduledJob {

	@Autowired
	private BCiSessionInternalFacade sessionFacade;

	/* Job user attributes */
	private String jobLoginName;
	private BCnUserRole jobUserRole;
	private BCnMandant jobMandant;

	/**
	 * @param aJobLoginName the jobLoginName to set
	 */
	public void setJobLoginName(String aJobLoginName) {
		jobLoginName = aJobLoginName;
	}

	/**
	 * @param aJobUserRole the jobUserRole to set
	 */
	public void setJobUserRole(BCnUserRole aJobUserRole) {
		jobUserRole = aJobUserRole;
	}

	/**
	 * @param aJobMandant the jobMandant to set
	 */
	public void setJobMandant(BCnMandant aJobMandant) {
		jobMandant = aJobMandant;
	}

	@Override
	protected void beforeJobExecution() {
		super.beforeJobExecution();
		loginJobUser();
	}

	@Override
	protected void afterJobExecution() {
		sessionFacade.logout();
		BCsMDC.clear(false);

		super.afterJobExecution();
	}

	/**
	 * Logs-in job user
	 */
	private void loginJobUser() {
		BCcJobUser jobUser = createJobUser();

		sessionFacade.login(
				jobUser.getUsername(),
				jobUser.getUserRole(),
				/* HPTASK simon.kohout 26.08.2020 16:09  */
				BCsCommonConsts.GERMANY_MARKET_CODE,
				null, //jobUser.getMandant(),
				BCsLocaleContextHolder.getTimeZone());
	}

	/**
	 * Creates job user
	 *
	 * @return job user
	 */
	protected BCcJobUser createJobUser() {
		return new BCcJobUser(jobLoginName, jobUserRole, jobMandant);
	}

	protected static class BCcJobUser {

		private final String username;
		private final BCnUserRole userRole;
		private final BCnMandant mandant;

		/**
		 * Constructs {@link BCcJobUser}
		 *
		 * @param aUsername username
		 * @param aUserRole User role
		 * @param aMandant Mandant
		 */
		public BCcJobUser(String aUsername, BCnUserRole aUserRole, BCnMandant aMandant) {
			super();
			username = aUsername;
			userRole = aUserRole;
			mandant = aMandant;
		}

		/**
		 * @return the username
		 */
		public String getUsername() {
			return username;
		}

		/**
		 * @return the userRole
		 */
		public BCnUserRole getUserRole() {
			return userRole;
		}

		/**
		 * @return the mandant
		 */
		public BCnMandant getMandant() {
			return mandant;
		}

	}

}
