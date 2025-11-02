package com.bcpraha.prj.sdsc.bl.facade.sales;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.prj.sdsc.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdsc.bl.common.BCxFatalException;
import com.bcpraha.prj.sdsc.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionGroupType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCompetitionType;
import com.bcpraha.prj.sdsc.bl.common.grid.BCnSaleRegistrationGridViewType;
import com.bcpraha.prj.sdsc.bl.common.i18n.BCrgSDSCBundle;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationState;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationType;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;
import com.bcpraha.prj.sdsc.bl.core.competition.BCiCompetitionCoreService;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiCompetitionProviders;
import com.bcpraha.prj.sdsc.bl.core.competition.provider.BCiSalesCompetitionProvider;
import com.bcpraha.prj.sdsc.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdsc.bl.core.sales.BCiSaleRegistrationCoreService;
import com.bcpraha.prj.sdsc.bl.core.sales.BCiSalesSecurityResolver;
import com.bcpraha.prj.sdsc.bl.core.sales.BCnSaleRegistrationValidationRuleType;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdsc.bl.core.system.BCiSystemSecurityResolver;
import com.bcpraha.prj.sdsc.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdsc.bl.facade.system.BCiSystemTOResolver;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdAvailableSaleItemTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationActionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationCreationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationCreationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationForceValidationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationForceValidationItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSaleRegistrationSearchResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCcgdSalesRatingOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiAvailableSaleItemTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationActionDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationBrowseViewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationCreationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationCreationResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationDataITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationItemITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationForceValidationItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationITO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationInfoOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationListContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationSearchResultOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSaleRegistrationStatisticsOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewContextDataOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCiSalesRatingOverviewOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSaleRatingCarBrandFilter;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.sales.BCnSalesRatingType;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.sdsc.dal.dao.competition.BCiCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.competition.salesman.BCiSalesCompetitionDAO;
import com.bcpraha.prj.sdsc.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.sdsc.dal.dao.sale.BCiSaleRegistrationDAO;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.competition.BCcCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleForceValidationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSalesCompetitionEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcExternalGsCarEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcExternalUnassignedGsCarEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationForGridEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDepartmentEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalDwhUserEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationFacade}
 * </p>
 * <p>
 * Description: Sale registration facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.01.2019 15:09
 */
@Service
public class BCcSaleRegistrationFacade extends BCcCommonFacade implements BCiSaleRegistrationFacade {

	private static final String SALE_REGISTRATION_ID_PARAM_NAME = "aSaleRegistrationId";

	@Autowired
	private BCiCompetitionProviders competitionProviders;

	@Autowired
	private BCiSalesSecurityResolver salesSecurityResolver;

	@Autowired
	private BCiSaleRegistrationCoreService saleRegistrationCoreService;

	@Autowired
	private BCiCompetitionCoreService competitionCoreService;

	@Autowired
	private BCcSalesTOHelper salesTOHelper;

	@Autowired
	private BCiSalesTOResolver salesTOResolver;

	@Autowired
	private BCiSystemTOResolver systemTOResolver;

