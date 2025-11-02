package com.bcpraha.prj.hdsm.bl.facade.common.job;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.mdc.BCsMDC;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonConsts;
import com.bcpraha.prj.hdsm.bl.common.system.BCnBenutzerRolle;
import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSession;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import com.bcpraha.prj.hdsm.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.hdsm.dal.dao.benutzer.BCiBenutzerDAO;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;

/**
 * <p>
 * Title: {@link BCcCommonSessionScheduledJob}
 * </p>
 * <p>
 * Description: Common session scheduled job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1528 $
 * @date 11.3.2013 13:50:40
 */
public abstract class BCcCommonSessionScheduledJob extends BCcCommonScheduledJob {

	@Autowired
	private BCiSessionFacade sessionFacade;

	@Autowired
	private BCiSession session;

	/* Job user attributes */
	private String jobLoginName;
	private BCnBenutzerRolle jobUserRole;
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
	public void setJobUserRole(BCnBenutzerRolle aJobUserRole) {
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

		BCiBenutzerDAO benutzerDAO = getDaoManager().getBenutzerDAO();
		BCcBenutzerEO userEO = benutzerDAO.findBenutzer(jobUser.getLoginName(), true);
		if (userEO == null) {
			throw new BCxDataNotFoundException("User [" + jobUser.getLoginName() + "] was not found!");
		}

		sessionFacade.login(userEO.getIdBenutzer(), jobUser.getUserRole(), BCsCommonConsts.DEFAULT_LOCALE,
				BCsCommonConsts.DEFAULT_TIME_ZONE,
				false);

	}

	/**
	 * Gets session user
	 *
	 * @return session user
	 */
	protected final BCiSessionBenutzer getSessionUser() {
		return session.getSessionBenutzer();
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
		private final BCnBenutzerRolle userRole;
		private final BCnMandant mandant;

		/**
		 * Constructs {@link BCcJobUser}
		 *
		 * @param aLoginName User login name
		 * @param aUserRole User role
		 * @param aMandant Mandant
		 */
		public BCcJobUser(String aLoginName, BCnBenutzerRolle aUserRole, BCnMandant aMandant) {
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
		public BCnBenutzerRolle getUserRole() {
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
