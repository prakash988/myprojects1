package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnKamDistrictGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.kamdistrict.BCiKamDistrictItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.kamdistrict.BCcKamDistrictTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCcgdKamDistrictBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCcgdKamDistrictDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiChangedKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiKamDistrictBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiKamDistrictDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.kamdistrict.BCiNewKamDistrictITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcKamDistrictEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcKamDistrictFacade}
 * </p>
 * <p>
 * Description: KAM district facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2020 17:31
 */
@Service
public class BCcKamDistrictFacade extends BCcCommonFacade implements BCiKamDistrictFacade {

	private static final String KAM_DISTRICT_ID_PARAM_NAME = "aKamDistrictId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcKamDistrictTOHelper kamDistrictTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_KAM_DISTRICT_LIST)
	public BCiKamDistrictBrowseViewOTO getKamDistrictBrowseView(BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveKamDistrictSecurityCondition(
				sessionUser,
				false);

		List<BCiKamDistrictItemOTO> kamDistrictItemList = systemDAO.getKamDistrictItemList(
				marketSecurityCondition.getMarketCondition(),
				aDataFilter);
		Long kamDistrictItemCount = systemDAO.getKamDistrictItemCount(marketSecurityCondition.getMarketCondition(), aDataFilter);

		BCnPermissionLevel kamDistrictCreationPermissionLevel = adminSecurityResolver.resolveKamDistrictCreationPermissionLevel(sessionUser);
		BCnPermissionLevel kamDistrictListExportPermissionLevel = adminSecurityResolver.resolveKamDistrictListExportPermissionLevel(
				sessionUser);

		BCiKamDistrictBrowseViewOTO kamDistrictBrowseViewOTO = kamDistrictTOHelper.fillKamDistrictBrowseViewOTO(
				new BCcgdKamDistrictBrowseViewOTO(),
				kamDistrictItemList,
				kamDistrictItemCount,
				kamDistrictCreationPermissionLevel,
				kamDistrictListExportPermissionLevel);

		return kamDistrictBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_KAM_DISTRICT_LIST)
	public BCiGridConfigurationOTO modifyKamDistrictGridConfiguration(
			BCnKamDistrictGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();
		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				sessionUser,
				null,
				BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.MARKET_NAME,
				null);
		modifyGridConfiguration(aGridConfiguration, null, null, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.EXPORT_KAM_DISTRICT_LIST)
	public String getKamDistrictBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createKamDistrictBrowseExport(
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createKamDistrictBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {
					BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveKamDistrictSecurityCondition(
							sessionUser, false);
					return systemDAO.getKamDistrictItemList(marketSecurityCondition.getMarketCondition(), filter);
				}));

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_KAM_DISTRICT, paramName = KAM_DISTRICT_ID_PARAM_NAME)
	public BCiKamDistrictDetailOTO getKamDistrictDetail(BCcDataId aKamDistrictId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcKamDistrictEO kamDistrictEO = systemDAO.getKamDistrict(aKamDistrictId, LockMode.NONE);
		BCcUserEO userEO = kamDistrictEO.getResponsibleUser();

		BCnPermissionLevel kamDistrictModificationPermissionLevel = adminSecurityResolver.resolveKamDistrictModificationPermissionLevel(
				sessionUser, aKamDistrictId);
		BCnPermissionLevel kamDistrictDeletionPermissionLevel = adminSecurityResolver.resolveKamDistrictDeletionPermissionLevel(
				sessionUser, aKamDistrictId);

		BCnPermissionLevel kamDistrictMarketFieldPermissionLevel = adminSecurityResolver.resolveKamDistrictMarketFieldPermissionLevel(
				sessionUser, aKamDistrictId);
		BCnPermissionLevel zipRulesPermissionLevel = BCnPermissionLevel.DISABLED;

		BCiKamDistrictDetailOTO kamDistrictDetailOTO = kamDistrictTOHelper.fillKamDistrictDetailOTO(
				new BCcgdKamDistrictDetailOTO(),
				kamDistrictEO,
				userEO,
				kamDistrictMarketFieldPermissionLevel,
				kamDistrictModificationPermissionLevel,
				kamDistrictDeletionPermissionLevel,
				zipRulesPermissionLevel);
		return kamDistrictDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_KAM_DISTRICT)
	public BCiKamDistrictDetailOTO getKamDistrictDetailForNew() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveKamDistrictSecurityCondition(
				sessionUser, true);
		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, marketSecurityCondition.getMarketCondition());

		BCnPermissionLevel marketFieldPermissionLevel = adminSecurityResolver.resolveKamDistrictMarketFieldPermissionLevel(
				sessionUser, null);

		BCnPermissionLevel kamDistrictModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel kamDistrictDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel zipRulesPermissionLevel = BCnPermissionLevel.DISABLED;

		BCiKamDistrictDetailOTO kamDistrictDetailOTO = kamDistrictTOHelper.fillKamDistrictDetailOTOForNew(
				new BCcgdKamDistrictDetailOTO(),
				marketEO,
				marketFieldPermissionLevel,
				kamDistrictModificationPermissionLevel,
				kamDistrictDeletionPermissionLevel,
				zipRulesPermissionLevel);
		return kamDistrictDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.CREATE_KAM_DISTRICT)
	public BCcDataId createKamDistrict(BCiNewKamDistrictITO aNewKamDistrictITO) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveKamDistrictSecurityCondition(
				sessionUser, true);

		BCcMarketEO marketEO = systemDAO.getMarket(aNewKamDistrictITO.getMarketId());
		validateMarket(marketSecurityCondition.getMarketCondition(), marketEO);

		BCcKamDistrictEO newKamDistrictEO = new BCcKamDistrictEO();
		newKamDistrictEO.setMarket(marketEO);

		updateKamDistrictData(newKamDistrictEO, aNewKamDistrictITO);

		return newKamDistrictEO.getKamDistrictId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_KAM_DISTRICT, paramName = "aChangedKamDistrictITO.kamDistrictId")
	@EntityLock(entityClass = BCcKamDistrictEO.class, idParamName = "aChangedKamDistrictITO.kamDistrictId")
	public void modifyKamDistrict(BCiChangedKamDistrictITO aChangedKamDistrictITO) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcKamDistrictEO kamDistrictEO = systemDAO.getKamDistrict(aChangedKamDistrictITO.getKamDistrictId(), LockMode.PESSIMISTIC_WRITE);

		kamDistrictEO.setChangeTimestamp(aChangedKamDistrictITO.getChangeTimestamp());
		boolean userChanged = updateKamDistrictData(kamDistrictEO, aChangedKamDistrictITO);
		if (userChanged) {
			notifyRelatedCustomers(kamDistrictEO.getKamDistrictId());
		}
	}

	/**
	 * @return if the responsibleUser has been updated
	 */
	private boolean updateKamDistrictData(BCcKamDistrictEO aKamDistrictEO, BCiKamDistrictITO aKamDistrictITO) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		if (!BCsObjectUtils.objectsEqual(aKamDistrictEO.getKamDistrictName(), aKamDistrictITO.getKamDistrictName())) {
			validateKamDistrictName(aKamDistrictEO, aKamDistrictITO.getKamDistrictName());

			String kamDistrictCode = resolveKamDistrictCode(aKamDistrictEO, aKamDistrictITO.getKamDistrictName());

			aKamDistrictEO.setKamDistrictName(aKamDistrictITO.getKamDistrictName());
			aKamDistrictEO.setKamDistrictCode(kamDistrictCode);
		}

		BCcUserEO responsibleUserEO =
				aKamDistrictITO.getResponsibleUserId() == null ? null : systemDAO.getUser(aKamDistrictITO.getResponsibleUserId(), LockMode.NONE);
		boolean userChanged = updateValue(responsibleUserEO, aKamDistrictEO.getResponsibleUser(), aKamDistrictEO::setResponsibleUser, false);
		if (userChanged && responsibleUserEO != null) {
			validateUserRole(responsibleUserEO, aKamDistrictEO.getMarket());
		}

		if (aKamDistrictEO.getKamDistrictId() == null) {
			systemDAO.insertKamDistrict(aKamDistrictEO);
		}

		return userChanged;
	}

	String resolveKamDistrictCode(BCcKamDistrictEO aKamDistrictEO, String aKamDistrictName) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcMarketEO marketEO = aKamDistrictEO.getMarket();
		BCcDataId marketId = marketEO.getMarketId();

		String kamDistrictCodePrefix = aKamDistrictName.replaceAll("\\s", "_");

		String uniqueKamDistrictCode = BCsFacadeValidationUtils.resolveUniqueValue(
				aKamDistrictEO,
				kamDistrictCodePrefix,
				aKamDistrictCode -> systemDAO.getKamDistrictList(null, marketId, null, null, null, aKamDistrictCode, null, null),
				BCsCommonUtils::modifyUniqueStringValue);

		return uniqueKamDistrictCode;
	}

	private void validateKamDistrictName(BCcKamDistrictEO aKamDistrictEO, String aKamDistrictName) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiResourceKey resourceKey = BCrgPSAFSBundle.KAMDISTRICT_FACADE_DUPLICATEDKAMDISTRICTNAME;

		BCsFacadeValidationUtils.validateDuplicity(
				aKamDistrictEO,
				aKamDistrictName,
				(aValue) -> systemDAO.getKamDistrictList(null, aKamDistrictEO.getMarketId(), null, null, aValue, null, null, null),
				resourceKey,
				BCcgFacadeTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_DETAIL_OTO.KAM_DISTRICT_NAME);
	}

	/**
	 * Validates that a user role for the given market exists and supports KAM districts.
	 *
	 * @param aUserEO user EO
	 * @param aMarketEO market EO
	 */
	private void validateUserRole(BCcUserEO aUserEO, BCcMarketEO aMarketEO) {
		boolean isRelevant = aUserEO.getUserRoleCollection().stream().anyMatch(e -> aMarketEO.equals(e.getMarket())
				&& e.getUserRoleDefinition().getUserRole().isKamDistrictSupported());

		if (!isRelevant) {
			throw new IllegalArgumentException("Invalid responsible user [" + aUserEO.getUserId() + "]!");
		}
	}

	/**
	 * Notifies all customers related to a given KAM district about an update.
	 *
	 * @param aKamDistrictId KAM district that the customers are related to
	 */
	private void notifyRelatedCustomers(BCcDataId aKamDistrictId) {
		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {

			@Override
			public void afterCompletion(int aStatus) {
				getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask -> {
					BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

					BCsConcurrencyUtils.executeInPagedBatch(
							(BCcDataId aLastId, Integer aRecordCount) -> customerDAO.getCustomerIdList(
									null,
									null,
									Set.of(aKamDistrictId),
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									null,
									aLastId,
									aRecordCount),
							aCustomerId -> getExternalSystemNotifier().notifyExternalSystem(
									BCnExternalSystemNotificationType.CUSTOMER_UPDATE,
									aCustomerId),
							1000,
							500,
							getTransactionalConcurrencyMediator(),
							BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND);
				});
			}
		});
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_KAM_DISTRICT, paramName = KAM_DISTRICT_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcKamDistrictEO.class, idParamName = KAM_DISTRICT_ID_PARAM_NAME)
	public void deleteKamDistrict(BCcDataId aKamDistrictId, Long aChangeTimestamp) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcKamDistrictEO kamDistrictEO = systemDAO.getKamDistrict(aKamDistrictId, LockMode.PESSIMISTIC_WRITE);

		kamDistrictEO.setChangeTimestamp(aChangeTimestamp);
		systemDAO.deleteKamDistrict(kamDistrictEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableResponsibleUserList(BCcDataId aMarketId, String aSearchPattern) {

		List<BCnUserRole> userRoleList = Arrays.stream(BCnUserRole.values()).filter(BCnUserRole::isKamDistrictSupported).collect(Collectors.toList());

		List<BCiKeyValueOTO<BCcDataId, String>> resultList = systemTOResolver.findUsers(
				aMarketId,
				null,
				null,
				null,
				userRoleList,
				true,
				null,
				null,
				null,
				aSearchPattern);
		return resultList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveKamDistrictSecurityCondition(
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

		BCiGeneralMarketSecurityCondition marketSecurityCondition = adminSecurityResolver.resolveKamDistrictSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketSecurityCondition.getMarketCondition(),
				true);
		return availableMarketNameList;
	}
}
