package com.bcpraha.prj.sdbp.bl.facade.common.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionSynchronization;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionApprovalState;
import com.bcpraha.prj.sdbp.bl.facade.to.session.BCnLogoutType;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcBaselineBudgetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcPromoteActionVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;

/**
 * <p>
 * Title: {@link BCcEventLoggingScheduler}
 * </p>
 * <p>
 * Description: Event Logging Scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2022 9:44
 */
@Component
public class BCcEventLoggingScheduler {

	@Autowired
	private BCiDaoManager daoManager;

	private final Logger log = LoggerFactory.getLogger(BCcEventLoggingScheduler.class);

	/**
	 * @param aPromoteActionEO promote action EO
	 */
	public void schedulePromoteActionCreationLogEvent(BCcPromoteActionEO aPromoteActionEO) {
		String msg = "Promote action has been created ("
				+ "ID: [" + aPromoteActionEO.getPromoteActionId().getValue() + "], "
				+ "code: [" + aPromoteActionEO.getPromoteActionCode() + "], "
				+ "name: [" + aPromoteActionEO.getPromoteActionName() + "])";
		scheduleMessageLogging(msg);
	}

	/**
	 * @param aPromoteActionEO promote action EO
	 */
	public void schedulePromoteActionModificationLogEvent(BCcPromoteActionEO aPromoteActionEO) {
		String msg = "Promote action has been modified ("
				+ "Promote action ID: [" + aPromoteActionEO.getPromoteActionId().getValue() + "], "
				+ "code: [" + aPromoteActionEO.getPromoteActionCode() + "], "
				+ "name: [" + aPromoteActionEO.getPromoteActionName() + "])";
		scheduleMessageLogging(msg);
	}

	/**
	 * @param aPromoteActionVersionEO promote action version EO
	 */
	public void schedulePromoteActionVersionCreationLogEvent(BCcPromoteActionVersionEO aPromoteActionVersionEO) {
		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();
		String msg = "Promote action version has been created ("
				+ "promote action ID: [" + promoteActionEO.getPromoteActionId().getValue() + "], "
				+ "code: [" + promoteActionEO.getPromoteActionCode() + "], "
				+ "name: [" + promoteActionEO.getPromoteActionName() + "], "
				+ "version number: [" + aPromoteActionVersionEO.getVersionNumber() + "], "
				+ "version state: [" + aPromoteActionVersionEO.getPromoteActionVersionState().getText() + "])";
		scheduleMessageLogging(msg);
	}

	/**
	 * @param aPromoteActionVersionEO promote action version EO
	 */
	public void schedulePromoteActionVersionModificationLogEvent(BCcPromoteActionVersionEO aPromoteActionVersionEO) {
		BCcPromoteActionEO promoteActionEO = aPromoteActionVersionEO.getPromoteAction();
		String msg = "Promote action version has been created ("
				+ "promote action ID: [" + promoteActionEO.getPromoteActionId() + "], "
				+ "code: [" + promoteActionEO.getPromoteActionCode() + "], "
				+ "name: [" + promoteActionEO.getPromoteActionName() + "], "
				+ "version number: [" + aPromoteActionVersionEO.getVersionNumber() + "])";
		scheduleMessageLogging(msg);
	}

	/**
	 * @param aPromoteActionApprovalState promote action approval state
	 */
	public void schedulePromoteActionApprovalStateModificationLogEvent(BCnPromoteActionApprovalState aPromoteActionApprovalState) {
		String msg = "Promote action approval state was modified ("
				+ "Decision: [" + aPromoteActionApprovalState.getText() + "])";
		scheduleMessageLogging(msg);
	}

	/**
	 * @param aBaselineBudgetEO baseline budget EO
	 */
	public void scheduleBaselineBudgetCreationLogEvent(BCcBaselineBudgetEO aBaselineBudgetEO) {
		String msg = "Baseline budget has been created ("
				+ "name: [" + aBaselineBudgetEO.getBaselineBudgetName() + "], "
				+ "brand: [" + aBaselineBudgetEO.getCarBrand().getText() + "], "
				+ "planning year: [" + aBaselineBudgetEO.getPlanningYear().getYear() + "], "
				+ "version number: [" + aBaselineBudgetEO.getVersionNumber() + "], "
				+ "description: [" + aBaselineBudgetEO.getDescription() + "])";
		scheduleMessageLogging(msg);
	}

	/**
	 * @param aBaselineBudgetEO baseline budget EO
	 */
	public void scheduleBaselineBudgetModificationLogEvent(BCcBaselineBudgetEO aBaselineBudgetEO) {
		String msg = "Baseline budget has been modified ("
				+ "name: [" + aBaselineBudgetEO.getBaselineBudgetName() + "], "
				+ "brand: [" + aBaselineBudgetEO.getCarBrand().getText() + "], "
				+ "planning year: [" + aBaselineBudgetEO.getPlanningYear().getYear() + "], "
				+ "version number: [" + aBaselineBudgetEO.getVersionNumber() + "], "
				+ "description: [" + aBaselineBudgetEO.getDescription() + "])";
		scheduleMessageLogging(msg);
	}

	/**
	 * @param aDocumentId document id
	 */
	public void scheduleDocumentUploadLogEvent(BCcDataId aDocumentId) {

		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

		String msg = "Document has been uploaded (Name: [" + documentEO.getDocumentName() + "])";
		scheduleMessageLogging(msg);
	}

	/**
	 * Schedule document download event logging
	 *
	 * @param aDocumentId document id
	 */
	public void scheduleDocumentDownloadLogEvent(BCcDataId aDocumentId) {

		BCiResourceDAO resourceDAO = daoManager.getResourceDAO();
		BCcDocumentEO documentEO = resourceDAO.getDocument(aDocumentId);

		String msg = "Document has been downloaded (Name: [" + documentEO.getDocumentName() + "])";
		scheduleMessageLogging(msg);
	}

	/**
	 *
	 */
	public void scheduleLoginLogEvent() {
		String msg = "User logged in";
		scheduleMessageLogging(msg);
	}

	/**
	 * @param aLogoutType the logout type
	 */
	public void scheduleLogoutLogEvent(BCnLogoutType aLogoutType) {
		if (BCnLogoutType.JOB.equals(aLogoutType)) {
			return;
		}

		String msg = "User logged out " + (BCnLogoutType.TIMEOUT.equals(aLogoutType) ? "by timeout" : "by himself");
		scheduleMessageLogging(msg);
	}

	private void scheduleMessageLogging(String aMessage) {

//		if (!log.isInfoEnabled() || StringUtils.isEmpty(aMessage)) {
//			return;
//		}

		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronization() {
			@Override
			public void afterCommit() {
				log.info(aMessage);
			}
		});

	}
}
