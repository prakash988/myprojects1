package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalFieldType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalTooltipGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.tooltip.BCiFinancialApprovalTooltipItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.BCcFinancialApprovalTooltipTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCcgdFinancialApprovalTooltipBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCcgdFinancialApprovalTooltipDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiChangedFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiFinancialApprovalTooltipBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiFinancialApprovalTooltipDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.tooltip.BCiNewFinancialApprovalTooltipITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcFinancialApprovalTooltipEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalTooltipFacade}
 * </p>
 * <p>
 * Description: Financial Approval Tooltip Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 04.10.2022 13:50
 */
@Service
public class BCcFinancialApprovalTooltipFacade extends BCcCommonFacade implements BCiFinancialApprovalTooltipFacade {

	private static final String FINANCIAL_APPROVAL_TOOLTIP_ID_PARAM_NAME = "aFinancialApprovalTooltipId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCcFinancialApprovalTooltipTOHelper financialApprovalTooltipTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_TOOLTIP_LIST)
	public BCiFinancialApprovalTooltipBrowseViewOTO getFinancialApprovalTooltipBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCiFinancialApprovalTooltipItemOTO> financialApprovalTooltipItemList = financeDAO.getFinancialApprovalTooltipItemList(
				aDataFilter);
		Long financialApprovalTooltipItemCount = financeDAO.getFinancialApprovalTooltipItemCount(aDataFilter);

		BCnPermissionLevel financialApprovalTooltipCreationPermissionLevel = adminSecurityResolver.resolveFinancialApprovalTooltipCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel financialApprovalTooltipListExportPermissionLevel = adminSecurityResolver.resolveFinancialApprovalTooltipListExportPermissionLevel(
				sessionUser);

		BCiFinancialApprovalTooltipBrowseViewOTO financialApprovalTooltipBrowseViewOTO = financialApprovalTooltipTOHelper.fillFinancialApprovalTooltipBrowseViewOTO(
				new BCcgdFinancialApprovalTooltipBrowseViewOTO(),
				financialApprovalTooltipItemList,
				financialApprovalTooltipItemCount,
				financialApprovalTooltipCreationPermissionLevel,
				financialApprovalTooltipListExportPermissionLevel);

