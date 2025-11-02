package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import org.hibernate.LockMode;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalDocumentOriginType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportScheduler;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcExternalFinancialApprovalEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalAuthorizationEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentTypeEO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalEO;

/**
 * <p>
 * Title: {@link BCcExternalFadExportScheduler}
 * </p>
 * <p>
 * Description: External FAD export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 13:07
 */
@Component
@Scope(value = "prototype")
@Primary
public class BCcExternalFadExportScheduler extends BCcExternalCommonExportScheduler implements BCiExternalFadExportScheduler {

	/**
	 * @param aExternalSystemId external system id
	 */
	public BCcExternalFadExportScheduler(BCcDataId aExternalSystemId) {
		super(aExternalSystemId, true);
	}

	/**
	 * @param aExternalSystemId external system id
	 */
	protected BCcExternalFadExportScheduler(BCcDataId aExternalSystemId, boolean aIsDeltaExport) {
		super(aExternalSystemId, aIsDeltaExport);
	}

	@Override
	public void scheduleFinancialApprovalExport(BCcDataId aFinancialApprovalId) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalEO financialApprovalEO = financeDAO.getFinancialApproval(aFinancialApprovalId, LockMode.NONE);

		boolean exportSupported = isExportSupported(financialApprovalEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		markFinancialApprovalForExport(financialApprovalEO);

	}

	private boolean markFinancialApprovalForExport(BCcFinancialApprovalEO aFinancialApprovalEO) {

		BCcExternalFinancialApprovalEO externalFinancialApprovalEO = findOrCreateExternalFinancialApproval(aFinancialApprovalEO);
		boolean isValid = validateFinancialApprovalExport(externalFinancialApprovalEO);
		if (isValid) {
			// the documents must be evaluated again...
//			if (externalFinancialApprovalEO.isExportRequired()) {
//				return true;
//			}

			externalFinancialApprovalEO.setExportRequired(true);
			aFinancialApprovalEO.getFinancialApprovalDocumentCollection().forEach(financialApprovalDocumentEO -> markFinancialApprovalDocumentForExport(
					financialApprovalDocumentEO,
					true));
			return true;
		}
		else {
			externalFinancialApprovalEO.setExportRequired(false);
			aFinancialApprovalEO.getFinancialApprovalDocumentCollection().forEach(this::unMarkFinancialApprovalDocumentForExport);
		}
		return false;
	}

	private boolean validateFinancialApprovalExport(BCcExternalFinancialApprovalEO aExternalFinancialApprovalEO) {
		BCcFinancialApprovalEO financialApprovalEO = aExternalFinancialApprovalEO.getFinancialApproval();
		BCnFinancialApprovalState financialApprovalState = financialApprovalEO.getFinancialApprovalState();

		if (financialApprovalEO.isConfidential()) {
			return false;
		}

		if (BCnFinancialApprovalState.CANCELED.equals(financialApprovalState)
				&& aExternalFinancialApprovalEO.getLastExternalExportLog() != null) {
			return false;
		}
		return true;
	}

	@Override
	public void scheduleFinancialApprovalDocumentExport(BCcDataId aFinancialApprovalDocumentId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalDocumentEO financialApprovalDocumentEO = financeDAO.getFinancialApprovalDocument(
				aFinancialApprovalDocumentId,
				LockMode.NONE);

		boolean exportSupported = isExportSupported(financialApprovalDocumentEO.getFinancialApproval().getMarketMandantId());
		if (!exportSupported) {
			return;
		}
		markFinancialApprovalDocumentForExport(financialApprovalDocumentEO, false);
	}

	@Override
	public void scheduleFinancialApprovalAuthorizationExport(BCcDataId aFinancialApprovalAuthorizationId) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcFinancialApprovalAuthorizationEO financialApprovalAuthorizationEO = financeDAO.getFinancialApprovalAuthorization(
				aFinancialApprovalAuthorizationId,
				LockMode.NONE);

		BCcFinancialApprovalEO financialApprovalEO = financialApprovalAuthorizationEO.getFinancialApprovalAuthorizationRankingGroup().getFinancialApproval();
		boolean exportSupported = isExportSupported(financialApprovalEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		markFinancialApprovalForExport(financialApprovalEO);
	}

