package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalDocumentTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.document.BCiFinancialApprovalDocumentTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.BCcFinancialApprovalDocumentTypeTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCcgdFinancialApprovalDocumentTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCcgdFinancialApprovalDocumentTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiChangedFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiFinancialApprovalDocumentTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiFinancialApprovalDocumentTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.document.BCiNewFinancialApprovalDocumentTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalDocumentTypeEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalDocumentTypeFacade}
 * </p>
 * <p>
 * Description: Financial Approval Document Type Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2022 7:25
 */
@Service
public class BCcFinancialApprovalDocumentTypeFacade extends BCcCommonFacade implements BCiFinancialApprovalDocumentTypeFacade {

	private static final String FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_PARAM_NAME = "aFinancialApprovalDocumentTypeId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcFinancialApprovalDocumentTypeTOHelper financialApprovalDocumentTypeTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_DOCUMENT_TYPE_LIST)
	public BCiFinancialApprovalDocumentTypeBrowseViewOTO getFinancialApprovalDocumentTypeBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCiFinancialApprovalDocumentTypeItemOTO> financialApprovalDocumentTypeItemList = financeDAO.getFinancialApprovalDocumentTypeItemList(
				aDataFilter);
		Long financialApprovalDocumentTypeItemCount = financeDAO.getFinancialApprovalDocumentTypeItemCount(aDataFilter);

		BCnPermissionLevel financialApprovalDocumentTypeCreationPermissionLevel = adminSecurityResolver.resolveFinancialApprovalDocumentTypeCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel financialApprovalDocumentTypeListExportPermissionLevel = adminSecurityResolver.resolveFinancialApprovalDocumentTypeListExportPermissionLevel(
				sessionUser);

		BCiFinancialApprovalDocumentTypeBrowseViewOTO financialApprovalDocumentTypeBrowseViewOTO = financialApprovalDocumentTypeTOHelper.fillFinancialApprovalDocumentTypeBrowseViewOTO(
				new BCcgdFinancialApprovalDocumentTypeBrowseViewOTO(),
				financialApprovalDocumentTypeItemList,
				financialApprovalDocumentTypeItemCount,
				financialApprovalDocumentTypeCreationPermissionLevel,
				financialApprovalDocumentTypeListExportPermissionLevel);

		return financialApprovalDocumentTypeBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_DOCUMENT_TYPE_LIST)
	public BCiGridConfigurationOTO modifyFinancialApprovalDocumentTypeGridConfiguration(
			BCnFinancialApprovalDocumentTypeGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_LIST)
	public String getFinancialApprovalDocumentTypeBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createFinancialApprovalDocumentTypeBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createFinancialApprovalDocumentTypeBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> getDaoManager().getFinanceDAO().getFinancialApprovalDocumentTypeItemList(filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_DOCUMENT_TYPE, paramName = FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_PARAM_NAME)
	public BCiFinancialApprovalDocumentTypeDetailOTO getFinancialApprovalDocumentTypeDetail(BCcDataId aFinancialApprovalDocumentTypeId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentTypeEO = financeDAO.getFinancialApprovalDocumentType(
				aFinancialApprovalDocumentTypeId,
				LockMode.NONE);

		BCnPermissionLevel financialApprovalDocumentTypeModificationPermissionLevel = adminSecurityResolver.resolveFinancialApprovalDocumentTypeModificationPermissionLevel(
				sessionUser,
				aFinancialApprovalDocumentTypeId);
		BCnPermissionLevel financialApprovalDocumentTypeDeletionPermissionLevel = adminSecurityResolver.resolveFinancialApprovalDocumentTypeDeletionPermissionLevel(
				sessionUser,
				aFinancialApprovalDocumentTypeId);

		BCiFinancialApprovalDocumentTypeDetailOTO financialApprovalDocumentTypeDetailOTO = financialApprovalDocumentTypeTOHelper.fillFinancialApprovalDocumentTypeDetailOTO(
				new BCcgdFinancialApprovalDocumentTypeDetailOTO(),
				financialApprovalDocumentTypeEO,
				financialApprovalDocumentTypeModificationPermissionLevel,
				financialApprovalDocumentTypeDeletionPermissionLevel);
		return financialApprovalDocumentTypeDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_DOCUMENT_TYPE)
	public BCiFinancialApprovalDocumentTypeDetailOTO getFinancialApprovalDocumentTypeDetailForNew() {

		BCnPermissionLevel financialApprovalDocumentTypeModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalDocumentTypeDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiFinancialApprovalDocumentTypeDetailOTO financialApprovalDocumentTypeDetailOTO = financialApprovalDocumentTypeTOHelper.fillFinancialApprovalDocumentTypeDetailOTOForNew(
				new BCcgdFinancialApprovalDocumentTypeDetailOTO(),
				financialApprovalDocumentTypeModificationPermissionLevel,
				financialApprovalDocumentTypeDeletionPermissionLevel);
		return financialApprovalDocumentTypeDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_DOCUMENT_TYPE)
	public BCcDataId createFinancialApprovalDocumentType(BCiNewFinancialApprovalDocumentTypeITO aNewFinancialApprovalDocumentTypeITO) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalDocumentTypeEO newFinancialApprovalDocumentTypeEO = new BCcFinancialApprovalDocumentTypeEO();
		newFinancialApprovalDocumentTypeEO.setDealSheet(false);

		updateFinancialApprovalDocumentTypeData(newFinancialApprovalDocumentTypeEO, aNewFinancialApprovalDocumentTypeITO);

		newFinancialApprovalDocumentTypeEO = financeDAO.insertFinancialApprovalDocumentType(newFinancialApprovalDocumentTypeEO);

		return newFinancialApprovalDocumentTypeEO.getFinancialApprovalDocumentTypeId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_DOCUMENT_TYPE, paramName = "aChangedFinancialApprovalDocumentTypeITO.financialApprovalDocumentTypeId")
	@EntityLock(entityClass = BCcFinancialApprovalDocumentTypeEO.class, idParamName = "aChangedFinancialApprovalDocumentTypeITO.financialApprovalDocumentTypeId")
	public void modifyFinancialApprovalDocumentType(BCiChangedFinancialApprovalDocumentTypeITO aChangedFinancialApprovalDocumentTypeITO) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentTypeEO = financeDAO.getFinancialApprovalDocumentType(
				aChangedFinancialApprovalDocumentTypeITO.getFinancialApprovalDocumentTypeId(),
				LockMode.PESSIMISTIC_WRITE);

		financialApprovalDocumentTypeEO.setChangeTimestamp(aChangedFinancialApprovalDocumentTypeITO.getChangeTimestamp());
		updateFinancialApprovalDocumentTypeData(financialApprovalDocumentTypeEO, aChangedFinancialApprovalDocumentTypeITO);

	}

	private void updateFinancialApprovalDocumentTypeData(
			BCcFinancialApprovalDocumentTypeEO aFinancialApprovalDocumentTypeEO,
			BCiFinancialApprovalDocumentTypeITO aFinancialApprovalDocumentTypeITO) {

		validateFinancialApprovalDocumentTypeName(
				aFinancialApprovalDocumentTypeEO,
				aFinancialApprovalDocumentTypeITO.getFinancialApprovalDocumentTypeName());
		updateValue(
				aFinancialApprovalDocumentTypeITO.getFinancialApprovalDocumentTypeName(),
				aFinancialApprovalDocumentTypeEO.getDocumentTypeName(),
				aFinancialApprovalDocumentTypeEO::setDocumentTypeName,
				false);

	}

	private void validateFinancialApprovalDocumentTypeName(
			BCcFinancialApprovalDocumentTypeEO aFinancialApprovalDocumentTypeEO,
			String aName) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aFinancialApprovalDocumentTypeEO,
				aName,
				financeDAO::getFinancialApprovalDocumentTypeList,
				BCrgPSAFSBundle.FINANCIALAPPROVALDOCUMENTTYPE_FACADE_DUPLICATEDOCUMENTTYPE,
				BCcgFacadeTOMetadata.ADMIN_FINANCE_DOCUMENT_FINANCIAL_APPROVAL_DOCUMENT_TYPE_DETAIL_OTO.FINANCIAL_APPROVAL_DOCUMENT_TYPE_NAME);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_FINANCIAL_APPROVAL_DOCUMENT_TYPE, paramName = FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcFinancialApprovalDocumentTypeEO.class, idParamName = FINANCIAL_APPROVAL_DOCUMENT_TYPE_ID_PARAM_NAME)
	public void deleteFinancialApprovalDocumentType(BCcDataId aFinancialApprovalDocumentTypeId, Long aChangeTimestamp) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalDocumentTypeEO financialApprovalDocumentTypeEO = financeDAO.getFinancialApprovalDocumentType(
				aFinancialApprovalDocumentTypeId,
				LockMode.PESSIMISTIC_WRITE);
		financeDAO.deleteFinancialApprovalDocumentType(financialApprovalDocumentTypeEO);
	}
}