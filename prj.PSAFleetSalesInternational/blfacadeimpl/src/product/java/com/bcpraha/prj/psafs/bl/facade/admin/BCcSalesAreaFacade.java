package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.orm.util.BCsConcurrencyUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnSalesAreaGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.admin.salesarea.BCiSalesAreaItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.util.BCiSimpleExportDataCommand;
import com.bcpraha.prj.psafs.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.common.BCiGeneralMarketMandantSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.admin.salesarea.BCcSalesAreaTOHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeValidationUtils;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.system.BCcSystemTOHelper;
import com.bcpraha.prj.psafs.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCcgdSalesAreaBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCcgdSalesAreaDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiChangedSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiNewSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiSalesAreaBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiSalesAreaDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.admin.salesarea.BCiSalesAreaITO;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaRelationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketMandantRestrictionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserRoleMarketRestrictionEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalesAreaFacade}
 * </p>
 * <p>
 * Description: Sales Area Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 25/06/2021 13:26
 */
@Service
public class BCcSalesAreaFacade extends BCcCommonFacade implements BCiSalesAreaFacade {

	private static final String SALES_AREA_ID_PARAM_NAME = "aSalesAreaId";

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCcSalesAreaTOHelper salesAreaTOHelper;

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSalesAreaBrowseViewOTO getSalesAreaBrowseView(BCnSalesAreaType aSalesAreaType, BCiDataFilterITO<?> aDataFilter) {
		BCiSessionUser sessionUser = getSessionUser();

		checkSalesAreaBrowsePermissionLevel(sessionUser, aSalesAreaType, adminSecurityResolver::resolveSalesAreaListViewingPermissionLevel);

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveSalesAreaSecurityCondition(
				sessionUser,
				false);

		List<BCiSalesAreaItemOTO> salesAreaItemList = systemDAO.getSalesAreaItemList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aSalesAreaType,
				aDataFilter);
		Long salesAreaItemCount = systemDAO.getSalesAreaItemCount(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aSalesAreaType,
				aDataFilter);

		BCnPermissionLevel salesAreaCreationPermissionLevel = adminSecurityResolver.resolveSalesAreaCreationPermissionLevel(
				sessionUser,
				aSalesAreaType);
		BCnPermissionLevel salesAreaListExportPermissionLevel = adminSecurityResolver.resolveSalesAreaListExportPermissionLevel(
				sessionUser,
				aSalesAreaType);

		BCiSalesAreaBrowseViewOTO salesAreaBrowseViewOTO = salesAreaTOHelper.fillSalesAreaBrowseViewOTO(
				new BCcgdSalesAreaBrowseViewOTO(),
				salesAreaItemList,
				salesAreaItemCount,
				salesAreaCreationPermissionLevel,
				salesAreaListExportPermissionLevel);

		return salesAreaBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifySalesAreaGridConfiguration(
			BCnSalesAreaType aSalesAreaType,
			BCnSalesAreaGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfiguration) {

		BCiSessionUser sessionUser = getSessionUser();

		checkSalesAreaBrowsePermissionLevel(sessionUser, aSalesAreaType, adminSecurityResolver::resolveSalesAreaListViewingPermissionLevel);

		Set<String> hiddenFieldNameSet = createSalesAreaGridHiddenFieldNameSet(sessionUser);
		Set<String> excludedFieldNameSet = createSalesAreaGridExcludedFieldNameSet(sessionUser, aSalesAreaType);

		modifyGridConfiguration(aGridConfiguration, null, excludedFieldNameSet, hiddenFieldNameSet);

		return aGridConfiguration;
	}

	private Set<String> createSalesAreaGridHiddenFieldNameSet(BCiSessionUser aSessionUser) {

		Set<String> hiddenFieldNameSet = appendHiddenMarketAndMandantGridFields(
				aSessionUser,
				null,
				BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.MARKET_NAME,
				BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.MANDANT);

		return hiddenFieldNameSet;
	}

