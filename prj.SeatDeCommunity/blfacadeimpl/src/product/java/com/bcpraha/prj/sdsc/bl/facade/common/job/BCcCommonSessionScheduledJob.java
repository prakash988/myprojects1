package com.bcpraha.prj.sdsc.bl.facade.common.job;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.common.util.mdc.BCsMDC;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnMandant;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.common.to.system.BCcgdFailedJobNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.common.to.system.BCigdFailedJobNotificationMailDataOTO;
import com.bcpraha.prj.sdsc.bl.core.system.BCiFailedJobNotificationMailService;
import com.bcpraha.prj.sdsc.bl.facade.session.BCiSessionFacade;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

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
	private BCiFailedJobNotificationMailService failedJobNotificationMailService;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	/* Job user attributes */
	private String jobLoginName;
	private BCnUserRole jobUserRole;
	private final BCnDepartment jobDepartment = BCnDepartment.NEW_CARS;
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

	@Override
	protected void handleException(Exception aE) {

		failedJobNotificationMailService.sendEmail(() -> {

			BCigdFailedJobNotificationMailDataOTO data = new BCcgdFailedJobNotificationMailDataOTO();

			data.setJobName(getJobName());
			data.setServerInfo(BCsCommonUtils.resolveServerInfo());
			data.setException(aE);

			return data;
		});
		super.handleException(aE);
	}

	/**
	 * Logs-in job user
	 */
	private void loginJobUser() {
		BCcJobUser jobUser = createJobUser();

		BCcDataId userId = transactionalConcurrencyMediator.execute(() -> {

			BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
			BCcUserEO userEO = systemDAO.findUser(null, jobUser.getLoginName(), true);
			return userEO != null ? userEO.getUserId() : null;
		}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "Find job user");

		if (userId == null) {
			throw new BCxDataNotFoundException("User [" + jobUser.getLoginName() + "] was not found!");
		}

		sessionFacade.login(
				userId,
				jobUser.getUserRole(),
				jobUser.getDepartment(),
				jobUser.getMandant(),
				BCnApplicationModule.JOB,
				BCsCommonConsts.DEFAULT_LOCALE,
				BCsCommonConsts.DEFAULT_TIME_ZONE, false);
	}

	/**
	 * Creates job user
	 *
	 * @return job user
	 */
	protected BCcJobUser createJobUser() {
		return new BCcJobUser(jobLoginName, jobUserRole, jobDepartment, jobMandant);
	}

	protected static class BCcJobUser {

		private final String loginName;
		private final BCnUserRole userRole;
		private final BCnDepartment department;
		private final BCnMandant mandant;

		/**
		 * Constructs {@link BCcJobUser}
		 *
		 * @param aLoginName User login name
		 * @param aUserRole User role
		 * @param aDepartment department
		 * @param aMandant Mandant
		 */
		public BCcJobUser(String aLoginName, BCnUserRole aUserRole, BCnDepartment aDepartment, BCnMandant aMandant) {
			super();
			loginName = aLoginName;
			userRole = aUserRole;
			department = aDepartment;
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
		 * @return the department
		 */
		public BCnDepartment getDepartment() {
			return department;
		}

		/**
		 * @return the mandant
		 */
		public BCnMandant getMandant() {
			return mandant;
		}

	}

}
