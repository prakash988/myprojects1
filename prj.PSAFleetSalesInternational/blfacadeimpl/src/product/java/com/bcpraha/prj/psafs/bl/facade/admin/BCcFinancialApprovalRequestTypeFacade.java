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
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalRequestTypeGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.request.BCiFinancialApprovalRequestTypeItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.BCcFinancialApprovalRequestTypeTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCcgdFinancialApprovalRequestTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCcgdFinancialApprovalRequestTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiChangedFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiFinancialApprovalRequestTypeBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiFinancialApprovalRequestTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.request.BCiNewFinancialApprovalRequestTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalRequestTypeEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestTypeFacade}
 * </p>
 * <p>
 * Description: Financial Approval Request Type Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 05.08.2022 15:15
 */
@Service
public class BCcFinancialApprovalRequestTypeFacade extends BCcCommonFacade implements BCiFinancialApprovalRequestTypeFacade {

	private static final String FINANCIAL_APPROVAL_REQUEST_TYPE_ID_PARAM_NAME = "aFinancialApprovalRequestTypeId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcFinancialApprovalRequestTypeTOHelper financialApprovalRequestTypeTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_REQUEST_TYPE_LIST)
	public BCiFinancialApprovalRequestTypeBrowseViewOTO getFinancialApprovalRequestTypeBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCiFinancialApprovalRequestTypeItemOTO> financialApprovalRequestTypeItemList = financeDAO.getFinancialApprovalRequestTypeItemList(
				aDataFilter);
		Long financialApprovalRequestTypeItemCount = financeDAO.getFinancialApprovalRequestTypeItemCount(aDataFilter);

		BCnPermissionLevel financialApprovalRequestTypeCreationPermissionLevel = adminSecurityResolver.resolveFinancialApprovalRequestTypeCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel financialApprovalRequestTypeListExportPermissionLevel = adminSecurityResolver.resolveFinancialApprovalRequestTypeListExportPermissionLevel(
				sessionUser);

		BCiFinancialApprovalRequestTypeBrowseViewOTO financialApprovalRequestTypeBrowseViewOTO = financialApprovalRequestTypeTOHelper.fillFinancialApprovalRequestTypeBrowseViewOTO(
				new BCcgdFinancialApprovalRequestTypeBrowseViewOTO(),
				financialApprovalRequestTypeItemList,
				financialApprovalRequestTypeItemCount,
				financialApprovalRequestTypeCreationPermissionLevel,
				financialApprovalRequestTypeListExportPermissionLevel);

		return financialApprovalRequestTypeBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_REQUEST_TYPE_LIST)
	public BCiGridConfigurationOTO modifyFinancialApprovalRequestTypeGridConfiguration(
			BCnFinancialApprovalRequestTypeGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_REQUEST_TYPE_LIST)
	public String getFinancialApprovalRequestTypeBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createFinancialApprovalRequestTypeBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}


	private BCcDataId createFinancialApprovalRequestTypeBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (financeDAO::getFinancialApprovalRequestTypeItemList));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_REQUEST_TYPE, paramName = FINANCIAL_APPROVAL_REQUEST_TYPE_ID_PARAM_NAME)
	public BCiFinancialApprovalRequestTypeDetailOTO getFinancialApprovalRequestTypeDetail(BCcDataId aFinancialApprovalRequestTypeId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalRequestTypeEO financialApprovalRequestTypeEO = financeDAO.getFinancialApprovalRequestType(
				aFinancialApprovalRequestTypeId,
				LockMode.NONE);

		BCnPermissionLevel financialApprovalRequestTypeModificationPermissionLevel = adminSecurityResolver.resolveFinancialApprovalRequestTypeModificationPermissionLevel(
				sessionUser,
				aFinancialApprovalRequestTypeId);
		BCnPermissionLevel financialApprovalRequestTypeDeletionPermissionLevel = adminSecurityResolver.resolveFinancialApprovalRequestTypeDeletionPermissionLevel(
				sessionUser,
				aFinancialApprovalRequestTypeId);

		BCiFinancialApprovalRequestTypeDetailOTO financialApprovalRequestTypeDetailOTO = financialApprovalRequestTypeTOHelper.fillFinancialApprovalRequestTypeDetailOTO(
				new BCcgdFinancialApprovalRequestTypeDetailOTO(),
				financialApprovalRequestTypeEO,
				financialApprovalRequestTypeModificationPermissionLevel,
				financialApprovalRequestTypeDeletionPermissionLevel);
		return financialApprovalRequestTypeDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_REQUEST_TYPE)
	public BCiFinancialApprovalRequestTypeDetailOTO getFinancialApprovalRequestTypeDetailForNew() {

		BCnPermissionLevel financialApprovalRequestTypeModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalRequestTypeDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiFinancialApprovalRequestTypeDetailOTO financialApprovalRequestTypeDetailOTO = financialApprovalRequestTypeTOHelper.fillFinancialApprovalRequestTypeDetailOTOForNew(
				new BCcgdFinancialApprovalRequestTypeDetailOTO(),
				financialApprovalRequestTypeModificationPermissionLevel,
				financialApprovalRequestTypeDeletionPermissionLevel);
		return financialApprovalRequestTypeDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_REQUEST_TYPE)
	public BCcDataId createFinancialApprovalRequestType(BCiNewFinancialApprovalRequestTypeITO aNewFinancialApprovalRequestTypeITO) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalRequestTypeEO newFinancialApprovalRequestTypeEO = new BCcFinancialApprovalRequestTypeEO();
		updateFinancialApprovalRequestTypeData(newFinancialApprovalRequestTypeEO, aNewFinancialApprovalRequestTypeITO);

		newFinancialApprovalRequestTypeEO = financeDAO.insertFinancialApprovalRequestType(newFinancialApprovalRequestTypeEO);

		return newFinancialApprovalRequestTypeEO.getFinancialApprovalRequestTypeId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_REQUEST_TYPE, paramName = "aChangedFinancialApprovalRequestTypeITO.financialApprovalRequestTypeId")
	@EntityLock(entityClass = BCcFinancialApprovalRequestTypeEO.class, idParamName = "aChangedFinancialApprovalRequestTypeITO.financialApprovalRequestTypeId")
	public void modifyFinancialApprovalRequestType(BCiChangedFinancialApprovalRequestTypeITO aChangedFinancialApprovalRequestTypeITO) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalRequestTypeEO financialApprovalRequestTypeEO = financeDAO.getFinancialApprovalRequestType(
				aChangedFinancialApprovalRequestTypeITO.getFinancialApprovalRequestTypeId(),
				LockMode.PESSIMISTIC_WRITE);

		financialApprovalRequestTypeEO.setChangeTimestamp(aChangedFinancialApprovalRequestTypeITO.getChangeTimestamp());
		updateFinancialApprovalRequestTypeData(financialApprovalRequestTypeEO, aChangedFinancialApprovalRequestTypeITO);
	}

	private void updateFinancialApprovalRequestTypeData(
			BCcFinancialApprovalRequestTypeEO aFinancialApprovalRequestTypeEO,
			BCiFinancialApprovalRequestTypeITO aFinancialApprovalRequestTypeITO) {

		validateFinancialApprovalRequestTypeName(
				aFinancialApprovalRequestTypeEO,
				aFinancialApprovalRequestTypeITO.getFinancialApprovalRequestTypeName());
		updateValue(
				aFinancialApprovalRequestTypeITO.getFinancialApprovalRequestTypeName(),
				aFinancialApprovalRequestTypeEO.getRequestTypeName(),
				aFinancialApprovalRequestTypeEO::setRequestTypeName,
				false);
	}

	private void validateFinancialApprovalRequestTypeName(
			BCcFinancialApprovalRequestTypeEO aFinancialApprovalRequestTypeEO,
			String aName) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aFinancialApprovalRequestTypeEO,
				aName,
				financeDAO::getFinancialApprovalRequestTypeList,
				BCrgPSAFSBundle.FINANCIALAPPROVALREQUESTTYPE_FACADE_DUPLICATEREQUESTTYPE,
				BCcgFacadeTOMetadata.ADMIN_FINANCE_REQUEST_FINANCIAL_APPROVAL_REQUEST_TYPE_DETAIL_OTO.FINANCIAL_APPROVAL_REQUEST_TYPE_NAME);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_FINANCIAL_APPROVAL_REQUEST_TYPE, paramName = FINANCIAL_APPROVAL_REQUEST_TYPE_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcFinancialApprovalRequestTypeEO.class, idParamName = FINANCIAL_APPROVAL_REQUEST_TYPE_ID_PARAM_NAME)
	public void deleteFinancialApprovalRequestType(BCcDataId aFinancialApprovalRequestTypeId, Long aChangeTimestamp) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalRequestTypeEO financialApprovalRequestTypeEO = financeDAO.getFinancialApprovalRequestType(
				aFinancialApprovalRequestTypeId,
				LockMode.PESSIMISTIC_WRITE);
		financeDAO.deleteFinancialApprovalRequestType(financialApprovalRequestTypeEO);
	}

}