	@Autowired
	private BCiSystemSecurityResolver systemSecurityResolver;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALES_RATING)
	public BCiViewConfigurationOTO modifySalesRatingViewConfiguration(BCiViewConfigurationOTO aViewConfigurationOTO) {

		validateViewConfiguration(aViewConfigurationOTO, BCnViewType.SALES_RATING);

		BCiSessionUser sessionUser = getSessionUser();
		/* HPTASK simon.kohout 27.01.2023 12:15 multiple clubs? Cupra/Seat */
		BCcCompetitionEO competitionEO = resolveCurrentClubCompetition(sessionUser);

		Map<BCnWidgetType, BCiWidgetContextDataOTO> contextMap = new HashMap<>();
		Map<BCnWidgetType, BCnPermissionLevel> permissionLevelMap = new HashMap<>();

		BCnPermissionLevel salesRatingViewingPermissionLevel = salesSecurityResolver.resolveSalesRatingViewingPermissionLevel(sessionUser);
		BCiSalesRatingOverviewContextDataOTO salesRatingOverviewContextDataOTO = salesTOHelper.fillSalesRatingOverviewContextDataOTO(
				new BCcgdSalesRatingOverviewContextDataOTO(),
				competitionEO,
				false);

		contextMap.put(BCnWidgetType.SALES_RATING_OVERVIEW, salesRatingOverviewContextDataOTO);
		permissionLevelMap.put(BCnWidgetType.SALES_RATING_OVERVIEW, salesRatingViewingPermissionLevel);

		systemTOResolver.resolveSalesmanContextSelectionWidgetConfiguration(
				sessionUser,
				null,
				permissionLevelMap,
				contextMap);

		modifyViewConfiguration(aViewConfigurationOTO, permissionLevelMap, contextMap);

		return aViewConfigurationOTO;

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALES_RATING)
	public BCiSalesRatingOverviewOTO getSalesRatingOverview(
			BCcDataId aSalesmanGroupDefinitionId,
			BCcDataId aDistrictId,
			BCcDataId aRegionId,
			BCnSalesRatingType aSalesRatingType,
			BCnSalesRatingFilterType aSalesRatingFilterType,
			BCnSaleRatingCarBrandFilter aSaleRatingCarBrandFilter) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		Date startDate = BCsDateTimeUtils.findFirstDayOfYear(currentDate, sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		startDate = BCsDateTimeUtils.resolveStartOfDay(startDate, sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());

		Date endDate = BCsDateTimeUtils.findLastDayOfYear(currentDate, sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		endDate = BCsDateTimeUtils.resolveEndOfDay(endDate, sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());

		// Default values.
		BCnSalesRatingType salesRatingType = aSalesRatingType != null ? aSalesRatingType : BCnSalesRatingType.DEVELOPMENT;
		BCnSalesRatingFilterType salesRatingFilterType =
				aSalesRatingFilterType != null ? aSalesRatingFilterType : BCnSalesRatingFilterType.SALESMAN;
		BCcDataId salesmanId = !BCnSalesRatingFilterType.SALESMAN.equals(salesRatingFilterType)
				? null
				: systemTOResolver.resolveSalesmanId(sessionUser, false);
		BCnSaleRatingCarBrandFilter carBrandFilter =
				aSaleRatingCarBrandFilter != null ? aSaleRatingCarBrandFilter : BCnSaleRatingCarBrandFilter.ALL;

		return salesTOResolver.getSalesRatingOverview(
				sessionUser,
				aSalesmanGroupDefinitionId,
				aDistrictId,
				aRegionId,
				salesRatingType,
				salesRatingFilterType,
				carBrandFilter,
				startDate,
				endDate,
				(aCurrentSaleCountStartDate, aCurrentSaleCountEndDate) -> {
					if (BCnSalesRatingFilterType.SALESMAN.equals(salesRatingFilterType) && salesmanId == null) {
						return 0L;
					}
					else {
						return saleRegistrationDAO.getSaleRegistrationCount(
								sessionUser.getCurrentDepartmentId(),
								null,
								null,
								null,
								null,
								aCurrentSaleCountStartDate,
								aCurrentSaleCountEndDate,
								false,
								aRegionId,
								aDistrictId,
								salesmanId,
								aSalesmanGroupDefinitionId,
								null,
								carBrandFilter.getCarBrand());
					}
				}, (aComparableSaleCountStartDate, aComparableSaleCountEndDate) -> {
					if (BCnSalesRatingFilterType.SALESMAN.equals(salesRatingFilterType) && salesmanId == null) {
						return 0L;
					}
					else {
						return saleRegistrationDAO.getSaleRegistrationCount(
								sessionUser.getCurrentDepartmentId(),
								null,
								null,
								null,
								null,
								aComparableSaleCountStartDate,
								aComparableSaleCountEndDate,
								false,
								aRegionId,
								aDistrictId,
								salesmanId,
								aSalesmanGroupDefinitionId,
								null,
								carBrandFilter.getCarBrand());
					}
				});
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALE_REGISTRATION_LIST)
	public BCiViewConfigurationOTO modifySaleRegistrationListViewConfiguration(
			BCcDataId aSaleRegistrationId,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			BCiViewConfigurationOTO aViewConfigurationOTO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();
		BCcSaleRegistrationForGridEO salesRegistrationForGridEO =
				aSaleRegistrationId != null ? saleRegistrationDAO.getSaleRegistrationForGrid(aSaleRegistrationId) : null;

		if (salesRegistrationForGridEO != null) {
			BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, false);
			//  only sale registration for current salesman is relevant
			if (!BCsObjectUtils.objectsEqual(salesRegistrationForGridEO.getSalesmanId(), salesmanId)) {
				salesRegistrationForGridEO = null;
			}
		}

		Map<BCnWidgetType, BCiWidgetContextDataOTO> contextMap = new HashMap<>();
		Map<BCnWidgetType, BCnPermissionLevel> permissionLevelMap = new HashMap<>();

		BCnPermissionLevel saleRegistrationListViewingPermissionLevel = salesSecurityResolver.resolveSaleRegistrationListViewingPermissionLevel(
				sessionUser);
		BCiSaleRegistrationListContextDataOTO saleRegistrationListContextDataOTO = salesTOHelper.fillSaleRegistrationListContextDataOTO(
				new BCcgdSaleRegistrationListContextDataOTO(),
				salesRegistrationForGridEO,
				aSaleRegistrationFilterType);

		contextMap.put(BCnWidgetType.SALE_REGISTRATION_LIST, saleRegistrationListContextDataOTO);
		permissionLevelMap.put(BCnWidgetType.SALE_REGISTRATION_LIST, saleRegistrationListViewingPermissionLevel);

		systemTOResolver.resolveSalesmanContextSelectionWidgetConfiguration(
				sessionUser,
				null,
				permissionLevelMap,
				contextMap);

		modifyViewConfiguration(aViewConfigurationOTO, permissionLevelMap, contextMap);

		return aViewConfigurationOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALE_REGISTRATION_LIST)
	public BCiSaleRegistrationBrowseViewOTO getSaleRegistrationBrowseView(
			BCcDataId aSaleRegistrationId,
			Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, false);

		List<BCiSaleRegistrationItemOTO> saleRegistrationItemList = Collections.emptyList();
		Long saleRegistrationItemCount = 0L;
		BCiRecordPositionInResultSetOTO recordPositionOTO = null;

		if (salesmanId != null) {
			BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();
			saleRegistrationItemList = saleRegistrationDAO.getSaleRegistrationItemList(
					sessionUser.getCurrentDepartmentId(),
					salesmanId,
					aYear,
					aSaleRegistrationFilterType,
					aDataFilter);
			saleRegistrationItemCount = saleRegistrationDAO.getSaleRegistrationCount(
					sessionUser.getCurrentDepartmentId(),
					salesmanId,
					aYear,
					aSaleRegistrationFilterType,
					aDataFilter);

			if (aSaleRegistrationId != null) {
				recordPositionOTO = saleRegistrationDAO.getSaleRegistrationPositionByFilter(
						aSaleRegistrationId,
						sessionUser.getCurrentDepartmentId(),
						salesmanId,
						aYear,
						aSaleRegistrationFilterType, aDataFilter);
			}
		}

		BCnPermissionLevel saleRegistrationListExportPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel saleRegistrationCreationPermissionLevel = salesSecurityResolver.resolveSaleRegistrationCreationPermissionLevel(
				sessionUser, false);
		BCnPermissionLevel saleRegistrationActionDataViewingPermissionLevel = BCnPermissionLevel.ENABLED;
		BCnPermissionLevel saleRegistrationSearchingPermissionLevel = salesSecurityResolver.resolveSaleRegistrationSearchingPermissionLevel(
				sessionUser);
		BCnPermissionLevel userAccountGroupExistenceNotificationViewingPermissionLevel = systemSecurityResolver.resolveUserAccountGroupExistenceNotificationViewingPermissionLevel(
				sessionUser);

		BCiSaleRegistrationBrowseViewOTO saleRegistrationBrowseViewOTO = salesTOHelper.fillSaleRegistrationBrowseViewOTO(
				new BCcgdSaleRegistrationBrowseViewOTO(),
				saleRegistrationItemList,
				saleRegistrationItemCount,
				recordPositionOTO,
				saleRegistrationListExportPermissionLevel,
				saleRegistrationCreationPermissionLevel,
				saleRegistrationActionDataViewingPermissionLevel,
				saleRegistrationSearchingPermissionLevel,
				userAccountGroupExistenceNotificationViewingPermissionLevel);

		return saleRegistrationBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALE_REGISTRATION_LIST)
	public BCiGridConfigurationOTO modifySaleRegistrationGridConfiguration(
			BCnSaleRegistrationGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {
		return aGridConfiguration;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALE_REGISTRATION_LIST)
	public String getSaleRegistrationBrowseExportAsyncProcess(
			Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType, BCiExportDataFilterITO<?> aFilter) {

		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createSaleRegistrationBrowseExport(getSessionUser(), aYear, aSaleRegistrationFilterType, aFilter, processTask));
		return pId;
	}

	private BCcDataId createSaleRegistrationBrowseExport(
			BCiSessionUser aSessionUser,
			Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(aSessionUser, false);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return salesmanId != null
								? getDaoManager().getSaleRegistrationDAO().getSaleRegistrationItemList(
								aSessionUser.getCurrentDepartmentId(),
								salesmanId,
								aYear,
								aSaleRegistrationFilterType,
								aFilter)
								: Collections.emptyList();
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return salesmanId != null
								? getDaoManager().getSaleRegistrationDAO().getSaleRegistrationCount(
								aSessionUser.getCurrentDepartmentId(),
								salesmanId,
								aYear,
								aSaleRegistrationFilterType,
								aFilter)
								: 0;
					}
				}
		);

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALE_REGISTRATION_LIST)
	public BCiSaleRegistrationActionDataOTO getSaleRegistrationActionData(BCcDataId aSaleRegistrationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel saleRegistrationStatisticsViewingPermissionLevel = salesSecurityResolver.resolveSaleRegistrationStatisticsViewingPermissionLevel(
				sessionUser,
				aSaleRegistrationId);
		BCnPermissionLevel saleRegistrationUpdatingPermissionLevel = salesSecurityResolver.resolveSaleRegistrationUpdatingPermissionLevel(
				sessionUser,
				aSaleRegistrationId);
		BCnPermissionLevel saleRegistrationDeletionPermissionLevel = salesSecurityResolver.resolveSaleRegistrationDeletionPermissionLevel(
				sessionUser,
				aSaleRegistrationId);

		BCiSaleRegistrationActionDataOTO saleRegistrationActionDataOTO = salesTOHelper.fillSaleRegistrationActionDataOTO(
				new BCcgdSaleRegistrationActionDataOTO(),
				saleRegistrationStatisticsViewingPermissionLevel,
				saleRegistrationUpdatingPermissionLevel,
				saleRegistrationDeletionPermissionLevel);

		return saleRegistrationActionDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.SEARCH_SALE_REGISTRATION)
	public BCiSaleRegistrationSearchResultOTO findSaleRegistration(
			String aCommissionNumber,
			Integer aCommissionYear,
			String aVin,
			BCiDataFilterITO<?> aDataFilterITO) {

		if (aVin != null) {
			if (aCommissionNumber != null || aCommissionYear != null) {
				throw new IllegalArgumentException("Vin is not null so the commission number and commision year should be null");
			}
		}
		else {
			if (aCommissionNumber == null || aCommissionYear == null) {
				throw new IllegalArgumentException("Vin is null so the commission number and the commision year shouldn't be null");
			}
		}

		BCiSessionUser sessionUser = getSessionUser();

		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();

		List<BCcSaleRegistrationForGridEO> saleRegistrationForGridList = saleRegistrationDAO.getSaleRegistrationForGridList(
				sessionUser.getCurrentDepartmentId(),
				aCommissionNumber,
				aCommissionYear,
				aVin);

		BCcSaleRegistrationForGridEO saleRegistrationForGridEO = saleRegistrationForGridList.stream()
				.filter(e -> BCnSaleRegistrationState.VALID.equals(e.getRegistrationState()))
				.findFirst()
				.orElseGet(() -> saleRegistrationForGridList.stream()
						.max(Comparator.comparing(BCcSaleRegistrationForGridEO::getRegistrationDate))
						.orElse(null));

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = null;
		boolean isSalesmanContextChangeNeeded = false;

		if (saleRegistrationForGridEO != null) {

			BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, false);
			isSalesmanContextChangeNeeded = !BCsObjectUtils.objectsEqual(saleRegistrationForGridEO.getSalesmanId(), salesmanId);

			recordPositionInResultSetOTO = saleRegistrationDAO.getSaleRegistrationPositionByFilter(
					saleRegistrationForGridEO.getSaleRegistrationId(),
					saleRegistrationForGridEO.getDepartmentId(),
					saleRegistrationForGridEO.getSalesmanId(),
					saleRegistrationForGridEO.getYear(),
					BCnSaleRegistrationFilterType.ALL_SALES,
					aDataFilterITO);
		}

		BCnPermissionLevel salesmanContextSelectionViewingPermissionLevel = systemSecurityResolver.resolveSalesmanContextSelectionViewingPermissionLevel(
				sessionUser);

		return salesTOHelper.fillSaleRegistrationSearchResultOTO(
				new BCcgdSaleRegistrationSearchResultOTO(),
				saleRegistrationForGridEO,
				recordPositionInResultSetOTO,
				isSalesmanContextChangeNeeded,
				salesmanContextSelectionViewingPermissionLevel);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSaleRegistrationCreationDataOTO getSaleRegistrationCreationData() {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = salesSecurityResolver.resolveSaleRegistrationCreationPermissionLevel(
				sessionUser,
				false);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User cant create sale registration");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();

		BCcDataId salesmanId = systemTOResolver.resolveSalesmanId(sessionUser, true);
		BCcSalesmanEO salesmanEO = salesmanDAO.getSalesman(salesmanId, LockMode.NONE);
		BCcDealerEO dealerEO = salesmanEO.getDealer();
		BCcUserEO userEO = salesmanEO.getUser();

		BCcExternalDwhUserEO externalDwhUserEO = systemDAO.findExternalUser(userEO.getPortalUserId());
		String salesmanNumber = externalDwhUserEO == null ? null : externalDwhUserEO.getSalesmanNumber();

		Integer currentYear = BCsDateTimeUtils.createYearOfDate(
				BCsDateTimeUtils.createCurrentDate(),
				sessionUser.getCurrentTimeZone(),
				sessionUser.getCurrentLocale());
		Set<String> dealerNumberSet = competitionCoreService.resolveGroupedDealerNumberSet(dealerEO.getDealerId(), currentYear);

		List<BCiAvailableSaleItemTO> availableSalesmanSaleList;
		if (StringUtils.isNotEmpty(salesmanNumber)) {
			availableSalesmanSaleList = resolveAvailableSalesmanSaleList(
					sessionUser,
					salesmanEO.getSalesmanId(),
					salesmanNumber,
					dealerNumberSet,
					null);
		}
		else {
			availableSalesmanSaleList = Collections.emptyList();
		}

		List<BCiAvailableSaleItemTO> availableDealerSaleList;
		if (!dealerNumberSet.isEmpty()) {
			availableDealerSaleList = resolveAvailableSalesmanSaleList(
					sessionUser,
					salesmanEO.getSalesmanId(),
					BCsCommonDaoConsts.DEFAULT_SALESMAN_NUMBER,
					dealerNumberSet,
					BCsCommonDaoConsts.DEMO_CAR_CUSTOMER_CATEGORY_CODE);
		}
		else {
			availableDealerSaleList = Collections.emptyList();
		}

		BCiSaleRegistrationCreationDataOTO saleRegistrationCreationDataOTO = salesTOHelper.fillSaleRegistrationCreationDataOTO(
				new BCcgdSaleRegistrationCreationDataOTO(),
				salesmanEO,
				salesmanNumber,
				availableSalesmanSaleList,
				availableDealerSaleList);

		return saleRegistrationCreationDataOTO;
	}

	private List<BCiAvailableSaleItemTO> resolveAvailableSalesmanSaleList(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesmanId,
			String aSalesmanNumber,
			Collection<String> aDealerNumberCollection,
			String aCustomerCategoryCode) {

		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();

		Date sellingDateFrom = resolveAvailableSellingFrom(aSessionUser);
		List<BCcExternalGsCarEO> externalGsCarList = saleRegistrationDAO.getExternalGsCarList(
				aSalesmanId,
				aSalesmanNumber,
				sellingDateFrom,
				null,
				aDealerNumberCollection,
				aCustomerCategoryCode,
				aSessionUser.getCurrentDepartmentId(),
				false);

		BCnPermissionLevel availableSaleDeletionPermissionLevel = salesSecurityResolver.resolveAvailableSaleDeletionPermissionLevel(
				aSessionUser,
				null,
				null);

		List<BCiAvailableSaleItemTO> salesmanSaleList = externalGsCarList.stream()
				.map(e -> salesTOHelper.fillSalesmanSaleItemTO(
						new BCcgdAvailableSaleItemTO(),
						e,
						BCnCarType.NEW_CAR,
						availableSaleDeletionPermissionLevel))
				.collect(Collectors.toList());

		return salesmanSaleList;
	}

	private Date resolveAvailableSellingFrom(BCiSessionUser aSessionUser) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration();

		if (systemConfigurationEO.getOfferSalesSince() != null) {
			return systemConfigurationEO.getOfferSalesSince();
		}

		int dayOffset =
				systemConfigurationEO.getMaximalAgeOfOfferedSalesInDays() != null ? systemConfigurationEO.getMaximalAgeOfOfferedSalesInDays() : 40;

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());
		calendar.add(Calendar.DATE, -dayOffset);
		return BCsDateTimeUtils.getStartOfDay(calendar);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public void deleteAvailableSale(BCcDataId aSalesmanId, String aCommissionNumber, Integer aCommissionYear) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = salesSecurityResolver.resolveAvailableSaleDeletionPermissionLevel(
				sessionUser,
				aCommissionNumber,
				aCommissionYear);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User cant delete salesman sale");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();

		BCcSalesmanEO salesmanEO = systemTOResolver.resolveSalesman(sessionUser, true);

		if (!BCsObjectUtils.objectsEqual(salesmanEO.getSalesmanId(), aSalesmanId)) {
			throw new IllegalArgumentException("Invalid salesman");
		}

		BCcExternalUnassignedGsCarEO externalUnassignedGsCarEO = new BCcExternalUnassignedGsCarEO();
		externalUnassignedGsCarEO.setCommissionNumber(aCommissionNumber);
		externalUnassignedGsCarEO.setCommissionYear(aCommissionYear);
		externalUnassignedGsCarEO.setSalesman(salesmanEO);

		saleRegistrationDAO.insertExternalUnassignedGsCar(externalUnassignedGsCarEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiSaleRegistrationCreationResultOTO createSaleRegistration(
			BCiSaleRegistrationITO aSaleRegistrationITO,
			boolean aSkipExternalCarValidation,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel permissionLevel = salesSecurityResolver.resolveSaleRegistrationCreationPermissionLevel(
				sessionUser,
				aSkipExternalCarValidation);

		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			throw new AccessDeniedException("User cant create sale registration");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcSalesmanEO salesmanEO = systemTOResolver.resolveSalesman(sessionUser, true);
		if (!BCsObjectUtils.objectsEqual(aSaleRegistrationITO.getSalesmanId(), salesmanEO.getSalesmanId())) {
			throw new IllegalArgumentException("Invalid salesman id!");
		}

		BCcSaleRegistrationData saleRegistrationData = resolveSaleRegistrationData(sessionUser, aSaleRegistrationITO, salesmanEO);

		boolean possibleToSkipExternalCarValidation = aSkipExternalCarValidation
				|| BCnPermissionLevel.ENABLED.equals(salesSecurityResolver.resolveSaleRegistrationCreationPermissionLevel(sessionUser, true));

		List<String> messageList = new ArrayList<>();
		boolean validSaleRegistration = validateExternalCarSaleRegistration(
				sessionUser,
				salesmanEO,
				saleRegistrationData.getExternalGsCarEO(),
				messageList,
				possibleToSkipExternalCarValidation);

		BCiSaleRegistrationInfoOTO saleRegistrationInfoOTO = null;
		BCiRecordPositionInResultSetOTO saleRegistrationRecordPositionOTO = null;
		boolean success = false;

		if (validSaleRegistration || aSkipExternalCarValidation) {
			success = true;
			possibleToSkipExternalCarValidation = false;
			messageList = null;

			Date currentDate = BCsDateTimeUtils.createCurrentDate();
			BCnSaleRegistrationType saleRegistrationType = resolveSaleRegistrationType(
					sessionUser,
					salesmanEO,
					aSaleRegistrationITO.getSaleRegistrationType(),
					saleRegistrationData.getExternalGsCarEO(),
					validSaleRegistration);

			BCnSaleRegistrationState saleRegistrationState;
			int registrationIndex;
			if (validSaleRegistration) {
				saleRegistrationState = BCnSaleRegistrationState.VALID;
				registrationIndex = 0;
			}
			else {
				List<BCcSaleRegistrationEO> saleRegistrationList = saleRegistrationDAO.getSaleRegistrationList(
						sessionUser.getCurrentDepartmentId(),
						null,
						null,
						null,
						saleRegistrationData.getCommissionNumber(),
						saleRegistrationData.getCommissionYear(),
						null,
						null,
						null,
						null,
						null,
						null,
						null, null);

				int maxSaleRegistrationIndex = saleRegistrationList.stream()
						.map(BCcSaleRegistrationEO::getRegistrationIndex)
						.mapToInt(e -> e)
						.max()
						.orElse(0);

				registrationIndex = maxSaleRegistrationIndex + 1;
				saleRegistrationState = BCnSaleRegistrationState.INVALID;
			}

			BCcDepartmentEO departmentEO = systemDAO.getDepartment(sessionUser.getCurrentDepartmentId());

			BCcSaleRegistrationEO saleRegistrationEO = new BCcSaleRegistrationEO();
			saleRegistrationEO.setDepartment(departmentEO);
			saleRegistrationEO.setSalesman(salesmanEO);
			saleRegistrationEO.setCommissionNumber(saleRegistrationData.getCommissionNumber());
			saleRegistrationEO.setCommissionYear(saleRegistrationData.getCommissionYear());
			saleRegistrationEO.setRegistrationType(saleRegistrationType);
			saleRegistrationEO.setRegistrationDate(currentDate);
			saleRegistrationEO.setRegistrationState(saleRegistrationState);
			saleRegistrationEO.setRegistrationStateChangedAt(currentDate);
			saleRegistrationEO.setRegistrationIndex(registrationIndex);
			saleRegistrationEO.setCanceled(false);
			saleRegistrationEO.setUpdateEnabled(true);

			saleRegistrationEO = saleRegistrationDAO.insertSaleRegistration(saleRegistrationEO);

			saleRegistrationCoreService.updateSaleRegistration(sessionUser, saleRegistrationEO.getSaleRegistrationId(), false);

			if (saleRegistrationData.getExternalGsCarEO() != null
					&& !BCnSaleRegistrationType.NADIN_SALESMAN_CAR.equals(aSaleRegistrationITO.getSaleRegistrationType())
					&& !BCnSaleRegistrationType.NADIN_DEALER_CAR.equals(aSaleRegistrationITO.getSaleRegistrationType())) {

				saleRegistrationEO = saleRegistrationDAO.getSalesRegistration(saleRegistrationEO.getSaleRegistrationId(), LockMode.NONE);
				saleRegistrationInfoOTO = salesTOHelper.fillSaleRegistrationInfoOTO(new BCcgdSaleRegistrationInfoOTO(), saleRegistrationEO);
			}

			saleRegistrationRecordPositionOTO = saleRegistrationDAO.getSaleRegistrationPositionByFilter(
					saleRegistrationEO.getSaleRegistrationId(),
					saleRegistrationEO.getDepartmentId(),
					salesmanEO.getSalesmanId(),
					null,
					null, aDataFilter);
		}

		BCiSaleRegistrationCreationResultOTO saleRegistrationCreationResultOTO = salesTOHelper.fillSaleRegistrationCreationResultOTO(
				new BCcgdSaleRegistrationCreationResultOTO(),
				success,
				messageList,
				saleRegistrationInfoOTO,
				saleRegistrationRecordPositionOTO,
				possibleToSkipExternalCarValidation);

		return saleRegistrationCreationResultOTO;
	}

	private BCcSaleRegistrationData resolveSaleRegistrationData(
			BCiSessionUser aSessionUser,
			BCiSaleRegistrationITO aSaleRegistrationITO,
			BCcSalesmanEO aSalesmanEO) {

		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();

		BCnSaleRegistrationType aSaleRegistrationType = aSaleRegistrationITO.getSaleRegistrationType();
		String commissionNumber;
		Integer commissionYear;
		String vin;
		BCcExternalGsCarEO externalGsCarEO;

		if (BCnSaleRegistrationType.NADIN_SALESMAN_CAR.equals(aSaleRegistrationType)
				|| BCnSaleRegistrationType.NADIN_DEALER_CAR.equals(aSaleRegistrationType)) {
			if (aSaleRegistrationITO.getCommissionNumber() == null) {
				throw new IllegalArgumentException("The commission number is required for the type [" + aSaleRegistrationType + "]!");
			}
			if (aSaleRegistrationITO.getCommissionYear() == null) {
				throw new IllegalArgumentException("The commission year is required for the type [" + aSaleRegistrationType + "]!");
			}
			if (aSaleRegistrationITO.getVin() != null) {
				throw new IllegalArgumentException("The VIN is specified. It must be [null] for the type [" + aSaleRegistrationType + "]!");
			}

			externalGsCarEO = saleRegistrationDAO.findExternalGsCar(
					aSaleRegistrationITO.getCommissionNumber(),
					aSaleRegistrationITO.getCommissionYear());

			commissionNumber = aSaleRegistrationITO.getCommissionNumber();
			commissionYear = aSaleRegistrationITO.getCommissionYear();
			vin = externalGsCarEO != null ? externalGsCarEO.getVin() : null;
		}
		else if (BCnSaleRegistrationType.MANUAL.equals(aSaleRegistrationType)) {
			if (aSaleRegistrationITO.getVin() != null) {
				if (aSaleRegistrationITO.getCommissionNumber() != null || aSaleRegistrationITO.getCommissionYear() != null) {
					throw new IllegalArgumentException(
							"The commission number/year is specified. It must be [null] for the type [" + aSaleRegistrationType
									+ "] If the VIN is already specified!");
				}

				externalGsCarEO = saleRegistrationDAO.findExternalGsCar(aSaleRegistrationITO.getVin());
				if (externalGsCarEO == null) {
					throw localizableException(BCsLocalizator.getText(
							BCrgSDSCBundle.FACADE_SALEREGISTRATION_EXCEPTION_NOCARFORVIN,
							aSaleRegistrationITO.getVin()), BCnMessageType.ERROR);
				}

				commissionNumber = externalGsCarEO.getCommissionNumber();
				commissionYear = externalGsCarEO.getCommissionYear();
				vin = aSaleRegistrationITO.getVin();

			}
			else if (aSaleRegistrationITO.getCommissionYear() != null && aSaleRegistrationITO.getCommissionNumber() != null) {
				externalGsCarEO = saleRegistrationDAO.findExternalGsCar(
						aSaleRegistrationITO.getCommissionNumber(),
						aSaleRegistrationITO.getCommissionYear());

				commissionNumber = aSaleRegistrationITO.getCommissionNumber();
				commissionYear = aSaleRegistrationITO.getCommissionYear();
				vin = externalGsCarEO != null ? externalGsCarEO.getVin() : null;
			}
			else {
				throw new IllegalArgumentException(
						"The commission number/year or VIN is expected.  For the type [" + aSaleRegistrationType
								+ "]");
			}
		}
		else {
			throw new IllegalArgumentException("Unknown sale registration type [" + aSaleRegistrationType + "]!");
		}

		/* Validate sale registration */

		BCcSaleRegistrationEO saleRegistrationEO = saleRegistrationDAO.findValidSaleRegistration(
				aSessionUser.getCurrentDepartmentId(),
				commissionNumber,
				commissionYear);

		if (saleRegistrationEO != null) {
			String saleRegistrationValues = BCsCommonUtils.concatenateValues(vin, commissionNumber, String.valueOf(commissionYear));
			if (BCsObjectUtils.objectsEqual(saleRegistrationEO.getSalesman(), aSalesmanEO)) {
				throw localizableException(
						BCsLocalizator.getText(
								BCrgSDSCBundle.FACADE_SALEREGISTRATION_EXCEPTION_SALEALREADYREGISTERED,
								saleRegistrationValues),
						BCnMessageType.ERROR);
			}
			else {
				throw localizableException(
						BCsLocalizator.getText(
								BCrgSDSCBundle.FACADE_SALEREGISTRATION_EXCEPTION_SALEALREADYREGISTEREDFORO,
								saleRegistrationValues),
						BCnMessageType.ERROR);
			}
		}

		BCcSaleRegistrationData saleRegistrationData = new BCcSaleRegistrationData(commissionNumber, commissionYear, externalGsCarEO);
		return saleRegistrationData;
	}

	private boolean validateExternalCarSaleRegistration(
			BCiSessionUser aSessionUser,
			BCcSalesmanEO aSalesmanEO,
			BCcExternalGsCarEO aExternalGsCarEO,
			List<String> aMessageList,
			boolean aPossibleToManageSalesmenSaleRegistrations) {

		if (aExternalGsCarEO == null) {
			return true;
		}

		boolean validateNewSaleRegistration = saleRegistrationCoreService.validateNewSaleRegistration(
				aSessionUser,
				aSalesmanEO.getSalesmanId(),
				aExternalGsCarEO.getCommissionNumber(),
				aExternalGsCarEO.getCommissionYear(),
				(aRuleType) -> {

					if (BCnSaleRegistrationValidationRuleType.INVALID_SALESMAN_NUMBER.equals(aRuleType)) {
						String msg = aPossibleToManageSalesmenSaleRegistrations
								? BCsLocalizator.getText(BCrgSDSCBundle.FACADE_SALEREGISTRATION_MSG_SALESMANRULECONFIRRMATION)
								: BCsLocalizator.getText(BCrgSDSCBundle.FACADE_SALEREGISTRATION_MSG_SALESMANRULEWARNING);
						aMessageList.add(msg);
					}
					else if (BCnSaleRegistrationValidationRuleType.INVALID_DEALER_NUMBER.equals(aRuleType)) {
						String msg = aPossibleToManageSalesmenSaleRegistrations
								? BCsLocalizator.getText(BCrgSDSCBundle.FACADE_SALEREGISTRATION_MSG_DEALERRULECONFIRRMATION)
								: BCsLocalizator.getText(BCrgSDSCBundle.FACADE_SALEREGISTRATION_MSG_DEALERRULEWARNING);
						aMessageList.add(msg);
					}
				});

		if (!validateNewSaleRegistration && aMessageList.isEmpty()) {
			throw new IllegalStateException("The sale registration is for unknown reason not valid!");
		}

		return validateNewSaleRegistration;

	}

	private BCnSaleRegistrationType resolveSaleRegistrationType(
			BCiSessionUser aSessionUser,
			BCcSalesmanEO aSalesmanEO,
			BCnSaleRegistrationType aSaleRegistrationType,
			BCcExternalGsCarEO aExternalGsCarEO,
			boolean aIsRegistrationValid) {

		if (!aIsRegistrationValid || aExternalGsCarEO == null) {
			return BCnSaleRegistrationType.MANUAL;
		}

		if (!BCnSaleRegistrationType.MANUAL.equals(aSaleRegistrationType)) {
			return aSaleRegistrationType;
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		BCcUserEO userEO = aSalesmanEO.getUser();
		String dealerNumber = aExternalGsCarEO.getDealerNumber();

		BCcExternalDwhUserEO externalDwhUserEO = systemDAO.findExternalUser(userEO.getPortalUserId());
		String salesmanNumber = externalDwhUserEO == null ? null : externalDwhUserEO.getSalesmanNumber();

		if (salesmanNumber != null && BCsObjectUtils.objectsEqual(salesmanNumber, aExternalGsCarEO.getSalesmanNumber())) {
			return BCnSaleRegistrationType.NADIN_SALESMAN_CAR;
		}

		BCcDealerEO salesmanDealerEO = aSalesmanEO.getDealer();
		BCcDealerEO dealerEO = dealerDAO.findDealer(dealerNumber);

		Integer currentYear = BCsDateTimeUtils.createYearOfDate(
				BCsDateTimeUtils.createCurrentDate(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		boolean isDealerGroup = competitionCoreService.resolveIsDealerGroup(
				salesmanDealerEO.getDealerId(),
				dealerEO.getDealerId(),
				currentYear);

		return isDealerGroup ? BCnSaleRegistrationType.NADIN_DEALER_CAR : BCnSaleRegistrationType.MANUAL;

	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.UPDATE_SALE_REGISTRATION, paramName = SALE_REGISTRATION_ID_PARAM_NAME)
	public void updateSaleRegistration(BCcDataId aSaleRegistrationId) {

		BCiSaleRegistrationDAO saleRegistrationDAO = getDaoManager().getSaleRegistrationDAO();
		BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(aSaleRegistrationId, LockMode.PESSIMISTIC_WRITE);

		saleRegistrationCoreService.updateSaleRegistration(getSessionUser(), salesRegistrationEO.getSaleRegistrationId(), true);
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.UPDATE_ALL_SALE_REGISTRATIONS)
	public void updateAllSaleRegistrations(boolean aOnlyInvalidSaleRegistrations, Boolean aUpdatedCarDataExist) {

		saleRegistrationCoreService.updateAllSaleRegistrations(
				getSessionUser(),
				BCnDepartment.NEW_CARS,
				aOnlyInvalidSaleRegistrations,
				aUpdatedCarDataExist,
				null);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.DELETE_SALE_REGISTRATION, paramName = SALE_REGISTRATION_ID_PARAM_NAME)
	public void deleteSaleRegistration(BCcDataId aSaleRegistrationId) {
		competitionProviders.deleteSaleRegistration(aSaleRegistrationId);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALE_REGISTRATION_STATISTICS, paramName = SALE_REGISTRATION_ID_PARAM_NAME)
	public BCiSaleRegistrationStatisticsOTO getSaleRegistrationStatistics(BCcDataId aSaleRegistrationId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel saleRegistrationStatisticsViewingPermissionLevel =
				salesSecurityResolver.resolveSaleRegistrationStatisticsViewingPermissionLevel(sessionUser, aSaleRegistrationId);

		if (!BCnPermissionLevel.ENABLED.equals(saleRegistrationStatisticsViewingPermissionLevel)) {
			throw new AccessDeniedException("User cant view the sale registration  statistics!");
		}

		BCiCompetitionDAO competitionDAO = getDaoManager().getCompetitionDAO();
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCcCompetitionEO> competitionList = competitionDAO.getCompetitionList(
				sessionUser.getCurrentDepartmentId(),
				null,
				null,
				null,
				null,
				null,
				currentDate,
				currentDate,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null,
				null,
				null);

		BCiSaleRegistrationStatisticsOTO saleRegistrationStatisticsOTO = salesTOResolver.getSaleRegistrationStatistics(
				getSessionUser(),
				competitionList,
				aSaleRegistrationId);

		return saleRegistrationStatisticsOTO;
	}

	private BCcCompetitionEO resolveCurrentClubCompetition(BCiSessionUser aSessionUser) {

		BCiDaoManager daoManager = getDaoManager();

		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();

		List<BCcCompetitionEO> competitionList = competitionDAO.getCompetitionList(
				aSessionUser.getCurrentDepartmentId(),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				BCnCompetitionType.SALESMAN_CLUB,
				null,
				null);

		Integer currentYear = BCsDateTimeUtils.createYearOfDate(
				BCsDateTimeUtils.createCurrentDate(),
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		BCcCompetitionEO competitionEO = competitionList.stream()
				.sorted(Comparator.comparing(BCcCompetitionEO::getDisplaySince).reversed())
				.filter(e -> {
					BCiSalesCompetitionProvider provider;
					try {
						provider = competitionProviders.getProvider(e.getCompetitionId());
					}
					catch (BCxFatalException aFatalException) {
						return false;
					}

					return BCsObjectUtils.objectsEqual(provider.getCompetitionYear(), currentYear);
				}).findFirst()
				.orElseGet(() -> competitionList.stream()
						.max(Comparator.comparing(BCcCompetitionEO::getDisplaySince))
						.orElse(null));

		return competitionEO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.VIEW_SALE_REGISTRATION_FORCE_VALIDATION_DATA, paramName = SALE_REGISTRATION_ID_PARAM_NAME)
	public BCiSaleRegistrationForceValidationDataOTO getSaleRegistrationForceValidationData(BCcDataId aSaleRegistrationId) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		List<BCcSaleForceValidationEO> saleForceValidationList = salesCompetitionDAO.getSaleForceValidationList(aSaleRegistrationId);
		List<BCiSaleRegistrationForceValidationItemOTO> saleForceValidationItemList = new ArrayList<>();
		Map<BCcDataId, Integer> competitionSortOrderMap = new HashMap<>();

		for (BCcSaleForceValidationEO saleForceValidationEO : saleForceValidationList) {
			BCcSalesCompetitionEO salesCompetitionEO = saleForceValidationEO.getSalesCompetition();
			BCcDataId competitionId = salesCompetitionEO.getCompetitionId();

			// Populate saleForceValidationItemList
			saleForceValidationItemList.add(salesTOHelper.fillSaleRegistrationForceValidationItem(
					new BCcgdSaleRegistrationForceValidationItemOTO(),
					competitionId,
					salesCompetitionEO.getCompetitionName(),
					saleForceValidationEO,
					salesSecurityResolver.resolveSaleRegistrationForceValidationItemModificationPermissionLevel(
							sessionUser,
							aSaleRegistrationId,
							competitionId)));

			// Populate competitionSortOrderMap
			Integer sortOrder = salesCompetitionEO.getSortOrder();
			competitionSortOrderMap.put(competitionId, sortOrder);
		}

		List<BCcCompetitionEO> competitionList = competitionDAO.getCompetitionList(
				sessionUser.getCurrentDepartmentId(),
				null,
				null,
				null,
				null,
				null,
				currentDate,
				currentDate,
				null,
				BCnCompetitionGroupType.SALESMAN_COMPETITION,
				null,
				null,
				competitionSortOrderMap.keySet());

		for (BCcCompetitionEO competitionEO : competitionList) {
			BCcDataId competitionId = competitionEO.getCompetitionId();

			// Populate competitionSortOrderMap
			competitionSortOrderMap.put(competitionId, competitionEO.getSortOrder());

			// Add new BCiSaleRegistrationForceValidationItemOTO objects to saleForceValidationItemList
			BCiSaleRegistrationForceValidationItemOTO saleRegistrationForceValidationItemOTO = salesTOHelper.fillSaleRegistrationForceValidationItem(
					new BCcgdSaleRegistrationForceValidationItemOTO(),
					competitionId,
					competitionEO.getCompetitionName(),
					null,
					salesSecurityResolver.resolveSaleRegistrationForceValidationItemModificationPermissionLevel(
							sessionUser,
							aSaleRegistrationId,
							competitionId)
			);
			saleForceValidationItemList.add(saleRegistrationForceValidationItemOTO);
		}

		// sorting final saleForceValidationItemList
		saleForceValidationItemList.sort(Comparator.comparingInt(item -> competitionSortOrderMap.get(item.getCompetitionId())));

		BCnPermissionLevel saleRegistrationForceValidationDataModificationPermissionLevel = salesSecurityResolver.resolveSaleRegistrationForceValidationDataModificationPermissionLevel(
				sessionUser,
				aSaleRegistrationId);

		BCiSaleRegistrationForceValidationDataOTO saleRegistrationForceValidationDataOTO =
				salesTOHelper.fillSaleRegistrationForceValidationData(
						new BCcgdSaleRegistrationForceValidationDataOTO(),
						aSaleRegistrationId,
						saleForceValidationItemList,
						saleRegistrationForceValidationDataModificationPermissionLevel);

		return saleRegistrationForceValidationDataOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.SALES_SECURITY_ACTION.MODIFY_SALE_REGISTRATION_FORCE_VALIDATION_DATA, paramName = "aSaleRegistrationForceValidationDataITO.saleRegistrationId")
	public void modifySaleRegistrationForceValidationData(BCiSaleRegistrationForceValidationDataITO aSaleRegistrationForceValidationDataITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiSaleRegistrationDAO saleRegistrationDAO = daoManager.getSaleRegistrationDAO();
		BCiSalesCompetitionDAO salesCompetitionDAO = daoManager.getSalesCompetitionDAO();
		BCiCompetitionDAO competitionDAO = daoManager.getCompetitionDAO();

		BCiSessionUser sessionUser = getSessionUser();
		BCcUserEO currentUserEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcDataId saleRegistrationId = aSaleRegistrationForceValidationDataITO.getSaleRegistrationId();
		BCcSaleRegistrationEO salesRegistrationEO = saleRegistrationDAO.getSalesRegistration(saleRegistrationId, LockMode.NONE);

		boolean changed = false;
		List<BCiSaleRegistrationForceValidationItemITO> saleForceValidationList = aSaleRegistrationForceValidationDataITO.getSaleForceValidationList();
		for (BCiSaleRegistrationForceValidationItemITO saleRegistrationForceValidationItemITO : saleForceValidationList) {

			BCcDataId competitionId = saleRegistrationForceValidationItemITO.getCompetitionId();

			BCcSaleForceValidationEO saleForceValidationEO = salesCompetitionDAO.findSaleForceValidation(saleRegistrationId, competitionId);

			if (saleRegistrationForceValidationItemITO.isForceValidation()) {
				if (saleForceValidationEO != null) {
					// Update existing BCcSaleForceValidationEO's description
					if (!BCsObjectUtils.objectsEqual(
							saleForceValidationEO.getDescription(), saleRegistrationForceValidationItemITO.getDescription())) {

						validateSaleForceValidationModification(sessionUser, saleRegistrationId, competitionId);

						saleForceValidationEO.setDescription(saleRegistrationForceValidationItemITO.getDescription());

						saleForceValidationEO.setChangedBy(currentUserEO);
						saleForceValidationEO.setChangedAt(currentDate);

						changed = true;
					}
				}
				else {
					// Create new BCcSaleForceValidationEO
					validateSaleForceValidationModification(sessionUser, saleRegistrationId, competitionId);

					BCcSalesCompetitionEO salesCompetitionEO = competitionDAO.getCompetition(
							BCcSalesCompetitionEO.class,
							competitionId,
							LockMode.NONE);

					BCcSaleForceValidationEO newSaleForceValidationEO = new BCcSaleForceValidationEO();
					newSaleForceValidationEO.setSalesCompetition(salesCompetitionEO);
					newSaleForceValidationEO.setSaleRegistration(salesRegistrationEO);
					newSaleForceValidationEO.setDescription(saleRegistrationForceValidationItemITO.getDescription());

					newSaleForceValidationEO.setCreatedBy(currentUserEO);
					newSaleForceValidationEO.setCreatedAt(currentDate);
					newSaleForceValidationEO.setChangedBy(currentUserEO);
					newSaleForceValidationEO.setChangedAt(currentDate);

					salesCompetitionDAO.insertSaleForceValidation(newSaleForceValidationEO);
					changed = true;
				}
			}
			else {
				if (saleForceValidationEO != null) {
					// Delete existing BCcSaleForceValidationEO
					validateSaleForceValidationModification(sessionUser, saleRegistrationId, competitionId);

					salesCompetitionDAO.deleteSaleForceValidation(saleForceValidationEO);
					changed = true;
				}
				// If it's not true and doesn't exist, no action is needed
			}
		}

		if (changed) {
			competitionProviders.evaluateSaleRegistration(saleRegistrationId, false, false);
		}
	}

	private void validateSaleForceValidationModification(
			BCiSessionUser aSessionUser,
			BCcDataId aSaleRegistrationId,
			BCcDataId aCompetitionId) {

		BCnPermissionLevel modificationPermissionLevel = salesSecurityResolver.resolveSaleRegistrationForceValidationItemModificationPermissionLevel(
				aSessionUser, aSaleRegistrationId, aCompetitionId);

		if (!modificationPermissionLevel.equals(BCnPermissionLevel.ENABLED)) {
			throw new BCxInvalidDataException(
					"The sale force validation for competition [" + aCompetitionId + "] and registration [" + aSaleRegistrationId
							+ "] can't be modified!");
		}
	}

	private static final class BCcSaleRegistrationData {

		private final String commissionNumber;
		private final Integer commissionYear;
		private final BCcExternalGsCarEO externalGsCarEO;

		/**
		 * @param aCommissionNumber commission number
		 * @param aCommissionYear commission year
		 * @param aExternalGsCarEO external gs car
		 */
		BCcSaleRegistrationData(
				String aCommissionNumber,
				Integer aCommissionYear,
				BCcExternalGsCarEO aExternalGsCarEO) {
			commissionNumber = aCommissionNumber;
			commissionYear = aCommissionYear;
			externalGsCarEO = aExternalGsCarEO;
		}

		/**
		 * Gets commissionNumber
		 *
		 * @return commissionNumber
		 */
		public String getCommissionNumber() {
			return commissionNumber;
		}

		/**
		 * Gets commissionYear
		 *
		 * @return commissionYear
		 */
		public Integer getCommissionYear() {
			return commissionYear;
		}

		/**
		 * Gets externalGsCarEO
		 *
		 * @return externalGsCarEO
		 */
		public BCcExternalGsCarEO getExternalGsCarEO() {
			return externalGsCarEO;
		}
	}

}
