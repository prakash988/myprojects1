package com.bcpraha.prj.psafs.bl.facade.common.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;

import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.mdc.BCsMDC;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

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
	private BCiSessionFacade sessionFacade;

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

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.findUser(jobUser.getLoginName(), true);
		if (userEO == null) {
			throw new BCxDataNotFoundException("User [" + jobUser.getLoginName() + "] was not found!");
		}

		sessionFacade.login(
				userEO.getUserId(),
				jobUser.getUserRole(),
				jobUser.getMandant(),
				LocaleContextHolder.getLocale(),
				LocaleContextHolder.getTimeZone(),
				false);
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

		private final String loginName;
		private final BCnUserRole userRole;
		private final BCnMandant mandant;

		/**
		 * Constructs {@link BCcJobUser}
		 *
		 * @param aLoginName User login name
		 * @param aUserRole User role
		 * @param aMandant Mandant
		 */
		public BCcJobUser(String aLoginName, BCnUserRole aUserRole, BCnMandant aMandant) {
			super();
			loginName = aLoginName;
			userRole = aUserRole;
			mandant = aMandant;
		}

		/**
		 * @return the loginName
		 */
		public String getLoginName() {
			return loginName;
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
