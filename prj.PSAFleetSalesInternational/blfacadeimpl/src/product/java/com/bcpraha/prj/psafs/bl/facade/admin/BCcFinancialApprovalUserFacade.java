package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnFinancialApprovalUserGridViewType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.finance.user.BCiFinancialApprovalUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.finance.BCcFinancialApprovalUserTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.user.BCcgdFinancialApprovalUserBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.finance.user.BCiFinancialApprovalUserBrowseViewOTO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalUserFacade}
 * </p>
 * <p>
 * Description: Financial Approval User Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 23.08.2022 21:23
 */
@Service
public class BCcFinancialApprovalUserFacade extends BCcCommonFacade implements BCiFinancialApprovalUserFacade {

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcFinancialApprovalUserTOHelper financialApprovalUserTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_USER_LIST)
	public BCiFinancialApprovalUserBrowseViewOTO getFinancialApprovalUserBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCiGeneralMarketMandantSecurityCondition financialApprovalUserSecurityCondition =
				adminSecurityResolver.resolveFinancialApprovalUserSecurityCondition(sessionUser, false);

		List<BCnUserRole> userRoleList = resolveAvailableUserRoleList();

		List<BCiFinancialApprovalUserItemOTO> financialApprovalUserItemList = financeDAO.getFinancialApprovalUserItemList(
				financialApprovalUserSecurityCondition.getMarketMandantCondition(),
				userRoleList,
				aDataFilter);
		Long financialApprovalUserItemCount = financeDAO.getFinancialApprovalUserItemCount(
				financialApprovalUserSecurityCondition.getMarketMandantCondition(),
				userRoleList,
				aDataFilter);

		BCnPermissionLevel financialApprovalUserListExportPermissionLevel = adminSecurityResolver.resolveFinancialApprovalUserListExportPermissionLevel(
				sessionUser);

		BCiFinancialApprovalUserBrowseViewOTO financialApprovalUserBrowseViewOTO = financialApprovalUserTOHelper.fillFinancialApprovalUserBrowseViewOTO(
				new BCcgdFinancialApprovalUserBrowseViewOTO(),
				financialApprovalUserItemList,
				financialApprovalUserItemCount,
				financialApprovalUserListExportPermissionLevel);

		return financialApprovalUserBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_FINANCIAL_APPROVAL_USER_LIST)
	public BCiGridConfigurationOTO modifyFinancialApprovalUserGridConfiguration(
			BCnFinancialApprovalUserGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_FINANCIAL_APPROVAL_USER_LIST)
	public String getFinancialApprovalUserBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createFinancialApprovalUserBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createFinancialApprovalUserBrowseExport(
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiFinanceDAO financeDAO = getDaoManager().getFinanceDAO();

		BCiGeneralMarketMandantSecurityCondition financialApprovalUserSecurityCondition = adminSecurityResolver.resolveFinancialApprovalUserSecurityCondition(
				sessionUser,
				false);

		List<BCnUserRole> userRoleList = resolveAvailableUserRoleList();

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (dataFilter -> financeDAO.getFinancialApprovalUserItemList(
						financialApprovalUserSecurityCondition.getMarketMandantCondition(),
						userRoleList,
						dataFilter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveFinancialApprovalUserSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				false);

		return availableMarketNameList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnUserRole> getAvailableFilterUserRoleList() {
		return resolveAvailableUserRoleList();
	}

	private List<BCnUserRole> resolveAvailableUserRoleList() {

		List<BCnUserRole> userRoleList = Arrays.stream(BCnUserRole.values()).filter(BCnUserRole::isFinancialApprovalUserRole).collect(Collectors.toList());
		return userRoleList;
	}

}