	private Set<String> createSalesAreaGridExcludedFieldNameSet(BCiSessionUser aSessionUser, BCnSalesAreaType aSalesAreaType) {

		Set<String> excludedFieldNameSet = new HashSet<>();

		BCnPermissionLevel salesAreaCodeFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaCodeFieldPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaType);
		if (BCnPermissionLevel.HIDDEN.equals(salesAreaCodeFieldPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.SALES_AREA_CODE);
		}

		BCnPermissionLevel regionFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaRegionFieldPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaType);
		if (BCnPermissionLevel.HIDDEN.equals(regionFieldPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.REGION_NAME);
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.REGION_CODE);
		}

		BCnPermissionLevel validUntilFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaValidUntilFieldPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaType);
		if (BCnPermissionLevel.HIDDEN.equals(validUntilFieldPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.VALID_UNTIL);
		}

		BCnPermissionLevel businessTypeFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaBusinessTypeFieldPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaType);
		if (BCnPermissionLevel.HIDDEN.equals(businessTypeFieldPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.BUSINESS_TYPE);
		}

		BCnPermissionLevel responsibleUserFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaResponsibleUserFieldPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaType);
		if (BCnPermissionLevel.HIDDEN.equals(responsibleUserFieldPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.RESPONSIBLE_USER_NAME);
		}

		BCnPermissionLevel isDefaultSalesAreaFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaIsDefaultFieldPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaType);
		if (BCnPermissionLevel.HIDDEN.equals(isDefaultSalesAreaFieldPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.IS_DEFAULT);
		}

		BCnPermissionLevel masterSalesAreaFieldPermissionLevel = adminSecurityResolver.resolveSaleAreaMasterSalesAreaFieldPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaType);
		if (BCnPermissionLevel.HIDDEN.equals(masterSalesAreaFieldPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.ZONE_MANAGER_SALES_AREA_NAME);
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.F2M_LEASER_SALES_AREA_NAME);
		}

		BCnPermissionLevel dealerSalesAreaFieldPermissionLevel = adminSecurityResolver.resolveSaleAreaDealerSalesAreaFieldPermissionLevel(
				aSessionUser,
				null,
				aSalesAreaType);
		if (BCnPermissionLevel.HIDDEN.equals(dealerSalesAreaFieldPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.ADMIN_SALESAREA_SALES_AREA_ITEM_OTO.DEALER_SALES_AREA_NAMES);
		}

		return excludedFieldNameSet;
	}

	@Override
	@Transactional(propagation = Propagation.SUPPORTS)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String getSalesAreaBrowseExportAsyncProcess(BCnSalesAreaType aSalesAreaType, BCiExportDataFilterITO<?> aFilter) {

		checkSalesAreaBrowsePermissionLevel(getSessionUser(), aSalesAreaType, adminSecurityResolver::resolveSalesAreaListExportPermissionLevel);

		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask(
				(BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createSalesAreaBrowseExport(
						aSalesAreaType,
						aFilter,
						aProcessTask));
		return pId;
	}

	private BCcDataId createSalesAreaBrowseExport(
			BCnSalesAreaType aSalesAreaType,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				(BCiSimpleExportDataCommand) (filter -> {
					BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveSalesAreaSecurityCondition(
							sessionUser,
							false);
					return systemDAO.getSalesAreaItemList(marketMandantSecurityCondition.getMarketMandantCondition(), aSalesAreaType, filter);
				}));

		return exportDocId;
	}

	private void checkSalesAreaBrowsePermissionLevel(
			BCiSessionUser aSessionUser,
			BCnSalesAreaType aSalesAreaType,
			BiFunction<BCiSessionUser, BCnSalesAreaType, BCnPermissionLevel> aPermissionLevelResolver) {

		BCnPermissionLevel permissionLevel = aPermissionLevelResolver.apply(aSessionUser, aSalesAreaType);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to access the sales area browse UC!");
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.VIEW_SALES_AREA, paramName = SALES_AREA_ID_PARAM_NAME)
	public BCiSalesAreaDetailOTO getSalesAreaDetail(BCcDataId aSalesAreaId) {
		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSalesAreaEO salesAreaEO = systemDAO.getSalesArea(aSalesAreaId, LockMode.NONE);

		BCnPermissionLevel salesAreaModificationPermissionLevel = adminSecurityResolver.resolveSalesAreaModificationPermissionLevel(
				sessionUser, aSalesAreaId);
		BCnPermissionLevel salesAreaDeletionPermissionLevel = adminSecurityResolver.resolveSalesAreaDeletionPermissionLevel(
				sessionUser,
				aSalesAreaId);

		BCnPermissionLevel salesAreaMarketFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaMarketFieldPermissionLevel(
				sessionUser,
				aSalesAreaId);
		BCnPermissionLevel salesAreaMandantFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaMandantFieldPermissionLevel(
				sessionUser,
				aSalesAreaId);

		BCnPermissionLevel businessTypeFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaBusinessTypeFieldPermissionLevel(
				sessionUser,
				aSalesAreaId,
				null);
		BCnPermissionLevel regionFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaRegionFieldPermissionLevel(
				sessionUser,
				aSalesAreaId,
				null);
		BCnPermissionLevel responsibleUserFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaResponsibleUserFieldPermissionLevel(
				sessionUser,
				aSalesAreaId,
				null);
		BCnPermissionLevel isDefaultSalesAreaFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaIsDefaultFieldPermissionLevel(
				sessionUser,
				aSalesAreaId,
				null);
		BCnPermissionLevel dealerSalesAreaFieldPermissionLevel = adminSecurityResolver.resolveSaleAreaDealerSalesAreaFieldPermissionLevel(
				sessionUser,
				aSalesAreaId,
				null);

		BCiSalesAreaDetailOTO salesAreaDetailOTO = salesAreaTOHelper.fillSalesAreaDetailOTO(
				new BCcgdSalesAreaDetailOTO(),
				salesAreaEO,
				salesAreaMarketFieldPermissionLevel,
				salesAreaMandantFieldPermissionLevel,
				businessTypeFieldPermissionLevel,
				regionFieldPermissionLevel,
				responsibleUserFieldPermissionLevel,
				isDefaultSalesAreaFieldPermissionLevel,
				dealerSalesAreaFieldPermissionLevel,
				salesAreaModificationPermissionLevel,
				salesAreaDeletionPermissionLevel);
		return salesAreaDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSalesAreaDetailOTO getSalesAreaDetailForNew(BCnSalesAreaType aSalesAreaType) {
		BCiSessionUser sessionUser = getSessionUser();

		checkSalesAreaBrowsePermissionLevel(sessionUser, aSalesAreaType, adminSecurityResolver::resolveSalesAreaCreationPermissionLevel);

		BCiGeneralMarketMandantSecurityCondition salesAreaSecurityCondition = adminSecurityResolver.resolveSalesAreaSecurityCondition(
				sessionUser,
				true);

		BCcMarketEO marketEO = resolveDefaultMarket(sessionUser, salesAreaSecurityCondition.getMarketMandantCondition());
		BCcMandantEO mandantEO = resolveDefaultMandant(sessionUser, salesAreaSecurityCondition.getMarketMandantCondition(), marketEO);

		BCnPermissionLevel salesAreaModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel salesAreaDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCnPermissionLevel salesAreaMarketFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaMarketFieldPermissionLevel(
				sessionUser,
				null);
		BCnPermissionLevel salesAreaMandantFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaMandantFieldPermissionLevel(
				sessionUser,
				null);

		BCnPermissionLevel businessTypeFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaBusinessTypeFieldPermissionLevel(
				sessionUser,
				null,
				aSalesAreaType);
		BCnPermissionLevel regionFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaRegionFieldPermissionLevel(
				sessionUser,
				null,
				aSalesAreaType);
		BCnPermissionLevel responsibleUserFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaResponsibleUserFieldPermissionLevel(
				sessionUser,
				null,
				aSalesAreaType);
		BCnPermissionLevel isDefaultSalesAreaFieldPermissionLevel = adminSecurityResolver.resolveSalesAreaIsDefaultFieldPermissionLevel(
				sessionUser,
				null,
				aSalesAreaType);
		BCnPermissionLevel dealerSalesAreaFieldPermissionLevel = adminSecurityResolver.resolveSaleAreaDealerSalesAreaFieldPermissionLevel(
				sessionUser,
				null,
				aSalesAreaType);

		BCiSalesAreaDetailOTO salesAreaDetailOTO = salesAreaTOHelper.fillSalesAreaDetailForNewOTO(
				new BCcgdSalesAreaDetailOTO(),
				marketEO,
				mandantEO,
				aSalesAreaType,
				salesAreaMarketFieldPermissionLevel,
				salesAreaMandantFieldPermissionLevel,
				businessTypeFieldPermissionLevel,
				regionFieldPermissionLevel,
				responsibleUserFieldPermissionLevel,
				isDefaultSalesAreaFieldPermissionLevel,
				dealerSalesAreaFieldPermissionLevel,
				salesAreaModificationPermissionLevel,
				salesAreaDeletionPermissionLevel);
		return salesAreaDetailOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCcDataId createSalesArea(BCiNewSalesAreaITO aNewSalesAreaITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		checkSalesAreaBrowsePermissionLevel(
				sessionUser,
				aNewSalesAreaITO.getSalesAreaType(),
				adminSecurityResolver::resolveSalesAreaCreationPermissionLevel);

		BCiGeneralMarketMandantSecurityCondition salesAreaSecurityCondition = adminSecurityResolver.resolveSalesAreaSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aNewSalesAreaITO.getMarketId(), aNewSalesAreaITO.getMandantId());
		validateMarketMandant(salesAreaSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCcSalesAreaEO newSalesAreaEO = new BCcSalesAreaEO();
		newSalesAreaEO.setMarketMandant(marketMandantEO);
		newSalesAreaEO.setSalesAreaType(aNewSalesAreaITO.getSalesAreaType());
		newSalesAreaEO.setDefault(false);

		updateSalesAreaData(sessionUser, newSalesAreaEO, aNewSalesAreaITO);

		return newSalesAreaEO.getSalesAreaId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.MODIFY_SALES_AREA, paramName = "aChangedSalesAreaITO.salesAreaId")
	@EntityLock(entityClass = BCcSalesAreaEO.class, idParamName = "aChangedSalesAreaITO.salesAreaId")
	public void modifySalesArea(BCiChangedSalesAreaITO aChangedSalesAreaITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcSalesAreaEO salesAreaEO = systemDAO.getSalesArea(aChangedSalesAreaITO.getSalesAreaId(), LockMode.PESSIMISTIC_WRITE);
		salesAreaEO.setChangeTimestamp(aChangedSalesAreaITO.getChangeTimestamp());

		boolean userChanged = updateSalesAreaData(sessionUser, salesAreaEO, aChangedSalesAreaITO);

		if (userChanged) {
			notifyRelatedCustomers(aChangedSalesAreaITO.getSalesAreaId());
		}
	}

	private boolean updateSalesAreaData(
			BCiSessionUser aSessionUser,
			BCcSalesAreaEO aSalesAreaEO,
			BCiSalesAreaITO aSalesAreaITO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		if (!BCsObjectUtils.objectsEqual(aSalesAreaEO.getSalesAreaName(), aSalesAreaITO.getSalesAreaName())) {
			validateSalesAreaName(aSalesAreaEO, aSalesAreaITO.getSalesAreaName());

			String salesAreaCode = resolveSalesAreaCode(aSalesAreaEO, aSalesAreaITO.getSalesAreaName());

			aSalesAreaEO.setSalesAreaName(aSalesAreaITO.getSalesAreaName());
			aSalesAreaEO.setSalesAreaCode(salesAreaCode);
		}

		BCcUserEO responsibleUserEO =
				aSalesAreaITO.getResponsibleUserId() == null ? null : systemDAO.getUser(aSalesAreaITO.getResponsibleUserId(), LockMode.NONE);

		boolean changed = validateAndUpdateValue(
				responsibleUserEO,
				aSalesAreaEO.getResponsibleUser(),
				!BCcgMetadata.LSY_SALES_AREA_ENTITY.RESPONSIBLE_USER_ID_NULLABLE,
				() -> adminSecurityResolver.resolveSalesAreaResponsibleUserFieldPermissionLevel(
						aSessionUser,
						aSalesAreaEO.getSalesAreaId(),
						aSalesAreaEO.getSalesAreaType()),
				BCcgMetadata.LSY_SALES_AREA_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME,
				(aResponsibleUserEO) -> {
					validateResponsibleUser(aSalesAreaEO, aResponsibleUserEO);
					aSalesAreaEO.setResponsibleUser(aResponsibleUserEO);
				},
				false);

		changed = validateAndUpdateValue(
				aSalesAreaITO.getIsDefault(),
				aSalesAreaEO.isDefault(),
				!BCcgMetadata.LSY_SALES_AREA_ENTITY.IS_DEFAULT_NULLABLE,
				() -> adminSecurityResolver.resolveSalesAreaIsDefaultFieldPermissionLevel(
						aSessionUser,
						aSalesAreaEO.getSalesAreaId(),
						aSalesAreaEO.getSalesAreaType()),
				BCcgMetadata.LSY_SALES_AREA_ENTITY.IS_DEFAULT_FIELD_NAME,
				aSalesAreaEO::setDefault,
				changed);

		BCcSalesAreaEO salesAreaEO;
		if (aSalesAreaEO.getSalesAreaId() == null) {
			salesAreaEO = systemDAO.insertSalesArea(aSalesAreaEO);
		}
		else {
			salesAreaEO = aSalesAreaEO;
		}

		updateSlaveSalesAreaList(aSessionUser, salesAreaEO, aSalesAreaITO);

		if (changed && aSalesAreaITO.getIsDefault()) {

			List<BCcSalesAreaEO> defaultSalesAreaList = systemDAO.getSalesAreaList(
					null,
					List.of(salesAreaEO.getMarketMandantId()),
					null,
					null,
					aSalesAreaEO.getSalesAreaType(),
					null,
					null,
					null,
					true);
			defaultSalesAreaList.stream().filter(e -> !e.equals(salesAreaEO)).forEach(e -> e.setDefault(false));
		}

		return changed;
	}

	String resolveSalesAreaCode(BCcSalesAreaEO aSalesAreaEO, String aSalesAreaName) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		String salesAreaCodePrefix = aSalesAreaName.replaceAll("\\s", "_");

		BCnSalesAreaType salesAreaType = aSalesAreaEO.getSalesAreaType();

		String uniqueSalesAreaCode = BCsFacadeValidationUtils.resolveUniqueValue(
				aSalesAreaEO,
				salesAreaCodePrefix,
				aSalesAreaCode -> systemDAO.getSalesAreaList(
						null,
						List.of(aSalesAreaEO.getMarketMandantId()),
						null,
						null,
						salesAreaType,
						null,
						aSalesAreaCode,
						null,
						null),
				BCsCommonUtils::modifyUniqueStringValue);

		return uniqueSalesAreaCode;
	}

	private void updateSlaveSalesAreaList(
			BCiSessionUser aSessionUser,
			BCcSalesAreaEO aSalesAreaEO,
			BCiSalesAreaITO aSalesAreaITO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		Map<BCcDataId, BCcSalesAreaRelationEO> currentSlaveSalesAreaMap = aSalesAreaEO.getSlaveSalesAreaRelationCollection().stream()
				.collect(Collectors.toMap(
						aSalesAreaRelationEO -> aSalesAreaRelationEO.getSlaveSalesArea().getSalesAreaId(),
						aSalesAreaRelationEO -> aSalesAreaRelationEO));

		BCnPermissionLevel dealerSalesAreaFieldPermissionLevel = adminSecurityResolver.resolveSaleAreaDealerSalesAreaFieldPermissionLevel(
				aSessionUser,
				aSalesAreaEO.getSalesAreaId(),
				null);

		List<BCcDataId> dealerSalesAreaIdList = aSalesAreaITO.getDealerSalesAreaIdList();
		if (dealerSalesAreaIdList != null) {
			for (BCcDataId dealerSalesAreaId : dealerSalesAreaIdList) {

				if (currentSlaveSalesAreaMap.remove(dealerSalesAreaId) != null) {
					continue;
				}

				if (!BCnPermissionLevel.ENABLED.equals(dealerSalesAreaFieldPermissionLevel)) {
					throw new IllegalArgumentException("The dealer sales area can't be modified!");
				}

				BCcSalesAreaEO dealerSalesAreaEO = systemDAO.getSalesArea(dealerSalesAreaId, LockMode.NONE);
				if (!BCnSalesAreaType.DEALER.equals(dealerSalesAreaEO.getSalesAreaType())) {
					throw new IllegalArgumentException("The dealer sales area [" + dealerSalesAreaId + "] is not dealer sales area type!");
				}

				BCcSalesAreaRelationEO salesAreaRelationEO = systemDAO.findSalesAreaRelation(dealerSalesAreaId, aSalesAreaEO.getSalesAreaType());
				if (salesAreaRelationEO != null) {
					throw new IllegalArgumentException(
							"The dealer sales area [" + dealerSalesAreaId + "] is already assigned to the master sales area ["
									+ salesAreaRelationEO.getMasterSalesArea().getSalesAreaId() + "]!");
				}

				BCcSalesAreaRelationEO newSalesAreaRelationEO = new BCcSalesAreaRelationEO();
				newSalesAreaRelationEO.setMasterSalesArea(aSalesAreaEO);
				newSalesAreaRelationEO.setMasterSalesAreaType(aSalesAreaEO.getSalesAreaType());
				newSalesAreaRelationEO.setSlaveSalesArea(dealerSalesAreaEO);

				systemDAO.insertSalesAreaRelation(newSalesAreaRelationEO);
			}
		}

		if (!currentSlaveSalesAreaMap.isEmpty()) {

			if (!BCnPermissionLevel.ENABLED.equals(dealerSalesAreaFieldPermissionLevel)) {
				throw new IllegalArgumentException("The dealer sales area can't be modified!");
			}

			currentSlaveSalesAreaMap.values().forEach(systemDAO::deleteSalesAreaRelation);
		}
	}

	/**
	 * Validate the sales area name
	 *
	 * @param aSalesAreaEO the sales area name EO
	 * @param aSalesAreaName Tested sales area name
	 */
	private void validateSalesAreaName(
			BCcSalesAreaEO aSalesAreaEO,
			String aSalesAreaName) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCsFacadeValidationUtils.validateDuplicity(
				aSalesAreaEO,
				aSalesAreaName,
				(aValue) -> systemDAO.getSalesAreaList(
						null,
						List.of(aSalesAreaEO.getMarketMandantId()),
						null,
						null,
						aSalesAreaEO.getSalesAreaType(),
						aValue,
						null,
						null,
						null),
				BCrgPSAFSBundle.SALESAREA_FACADE_SALESAREANAMEALREADYEXISTS,
				BCcgFacadeTOMetadata.ADMIN_SALESAREA_SALES_AREA_DETAIL_OTO.SALES_AREA_NAME);
	}

	/**
	 * Validates that a user role for the given market and mandant exists and supports sales areas.
	 *
	 * @param aSalesAreaEO the sales area EO
	 * @param aResponsibleUserEO user EO
	 */
	private void validateResponsibleUser(BCcSalesAreaEO aSalesAreaEO, BCcUserEO aResponsibleUserEO) {

		if (aResponsibleUserEO == null) {
			return;
		}

		BCcMandantEO mandantEO = aSalesAreaEO.getMandant();
		BCcMarketEO marketEO = aSalesAreaEO.getMarket();
		BCnSalesAreaType salesAreaType = aSalesAreaEO.getSalesAreaType();

		boolean isRelevant = aResponsibleUserEO.getUserRoleCollection().stream().anyMatch(aUserRoleEO -> {
			if (!BCsObjectUtils.objectsEqual(
					aUserRoleEO.getUserRoleDefinition().getUserRole().getSalesAreaType(),
					salesAreaType)) {
				return false;
			}

			if (!marketEO.equals(aUserRoleEO.getMarket())) {
				return false;
			}

			if (aUserRoleEO.getMandant() != null) {
				return BCsObjectUtils.objectsEqual(aUserRoleEO.getMandant(), mandantEO);
			}

			Collection<BCcUserRoleMarketRestrictionEO> userRoleMarketRestrictionCollection = aUserRoleEO.getUserRoleMarketRestrictionCollection();
			if (userRoleMarketRestrictionCollection.isEmpty()) {
				return true;
			}

			return userRoleMarketRestrictionCollection.stream().anyMatch(aUserRoleMarketRestrictionEO -> {
				if (!BCsObjectUtils.objectsEqual(aUserRoleMarketRestrictionEO.getMarket(), marketEO)) {
					return false;
				}
				Collection<BCcUserRoleMarketMandantRestrictionEO> userRoleMarketMandantRestrictionCollection = aUserRoleMarketRestrictionEO.getUserRoleMarketMandantRestrictionCollection();
				if (userRoleMarketMandantRestrictionCollection.isEmpty()) {
					return true;
				}
				return userRoleMarketMandantRestrictionCollection.stream().anyMatch(aUserRoleMarketMandantRestrictionEO -> BCsObjectUtils.objectsEqual(
						aUserRoleMarketMandantRestrictionEO.getMandant(),
						mandantEO));
			});
		});

		if (!isRelevant) {
			throw new IllegalArgumentException("Invalid responsible user [" + aResponsibleUserEO.getUserId() + "]!");
		}
	}

	/**
	 * Notifies all customers related to a given sales area about an update.
	 *
	 * @param aSalesAreaId sales area that the customers are related to
	 */
	private void notifyRelatedCustomers(BCcDataId aSalesAreaId) {
		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {

			@Override
			public void afterCompletion(int aStatus) {
				getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<Void>) aProcessTask -> {
					BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

					BCsConcurrencyUtils.executeInPagedBatch(
							(BCcDataId aLastId, Integer aRecordCount) -> customerDAO.getCustomerIdList(
									null,
									null,
									null,
									Set.of(aSalesAreaId),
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
	@Authorize(actionName = BCcgdActionSecurityMetadata.ADMIN_SECURITY_ACTION.DELETE_SALES_AREA, paramName = SALES_AREA_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcSalesAreaEO.class, idParamName = SALES_AREA_ID_PARAM_NAME)
	public void deleteSalesArea(BCcDataId aSalesAreaId, Long aChangeTimestamp) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcSalesAreaEO salesAreaEO = systemDAO.getSalesArea(aSalesAreaId, LockMode.PESSIMISTIC_WRITE);

		salesAreaEO.setChangeTimestamp(aChangeTimestamp);

		systemDAO.deleteSalesArea(salesAreaEO);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableResponsibleUserList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCnSalesAreaType aSalesAreaType,
			String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition salesAreaSecurityCondition = adminSecurityResolver.resolveSalesAreaSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);
		validateMarketMandant(salesAreaSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		List<BCnUserRole> userRoleList = Arrays.stream(BCnUserRole.values())
				.filter(aUserRole -> BCsObjectUtils.objectsEqual(aUserRole.getSalesAreaType(), aSalesAreaType))
				.collect(Collectors.toList());

		if (userRoleList.isEmpty()) {
			return Collections.emptyList();
		}

		List<BCiKeyValueOTO<BCcDataId, String>> resultList = systemTOResolver.findUsers(
				aMarketId,
				aMandantId,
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
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableDealerSalesAreaList(
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aSalesAreaId,
			BCnSalesAreaType aSalesAreaType) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCiGeneralMarketMandantSecurityCondition salesAreaSecurityCondition = adminSecurityResolver.resolveSalesAreaSecurityCondition(
				sessionUser,
				true);

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketId, aMandantId);
		validateMarketMandant(salesAreaSecurityCondition.getMarketMandantCondition(), marketMandantEO);

		BCnSalesAreaType dealerSalesAreaType;
		if (BCnSalesAreaType.DEALER.equals(aSalesAreaType)) {
			return Collections.emptyList();
		}
		else if (BCnSalesAreaType.F2M.equals(aSalesAreaType) || BCnSalesAreaType.ZONE_MANAGER.equals(aSalesAreaType)) {
			dealerSalesAreaType = BCnSalesAreaType.DEALER;
		}
		else {
			throw new IllegalStateException("Unsupported sales area type [" + aSalesAreaType + "]");
		}

		List<BCcSalesAreaEO> assignedDealerSalesAreaList;
		if (aSalesAreaId != null) {
			BCcSalesAreaEO salesAreaEO = systemDAO.getSalesArea(aSalesAreaId, LockMode.NONE);

			BCsFacadeValidationUtils.validateMarketMandantContext(marketMandantEO, salesAreaEO);

			if (!BCsObjectUtils.objectsEqual(aSalesAreaType, salesAreaEO.getSalesAreaType())) {
				throw new IllegalArgumentException(
						"The sales area type [" + aSalesAreaType + "] doesn't match the sales area [" + aSalesAreaId + ", "
								+ salesAreaEO.getSalesAreaType() + "]!");
			}

			assignedDealerSalesAreaList = salesAreaEO.getSlaveSalesAreaRelationCollection().stream()
					.map(BCcSalesAreaRelationEO::getSlaveSalesArea)
					.collect(Collectors.toList());
		}
		else {
			assignedDealerSalesAreaList = Collections.emptyList();
		}

		List<BCcSalesAreaEO> availableDealerSalesAreaList = systemDAO.getSalesAreaList(
				null,
				marketMandantEO.getMarketMandantId(),
				null,
				null,
				Set.of(dealerSalesAreaType),
				null,
				false,
				false,
				false,
				Set.of(aSalesAreaType),
				null,
				null);

		return Stream.of(assignedDealerSalesAreaList, availableDealerSalesAreaList)
				.flatMap(Collection::stream)
				.sorted(Comparator.comparing(BCcSalesAreaEO::getSalesAreaName))
				.map(aSalesAreaEO -> systemTOHelper.fillSalesAreaKeyValueOTO(new BCcgdKeyValueOTO<>(), aSalesAreaEO))
				.collect(Collectors.toList());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableMarketList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveSalesAreaSecurityCondition(
				getSessionUser(),
				true);
		List<BCiKeyValueOTO<BCcDataId, String>> marketList = systemTOResolver.getAvailableMarketKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);

		return marketList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiMandantKeyValueOTO> getAvailableMandantList(BCcDataId aMarketId) {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveSalesAreaSecurityCondition(
				getSessionUser(),
				true);
		List<BCiMandantKeyValueOTO> mandantList = systemTOResolver.getAvailableMandantKeyValueList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				aMarketId);

		return mandantList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> getAvailableFilterMarketNameList() {

		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveSalesAreaSecurityCondition(
				getSessionUser(),
				false);

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = systemTOResolver.getAvailableMarketNameList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				true);
		return availableMarketNameList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnMandant> getAvailableFilterMandantList() {

		BCiSessionUser sessionUser = getSessionUser();
		BCiGeneralMarketMandantSecurityCondition marketMandantSecurityCondition = adminSecurityResolver.resolveSalesAreaSecurityCondition(
				sessionUser,
				false);
		List<BCnMandant> availableMandantList = systemTOResolver.getAvailableMandantList(
				marketMandantSecurityCondition.getMarketMandantCondition(),
				null);
		return availableMandantList;
	}
}