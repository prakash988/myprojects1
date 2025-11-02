package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerBranchGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerbranch.BCiCustomerBranchItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.customerbranch.BCcCustomerBranchTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCcgdCustomerBranchBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCcgdCustomerBranchDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiChangedCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiCustomerBranchBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiCustomerBranchDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerbranch.BCiNewCustomerBranchITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerBranchFacade}
 * </p>
 * <p>
 * Description: Customer branch facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 11/04/2021 20:19
 */
@Service
public class BCcCustomerBranchFacade extends BCcCommonFacade implements BCiCustomerBranchFacade {

	private static final String CUSTOMER_BRANCH_ID_PARAM_NAME = "aCustomerBranchId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcCustomerBranchTOHelper customerBranchTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_BRANCH_LIST)
	public BCiCustomerBranchBrowseViewOTO getCustomerBranchBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerBranchSecurityCondition(
				sessionUser, false);

		List<BCiCustomerBranchItemOTO> customerBranchItemList = customerDAO.getCustomerBranchItemList(
				marketSecurityCondition.getMarketCondition(), aDataFilter);
		Long customerBranchItemCount = customerDAO.getCustomerBranchItemCount(marketSecurityCondition.getMarketCondition(), aDataFilter);

		BCnPermissionLevel customerBranchCreationPermissionLevel = adminSecurityResolver.resolveCustomerBranchCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel customerBranchListExportPermissionLevel = adminSecurityResolver.resolveCustomerBranchListExportPermissionLevel(
				sessionUser);

		BCiCustomerBranchBrowseViewOTO customerBranchBrowseViewOTO = customerBranchTOHelper.fillCustomerBranchBrowseViewOTO(
				new BCcgdCustomerBranchBrowseViewOTO(),
				customerBranchItemList,
				customerBranchItemCount,
				customerBranchCreationPermissionLevel,
				customerBranchListExportPermissionLevel);