	private void markFinancialApprovalDocumentForExport(BCcFinancialApprovalDocumentEO aFinancialApprovalDocumentEO, boolean aInitExport) {

		BCcExternalFinancialApprovalDocumentEO externalFinancialApprovalDocumentEO = finOrCreateFinancialApprovalDocument(
				aFinancialApprovalDocumentEO);

		boolean isValid = validateFinancialApprovalDocumentForExport(aFinancialApprovalDocumentEO);
		if (!isValid) {
			externalFinancialApprovalDocumentEO.setExportRequired(false);
			return;
		}

		if (externalFinancialApprovalDocumentEO.isExportRequired()) {
			return;
		}

		boolean isFirstExport = resolveIsFirstExport(externalFinancialApprovalDocumentEO);
		if (aInitExport && !isFirstExport) {
			return;
		}

		externalFinancialApprovalDocumentEO.setExportRequired(true);
		if (!aInitExport) {
			markFinancialApprovalForExport(aFinancialApprovalDocumentEO.getFinancialApproval());
		}

	}

	private void unMarkFinancialApprovalDocumentForExport(BCcFinancialApprovalDocumentEO aFinancialApprovalDocumentEO) {

		BCcExternalFinancialApprovalDocumentEO externalFinancialApprovalDocumentEO = finOrCreateFinancialApprovalDocument(
				aFinancialApprovalDocumentEO);
		externalFinancialApprovalDocumentEO.setExportRequired(false);
	}

	private boolean validateFinancialApprovalDocumentForExport(BCcFinancialApprovalDocumentEO aFinancialApprovalDocumentEO) {
		BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentTypeEO = aFinancialApprovalDocumentEO.getFinancialApprovalDocumentType();
		if (!financialApprovalDocumentTypeEO.isDealSheet()) {
			return false;
		}
		BCnFinancialApprovalDocumentOriginType originType = aFinancialApprovalDocumentEO.getOriginType();
		if (!BCnFinancialApprovalDocumentOriginType.USER.equals(originType)) {
			return false;
		}

		BCnFinancialApprovalState financialApprovalState = aFinancialApprovalDocumentEO.getFinancialApproval().getFinancialApprovalState();

		if (BCnFinancialApprovalState.IN_PROCESS.equals(financialApprovalState)) {
			return false;
		}

		return true;
	}

	protected final BCcExternalFinancialApprovalEO findOrCreateExternalFinancialApproval(BCcFinancialApprovalEO aFinancialApprovalEO) {

		BCcExternalFinancialApprovalEO externalFinancialApprovalEO = findOrCreateExternalData(
				aFinancialApprovalEO.getExternalFinancialApprovalCollection(),
				aFinancialApprovalEO.getMarketMandant(),
				BCcExternalFinancialApprovalEO::new,
				null,
				aExternalFinancialApprovalEO -> {
					BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
					aExternalFinancialApprovalEO.setFinancialApproval(aFinancialApprovalEO);
					return financeDAO.insertExternalFinancialApproval(aExternalFinancialApprovalEO);
				});

		return externalFinancialApprovalEO;
	}

	protected final BCcExternalFinancialApprovalDocumentEO finOrCreateFinancialApprovalDocument(BCcFinancialApprovalDocumentEO aFinancialApprovalDocumentEO) {

		BCcExternalFinancialApprovalDocumentEO externalFinancialApprovalDocumentEO = findOrCreateExternalData(
				aFinancialApprovalDocumentEO.getExternalFinancialApprovalDocumentCollection(),
				aFinancialApprovalDocumentEO.getFinancialApproval().getMarketMandant(),
				BCcExternalFinancialApprovalDocumentEO::new,
				null,
				aExternalFinancialApprovalDocumentEO -> {
					BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
					aExternalFinancialApprovalDocumentEO.setFinancialApprovalDocument(aFinancialApprovalDocumentEO);
					return financeDAO.insertExternalFinancialApprovalDocument(aExternalFinancialApprovalDocumentEO);
				});

		return externalFinancialApprovalDocumentEO;
	}

}