		return financialApprovalTooltipBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_TOOLTIP_LIST)
	public BCiGridConfigurationOTO modifyFinancialApprovalTooltipGridConfiguration(
			BCnFinancialApprovalTooltipGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_TOOLTIP_LIST)
	public String getFinancialApprovalTooltipBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createFinancialApprovalTooltipBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}


	private BCcDataId createFinancialApprovalTooltipBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (financeDAO::getFinancialApprovalTooltipItemList));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_TOOLTIP, paramName = FINANCIAL_APPROVAL_TOOLTIP_ID_PARAM_NAME)
	public BCiFinancialApprovalTooltipDetailOTO getFinancialApprovalTooltipDetail(BCcDataId aFinancialApprovalTooltipId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiFinanceDAO financeDAO = daoManager.getFinanceDAO();

		BCcFinancialApprovalTooltipEO financialApprovalTooltipEO = financeDAO.getFinancialApprovalTooltip(
				aFinancialApprovalTooltipId,
				LockMode.NONE);

		BCnPermissionLevel financialApprovalTooltipModificationPermissionLevel = adminSecurityResolver.resolveFinancialApprovalTooltipModificationPermissionLevel(
				sessionUser,
				aFinancialApprovalTooltipId);
		BCnPermissionLevel financialApprovalTooltipDeletionPermissionLevel = adminSecurityResolver.resolveFinancialApprovalTooltipDeletionPermissionLevel(
				sessionUser,
				aFinancialApprovalTooltipId);

		BCiFinancialApprovalTooltipDetailOTO financialApprovalTooltipDetailOTO = financialApprovalTooltipTOHelper.fillFinancialApprovalTooltipDetailOTO(
				new BCcgdFinancialApprovalTooltipDetailOTO(),
				financialApprovalTooltipEO,
				financialApprovalTooltipModificationPermissionLevel,
				financialApprovalTooltipDeletionPermissionLevel);
		return financialApprovalTooltipDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_TOOLTIP)
	public BCiFinancialApprovalTooltipDetailOTO getFinancialApprovalTooltipDetailForNew() {

		BCnPermissionLevel financialApprovalTooltipModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel financialApprovalTooltipDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiFinancialApprovalTooltipDetailOTO financialApprovalTooltipDetailOTO = financialApprovalTooltipTOHelper.fillFinancialApprovalTooltipDetailOTOForNew(
				new BCcgdFinancialApprovalTooltipDetailOTO(),
				financialApprovalTooltipModificationPermissionLevel,
				financialApprovalTooltipDeletionPermissionLevel);
		return financialApprovalTooltipDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_FINANCIAL_APPROVAL_TOOLTIP)
	public BCcDataId createFinancialApprovalTooltip(BCiNewFinancialApprovalTooltipITO aNewFinancialApprovalTooltipITO) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalTooltipEO newFinancialApprovalTooltipEO = new BCcFinancialApprovalTooltipEO();
		updateFinancialApprovalTooltipData(getSessionUser(), newFinancialApprovalTooltipEO, aNewFinancialApprovalTooltipITO);

		newFinancialApprovalTooltipEO = financeDAO.insertFinancialApprovalTooltip(newFinancialApprovalTooltipEO);

		return newFinancialApprovalTooltipEO.getFinancialApprovalTooltipId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_FINANCIAL_APPROVAL_TOOLTIP, paramName = "aChangedFinancialApprovalTooltipITO.financialApprovalTooltipId")
	@EntityLock(entityClass = BCcFinancialApprovalTooltipEO.class, idParamName = "aChangedFinancialApprovalTooltipITO.financialApprovalTooltipId")
	public void modifyFinancialApprovalTooltip(BCiChangedFinancialApprovalTooltipITO aChangedFinancialApprovalTooltipITO) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalTooltipEO financialApprovalTooltipEO = financeDAO.getFinancialApprovalTooltip(
				aChangedFinancialApprovalTooltipITO.getFinancialApprovalTooltipId(),
				LockMode.PESSIMISTIC_WRITE);

		financialApprovalTooltipEO.setChangeTimestamp(aChangedFinancialApprovalTooltipITO.getChangeTimestamp());
		updateFinancialApprovalTooltipData(getSessionUser(), financialApprovalTooltipEO, aChangedFinancialApprovalTooltipITO);
	}

	private void updateFinancialApprovalTooltipData(
			BCiSessionUser aSessionUser,
			BCcFinancialApprovalTooltipEO aFinancialApprovalTooltipEO,
			BCiFinancialApprovalTooltipITO aFinancialApprovalTooltipITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		validateFinancialApprovalFieldType(
				aFinancialApprovalTooltipEO,
				aFinancialApprovalTooltipITO.getFinancialApprovalFieldType());
		boolean changed = updateValue(
				aFinancialApprovalTooltipITO.getFinancialApprovalFieldType(),
				aFinancialApprovalTooltipEO.getFinancialApprovalFieldType(),
				aFinancialApprovalTooltipEO::setFinancialApprovalFieldType,
				false);

		changed = updateValue(
				aFinancialApprovalTooltipITO.getTooltip(),
				aFinancialApprovalTooltipEO.getTooltip(),
				aFinancialApprovalTooltipEO::setTooltip,
				changed);

		if (changed) {
			BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			if (aFinancialApprovalTooltipEO.getFinancialApprovalTooltipId() == null) {
				aFinancialApprovalTooltipEO.setCreatedBy(userEO);
				aFinancialApprovalTooltipEO.setCreatedAt(currentDate);
			}

			aFinancialApprovalTooltipEO.setChangedBy(userEO);
			aFinancialApprovalTooltipEO.setChangedAt(currentDate);

			aFinancialApprovalTooltipEO.setForceDirty(true);
		}
	}

	private void validateFinancialApprovalFieldType(
			BCcFinancialApprovalTooltipEO aFinancialApprovalTooltipEO,
			BCnFinancialApprovalFieldType aFinancialApprovalFieldType) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aFinancialApprovalTooltipEO,
				aFinancialApprovalFieldType,
				financeDAO::getFinancialApprovalTooltipList,
				BCrgPSAFSBundle.FINANCIALAPPROVALTOOLTIP_FACADE_DUPLICATEFIELDTYPE,
				BCcgFacadeTOMetadata.ADMIN_FINANCE_TOOLTIP_FINANCIAL_APPROVAL_TOOLTIP_DETAIL_OTO.FINANCIAL_APPROVAL_FIELD_TYPE);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_FINANCIAL_APPROVAL_TOOLTIP, paramName = FINANCIAL_APPROVAL_TOOLTIP_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcFinancialApprovalTooltipEO.class, idParamName = FINANCIAL_APPROVAL_TOOLTIP_ID_PARAM_NAME)
	public void deleteFinancialApprovalTooltip(BCcDataId aFinancialApprovalTooltipId, Long aChangeTimestamp) {
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCcFinancialApprovalTooltipEO financialApprovalTooltipEO = financeDAO.getFinancialApprovalTooltip(
				aFinancialApprovalTooltipId,
				LockMode.PESSIMISTIC_WRITE);
		financialApprovalTooltipEO.setChangeTimestamp(aChangeTimestamp);
		financeDAO.deleteFinancialApprovalTooltip(financialApprovalTooltipEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnFinancialApprovalFieldType> getAvailableFinancialApprovalFieldTypeList(
			BCcDataId aFinancialApprovalTooltipId) {

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		List<BCcFinancialApprovalTooltipEO> financialApprovalTooltipList = financeDAO.getFinancialApprovalTooltipList(null);
		Set<BCnFinancialApprovalFieldType> usedFinancialApprovalFieldTypeSet = financialApprovalTooltipList.stream().map(
				BCcFinancialApprovalTooltipEO::getFinancialApprovalFieldType).collect(
				Collectors.toSet());

		if (aFinancialApprovalTooltipId != null) {
			BCcFinancialApprovalTooltipEO financialApprovalTooltipEO = financeDAO.getFinancialApprovalTooltip(
					aFinancialApprovalTooltipId,
					LockMode.NONE);

			usedFinancialApprovalFieldTypeSet.remove(financialApprovalTooltipEO.getFinancialApprovalFieldType());
		}

		List<BCnFinancialApprovalFieldType> availableFinancialApprovalFieldTypeList = Arrays.stream(BCnFinancialApprovalFieldType.values())
				.filter(a -> !usedFinancialApprovalFieldTypeSet.contains(a))
				.collect(Collectors.toList());

		return availableFinancialApprovalFieldTypeList;
	}
}