		return customerBranchBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_BRANCH_LIST)
	public BCiGridConfigurationOTO modifyCustomerBranchConfiguration(
			BCnCustomerBranchGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {
		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				sessionUser,
				null,
				BCcgTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_ITEM_OTO.MARKET_NAME,
				null);
		modifyGridConfiguration(aGridConfigurationOTO, null, null, hiddenFieldNameSet);

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_BRANCH_LIST)
	public String getCustomerBranchBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerBranchBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createCustomerBranchBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerBranchSecurityCondition(
				sessionUser, false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> customerDAO.getCustomerBranchItemList(
						marketSecurityCondition.getMarketCondition(),
						filter)));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_BRANCH, paramName = CUSTOMER_BRANCH_ID_PARAM_NAME)
	public BCiCustomerBranchDetailOTO getCustomerBranchDetail(BCcDataId aCustomerBranchId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerBranchEO customerBranchEO = customerDAO.getCustomerBranch(aCustomerBranchId, LockMode.NONE);

		BCnPermissionLevel customerBranchModificationPermissionLevel = adminSecurityResolver.resolveCustomerBranchModificationPermissionLevel(
				sessionUser, aCustomerBranchId);
		BCnPermissionLevel customerBranchDeletionPermissionLevel = adminSecurityResolver.resolveCustomerBranchDeletionPermissionLevel(
				sessionUser, aCustomerBranchId);

		BCnPermissionLevel customerBranchMarketFieldPermissionLevel = adminSecurityResolver.resolveCustomerBranchMarketFieldPermissionLevel(
				sessionUser, aCustomerBranchId);
		BCnPermissionLevel customerBranchActiveFieldPermissionLevel = adminSecurityResolver.resolveCustomerBranchActiveFieldPermissionLevel(
				sessionUser, aCustomerBranchId);

		BCiCustomerBranchDetailOTO customerBranchDetailOTO = customerBranchTOHelper.fillCustomerBranchDetailOTO(
				new BCcgdCustomerBranchDetailOTO(),
				customerBranchEO,
				customerBranchMarketFieldPermissionLevel,
				customerBranchModificationPermissionLevel,
				customerBranchDeletionPermissionLevel,
				customerBranchActiveFieldPermissionLevel);
		return customerBranchDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CUSTOMER_BRANCH)
	public BCiCustomerBranchDetailOTO getCustomerBranchDetailForNew() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerBranchSecurityCondition(
				sessionUser, true);
		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketSecurityCondition.getMarketCondition());

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveCustomerBranchMarketFieldPermissionLevel(
				sessionUser, null);

		BCnPermissionLevel customerBranchModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerBranchDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel activeFieldPermissionLevel = adminSecurityResolver.resolveCustomerBranchActiveFieldPermissionLevel(
				sessionUser,
				null);

		BCiCustomerBranchDetailOTO customerBranchDetailOTO = customerBranchTOHelper.fillCustomerBranchDetailOTOForNew(
				new BCcgdCustomerBranchDetailOTO(),
				marketEO,
				marketFieldPermissionLevel,
				customerBranchModificationPermissionLevel,
				customerBranchDeletionPermissionLevel,
				activeFieldPermissionLevel);
		return customerBranchDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CUSTOMER_BRANCH)
	public BCcDataId createCustomerBranch(BCiNewCustomerBranchITO aNewCustomerBranchITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerBranchSecurityCondition(
				sessionUser, true);

		BCcMarketEO marketEO = systemDAO.getMarket(aNewCustomerBranchITO.getMarketId());
		validateMarket(marketSecurityCondition.getMarketCondition(), marketEO);

		BCcCustomerBranchGroupEO customerBranchGroupEO = resolveCustomerBranchGroup(marketEO);

		BCcCustomerBranchEO newCustomerBranchEO = new BCcCustomerBranchEO();
		newCustomerBranchEO.setCustomerBranchGroup(customerBranchGroupEO);

		updateCustomerBranch(sessionUser, newCustomerBranchEO, aNewCustomerBranchITO);
		customerDAO.insertCustomerBranch(newCustomerBranchEO);

		return newCustomerBranchEO.getCustomerBranchId();
	}

	private BCcCustomerBranchGroupEO resolveCustomerBranchGroup(BCcMarketEO aMarketEO) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerBranchGroupEO> customerBranchGroupList = customerDAO.getCustomerBranchGroupList(aMarketEO.getMarketId());
		if (!customerBranchGroupList.isEmpty()) {
			return customerBranchGroupList.get(0);
		}

		String customerBranchGroupCode = aMarketEO.getMarketCode() + "_B";
		String customerBranchGroupName = aMarketEO.getMarketName() + " Branches";

		BCcCustomerBranchGroupEO customerBranchGroupEO = new BCcCustomerBranchGroupEO();
		customerBranchGroupEO.setMarket(aMarketEO);
		customerBranchGroupEO.setCustomerBranchGroupCode(customerBranchGroupCode);
		customerBranchGroupEO.setCustomerBranchGroupName(customerBranchGroupName);

		customerBranchGroupEO = customerDAO.insertCustomerBranchGroup(customerBranchGroupEO);

		return customerBranchGroupEO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CUSTOMER_BRANCH, paramName = "aChangedCustomerBranchITO.customerBranchId")
	@EntityLock(entityClass = BCcCustomerBranchEO.class, idParamName = "aChangedCustomerBranchITO.customerBranchId")
	public void modifyCustomerBranch(BCiChangedCustomerBranchITO aChangedCustomerBranchITO) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerBranchEO customerBranchEO = customerDAO.getCustomerBranch(
				aChangedCustomerBranchITO.getCustomerBranchId(),
				LockMode.PESSIMISTIC_WRITE);

		customerBranchEO.setChangeTimestamp(aChangedCustomerBranchITO.getChangeTimestamp());
		updateCustomerBranch(getSessionUser(), customerBranchEO, aChangedCustomerBranchITO);
	}

	private void updateCustomerBranch(
			BCiSessionUser aSessionUser,
			BCcCustomerBranchEO aCustomerBranchEO,
			BCiCustomerBranchITO aCustomerBranchITO) {

		validateCustomerBranchName(aCustomerBranchEO, aCustomerBranchITO.getCustomerBranchName());
		aCustomerBranchEO.setCustomerBranchName(aCustomerBranchITO.getCustomerBranchName());

		validateCustomerBranchCode(aCustomerBranchEO, aCustomerBranchITO.getCustomerBranchCode());
		aCustomerBranchEO.setCustomerBranchCode(aCustomerBranchITO.getCustomerBranchCode());

		validateExternalCustomerBranchCode(aCustomerBranchEO, aCustomerBranchITO.getExternalCustomerBranchCode());
		aCustomerBranchEO.setExternalCustomerBranchCode(aCustomerBranchITO.getExternalCustomerBranchCode());

		validateAndUpdateValue(
				aCustomerBranchITO.isActive(),
				aCustomerBranchEO.isActive(),
				!BCcgMetadata.LCU_CUSTOMER_BRANCH_ENTITY.ACTIVE_NULLABLE,
				() -> adminSecurityResolver.resolveCustomerBranchActiveFieldPermissionLevel(aSessionUser, aCustomerBranchEO.getCustomerBranchId()),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_DETAIL_OTO.ACTIVE,
				aCustomerBranchEO::setActive,
				false);
	}

	private void validateCustomerBranchName(BCcCustomerBranchEO aCustomerBranchEO, String aCustomerBranchName) {
		if (BCsObjectUtils.objectsEqual(aCustomerBranchEO.getCustomerBranchName(), aCustomerBranchName)) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.CUSTOMERBRANCH_FACADE_DUPLICATECUSTOMERBRANCH;

		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerBranchEO,
				aCustomerBranchName,
				(aValue) -> customerDAO.getCustomerBranchList(
						aCustomerBranchEO.getCustomerBranchGroup().getMarketId(), null, aValue, null, null),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_DETAIL_OTO.CUSTOMER_BRANCH_NAME);
	}

	private void validateCustomerBranchCode(BCcCustomerBranchEO aCustomerBranchEO, String aCustomerBranchCode) {
		if (BCsObjectUtils.objectsEqual(aCustomerBranchEO.getCustomerBranchCode(), aCustomerBranchCode)) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.CUSTOMERBRANCH_FACADE_DUPLICATECUSTOMERBRANCH;

		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerBranchEO,
				aCustomerBranchCode,
				(aValue) -> customerDAO.getCustomerBranchList(
						aCustomerBranchEO.getCustomerBranchGroup().getMarketId(), null, null, aValue, null),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_DETAIL_OTO.CUSTOMER_BRANCH_CODE);
	}

	private void validateExternalCustomerBranchCode(BCcCustomerBranchEO aCustomerBranchEO, String aExternalCustomerBranchCode) {
		if (aExternalCustomerBranchCode == null || BCsObjectUtils.objectsEqual(
				aCustomerBranchEO.getCustomerBranchCode(),
				aExternalCustomerBranchCode)) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.CUSTOMERBRANCH_FACADE_DUPLICATECUSTOMERBRANCH;

		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerBranchEO,
				aExternalCustomerBranchCode,
				(aValue) -> customerDAO.getCustomerBranchList(
						aCustomerBranchEO.getCustomerBranchGroup().getMarketId(), null, null, null, aValue),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_CUSTOMERBRANCH_CUSTOMER_BRANCH_DETAIL_OTO.EXTERNAL_CUSTOMER_BRANCH_CODE);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CUSTOMER_BRANCH, paramName = CUSTOMER_BRANCH_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerBranchEO.class, idParamName = CUSTOMER_BRANCH_ID_PARAM_NAME)
	public void deleteCustomerBranch(BCcDataId aCustomerBranchId, Long aChangeTimestamp) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerBranchEO customerBranchEO = customerDAO.getCustomerBranch(aCustomerBranchId, LockMode.PESSIMISTIC_WRITE);

		customerBranchEO.setChangeTimestamp(aChangeTimestamp);
		customerDAO.deleteCustomerBranch(customerBranchEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {
		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerBranchSecurityCondition(
				getSessionUser(),
				true);

		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketSecurityCondition.getMarketCondition(),
				true);
		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {
		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerBranchSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketSecurityCondition.getMarketCondition(),
				true);
		return availableMarketNameList;
	}
}
