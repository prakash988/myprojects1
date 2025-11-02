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
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerOriginGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.to.admin.customerorigin.BCiCustomerOriginItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.customerorigin.BCcCustomerOriginTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCcgdCustomerOriginBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCcgdCustomerOriginDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiChangedCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiCustomerOriginBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiCustomerOriginDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.customerorigin.BCiNewCustomerOriginITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerOriginGroupEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerOriginFacade}
 * </p>
 * <p>
 * Description: Customer Origin Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 30/04/2021 18:21
 */
@Service
public class BCcCustomerOriginFacade extends BCcCommonFacade implements BCiCustomerOriginFacade {

	private static final String CUSTOMER_ORIGIN_ID_PARAM_NAME = "aCustomerOriginId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcCustomerOriginTOHelper customerOriginTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_ORIGIN_LIST)
	public BCiCustomerOriginBrowseViewOTO getCustomerOriginBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerOriginSecurityCondition(
				sessionUser, false);

		List<BCiCustomerOriginItemOTO> customerOriginItemList = customerDAO.getCustomerOriginItemList(
				marketSecurityCondition.getMarketCondition(), aDataFilter);
		Long customerOriginItemCount = customerDAO.getCustomerOriginItemCount(marketSecurityCondition.getMarketCondition(), aDataFilter);

		BCnPermissionLevel customerOriginCreationPermissionLevel = adminSecurityResolver.resolveCustomerOriginCreationPermissionLevel(
				sessionUser);
		BCnPermissionLevel customerOriginListExportPermissionLevel = adminSecurityResolver.resolveCustomerOriginListExportPermissionLevel(
				sessionUser);

