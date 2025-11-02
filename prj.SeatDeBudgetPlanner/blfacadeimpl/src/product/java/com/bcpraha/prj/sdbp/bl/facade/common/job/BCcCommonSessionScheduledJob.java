package com.bcpraha.prj.sdbp.bl.facade.common.job;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.mdc.BCsMDC;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdbp.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdbp.bl.facade.session.BCiSessionInternalFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnLogoutType;

/**
 * <p>
 * Title: {@link BCcCommonSessionScheduledJob}
 * </p>
 * <p>
 * Description: Common com.bcpraha.prj.sdbp.bl.facade.session scheduled job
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
	private BCiSessionInternalFacade sessionFacade;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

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
		sessionFacade.logout(BCnLogoutType.JOB);
		BCsMDC.clear(false);

		super.afterJobExecution();
	}

	/**
	 * Logs-in job user
	 */
	private void loginJobUser() {
		BCcJobUser jobUser = createJobUser();

		sessionFacade.login(
				jobUser.getLoginName(),
				jobUser.getUserRole(),
				jobUser.getMandant(),
				BCsCommonConsts.DEFAULT_LOCALE,
				BCsCommonConsts.DEFAULT_TIME_ZONE);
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