		BCiCustomerOriginBrowseViewOTO customerOriginBrowseViewOTO = customerOriginTOHelper.fillCustomerOriginBrowseViewOTO(
				new BCcgdCustomerOriginBrowseViewOTO(),
				customerOriginItemList,
				customerOriginItemCount,
				customerOriginCreationPermissionLevel,
				customerOriginListExportPermissionLevel);
		return customerOriginBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_ORIGIN_LIST)
	public BCiGridConfigurationOTO modifyCustomerOriginConfiguration(
			BCnCustomerOriginGridViewType aViewType, BCiGridConfigurationOTO aGridConfigurationOTO) {
		BCiSessionUser sessionUser = getSessionUser();

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				sessionUser,
				null,
				BCcgTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_ITEM_OTO.MARKET_NAME,
				null);
		modifyGridConfiguration(aGridConfigurationOTO, null, null, hiddenFieldNameSet);

		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_CUSTOMER_ORIGIN_LIST)
	public String getCustomerOriginBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCustomerOriginBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createCustomerOriginBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerOriginSecurityCondition(
				sessionUser, false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> customerDAO.getCustomerOriginItemList(
						marketSecurityCondition.getMarketCondition(),
						filter)));
		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_CUSTOMER_ORIGIN, paramName = CUSTOMER_ORIGIN_ID_PARAM_NAME)
	public BCiCustomerOriginDetailOTO getCustomerOriginDetail(BCcDataId aCustomerOriginId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerOriginEO customerOriginEO = customerDAO.getCustomerOrigin(aCustomerOriginId, LockMode.NONE);

		BCnPermissionLevel customerOriginModificationPermissionLevel = adminSecurityResolver.resolveCustomerOriginModificationPermissionLevel(
				sessionUser, aCustomerOriginId);
		BCnPermissionLevel customerOriginDeletionPermissionLevel = adminSecurityResolver.resolveCustomerOriginDeletionPermissionLevel(
				sessionUser, aCustomerOriginId);

		BCnPermissionLevel customerOriginMarketFieldPermissionLevel = adminSecurityResolver.resolveCustomerOriginMarketFieldPermissionLevel(
				sessionUser, aCustomerOriginId);
		BCnPermissionLevel activeFieldPermissionLevel = adminSecurityResolver.resolveCustomerOriginActiveFieldPermissionLevel(
				sessionUser, aCustomerOriginId);
		BCnPermissionLevel customerCareFieldPermissionLevel = adminSecurityResolver.resolveCustomerOriginCustomerCareFieldPermissionLevel(
				sessionUser, aCustomerOriginId);

		BCiCustomerOriginDetailOTO customerOriginDetailOTO = customerOriginTOHelper.fillCustomerOriginDetailOTO(
				new BCcgdCustomerOriginDetailOTO(),
				customerOriginEO,
				customerOriginMarketFieldPermissionLevel,
				customerOriginModificationPermissionLevel,
				customerOriginDeletionPermissionLevel,
				activeFieldPermissionLevel,
				customerCareFieldPermissionLevel);
		return customerOriginDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CUSTOMER_ORIGIN)
	public BCiCustomerOriginDetailOTO getCustomerOriginDetailForNew() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerOriginSecurityCondition(
				sessionUser, true);
		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketSecurityCondition.getMarketCondition());

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveCustomerOriginMarketFieldPermissionLevel(
				sessionUser, null);

		BCnPermissionLevel customerOriginModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel customerOriginDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel activeFieldPermissionLevel = adminSecurityResolver.resolveCustomerOriginActiveFieldPermissionLevel(
				sessionUser, null);
		BCnPermissionLevel customerCareFieldPermissionLevel = adminSecurityResolver.resolveCustomerOriginCustomerCareFieldPermissionLevel(
				sessionUser, null);

		BCiCustomerOriginDetailOTO customerOriginDetailOTO = customerOriginTOHelper.fillCustomerOriginDetailOTOForNew(
				new BCcgdCustomerOriginDetailOTO(),
				marketEO,
				marketFieldPermissionLevel,
				customerOriginModificationPermissionLevel,
				customerOriginDeletionPermissionLevel,
				activeFieldPermissionLevel,
				customerCareFieldPermissionLevel);
		return customerOriginDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_CUSTOMER_ORIGIN)
	public BCcDataId createCustomerOrigin(BCiNewCustomerOriginITO aNewCustomerOriginITO) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerOriginSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO = systemDAO.getMarket(aNewCustomerOriginITO.getMarketId());
		validateMarket(marketSecurityCondition.getMarketCondition(), marketEO);

		BCcCustomerOriginEO newCustomerOriginEO = new BCcCustomerOriginEO();

		updateCustomerOriginData(sessionUser, marketEO, newCustomerOriginEO, aNewCustomerOriginITO);
		customerDAO.insertCustomerOrigin(newCustomerOriginEO);

		return newCustomerOriginEO.getCustomerOriginId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_CUSTOMER_ORIGIN, paramName = "aChangedCustomerOriginITO.customerOriginId")
	@EntityLock(entityClass = BCcCustomerOriginEO.class, idParamName = "aChangedCustomerOriginITO.customerOriginId")
	public void modifyCustomerOrigin(BCiChangedCustomerOriginITO aChangedCustomerOriginITO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerOriginEO customerOriginEO = customerDAO.getCustomerOrigin(
				aChangedCustomerOriginITO.getCustomerOriginId(),
				LockMode.PESSIMISTIC_WRITE);

		customerOriginEO.setChangeTimestamp(aChangedCustomerOriginITO.getChangeTimestamp());
		updateCustomerOriginData(
				getSessionUser(),
				customerOriginEO.getCustomerOriginGroup().getMarket(),
				customerOriginEO,
				aChangedCustomerOriginITO);
	}

	private void updateCustomerOriginData(
			BCiSessionUser aSessionUser,
			BCcMarketEO aMarketEO,
			BCcCustomerOriginEO aCustomerOriginEO,
			BCiCustomerOriginITO aCustomerOriginITO) {

		validateAndUpdateValue(
				aCustomerOriginITO.getCustomerCareType(),
				aCustomerOriginEO.getCustomerOriginGroup() != null ? aCustomerOriginEO.getCustomerOriginGroup().getCustomerCareType() : null,
				!BCcgMetadata.LCU_CUSTOMER_ORIGIN_GROUP_ENTITY.CUSTOMER_CARE_TYPE_NULLABLE,
				() -> adminSecurityResolver.resolveCustomerOriginCustomerCareFieldPermissionLevel(
						aSessionUser,
						aCustomerOriginEO.getCustomerOriginId()),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_DETAIL_OTO.CUSTOMER_CARE_TYPE,
				aCustomerCareType -> {
					BCcCustomerOriginGroupEO customerOriginGroupEO = resolveCustomerOriginGroup(
							aMarketEO,
							aCustomerCareType);
					aCustomerOriginEO.setCustomerOriginGroup(customerOriginGroupEO);

				},
				false);

		validateAndUpdateValue(
				aCustomerOriginITO.isActive(),
				aCustomerOriginEO.isActive(),
				!BCcgMetadata.LCU_CUSTOMER_ORIGIN_ENTITY.ACTIVE_NULLABLE,
				() -> adminSecurityResolver.resolveCustomerOriginActiveFieldPermissionLevel(aSessionUser, aCustomerOriginEO.getCustomerOriginId()),
				BCcgFacadeTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_DETAIL_OTO.ACTIVE,
				aCustomerOriginEO::setActive,
				false);

		validateCustomerOriginName(aCustomerOriginEO, aCustomerOriginITO.getCustomerOriginName());
		aCustomerOriginEO.setCustomerOriginName(aCustomerOriginITO.getCustomerOriginName());

		validateCustomerOriginCode(aCustomerOriginEO, aCustomerOriginITO.getCustomerOriginCode());
		aCustomerOriginEO.setCustomerOriginCode(aCustomerOriginITO.getCustomerOriginCode());

		validateExternalCustomerOriginCode(aCustomerOriginEO, aCustomerOriginITO.getExternalCustomerOriginCode());
		aCustomerOriginEO.setExternalCustomerOriginCode(aCustomerOriginITO.getExternalCustomerOriginCode());

	}

	private BCcCustomerOriginGroupEO resolveCustomerOriginGroup(BCcMarketEO aMarketEO, BCnCustomerCareType aCustomerCareType) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		List<BCcCustomerOriginGroupEO> customerOriginGroupList = customerDAO.getCustomerOriginGroupList(
				aMarketEO.getMarketId(),
				aCustomerCareType,
				null);
		if (!customerOriginGroupList.isEmpty()) {
			return customerOriginGroupList.get(0);
		}
		String customerOriginGroupCode = aMarketEO.getMarketCode() + "_" + aCustomerCareType.getItemCode() + "_D";
		String customerOriginGroupName = aMarketEO.getMarketName() + " " + aCustomerCareType.getName() + " Default";

		BCcCustomerOriginGroupEO customerOriginGroupEO = new BCcCustomerOriginGroupEO();
		customerOriginGroupEO.setMarket(aMarketEO);
		customerOriginGroupEO.setCustomerOriginGroupCode(customerOriginGroupCode);
		customerOriginGroupEO.setCustomerOriginGroupName(customerOriginGroupName);
		customerOriginGroupEO.setCustomerCareType(aCustomerCareType);

		customerOriginGroupEO = customerDAO.insertCustomerOriginGroup(customerOriginGroupEO);

		return customerOriginGroupEO;
	}

	private void validateCustomerOriginName(BCcCustomerOriginEO aCustomerOriginEO, String aCustomerOriginName) {
		if (BCsObjectUtils.objectsEqual(aCustomerOriginEO.getCustomerOriginName(), aCustomerOriginName)) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.CUSTOMERORIGIN_FACADE_DUPLICATECUSTOMERORIGIN;

		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerOriginEO,
				aCustomerOriginName,
				(aValue) -> customerDAO.getCustomerOriginList(
						aCustomerOriginEO.getCustomerOriginGroup().getMarketId(), aCustomerOriginEO.getCustomerOriginGroup().getCustomerOriginGroupId(),
						null, null, aValue, null, null),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_DETAIL_OTO.CUSTOMER_ORIGIN_NAME);
	}

	private void validateCustomerOriginCode(BCcCustomerOriginEO aCustomerOriginEO, String aCustomerOriginCode) {
		if (BCsObjectUtils.objectsEqual(aCustomerOriginEO.getCustomerOriginCode(), aCustomerOriginCode)) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.CUSTOMERORIGIN_FACADE_DUPLICATECUSTOMERORIGIN;

		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerOriginEO,
				aCustomerOriginCode,
				(aValue) -> customerDAO.getCustomerOriginList(
						aCustomerOriginEO.getCustomerOriginGroup().getMarketId(), aCustomerOriginEO.getCustomerOriginGroup().getCustomerOriginGroupId(),
						null, null, null, aValue, null),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_DETAIL_OTO.CUSTOMER_ORIGIN_CODE);
	}

	private void validateExternalCustomerOriginCode(BCcCustomerOriginEO aCustomerOriginEO, String aExternalCustomerOriginCode) {
		if (aExternalCustomerOriginCode == null
				|| BCsObjectUtils.objectsEqual(aCustomerOriginEO.getExternalCustomerOriginCode(), aExternalCustomerOriginCode)) {
			return;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.CUSTOMERORIGIN_FACADE_DUPLICATECUSTOMERORIGIN;

		BCsFacadeValidationUtils.validateDuplicity(
				aCustomerOriginEO,
				aExternalCustomerOriginCode,
				(aValue) -> customerDAO.getCustomerOriginList(
						aCustomerOriginEO.getCustomerOriginGroup().getMarketId(), aCustomerOriginEO.getCustomerOriginGroup().getCustomerOriginGroupId(),
						null, null, null, null, aValue),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_CUSTOMERORIGIN_CUSTOMER_ORIGIN_DETAIL_OTO.EXTERNAL_CUSTOMER_ORIGIN_CODE);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_CUSTOMER_ORIGIN, paramName = CUSTOMER_ORIGIN_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcCustomerOriginEO.class, idParamName = CUSTOMER_ORIGIN_ID_PARAM_NAME)
	public void deleteCustomerOrigin(BCcDataId aCustomerOriginId, Long aChangeTimestamp) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerOriginEO customerOriginEO = customerDAO.getCustomerOrigin(aCustomerOriginId, LockMode.PESSIMISTIC_WRITE);

		customerOriginEO.setChangeTimestamp(aChangeTimestamp);
		customerDAO.deleteCustomerOrigin(customerOriginEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {
		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerOriginSecurityCondition(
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
		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveCustomerOriginSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketSecurityCondition.getMarketCondition(),
				true);
		return availableMarketNameList;
	}
}
