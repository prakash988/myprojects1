package com.bcpraha.prj.psafs.bl.facade.car;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdKeyValueOTO;
import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterBinaryCondition;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFaultType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationFinancingType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationPaymentType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractState;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationAdvertisingSubsidyGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCarBonusApplicationGridViewType;
import com.bcpraha.prj.psafs.bl.common.grid.BCnExternalCarGridViewType;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.system.BCnFinancingProviderContext;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationAdvertisingSubsidyItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiCarBonusApplicationItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiExternalCarItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarBonusApplicationSecurityCondition;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.car.report.BCiCarBonusApplicationReportService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.customer.BCcCustomerContractTOHelper;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCcCustomerContractBonusTypeTOResolver;
import com.bcpraha.prj.psafs.bl.facade.customer.contract.BCiCustomerContractBonusTypeTOResolver;
import com.bcpraha.prj.psafs.bl.facade.dealer.BCiDealerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.system.BCcSystemTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationAdvertisingSubsidyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationOpvDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationPaymentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdCarBonusApplicationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdExternalCarBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCcgdExternalCarInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationFinancingDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOpvDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOpvDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationPaymentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiCarBonusApplicationValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiChangedCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiExternalCarBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiExternalCarInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiNewCarBonusApplicationITO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCiRetailCarOverviewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCigdCarBonusApplicationOverviewItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.car.BCnRetailCarOverviewType;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCcgdCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractCarModelOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractSpecialBonusOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCcgdExternalBankProductOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiExternalBankProductOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationAdvertisingSubsidyExportEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationFaultEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationLogEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationPaymentEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBonusApplicationSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractCarModelBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractConditionSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractPeriodEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractSpecialBonusEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalBankProductEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcFinancingProviderEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcRegionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCarFacade}
 * </p>
 * <p>
 * Description: Car facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev$
 * @date 28. 2. 2014 8:21:10
 */

@Service
public class BCcCarFacade extends BCcCommonFacade implements BCiCarFacade {

	private static final String CUSTOMER_ID_PARAM_NAME = "aCustomerId";
	private static final String DEALER_ID_PARAM_NAME = "aDealerId";
	private static final String CAR_BONUS_APPLICATION_ID_PARAM_NAME = "aCarBonusApplicationId";

	@Autowired
	private BCcSystemTOHelper systemTOHelper;

	@Autowired
	private BCcCarTOHelper carTOHelper;

	@Autowired
	private BCcCustomerContractTOHelper customerContractTOHelper;

	@Autowired
	private BCiCarTOResolver carTOResolver;

	@Autowired
	private BCiDealerTOResolver dealerTOResolver;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCiCarSecurityResolver carSecurityResolver;

	@Autowired
	private BCiCarBonusApplicationReportService carBonusApplicationReportService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_RETAIL_CAR_OVERVIEW)
	public List<BCiKeyValueOTO<BCcDataId, String>> findRetailCarOverviewDealers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = dealerTOResolver.findDealers(
				sessionUser,
				sessionUser.getCurrentMandant(),
				null,
				null,
				null,
				null,
				null,
				aSearchPattern,
				false);
		return dealerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_RETAIL_CAR_OVERVIEW)
	public BCiRetailCarOverviewOTO getRetailCarOverview(BCnRetailCarOverviewType aOverviewType, BCcDataId aRegionId, BCcDataId aDealerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnRetailCarOverviewType retailCarOverviewType;
		BCcDataId mandantId = sessionUser.getCurrentMandantId();
		BCcDataId regionId;
		BCcDataId dealerId;

		if (aOverviewType == null) {
			retailCarOverviewType = BCnRetailCarOverviewType.MANDANT;
			regionId = null;
			dealerId = null;
		}
		else {
			retailCarOverviewType = aOverviewType;
			regionId = aRegionId;
			dealerId = aDealerId;
		}

		BCiRetailCarOverviewOTO retailCarOverviewOTO = carTOResolver.getRetailCarOverview(
				sessionUser,
				retailCarOverviewType,
				mandantId,
				regionId,
				dealerId);

		return retailCarOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCnRetailCarOverviewType[] getRetailCarOverviewTypes() {
		return new BCnRetailCarOverviewType[] {
				BCnRetailCarOverviewType.MANDANT, BCnRetailCarOverviewType.REGION, BCnRetailCarOverviewType.DEALER
		};
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> getAvailableRetailCarOverviewRegionList() {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcRegionEO> regionList = systemDAO.getRegionList(sessionUser.getCurrentMandantId());

		List<BCiKeyValueOTO<BCcDataId, String>> regionItemList = new ArrayList<>();
		for (BCcRegionEO regionEO : regionList) {

			if (BCsObjectUtils.objectsEqual(BCsCommonDaoConsts.OTHER_REGION_CODE, regionEO.getRegionCode())) {
				/* We show the "Sonstige" region only if there are some sales */

				BCiRetailCarOverviewOTO retailCarOverviewOTO = carTOResolver.getRetailCarOverview(
						sessionUser,
						BCnRetailCarOverviewType.REGION,
						regionEO.getMandantId(),
						regionEO.getRegionId(),
						null);

				Integer current = retailCarOverviewOTO.getCurrentYearStatistic().getCurrent();
				if ((current == null) || (current == 0)) {
					continue;
				}
			}

			BCiKeyValueOTO<BCcDataId, String> regionItemOTO = carTOHelper.createLibraryItemOTO(regionEO);
			regionItemList.add(regionItemOTO);
		}
		return regionItemList;
	}

	/* Car bonus application */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_BONUS_APPLICATION_OVERVIEW, paramName = DEALER_ID_PARAM_NAME)
	public BCiCarBonusApplicationOverviewOTO getCarBonusApplicationOverview(BCcDataId aDealerId) {

		BCiSessionUser sessionUser = this.getSessionUser();

		BCiCarBonusApplicationSecurityCondition cbaSecurityCondition = carSecurityResolver.resolveCarBonusApplicationSecurityCondition(
				sessionUser,
				false);

		BCcDataId[] createdByDealerIds = cbaSecurityCondition.getCreatedByDealerIds();
		BCcDealerEO dealerEO = resolveCarBonusApplicationDealer(sessionUser, aDealerId);
		if (dealerEO != null) {
			BCcDataId dealerId = dealerEO.getDealerId();
			if (createdByDealerIds == null) {
				createdByDealerIds = new BCcDataId[] { dealerId };
			}
			else {
				List<BCcDataId> createdByDealerIdList = Arrays.asList(createdByDealerIds);
				if (!createdByDealerIdList.contains(dealerId)) {
					throw new IllegalStateException(
							"CarBonusApplicationSecurityCondition - createdByDealerIds should contains dealer from sessionUser.getPrimaryUserContext.");
				}
				else {
					createdByDealerIds = new BCcDataId[] { dealerId };
				}
			}
		}

		BCiDaoManager daoManager = this.getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		Map<BCnCarBonusApplicationFaultType, Long> carBonusApplicationFaultMap = carDAO.getCarBonusApplicationFaultMap(
				sessionUser.getCurrentMandantId(),
				cbaSecurityCondition.getDealerIds(),
				cbaSecurityCondition.getIsDealerBroker(),
				cbaSecurityCondition.getExcludedCustomerIds(),
				cbaSecurityCondition.getCustomerDealerConditions(),
				createdByDealerIds);

		BCnPermissionLevel carBonusApplicationListViewingPermissionLevel = carSecurityResolver.resolveCarBonusApplicationListViewingPermissionLevel(
				sessionUser,
				null);

		Long salesContractDateCount = carBonusApplicationFaultMap.get(BCnCarBonusApplicationFaultType.SALES_CONTRACT_DATE);
		BCigdCarBonusApplicationOverviewItemOTO salesContractDateFaultOverviewItemOTO = carTOHelper.fillCarBonusApplicationOverviewItemOTO(
				new BCcgdCarBonusApplicationOverviewItemOTO(),
				salesContractDateCount,
				BCnCarBonusApplicationGridViewType.SALES_CONTRACT_DATE_FAULT,
				carBonusApplicationListViewingPermissionLevel);

		Long lcdvCodeCount = carBonusApplicationFaultMap.get(BCnCarBonusApplicationFaultType.LCDV_CODE);
		BCigdCarBonusApplicationOverviewItemOTO lcdvCodeFaultOverviewItemOTO = carTOHelper.fillCarBonusApplicationOverviewItemOTO(
				new BCcgdCarBonusApplicationOverviewItemOTO(),
				lcdvCodeCount,
				BCnCarBonusApplicationGridViewType.LCDV_CODE_FAULT,
				carBonusApplicationListViewingPermissionLevel);

		Long customerContractUsageTypeCount = carBonusApplicationFaultMap.get(BCnCarBonusApplicationFaultType.CUSTOMER_CONTRACT_USAGE_TYPE);
		BCigdCarBonusApplicationOverviewItemOTO customerContractUsageTypeFaultOverviewItemOTO = carTOHelper.fillCarBonusApplicationOverviewItemOTO(
				new BCcgdCarBonusApplicationOverviewItemOTO(),
				customerContractUsageTypeCount,
				BCnCarBonusApplicationGridViewType.CUSTOMER_CONTRACT_USAGE_TYPE_FAULT,
				carBonusApplicationListViewingPermissionLevel);

		Long bankProductCount = carBonusApplicationFaultMap.get(BCnCarBonusApplicationFaultType.BANK_PRODUCT);
		BCigdCarBonusApplicationOverviewItemOTO bankProductFaultOverviewItemOTO = carTOHelper.fillCarBonusApplicationOverviewItemOTO(
				new BCcgdCarBonusApplicationOverviewItemOTO(),
				bankProductCount,
				BCnCarBonusApplicationGridViewType.BANK_PRODUCT_FAULT,
				carBonusApplicationListViewingPermissionLevel);

		Long faultyCount = carDAO.countCarBonusApplications(
				sessionUser.getCurrentMandantId(),
				cbaSecurityCondition.getDealerIds(),
				cbaSecurityCondition.getIsDealerBroker(),
				cbaSecurityCondition.getExcludedCustomerIds(),
				cbaSecurityCondition.getCustomerDealerConditions(),
				createdByDealerIds,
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
				false,
				null,
				null,
				null,
				BCnCarBonusApplicationState.FAULTY);

		BCigdCarBonusApplicationOverviewItemOTO faultyOverviewItemOTO = carTOHelper.fillCarBonusApplicationOverviewItemOTO(
				new BCcgdCarBonusApplicationOverviewItemOTO(),
				faultyCount,
				BCnCarBonusApplicationGridViewType.FAULTY,
				carBonusApplicationListViewingPermissionLevel);

		Long incompleteCount = carDAO.countCarBonusApplications(
				sessionUser.getCurrentMandantId(),
				cbaSecurityCondition.getDealerIds(),
				cbaSecurityCondition.getIsDealerBroker(),
				cbaSecurityCondition.getExcludedCustomerIds(),
				cbaSecurityCondition.getCustomerDealerConditions(),
				createdByDealerIds,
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
				false,
				null,
				null,
				null,
				BCnCarBonusApplicationState.INCOMPLETE);

		BCigdCarBonusApplicationOverviewItemOTO incompleteOverviewItemOTO = carTOHelper.fillCarBonusApplicationOverviewItemOTO(
				new BCcgdCarBonusApplicationOverviewItemOTO(),
				incompleteCount,
				BCnCarBonusApplicationGridViewType.INCOMPLETE,
				carBonusApplicationListViewingPermissionLevel);

		BCnPermissionLevel viewDealerPermissionLevel = sessionUser.getCurrentUserRole().isDealerUserRole()
				? BCnPermissionLevel.HIDDEN
				: BCnPermissionLevel.ENABLED;

		BCiCarBonusApplicationOverviewOTO carBonusApplicationOverviewOTO = carTOHelper.fillCarBonusApplicationOverviewOTO(
				new BCcgdCarBonusApplicationOverviewOTO(),
				dealerEO,
				incompleteOverviewItemOTO,
				faultyOverviewItemOTO,
				salesContractDateFaultOverviewItemOTO,
				lcdvCodeFaultOverviewItemOTO,
				customerContractUsageTypeFaultOverviewItemOTO,
				bankProductFaultOverviewItemOTO,
				viewDealerPermissionLevel);

		return carBonusApplicationOverviewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_BONUS_APPLICATION_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiRecordPositionInResultSetOTO getCarBonusApplicationPositionByFilter(
			BCcDataId aCustomerId,
			BCcDataId aCarBonusApplicationId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = this.getSessionUser();

		BCiDaoManager daoManager = this.getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCiCarBonusApplicationSecurityCondition cbaSecurityCondition = carSecurityResolver.resolveCarBonusApplicationSecurityCondition(
				sessionUser,
				false);

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = carDAO.getCarBonusApplicationPositionByFilter(
				sessionUser.getCurrentMandantId(),
				aCustomerId,
				cbaSecurityCondition.getDealerIds(),
				cbaSecurityCondition.getIsDealerBroker(),
				cbaSecurityCondition.getExcludedCustomerIds(),
				cbaSecurityCondition.getCustomerDealerConditions(),
				cbaSecurityCondition.getCreatedByDealerIds(),
				aCarBonusApplicationId,
				aDataFilter);

		return recordPositionInResultSetOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_BONUS_APPLICATION_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCarBonusApplicationBrowseViewOTO getCarBonusApplicationBrowseView(
			BCcDataId aCustomerId,
			BCcDataId aCarBonusApplicationId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCiCarBonusApplicationSecurityCondition cbaSecurityCondition = carSecurityResolver.resolveCarBonusApplicationSecurityCondition(
				sessionUser,
				false);

		Integer page = null;

		if (aCarBonusApplicationId != null) {
			BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = carDAO.getCarBonusApplicationPositionByFilter(
					sessionUser.getCurrentMandantId(),
					aCustomerId,
					cbaSecurityCondition.getDealerIds(),
					cbaSecurityCondition.getIsDealerBroker(),
					cbaSecurityCondition.getExcludedCustomerIds(),
					cbaSecurityCondition.getCustomerDealerConditions(),
					cbaSecurityCondition.getCreatedByDealerIds(),
					aCarBonusApplicationId,
					aDataFilter);

			if (recordPositionInResultSetOTO.getIsRecordFound()) {
				@SuppressWarnings("uncheck")
				BCigdDataFilterITO<?> dataFilterITO = (BCigdDataFilterITO<?>) aDataFilter;
				dataFilterITO.setStartIndex((recordPositionInResultSetOTO.getPage() - 1) * aDataFilter.getRecordCount());
				page = recordPositionInResultSetOTO.getPage();
			}
		}

		List<BCiCarBonusApplicationItemOTO> carBonusApplicationItemList = carDAO.getCarBonusApplicationItemList(
				sessionUser.getCurrentMandantId(),
				aCustomerId,
				cbaSecurityCondition.getDealerIds(),
				cbaSecurityCondition.getIsDealerBroker(),
				cbaSecurityCondition.getExcludedCustomerIds(),
				cbaSecurityCondition.getCustomerDealerConditions(),
				cbaSecurityCondition.getCreatedByDealerIds(),
				aDataFilter);
		Long carBonusApplicationItemCount = carDAO.getCarBonusApplicationItemCount(
				sessionUser.getCurrentMandantId(),
				aCustomerId,
				cbaSecurityCondition.getDealerIds(),
				cbaSecurityCondition.getIsDealerBroker(),
				cbaSecurityCondition.getExcludedCustomerIds(),
				cbaSecurityCondition.getCustomerDealerConditions(),
				cbaSecurityCondition.getCreatedByDealerIds(),
				aDataFilter);

		BCnPermissionLevel carBonusApplicationListExportPermissionLevel = carSecurityResolver.resolveCarBonusApplicationListExportPermissionLevel(
				sessionUser,
				aCustomerId);
		BCnPermissionLevel carBonusApplicationReportGenerationPermissionLevel = carSecurityResolver.resolveCarBonusApplicationReportGenerationPermissionLevel(
				sessionUser,
				null);

		BCiCarBonusApplicationBrowseViewOTO carBonusApplicationBrowseViewOTO = carTOHelper.fillCarBonusApplicationBrowseViewOTO(
				new BCcgdCarBonusApplicationBrowseViewOTO(),
				carBonusApplicationItemList,
				carBonusApplicationItemCount,
				page,
				carBonusApplicationListExportPermissionLevel,
				carBonusApplicationReportGenerationPermissionLevel);

		return carBonusApplicationBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifyCarBonusApplicationGridConfiguration(
			BCcDataId aCustomerId,
			BCnCarBonusApplicationGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO,
			Date aSalesContractDateFrom,
			Date aSalesContractDateTo,
			BCcDataId aDealerId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permission;
		if (aViewType.isCustomerContext()) {
			permission = carSecurityResolver.resolveCarBonusApplicationListViewingPermissionLevel(sessionUser, aCustomerId);
		}
		else {
			permission = carSecurityResolver.resolveCarBonusApplicationListViewingPermissionLevel(sessionUser, null);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permission)) {
			throw new AccessDeniedException("The car bonus application list is not accessible for the user!");
		}

		modifyCarBonusApplicationFilter(
				sessionUser,
				aCustomerId,
				aViewType,
				aGridConfigurationOTO.getSimpleCriteria(),
				aSalesContractDateFrom,
				aSalesContractDateTo,
				aDealerId);
		modifyCarBonusApplicationFields(sessionUser, aCustomerId, aViewType, aGridConfigurationOTO);

		return aGridConfigurationOTO;
	}

	private void modifyCarBonusApplicationFields(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnCarBonusApplicationGridViewType aGridViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		Set<String> excludedFieldNameSet = new HashSet<>();
		Set<String> hiddenFieldNameSet = new HashSet<>();

		BCnPermissionLevel dealerNameColumnDisplayPermissionLevel = carSecurityResolver.resolveDealerNameColumnDisplayPermissionLevel(
				aSessionUser);
		if (!BCnPermissionLevel.ENABLED.equals(dealerNameColumnDisplayPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.DEALER_NAME);
		}

		BCnPermissionLevel dealerNumberColumnDisplayPermissionLevel = carSecurityResolver.resolveDealerNumberColumnDisplayPermissionLevel(
				aSessionUser);
		if (!BCnPermissionLevel.ENABLED.equals(dealerNumberColumnDisplayPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.DEALER_NUMBER);
		}

		BCnPermissionLevel externalCustomerNameColumnDisplayPermissionLevel = carSecurityResolver.resolveExternalCustomerNameColumnDisplayPermissionLevel(
				aSessionUser);
		if (!BCnPermissionLevel.ENABLED.equals(externalCustomerNameColumnDisplayPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CUSTOMER_NAME);
		}

		if (aGridViewType.isCustomerContext()) {
			if (aCustomerId != null) {
				excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
				excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CUSTOMER_NAME);
				excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.TOTAL_VEHICLE_COUNT);
				excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.ESTIMATED_TOTAL_VEHICLE_COUNT);
				excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME);
				excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME);
			}
		}

		BCnPermissionLevel isChargedBackColumnDisplayPermissionLevel = carSecurityResolver.resolveIsChargedBackColumnDisplayPermissionLevel(
				aSessionUser);
		if (!BCnPermissionLevel.ENABLED.equals(isChargedBackColumnDisplayPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CHARGED_BACK);
		}
		else {
			hiddenFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CHARGED_BACK);
		}

		if (!excludedFieldNameSet.contains(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME)) {
			hiddenFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.RESPONSIBLE_SALES_AREA_KAM_USER_NAME);
		}
		if (!excludedFieldNameSet.contains(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME)) {
			hiddenFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.RESPONSIBLE_SALES_AREA_B2B_USER_NAME);
		}
		hiddenFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.BANK_PRODUCT_NUMBER);
		hiddenFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.FINANCING_PROVIDER_NAME);
		hiddenFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_STATE_CHANGED_BY_USER_NAME);
		hiddenFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_STATE_CHANGED_AT);
		hiddenFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_EXPORTED_AT);
		hiddenFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_CAR_FUEL_CODE);

		modifyGridConfiguration(aGridConfigurationOTO, null, excludedFieldNameSet, hiddenFieldNameSet);
	}

	private void modifyCarBonusApplicationFilter(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnCarBonusApplicationGridViewType aViewType,
			BCiAbstractFilterNode aGridFilter,
			Date aSalesContractDateFrom,
			Date aSalesContractDateTo,
			BCcDataId aDealerId) {

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;

		Date currentSalesContractDateFrom = null;
		Date currentSalesContractDateTo = null;

		Date firstRegistrationDateFrom = null;
		Date firstRegistrationDateTo = null;

		BCnCarBonusApplicationState applicationState = null;
		BCnCarBonusApplicationFaultType applicationFaultType = null;

		BCcDealerEO dealerEO = null;

		switch (aViewType) {

		case PAID:
			applicationState = BCnCarBonusApplicationState.PAID;
			break;

		case PREVIOUS_YEAR_APPLICATIONS_BASED_ON_SALES_CONTRACT_DATE:
			addCustomerFilterCondition(logicalNode.getChildList(), aCustomerId);

			Date[] dateInterval = resolveYearDateInterval(aSessionUser, -1);

			firstRegistrationDateFrom = null;
			firstRegistrationDateTo = null;

			currentSalesContractDateFrom = dateInterval[0];
			currentSalesContractDateTo = dateInterval[1];
			break;

		case PREVIOUS_YEAR_APPLICATIONS_BASED_ON_FIRST_REGISTRATION_DATE:
			addCustomerFilterCondition(logicalNode.getChildList(), aCustomerId);

			dateInterval = resolveYearDateInterval(aSessionUser, -1);

			firstRegistrationDateFrom = dateInterval[0];
			firstRegistrationDateTo = dateInterval[1];

			currentSalesContractDateFrom = null;
			currentSalesContractDateTo = null;
			break;

		case CURRENT_YEAR_APPLICATIONS_BASED_ON_SALES_CONTRACT_DATE:
			addCustomerFilterCondition(logicalNode.getChildList(), aCustomerId);

			dateInterval = resolveYearDateInterval(aSessionUser, null);

			firstRegistrationDateFrom = null;
			firstRegistrationDateTo = null;

			currentSalesContractDateFrom = dateInterval[0];
			currentSalesContractDateTo = dateInterval[1];
			break;

		case CURRENT_YEAR_APPLICATIONS_BASED_ON_FIRST_REGISTRATION_DATE:
			addCustomerFilterCondition(logicalNode.getChildList(), aCustomerId);

			dateInterval = resolveYearDateInterval(aSessionUser, null);

			firstRegistrationDateFrom = dateInterval[0];
			firstRegistrationDateTo = dateInterval[1];

			currentSalesContractDateFrom = null;
			currentSalesContractDateTo = null;
			break;

		case CURRENT_QUARTER_APPLICATIONS_BASED_ON_SALES_CONTRACT_DATE:
			addCustomerFilterCondition(logicalNode.getChildList(), aCustomerId);

			dateInterval = resolveQuarterDateInterval(aSessionUser, null);

			firstRegistrationDateFrom = null;
			firstRegistrationDateTo = null;

			currentSalesContractDateFrom = dateInterval[0];
			currentSalesContractDateTo = dateInterval[1];
			break;

		case CURRENT_QUARTER_APPLICATIONS_BASED_ON_FIRST_REGISTRATION_DATE:
			addCustomerFilterCondition(logicalNode.getChildList(), aCustomerId);

			dateInterval = resolveQuarterDateInterval(aSessionUser, null);

			firstRegistrationDateFrom = dateInterval[0];
			firstRegistrationDateTo = dateInterval[1];

			currentSalesContractDateFrom = null;
			currentSalesContractDateTo = null;
			break;

		case INCOMPLETE:
			dealerEO = resolveCarBonusApplicationDealer(aSessionUser, aDealerId);
			applicationState = BCnCarBonusApplicationState.INCOMPLETE;
			break;

		case FAULTY:
			dealerEO = resolveCarBonusApplicationDealer(aSessionUser, aDealerId);
			applicationState = BCnCarBonusApplicationState.FAULTY;
			break;

		case SALES_CONTRACT_DATE_FAULT:
			applicationState = BCnCarBonusApplicationState.FAULTY;
			dealerEO = resolveCarBonusApplicationDealer(aSessionUser, aDealerId);
			applicationFaultType = BCnCarBonusApplicationFaultType.SALES_CONTRACT_DATE;
			break;

		case LCDV_CODE_FAULT:
			applicationState = BCnCarBonusApplicationState.FAULTY;
			dealerEO = resolveCarBonusApplicationDealer(aSessionUser, aDealerId);
			applicationFaultType = BCnCarBonusApplicationFaultType.LCDV_CODE;
			break;

		case CUSTOMER_CONTRACT_USAGE_TYPE_FAULT:
			applicationState = BCnCarBonusApplicationState.FAULTY;
			dealerEO = resolveCarBonusApplicationDealer(aSessionUser, aDealerId);
			applicationFaultType = BCnCarBonusApplicationFaultType.CUSTOMER_CONTRACT_USAGE_TYPE;
			break;

		case BANK_PRODUCT_FAULT:
			applicationState = BCnCarBonusApplicationState.FAULTY;
			dealerEO = resolveCarBonusApplicationDealer(aSessionUser, aDealerId);
			applicationFaultType = BCnCarBonusApplicationFaultType.BANK_PRODUCT;
			break;

		case DEFAULT:
		default:
			break;
		}

		if (applicationState == null) {
			BCcFilterBinaryCondition<BCnCarBonusApplicationState> cbaNonDeletedCondition = BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_STATE,
					BCnComparisonOperator.EQUALS,
					BCnCarBonusApplicationState.DELETED);
			cbaNonDeletedCondition.setNegation(true);
			logicalNode.getChildList().add(cbaNonDeletedCondition);
		}
		else {
			logicalNode.getChildList().add(
					BCsFilterUtils.createCondition(
							BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_STATE,
							BCnComparisonOperator.EQUALS,
							applicationState));
		}

		if (dealerEO != null) {
			// modifyCarBonusApplicationFields(BCiSessionUser, BCcDataId, BCnCarBonusApplicationGridViewType, BCiGridConfigurationOTO) - restriction of DealerName field view
			BCnPermissionLevel dealerNumberColumnDisplayPermissionLevel = carSecurityResolver.resolveDealerNumberColumnDisplayPermissionLevel(
					aSessionUser);
			if (BCnPermissionLevel.ENABLED.equals(dealerNumberColumnDisplayPermissionLevel)) {
				logicalNode.getChildList().add(
						BCsFilterUtils.createCondition(
								BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.DEALER_NUMBER,
								BCnComparisonOperator.EQUALS,
								dealerEO.getDealerNumber()));
			}
		}

		if (applicationFaultType != null) {
			BCiResourceKey localizationKey = applicationFaultType.getLocalizationKey();
			String applicationFaultText = "*" + BCsLocalizator.getText(localizationKey) + "*";
			logicalNode.getChildList().add(
					BCsFilterUtils.createCondition(
							BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.APPLICATION_FAULTS,
							BCnComparisonOperator.STARTS_WITH,
							applicationFaultText));
		}

		addDateIntervalFilterCondition(
				logicalNode.getChildList(),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.SALES_CONTRACT_DATE,
				aSalesContractDateFrom,
				aSalesContractDateTo);
		addDateIntervalFilterCondition(
				logicalNode.getChildList(),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CURRENT_SALES_CONTRACT_DATE,
				currentSalesContractDateFrom,
				currentSalesContractDateTo);
		addDateIntervalFilterCondition(
				logicalNode.getChildList(),
				BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.EXTERNAL_REGISTRATION_DATE,
				firstRegistrationDateFrom,
				firstRegistrationDateTo);

	}

	private BCcDealerEO resolveCarBonusApplicationDealer(BCiSessionUser aSessionUser, BCcDataId aDealerId) {

		BCcDataId dealerId = aSessionUser.getCurrentDealerId();
		if (aDealerId != null) {
			dealerId = aDealerId;
		}

		BCcDealerEO dealerEO = null;
		if (dealerId != null) {
			BCiDaoManager daoManager = this.getDaoManager();
			BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
			dealerEO = dealerDAO.getDealer(dealerId, LockMode.NONE);
			BCcDealerEO mainDealerEO = dealerEO.getMainDealer();
			if (mainDealerEO != null) {
				dealerEO = mainDealerEO;
			}
		}
		return dealerEO;
	}

	private Date[] resolveYearDateInterval(BCiSessionUser aSessionUser, Integer aYearOffset) {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		calendar.setTime(currentDate);
		int year = calendar.get(Calendar.YEAR);

		if (aYearOffset != null) {
			year += aYearOffset;
		}

		calendar.set(year, Calendar.JANUARY, 1);
		Date startDate = BCsDateTimeUtils.getStartOfMonth(calendar);

		calendar.set(year, Calendar.DECEMBER, 1);
		Date endDate = BCsDateTimeUtils.getEndOfMonth(calendar);

		return new Date[] {
				startDate, endDate
		};

	}

	private Date[] resolveQuarterDateInterval(BCiSessionUser aSessionUser, Integer aYearOffset) {
		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		calendar.setTime(currentDate);

		int month = calendar.get(Calendar.MONTH);
		int year = calendar.get(Calendar.YEAR);
		Integer quarter = BCsCommonUtils.resolveQuarter(month + 1);

		if (aYearOffset != null) {
			year += aYearOffset;
		}

		Date[] quarterDateInterval = BCsCommonUtils.resolveQuarterDateInterval(
				year,
				quarter,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		return quarterDateInterval;
	}

	private void addCustomerFilterCondition(List<BCiAbstractFilterNode> aList, BCcDataId aCustomerId) {
		if (aCustomerId != null) {
			BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

			BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);
			String businessCustomerNumber = customerEO.getBusinessCustomerNumber();

			if (businessCustomerNumber != null) {
				aList.add(BCsFilterUtils.createCondition(
						BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER,
						BCnComparisonOperator.EQUALS,
						businessCustomerNumber));
			}
			else {
				aList.add(BCsFilterUtils.createCondition(
						BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ITEM_OTO.CUSTOMER_NAME,
						BCnComparisonOperator.EQUALS,
						customerEO.getCustomerName()));
			}

		}
	}

	private void addDateIntervalFilterCondition(List<BCiAbstractFilterNode> aList, String aFieldName, Date aDateFrom, Date aDateTo) {

		if (aDateFrom != null && aDateTo != null) {
			aList.add(
					BCsFilterUtils.createBetweenCondition(
							aFieldName,
							aDateFrom,
							aDateTo));
		}
		else if (aDateFrom != null) {
			aList.add(
					BCsFilterUtils.createCondition(
							aFieldName,
							BCnComparisonOperator.GREATER_THAN_OR_EQUALS,
							aDateFrom));
		}
		else if (aDateTo != null) {
			aList.add(
					BCsFilterUtils.createCondition(
							aFieldName,
							BCnComparisonOperator.LESS_THAN_OR_EQUALS,
							aDateTo));
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.EXPORT_CAR_BONUS_APPLICATION_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getCarBonusApplicationBrowseExportAsyncProcess(final BCcDataId aCustomerId, final BCiExportDataFilterITO<?> aFilter) {

		String pId = this.getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCarBonusApplicationBrowseExport(
				aCustomerId,
				aFilter,
				aProcessTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.EXPORT_CAR_BONUS_APPLICATION_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCcDataId getCarBonusApplicationBrowseExport(BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {
		return createCarBonusApplicationBrowseExport(aCustomerId, aFilter, null);
	}

	/**
	 * Generates the export file for car bonus application list
	 *
	 * @param aFilter filter
	 * @param aProcessTask process task
	 * @return identifier of the generated file
	 */
	private BCcDataId createCarBonusApplicationBrowseExport(
			final BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiSessionUser sessionUser = getSessionUser();
		final BCiCarDAO carDAO = getDaoManager().getCarDAO();

		final BCcDataId mandantId = sessionUser.getCurrentMandantId();

		BCiCarBonusApplicationSecurityCondition cbaSecurityCondition = carSecurityResolver.resolveCarBonusApplicationSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = this.getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {

					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return carDAO.getCarBonusApplicationItemList(
								mandantId,
								aCustomerId,
								cbaSecurityCondition.getDealerIds(),
								cbaSecurityCondition.getIsDealerBroker(),
								cbaSecurityCondition.getExcludedCustomerIds(),
								cbaSecurityCondition.getCustomerDealerConditions(),
								cbaSecurityCondition.getCreatedByDealerIds(),
								aExportDataFilterITO);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return carDAO.getCarBonusApplicationItemCount(
								mandantId,
								aCustomerId,
								cbaSecurityCondition.getDealerIds(),
								cbaSecurityCondition.getIsDealerBroker(),
								cbaSecurityCondition.getExcludedCustomerIds(),
								cbaSecurityCondition.getCustomerDealerConditions(),
								cbaSecurityCondition.getCreatedByDealerIds(),
								aExportDataFilterITO);
					}

				});

		return exportDocId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_BONUS_APPLICATION, paramName = CAR_BONUS_APPLICATION_ID_PARAM_NAME)
	public BCiCarBonusApplicationDetailOTO getCarBonusApplicationDetail(BCcDataId aCarBonusApplicationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarBonusApplicationEO carBonusApplicationEO = carDAO.getCarBonusApplication(aCarBonusApplicationId, LockMode.NONE);
		BCcExternalCarEO externalCarEO = carBonusApplicationEO.getExternalCar();
		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = carBonusApplicationEO.getCustomerContractCarModelBonus();
		BCcCustomerContractPeriodEO customerContractPeriodEO = customerContractCarModelBonusEO.getCustomerContractPeriod();

		BCiKeyValueOTO<String, String> carOrderOTO;
		BCiExternalCarInfoOTO externalCarInfoOTO;
		BCiCarBonusApplicationOpvDataOTO opvDataOTO;

		BCiCustomerContractCarModelOTO customerContractCarModelOTO = customerContractTOHelper.fillCustomerContractCarModelOTO(
				new BCcgdCustomerContractCarModelOTO(),
				customerContractCarModelBonusEO);

		if (externalCarEO != null) {
			carOrderOTO = carTOHelper.fillCarOrder(new BCcgdKeyValueOTO<>(), externalCarEO);
			externalCarInfoOTO = carTOHelper.fillExternalCarInfoOTO(new BCcgdExternalCarInfoOTO(), externalCarEO);
		}
		else {
			carOrderOTO = carTOHelper.fillCarOrder(new BCcgdKeyValueOTO<>(), carBonusApplicationEO.getOrderNumber());
			externalCarInfoOTO = carTOHelper.fillExternalCarInfoOTO(new BCcgdExternalCarInfoOTO(), carBonusApplicationEO);
		}

		if (carBonusApplicationEO.getLcdvCode() != null) {
			opvDataOTO = carTOHelper.fillCarBonusApplicationOpvDataOTO(
					new BCcgdCarBonusApplicationOpvDataOTO(),
					carBonusApplicationEO.getOrderNumber(),
					carBonusApplicationEO.getSalesContractDate(),
					carBonusApplicationEO.getLcdvCode(),
					carBonusApplicationEO.getCustomerContractUsageType());
		}
		else {
			opvDataOTO = null;
		}

		List<BCiCustomerContractSpecialBonusOTO> availableCustomerContractSpecialBonusList = resolveAvailableCustomerContractSpecialBonusList(
				customerContractPeriodEO,
				carBonusApplicationEO,
				BCnPermissionLevel.DISABLED);

		BCnPermissionLevel carBonusApplicationModificationPermissionLevel = carSecurityResolver.resolveCarBonusApplicationModificationPermissionLevel(
				sessionUser,
				aCarBonusApplicationId);
		BCnPermissionLevel carBonusApplicationDeletionPermissionLevel = carSecurityResolver.resolveCarBonusApplicationDeletionPermissionLevel(
				sessionUser,
				aCarBonusApplicationId);
		BCnPermissionLevel dealerModificationPermissionLevel = resolveCarBonusApplicationDealerModificationPermissionLevel(
				sessionUser,
				carBonusApplicationEO.getCustomer(),
				carBonusApplicationModificationPermissionLevel);
		BCnPermissionLevel carOrderModificationPermissionLevel = BCnPermissionLevel.ENABLED.equals(
				carBonusApplicationModificationPermissionLevel)
				? (opvDataOTO == null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED)
				: BCnPermissionLevel.DISABLED;
		BCnPermissionLevel viewExternalBankProductListPermissionLevel = resolveViewExternalBankProductListPermissionLevel(sessionUser);

		List<BCiExternalBankProductOTO> externalBankProductList;
		if (!BCnPermissionLevel.ENABLED.equals(viewExternalBankProductListPermissionLevel)) {
			externalBankProductList = resolveExternalBankProductList(null);
		}
		else {
			externalBankProductList = resolveExternalBankProductList(carBonusApplicationEO.getCarBonusApplicationBankProductCollection());
		}

		BCnPermissionLevel carBonusApplicationRecalculationPermissionLevel = BCnPermissionLevel.HIDDEN;
		if (BCnPermissionLevel.ENABLED.equals(carBonusApplicationModificationPermissionLevel) && BCnCarBonusApplicationState.FAULTY.equals(
				carBonusApplicationEO.getCarBonusApplicationState())) {

			Collection<BCcCarBonusApplicationFaultEO> carBonusApplicationFaultCollection = carBonusApplicationEO.getCarBonusApplicationFaultCollection();
			if (carBonusApplicationFaultCollection.stream()
					.map(BCcCarBonusApplicationFaultEO::getApplicationFaultType)
					.anyMatch(e -> BCnCarBonusApplicationFaultType.SALES_CONTRACT_DATE.equals(e)
							|| BCnCarBonusApplicationFaultType.LCDV_CODE.equals(e))) {

				carBonusApplicationRecalculationPermissionLevel = BCnPermissionLevel.ENABLED;
			}
		}

		BCiCarBonusApplicationDetailOTO carBonusApplicationDetailOTO = carTOHelper.fillCarBonusApplicationDetailOTO(
				new BCcgdCarBonusApplicationDetailOTO(),
				carBonusApplicationEO,
				carOrderOTO,
				customerContractCarModelOTO,
				externalCarInfoOTO,
				opvDataOTO,
				availableCustomerContractSpecialBonusList,
				externalBankProductList,
				true,
				carBonusApplicationModificationPermissionLevel,
				carBonusApplicationDeletionPermissionLevel,
				dealerModificationPermissionLevel,
				carOrderModificationPermissionLevel,
				viewExternalBankProductListPermissionLevel,
				carBonusApplicationRecalculationPermissionLevel);

		return carBonusApplicationDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.CREATE_CAR_BONUS_APPLICATION, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCarBonusApplicationDetailOTO getCarBonusApplicationDetailForNewCarBonusApplication(
			BCcDataId aCustomerId,
			BCiCarBonusApplicationOpvDataITO aOpvDataITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		/* Data loading */
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcDealerEO dealerEO = resolveCarBonusApplicationDealer(sessionUser, customerEO);

		BCiKeyValueOTO<String, String> carOrderOTO;
		BCiCustomerContractCarModelOTO customerContractCarModelOTO;
		BCiExternalCarInfoOTO externalCarInfoOTO;
		BCiCarBonusApplicationOpvDataOTO opvDataOTO;
		List<BCiCustomerContractSpecialBonusOTO> availableCustomerContractSpecialBonusList;
		List<BCiExternalBankProductOTO> externalBankProductList = Collections.emptyList();

		if (aOpvDataITO == null) {
			carOrderOTO = null;
			customerContractCarModelOTO = null;
			externalCarInfoOTO = null;
			opvDataOTO = null;
			availableCustomerContractSpecialBonusList = Collections.emptyList();
		}
		else {
			BCcExternalCarEO externalCarEO = carDAO.findExternalCar(
					sessionUser.getCurrentMandantId(),
					null,
					aOpvDataITO.getOrderNumber(),
					null,
					null);

			Date salesContractDate = resolveSalesContractDate(aOpvDataITO, externalCarEO);
			BCcCustomerContractPeriodEO customerContractPeriodEO = findCustomerContractPeriod(customerEO, salesContractDate);

			if (externalCarEO != null) {
				carOrderOTO = carTOHelper.fillCarOrder(new BCcgdKeyValueOTO<>(), externalCarEO);
				externalCarInfoOTO = carTOHelper.fillExternalCarInfoOTO(new BCcgdExternalCarInfoOTO(), externalCarEO);
			}
			else {
				carOrderOTO = carTOHelper.fillCarOrder(new BCcgdKeyValueOTO<>(), aOpvDataITO.getOrderNumber());
				externalCarInfoOTO = carTOHelper.fillExternalCarInfoOTO(
						new BCcgdExternalCarInfoOTO(),
						aOpvDataITO.getOrderNumber(),
						aOpvDataITO.getSalesContractDate(),
						aOpvDataITO.getLcdvCode(),
						aOpvDataITO.getCustomerContractUsageType());
			}

			if (customerContractPeriodEO != null) {
				String lcdvCode = resolveLcdvCode(aOpvDataITO, externalCarEO);

				BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = resolveCustomerContractCarModelBonus(
						customerContractPeriodEO,
						lcdvCode);
				if (customerContractCarModelBonusEO != null) {
					customerContractCarModelOTO = customerContractTOHelper.fillCustomerContractCarModelOTO(
							new BCcgdCustomerContractCarModelOTO(),
							customerContractCarModelBonusEO);
				}
				else {
					customerContractCarModelOTO = null;
				}
			}
			else {
				customerContractCarModelOTO = null;
			}

			opvDataOTO = carTOHelper.fillCarBonusApplicationOpvDataOTO(
					new BCcgdCarBonusApplicationOpvDataOTO(),
					aOpvDataITO.getOrderNumber(),
					aOpvDataITO.getSalesContractDate(),
					aOpvDataITO.getLcdvCode(),
					aOpvDataITO.getCustomerContractUsageType());

			availableCustomerContractSpecialBonusList = resolveAvailableCustomerContractSpecialBonusList(
					customerContractPeriodEO,
					null,
					BCnPermissionLevel.ENABLED);

		}

		BCnPermissionLevel carBonusApplicationModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel carBonusApplicationDeletionPermissionLevel = BCnPermissionLevel.HIDDEN;
		BCnPermissionLevel dealerModificationPermissionLevel = resolveCarBonusApplicationDealerModificationPermissionLevel(
				sessionUser,
				customerEO,
				BCnPermissionLevel.ENABLED);
		BCnPermissionLevel carOrderModificationPermissionLevel = aOpvDataITO == null ? BCnPermissionLevel.ENABLED : BCnPermissionLevel.DISABLED;
		BCnPermissionLevel viewExternalBankProductListPermissionLevel = BCnPermissionLevel.HIDDEN;

		BCiCarBonusApplicationDetailOTO carBonusApplicationDetailOTO = carTOHelper.fillCarBonusApplicationDetailOTOForNewCarBonusApplication(
				new BCcgdCarBonusApplicationDetailOTO(),
				dealerEO,
				carOrderOTO,
				customerContractCarModelOTO,
				externalCarInfoOTO,
				opvDataOTO,
				availableCustomerContractSpecialBonusList,
				externalBankProductList,
				true,
				carBonusApplicationModificationPermissionLevel,
				carBonusApplicationDeletionPermissionLevel,
				dealerModificationPermissionLevel,
				carOrderModificationPermissionLevel,
				viewExternalBankProductListPermissionLevel);

		return carBonusApplicationDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_BONUS_APPLICATION, paramName = CAR_BONUS_APPLICATION_ID_PARAM_NAME)
	public List<BCiCarBonusApplicationPaymentOTO> getCarBonusApplicationPaymentList(
			BCcDataId aCarBonusApplicationId,
			BCnCarBonusApplicationPaymentType aPaymentType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarBonusApplicationEO carBonusApplicationEO = carDAO.getCarBonusApplication(aCarBonusApplicationId, LockMode.NONE);
		Collection<BCcCarBonusApplicationPaymentEO> carBonusApplicationPaymentCollection = carBonusApplicationEO.getCarBonusApplicationPaymentCollection();

		carBonusApplicationPaymentCollection = carBonusApplicationPaymentCollection.stream()
				.filter(aCarBonusApplicationPaymentEO -> BCsObjectUtils.objectsEqual(aCarBonusApplicationPaymentEO.getPaymentType(), aPaymentType))
				.collect(Collectors.toList());

		List<BCiCarBonusApplicationPaymentOTO> carBonusApplicationPaymentList = new ArrayList<>(
				carBonusApplicationPaymentCollection.size());

		for (BCcCarBonusApplicationPaymentEO carBonusApplicationPaymentEO : carBonusApplicationPaymentCollection) {
			BCiCarBonusApplicationPaymentOTO carBonusApplicationPaymentOTO = carTOHelper.fillCarBonusApplicationPaymentOTO(
					new BCcgdCarBonusApplicationPaymentOTO(),
					carBonusApplicationPaymentEO);
			carBonusApplicationPaymentList.add(carBonusApplicationPaymentOTO);
		}

		return carBonusApplicationPaymentList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.CREATE_CAR_BONUS_APPLICATION, paramName = "aNewCarBonusApplicationITO.customerId")
	public BCcDataId createCarBonusApplication(BCiNewCarBonusApplicationITO aNewCarBonusApplicationITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCustomerEO customerEO = customerDAO.getCustomer(aNewCarBonusApplicationITO.getCustomerId(), LockMode.NONE);
		String carBonusApplicationNumber = carDAO.generateCarBonusApplicationNumber(customerEO.getMandantId());
		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		BCcCarBonusApplicationEO carBonusApplicationEO = new BCcCarBonusApplicationEO();
		carBonusApplicationEO.setCarBonusApplicationNumber(carBonusApplicationNumber);
		carBonusApplicationEO.setCustomer(customerEO);
		carBonusApplicationEO.setCarBonusApplicationState(BCnCarBonusApplicationState.APPLIED);
		carBonusApplicationEO.setCarBonusApplicationStateChangedBy(userEO);
		carBonusApplicationEO.setCarBonusApplicationStateChangedAt(BCsDateTimeUtils.createCurrentDate());
		carBonusApplicationEO.setChargedBack(false);

		updateCarBonusApplicationData(sessionUser, carBonusApplicationEO, aNewCarBonusApplicationITO);
		carBonusApplicationEO = carDAO.insertCarBonusApplication(carBonusApplicationEO);

		updateCarBonusApplicationSpecialBonusList(carBonusApplicationEO, aNewCarBonusApplicationITO);

		carCoreService.updateCarBonusApplicationData(carBonusApplicationEO.getCarBonusApplicationId());

		return carBonusApplicationEO.getCarBonusApplicationId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.MODIFY_CAR_BONUS_APPLICATION, paramName = "aChangedCarBonusApplicationITO.carBonusApplicationId")
	public void modifyCarBonusApplication(BCiChangedCarBonusApplicationITO aChangedCarBonusApplicationITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarBonusApplicationEO carBonusApplicationEO = carDAO.getCarBonusApplication(
				aChangedCarBonusApplicationITO.getCarBonusApplicationId(),
				LockMode.PESSIMISTIC_WRITE);
		carBonusApplicationEO.setChangeTimestamp(aChangedCarBonusApplicationITO.getChangeTimestamp());

		updateCarBonusApplicationData(sessionUser, carBonusApplicationEO, aChangedCarBonusApplicationITO);
		updateCarBonusApplicationSpecialBonusList(carBonusApplicationEO, aChangedCarBonusApplicationITO);

		carCoreService.updateCarBonusApplicationData(carBonusApplicationEO.getCarBonusApplicationId());
	}

	/**
	 * Update the car bonus application data
	 *
	 * @param aSessionUser the session user
	 * @param aCarBonusApplicationEO the car bonus application EO
	 * @param aCarBonusApplicationITO the source data
	 */
	private void updateCarBonusApplicationData(
			BCiSessionUser aSessionUser,
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			BCiCarBonusApplicationITO aCarBonusApplicationITO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		/* Data loading */
		BCiCarBonusApplicationFinancingDataITO financingDataOTO = aCarBonusApplicationITO.getFinancingData();
		BCiCarBonusApplicationOpvDataITO opvDataITO = aCarBonusApplicationITO.getOpvData();
		String orderNumber = resolveOrderNumber(opvDataITO, aCarBonusApplicationITO.getOrderNumber());

		if (orderNumber == null) {
			throw new IllegalArgumentException("The order number is required! It must be entered either in the carOrder or in the OPV data!");
		}

		BCcCustomerEO customerEO = aCarBonusApplicationEO.getCustomer();
		BCcDealerEO dealerEO = dealerDAO.getDealer(aCarBonusApplicationITO.getDealerId(), LockMode.NONE);

		BCcExternalCarEO externalCarEO = carDAO.findExternalCar(
				customerEO.getMandantId(),
				null,
				orderNumber,
				null,
				null);

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = customerDAO.getCustomerContractCarModelBonus(
				aCarBonusApplicationITO.getCustomerContractCarModelId(),
				LockMode.NONE);

		BCcFinancingProviderEO financingProviderEO = null;
		if (financingDataOTO.getFinancingProviderId() != null) {
			financingProviderEO = systemDAO.getFinancingProvider(financingDataOTO.getFinancingProviderId());
		}

		/* Data verification */
		validateCarBonusApplicationDealer(aSessionUser, customerEO, dealerEO);
		validateExternalCar(
				aSessionUser,
				aCarBonusApplicationEO,
				aCarBonusApplicationITO.getOrderNumber(),
				opvDataITO,
				dealerEO,
				externalCarEO);

		Date salesContractDate = resolveSalesContractDate(opvDataITO, externalCarEO);
		BCcCustomerContractPeriodEO customerContractPeriodEO = findCustomerContractPeriod(
				customerEO,
				salesContractDate);

		validateSalesContractDate(aSessionUser, customerEO, salesContractDate);
		validateCustomerContractPeriod(
				customerContractPeriodEO,
				opvDataITO,
				externalCarEO);
		validateCustomerContractCarModelBonus(customerContractPeriodEO, customerContractCarModelBonusEO, opvDataITO, externalCarEO);
		validateFinancingData(aSessionUser, financingDataOTO, financingProviderEO, aCarBonusApplicationEO);

		String bankProductNumber = BCsCommonUtils.normalizeBankProductNumber(financingDataOTO.getBankProductNumber());
		validateBankProduct(
				aCarBonusApplicationEO,
				customerContractPeriodEO,
				opvDataITO,
				externalCarEO,
				bankProductNumber);

		BigDecimal bonus = resolveCustomerContractCarModelBonus(customerContractCarModelBonusEO, aCarBonusApplicationITO.getDiscount());

		BCcCustomerContractEO customerContractEO = customerContractPeriodEO.getCustomerContract();
		boolean advertisingSubsidyExportRequired = customerContractEO.isAdvertisingSubsidySupported();

		String originalBankProductNumber = aCarBonusApplicationEO.getOriginalBankProductNumber();
		if (!BCsObjectUtils.objectsEqual(bankProductNumber, aCarBonusApplicationEO.getBankProductNumber())) {
			originalBankProductNumber = null;
		}

		aCarBonusApplicationEO.setDealer(dealerEO);
		aCarBonusApplicationEO.setSalesContractDate(salesContractDate);
		aCarBonusApplicationEO.setOrderNumber(orderNumber);
		aCarBonusApplicationEO.setOrderNumberIndex(0);
		aCarBonusApplicationEO.setLcdvCode(opvDataITO == null ? null : opvDataITO.getLcdvCode());
		aCarBonusApplicationEO.setCustomerContractUsageType(opvDataITO == null ? null : opvDataITO.getCustomerContractUsageType());
		aCarBonusApplicationEO.setCustomerContractCarModelBonus(customerContractCarModelBonusEO);
		aCarBonusApplicationEO.setDiscount(aCarBonusApplicationITO.getDiscount());
		aCarBonusApplicationEO.setBonus(bonus);
		aCarBonusApplicationEO.setEmployeeCertificateNumber(aCarBonusApplicationITO.getEmployeeCertificateNumber());
		aCarBonusApplicationEO.setCarBonusApplicationFinancingType(financingDataOTO.getFinancingType());
		aCarBonusApplicationEO.setBankProductNumber(bankProductNumber);
		aCarBonusApplicationEO.setOriginalBankProductNumber(originalBankProductNumber);
		aCarBonusApplicationEO.setFinancingProvider(financingProviderEO);
		aCarBonusApplicationEO.setCarBonusApplicationExportLog(null);
		aCarBonusApplicationEO.setAdvertisingSubsidyExportRequired(advertisingSubsidyExportRequired);
		aCarBonusApplicationEO.setDeleted(false);
		aCarBonusApplicationEO.setDeletedBy(null);
		aCarBonusApplicationEO.setDeletedAt(null);
	}

	private void validateSalesContractDate(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO, Date aSalesContractDate) {

		if (aSalesContractDate == null) {
			return;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aCustomerEO.getMandant().getMandantId());

		Date maxApplicationSalesContractDate = systemConfigurationEO.getMaxApplicationSalesContractDate();

		if (maxApplicationSalesContractDate != null && aSalesContractDate.after(maxApplicationSalesContractDate)) {

			String dateAndTimeValue = BCsCommonUtils.formatShortDateAndTime(
					maxApplicationSalesContractDate,
					aSessionUser.getCurrentTimeZone(),
					aSessionUser.getCurrentLocale());

			throw BCsExceptionFactory.localizableException(
					BCsLocalizator.getText(
							BCsResourceManagementUtils.createDummyResourceKey(
									"$$car.facade.invalidsalescontractdate|||Bonus applications can be created only for orders created before %s##"),
							dateAndTimeValue),
					BCnMessageType.ERROR);
		}
	}

	/**
	 * Updates the car bonus application special bonus list
	 *
	 * @param aCarBonusApplicationEO the car bonus application EO
	 * @param aCarBonusApplicationITO the source data
	 */
	private void updateCarBonusApplicationSpecialBonusList(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			BCiCarBonusApplicationITO aCarBonusApplicationITO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCustomerContractPeriodEO customerContractPeriodEO = aCarBonusApplicationEO.getCustomerContractCarModelBonus().getCustomerContractPeriod();

		Map<BCcDataId, BCcCarBonusApplicationSpecialBonusEO> carBonusApplicationSpecialBonusMap = aCarBonusApplicationEO.getCarBonusApplicationSpecialBonusCollection()
				.stream().collect(Collectors.toMap(
						e -> e.getCustomerContractConditionSpecialBonus().getCustomerContractConditionSpecialBonusId(),
						e -> e));

		/* Insert the customer contract special bonuses */
		List<BCcDataId> customerContractSpecialBonusList = aCarBonusApplicationITO.getCustomerContractSpecialBonusList();
		for (BCcDataId customerContractConditionSpecialBonusId : customerContractSpecialBonusList) {
			BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO = customerDAO.getCustomerContractConditionSpecialBonus(
					customerContractConditionSpecialBonusId,
					LockMode.NONE);

			BCcCarBonusApplicationSpecialBonusEO carBonusApplicationSpecialBonusEO = carBonusApplicationSpecialBonusMap.remove(
					customerContractConditionSpecialBonusId);
			if (carBonusApplicationSpecialBonusEO == null) {
				carBonusApplicationSpecialBonusEO = new BCcCarBonusApplicationSpecialBonusEO();
			}

			validateCustomerContractConditionSpecialBonus(customerContractPeriodEO, customerContractConditionSpecialBonusEO);

			carBonusApplicationSpecialBonusEO.setCarBonusApplication(aCarBonusApplicationEO);
			carBonusApplicationSpecialBonusEO.setCustomerContractConditionSpecialBonus(customerContractConditionSpecialBonusEO);

			if (carBonusApplicationSpecialBonusEO.getCarBonusApplicationSpecialBonusId() == null) {
				carDAO.insertCarBonusApplicationSpecialBonus(carBonusApplicationSpecialBonusEO);
			}
		}

		for (BCcCarBonusApplicationSpecialBonusEO carBonusApplicationSpecialBonusEO : carBonusApplicationSpecialBonusMap.values()) {
			carDAO.deleteCarBonusApplicationSpecialBonus(carBonusApplicationSpecialBonusEO);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.DELETE_CAR_BONUS_APPLICATION, paramName = CAR_BONUS_APPLICATION_ID_PARAM_NAME)
	public void deleteCarBonusApplication(BCcDataId aCarBonusApplicationId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcCarBonusApplicationEO carBonusApplicationEO = carDAO.getCarBonusApplication(aCarBonusApplicationId, LockMode.PESSIMISTIC_WRITE);

		int orderNumberIndex = carDAO.findNextCarBonusApplicationOrderNumberIndex(
				carBonusApplicationEO.getMandantId(),
				carBonusApplicationEO.getOrderNumber());

		BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);

		carBonusApplicationEO.setOrderNumberIndex(orderNumberIndex);
		carBonusApplicationEO.setDeleted(true);
		carBonusApplicationEO.setDeletedBy(userEO);
		carBonusApplicationEO.setDeletedAt(BCsDateTimeUtils.createCurrentDate());
		carBonusApplicationEO.setExternalCar(null);
		carBonusApplicationEO.setAdvertisingSubsidyExportRequired(false);
		carBonusApplicationEO.setCarBonusApplicationExportLog(null);
		carBonusApplicationEO.setSpecialBonusExportLog(null);

		StringBuilder commentBuilder = new StringBuilder();

		Collection<BCcCarBonusApplicationAdvertisingSubsidyExportEO> carBonusApplicationAdvertisingSubsidyExportCollection = carBonusApplicationEO.getCarBonusApplicationAdvertisingSubsidyExportCollection();
		if (!carBonusApplicationAdvertisingSubsidyExportCollection.isEmpty()) {
			commentBuilder.append("The following advertising subsidy export records were deleted: ");

			List<BCcCarBonusApplicationAdvertisingSubsidyExportEO> carBonusApplicationAdvertisingSubsidyExportList = new ArrayList<>(
					carBonusApplicationAdvertisingSubsidyExportCollection);
			for (BCcCarBonusApplicationAdvertisingSubsidyExportEO carBonusApplicationAdvertisingSubsidyExportEO : carBonusApplicationAdvertisingSubsidyExportList) {
				commentBuilder.append("\n");
				commentBuilder.append(carBonusApplicationAdvertisingSubsidyExportEO.getAdvertisingSubsidy());
				commentBuilder.append(" ");
				commentBuilder.append(carBonusApplicationAdvertisingSubsidyExportEO.getAdvertisingSubsidyType());
				commentBuilder.append(" ");
				commentBuilder.append(carBonusApplicationAdvertisingSubsidyExportEO.getExternalSystemLog().getPerformedAt());

				carDAO.deleteCarBonusApplicationAdvertisingSubsidyExport(carBonusApplicationAdvertisingSubsidyExportEO);
			}

			commentBuilder.append("\n\n");
		}

		Collection<BCcCarBonusApplicationPaymentEO> carBonusApplicationPaymentCollection = carBonusApplicationEO.getCarBonusApplicationPaymentCollection();
		if (!carBonusApplicationPaymentCollection.isEmpty()) {
			commentBuilder.append("The following payment records were deleted: ");

			List<BCcCarBonusApplicationPaymentEO> carBonusApplicationPaymentList = new ArrayList<>(carBonusApplicationPaymentCollection);
			for (BCcCarBonusApplicationPaymentEO carBonusApplicationPaymentEO : carBonusApplicationPaymentList) {
				commentBuilder.append("\n");
				commentBuilder.append(carBonusApplicationPaymentEO.getPaymentNumber());
				commentBuilder.append(" ");
				commentBuilder.append(carBonusApplicationPaymentEO.getAmount());
				commentBuilder.append(" ");
				commentBuilder.append(carBonusApplicationPaymentEO.getPaymentDate());

				carDAO.deleteCarBonusApplicationPayment(carBonusApplicationPaymentEO);
			}
		}

		if (commentBuilder.length() > 0) {
			Date currentDate = BCsDateTimeUtils.createCurrentDate();

			BCcCarBonusApplicationLogEO carBonusApplicationLogEO = new BCcCarBonusApplicationLogEO();
			carBonusApplicationLogEO.setCarBonusApplication(carBonusApplicationEO);
			carBonusApplicationLogEO.setReferenceDate(currentDate);
			carBonusApplicationLogEO.setDescription(commentBuilder.toString());

			carDAO.insertCarBonusApplicationLog(carBonusApplicationLogEO);
		}

		carCoreService.updateCarBonusApplicationState(carBonusApplicationEO.getCarBonusApplicationId());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiCarBonusApplicationValidationResultOTO validateCarBonusApplication(
			BCcDataId aCarBonusApplicationId,
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			String aOrderNumber,
			String aBankProductNumber,
			BCiCarBonusApplicationOpvDataITO aOpvDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiDaoManager daoManager = getDaoManager();

		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		if (aCarBonusApplicationId == null) {
			BCnPermissionLevel permissionLevel = carSecurityResolver.resolveCarBonusApplicationCreationPermissionLevel(
					sessionUser,
					aCustomerId);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new AccessDeniedException("The car bonus application can't be created!");
			}
		}
		else {
			BCnPermissionLevel permissionLevel = carSecurityResolver.resolveCarBonusApplicationModificationPermissionLevel(
					sessionUser,
					aCarBonusApplicationId);
			if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
				throw new AccessDeniedException("The car bonus application can't be modified!");
			}
		}

		/* Data loading */

		String orderNumber = resolveOrderNumber(aOpvDataITO, aOrderNumber);
		if (orderNumber == null) {
			throw new IllegalArgumentException("The order number has to be specified!");
		}

		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		BCcCarBonusApplicationEO carBonusApplicationEO = null;
		if (aCarBonusApplicationId != null) {
			carBonusApplicationEO = carDAO.getCarBonusApplication(aCarBonusApplicationId, LockMode.NONE);
			if (!BCsObjectUtils.objectsEqual(customerEO, carBonusApplicationEO.getCustomer())) {
				throw new IllegalArgumentException("The car bonus application belongs to different customer!");
			}
		}

		BCcExternalCarEO externalCarEO = carDAO.findExternalCar(
				customerEO.getMandantId(),
				null,
				orderNumber,
				null,
				null);

		BCcDealerEO dealerEO;
		if (aDealerId != null) {
			dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);
		}
		else {
			dealerEO = resolveCarBonusApplicationDealer(sessionUser, customerEO);
			if (dealerEO == null && externalCarEO != null) {
				dealerEO = dealerDAO.findDealer(customerEO.getMandantId(), externalCarEO.getDealerNumber());
				if ((dealerEO != null) && (dealerEO.getMainDealer() != null)) {
					dealerEO = dealerEO.getMainDealer();
				}
			}
		}

		/* Data verification */

		boolean success;
		BCiMessageOTO messageOTO;
		BCiKeyValueOTO<String, String> carOrderOTO = null;
		BCiExternalCarInfoOTO externalCarInfoOTO = null;
		BCiCustomerContractCarModelOTO customerContractCarModelOTO = null;
		List<BCiCustomerContractSpecialBonusOTO> availableCustomerContractSpecialBonusList = null;

		try {
			validateCarBonusApplicationDealer(sessionUser, customerEO, dealerEO);

			validateExternalCar(
					sessionUser,
					carBonusApplicationEO,
					orderNumber,
					aOpvDataITO,
					dealerEO,
					externalCarEO);

			if (externalCarEO != null) {
				carOrderOTO = carTOHelper.fillCarOrder(new BCcgdKeyValueOTO<>(), externalCarEO);
				externalCarInfoOTO = carTOHelper.fillExternalCarInfoOTO(new BCcgdExternalCarInfoOTO(), externalCarEO);
			}
			else {
				carOrderOTO = carTOHelper.fillCarOrder(new BCcgdKeyValueOTO<>(), orderNumber);
				externalCarInfoOTO = carTOHelper.fillExternalCarInfoOTO(
						new BCcgdExternalCarInfoOTO(),
						aOpvDataITO.getOrderNumber(),
						aOpvDataITO.getSalesContractDate(),
						aOpvDataITO.getLcdvCode(),
						aOpvDataITO.getCustomerContractUsageType());
			}

			Date salesContractDate = resolveSalesContractDate(aOpvDataITO, externalCarEO);
			BCcCustomerContractPeriodEO customerContractPeriodEO = findCustomerContractPeriod(
					customerEO,
					salesContractDate);

			validateSalesContractDate(sessionUser, customerEO, salesContractDate);

			String customerContractPeriodWarningMessage = validateCustomerContractPeriod(
					customerContractPeriodEO,
					aOpvDataITO,
					externalCarEO);

			String bankProductNumber = BCsCommonUtils.normalizeBankProductNumber(aBankProductNumber);
			String bankProductWarningMessage = validateBankProduct(
					carBonusApplicationEO,
					customerContractPeriodEO,
					aOpvDataITO,
					externalCarEO,
					bankProductNumber);

			availableCustomerContractSpecialBonusList = resolveAvailableCustomerContractSpecialBonusList(
					customerContractPeriodEO,
					carBonusApplicationEO,
					BCnPermissionLevel.ENABLED);

			String lcdvCode = resolveLcdvCode(aOpvDataITO, externalCarEO);
			BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = resolveCustomerContractCarModelBonus(
					customerContractPeriodEO,
					lcdvCode);

			if (customerContractCarModelBonusEO == null) {
				throw BCsExceptionFactory.localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_NOCARMODELFORLCDVCODE),
						BCnMessageType.ERROR);
			}

			String warningMessage = customerContractPeriodWarningMessage;
			if (bankProductWarningMessage != null) {
				if (warningMessage != null) {
					warningMessage = "<br><br>" + bankProductWarningMessage;
				}
				else {
					warningMessage = bankProductWarningMessage;
				}
			}

			success = true;
			if (warningMessage != null) {
				messageOTO = carTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.WARNING, warningMessage);
			}
			else {
				messageOTO = null;
			}

			customerContractCarModelOTO = customerContractTOHelper.fillCustomerContractCarModelOTO(
					new BCcgdCustomerContractCarModelOTO(),
					customerContractCarModelBonusEO);

		}
		catch (BCxLocalizableException ex) {
			success = false;
			messageOTO = carTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.WARNING, ex.getLocalizedMessage());
		}

		BCiCarBonusApplicationValidationResultOTO carBonusApplicationValidationResultOTO = carTOHelper.fillCarBonusApplicationValidationResultOTO(
				new BCcgdCarBonusApplicationValidationResultOTO(),
				success,
				messageOTO,
				dealerEO,
				carOrderOTO,
				externalCarInfoOTO,
				customerContractCarModelOTO,
				availableCustomerContractSpecialBonusList);

		return carBonusApplicationValidationResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BigDecimal calculateCustomerContractCarModelBonus(BCcDataId aCustomerContractCarModelId, BigDecimal aDiscount) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = customerDAO.getCustomerContractCarModelBonus(
				aCustomerContractCarModelId,
				LockMode.NONE);

		BigDecimal bonus = resolveCustomerContractCarModelBonus(customerContractCarModelBonusEO, aDiscount);
		return bonus;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.GENERATE_CAR_BONUS_APPLICATION_REPORT, paramName = CAR_BONUS_APPLICATION_ID_PARAM_NAME)
	public BCcDataId getCarBonusApplicationReport(BCcDataId aCarBonusApplicationId) {
		return createCarBonusApplicationReport(aCarBonusApplicationId, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.GENERATE_CAR_BONUS_APPLICATION_REPORT, paramName = CAR_BONUS_APPLICATION_ID_PARAM_NAME)
	public String getCarBonusApplicationReportAsyncProcess(final BCcDataId aCarBonusApplicationId) {
		String pId = getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> createCarBonusApplicationReport(
				aCarBonusApplicationId,
				aProcessTask));
		return pId;
	}

	/**
	 * Create car bonus application report
	 *
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @param aProcessTask Process task
	 * @return Identifier of the document
	 */
	private BCcDataId createCarBonusApplicationReport(final BCcDataId aCarBonusApplicationId, BCcProcessTask<BCcDataId> aProcessTask) {

		BCcDataId docId = getDataReportExecutor().generateReport(
				carBonusApplicationReportService,
				aProcessTask,
				() -> carTOResolver.resolveCarBonusApplicationReportData(getSessionUser(), aCarBonusApplicationId));

		return docId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<BCcDataId, String>> findCarBonusApplicationDealers(String aSearchPattern) {

		BCiSessionUser sessionUser = getSessionUser();

		List<BCiKeyValueOTO<BCcDataId, String>> dealerList = dealerTOResolver.findDealers(
				sessionUser,
				sessionUser.getCurrentMandant(),
				null,
				null,
				null,
				null,
				true,
				aSearchPattern,
				false);

		return dealerList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCiKeyValueOTO<String, String>> findCarBonusApplicationOrders(
			BCcDataId aCustomerId,
			BCcDataId aDealerId,
			String aSearchPattern) {

		if (StringUtils.isEmpty(aSearchPattern) || aSearchPattern.length() < 3) {
			return Collections.emptyList();
		}

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiDealerDAO dealerDAO = daoManager.getDealerDAO();

		String[] dealerNumbers = null;
		if (aDealerId != null) {
			BCcDealerEO dealerEO = dealerDAO.getDealer(aDealerId, LockMode.NONE);

			List<BCcDealerEO> dealerList = BCsCommonDaoUtils.resolveMainAndSubsidiaryDealerList(dealerEO);
			dealerNumbers = dealerList.stream().map(BCcDealerEO::getDealerNumber).toArray(String[]::new);
		}

		Calendar calendar = Calendar.getInstance();
		BCsDateTimeUtils.clearCalendarTimeFields(calendar);
		calendar.set(Calendar.DATE, 1);
		calendar.set(Calendar.MONTH, 1);
		calendar.set(Calendar.YEAR, 2018);

		List<BCcExternalCarEO> externalCarList = carDAO.getExternalCarList(
				sessionUser.getCurrentMandantId(),
				dealerNumbers,
				calendar.getTime(),
				null,
				true,
				aSearchPattern,
				0,
				50);
		List<BCiKeyValueOTO<String, String>> carOrderList = externalCarList.stream()
				.map(e -> carTOHelper.fillCarOrder(new BCcgdKeyValueOTO<>(), e))
				.collect(Collectors.toList());

		return carOrderList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.UPDATE_CAR_BONUS_APPLICATIONS)
	public void updateCarBonusApplications(BCnMandant aMandant, int aDeletedCarBonusApplicationsMaxMonths) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		Calendar cal = Calendar.getInstance(sessionUser.getCurrentTimeZone(), sessionUser.getCurrentLocale());
		cal.add(Calendar.MONTH, -aDeletedCarBonusApplicationsMaxMonths);
		Date deletedAtEndDate = cal.getTime();

		BCcMandantEO mandantEO = systemDAO.getMandant(aMandant);
		BCcDataId mandantId = mandantEO.getMandantId();

		List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
				mandantId,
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
				deletedAtEndDate);

		for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {

			BCcDataId carBonusApplicationId = carBonusApplicationEO.getCarBonusApplicationId();

			getTransactionalConcurrencyMediator().execute(
					() -> {
						BCcCarBonusApplicationEO deletedCarBonusApplicationEO = carDAO.getCarBonusApplication(
								carBonusApplicationId,
								LockMode.NONE);

						carDAO.deleteCarBonusApplication(deletedCarBonusApplicationEO);
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Car bonus application update job (delete car bonus application which was deleted before 6 motnhs), carBonusApplicationId: "
							+ carBonusApplicationId);
		}

		carBonusApplicationList = carDAO.getCarBonusApplicationList(
				mandantId,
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
				BCnCarBonusApplicationState.INCOMPLETE,
				BCnCarBonusApplicationState.FAULTY);

		for (BCcCarBonusApplicationEO carBonusApplicationEO : carBonusApplicationList) {

			BCcDataId carBonusApplicationId = carBonusApplicationEO.getCarBonusApplicationId();

			getTransactionalConcurrencyMediator().execute(
					() -> {
						carCoreService.normalizeCarBonusApplicationBankProductNumber(carBonusApplicationId);
						carCoreService.updateCarBonusApplicationData(carBonusApplicationId);
					},
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Car bonus application update job (update car bonus application data with state INCOMPLETE or FAULTY), carBonusApplicationId: "
							+ carBonusApplicationId);

		}
	}

	/* Car bonus application advertising subsidy */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO getCarBonusApplicationAdvertisingSubsidyBrowseView(
			BCcDataId aCustomerId,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCiCarBonusApplicationSecurityCondition cbaSecurityCondition = carSecurityResolver.resolveCarBonusApplicationSecurityCondition(
				sessionUser,
				false);

		List<BCiCarBonusApplicationAdvertisingSubsidyItemOTO> carBonusApplicationAdvertisingSubsidyItemList = carDAO.getCarBonusApplicationAdvertisingSubsidyItemList(
				sessionUser.getCurrentMandantId(),
				aCustomerId,
				cbaSecurityCondition.getDealerIds(),
				cbaSecurityCondition.getIsDealerBroker(),
				cbaSecurityCondition.getExcludedCustomerIds(),
				cbaSecurityCondition.getCustomerDealerConditions(),
				cbaSecurityCondition.getCreatedByDealerIds(),
				aDataFilter);

		Long carBonusApplicationAdvertisingSubsidyItemCount = carDAO.getCarBonusApplicationAdvertisingSubsidyItemCount(
				sessionUser.getCurrentMandantId(),
				aCustomerId,
				cbaSecurityCondition.getDealerIds(),
				cbaSecurityCondition.getIsDealerBroker(),
				cbaSecurityCondition.getExcludedCustomerIds(),
				cbaSecurityCondition.getCustomerDealerConditions(),
				cbaSecurityCondition.getCreatedByDealerIds(),
				aDataFilter);

		BCnPermissionLevel carBonusApplicationAdvertisingSubsidyListExportPermissionLevel =
				carSecurityResolver.resolveCarBonusApplicationAdvertisingSubsidyListExportPermissionLevel(sessionUser, aCustomerId);

		BCiCarBonusApplicationAdvertisingSubsidyBrowseViewOTO carBonusApplicationAdvertisingSubsidyBrowseViewOTO = carTOHelper.fillCarBonusApplicationAdvertisingSubsidyBrowseViewOTO(
				new BCcgdCarBonusApplicationAdvertisingSubsidyBrowseViewOTO(),
				carBonusApplicationAdvertisingSubsidyItemList,
				carBonusApplicationAdvertisingSubsidyItemCount,
				carBonusApplicationAdvertisingSubsidyListExportPermissionLevel);

		return carBonusApplicationAdvertisingSubsidyBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiGridConfigurationOTO modifyCarBonusApplicationAdvertisingSubsidyGridConfiguration(
			BCcDataId aCustomerId,
			BCnCarBonusApplicationAdvertisingSubsidyGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel permission;
		if (BCnCarBonusApplicationAdvertisingSubsidyGridViewType.DEFAULT.equals(aViewType)) {
			permission = carSecurityResolver.resolveCarBonusApplicationAdvertisingSubsidyListViewingPermissionLevel(sessionUser, aCustomerId);
		}
		else {
			permission = carSecurityResolver.resolveCarBonusApplicationAdvertisingSubsidyListViewingPermissionLevel(sessionUser, null);
		}

		if (!BCnPermissionLevel.ENABLED.equals(permission)) {
			throw new AccessDeniedException("The car bonus application advertising subsidy list is not accessible for the user!");
		}

		modifyCarBonusApplicationAdvertisingSubsidyFields(sessionUser, aCustomerId, aViewType, aGridConfigurationOTO);

		return aGridConfigurationOTO;
	}

	private void modifyCarBonusApplicationAdvertisingSubsidyFields(
			BCiSessionUser aSessionUser,
			BCcDataId aCustomerId,
			BCnCarBonusApplicationAdvertisingSubsidyGridViewType aGridViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {

		Set<String> excludedFieldNameSet = new HashSet<>();

		BCnPermissionLevel dealerNameColumnDisplayPermissionLevel = carSecurityResolver.resolveDealerNameColumnDisplayPermissionLevel(
				aSessionUser);
		if (!BCnPermissionLevel.ENABLED.equals(dealerNameColumnDisplayPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.DEALER_NAME);
		}

		BCnPermissionLevel dealerNumberColumnDisplayPermissionLevel = carSecurityResolver.resolveDealerNumberColumnDisplayPermissionLevel(
				aSessionUser);
		if (!BCnPermissionLevel.ENABLED.equals(dealerNumberColumnDisplayPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.DEALER_NUMBER);
		}

		BCnPermissionLevel externalCustomerNameColumnDisplayPermissionLevel = carSecurityResolver.resolveExternalCustomerNameColumnDisplayPermissionLevel(
				aSessionUser);
		if (!BCnPermissionLevel.ENABLED.equals(externalCustomerNameColumnDisplayPermissionLevel)) {
			excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.EXTERNAL_CUSTOMER_NAME);
		}

		if (aGridViewType.isCustomerContext()) {
			if (aCustomerId != null) {
				excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.BUSINESS_CUSTOMER_NUMBER);
				excludedFieldNameSet.add(BCcgTOMetadata.CAR_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_ITEM_OTO.CUSTOMER_NAME);
			}
		}

		modifyGridConfiguration(aGridConfigurationOTO, null, excludedFieldNameSet, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.EXPORT_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public String getCarBonusApplicationAdvertisingSubsidyBrowseExportAsyncProcess(BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {

		String pId = this.getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				createCarBonusApplicationAdvertisingSubsidyBrowseExport(aCustomerId, aFilter, aProcessTask));

		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.EXPORT_CAR_BONUS_APPLICATION_ADVERTISING_SUBSIDY_LIST, paramName = CUSTOMER_ID_PARAM_NAME)
	public BCcDataId getCarBonusApplicationAdvertisingSubsidyBrowseExport(BCcDataId aCustomerId, BCiExportDataFilterITO<?> aFilter) {
		return createCarBonusApplicationAdvertisingSubsidyBrowseExport(aCustomerId, aFilter, null);
	}

	/**
	 * Generates the export file for car bonus application list
	 *
	 * @param aFilter filter
	 * @param aProcessTask process task
	 * @return identifier of the generated file
	 */
	private BCcDataId createCarBonusApplicationAdvertisingSubsidyBrowseExport(
			final BCcDataId aCustomerId,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiSessionUser sessionUser = getSessionUser();
		final BCiCarDAO carDAO = getDaoManager().getCarDAO();

		final BCcDataId mandantId = sessionUser.getCurrentMandantId();

		BCiCarBonusApplicationSecurityCondition cbaSecurityCondition = carSecurityResolver.resolveCarBonusApplicationSecurityCondition(
				sessionUser,
				false);

		BCcDataId exportDocId = this.getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return carDAO.getCarBonusApplicationAdvertisingSubsidyItemList(
								mandantId,
								aCustomerId,
								cbaSecurityCondition.getDealerIds(),
								cbaSecurityCondition.getIsDealerBroker(),
								cbaSecurityCondition.getExcludedCustomerIds(),
								cbaSecurityCondition.getCustomerDealerConditions(),
								cbaSecurityCondition.getCreatedByDealerIds(),
								aExportDataFilterITO);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return carDAO.getCarBonusApplicationAdvertisingSubsidyItemCount(
								mandantId,
								aCustomerId,
								cbaSecurityCondition.getDealerIds(),
								cbaSecurityCondition.getIsDealerBroker(),
								cbaSecurityCondition.getExcludedCustomerIds(),
								cbaSecurityCondition.getCustomerDealerConditions(),
								cbaSecurityCondition.getCreatedByDealerIds(),
								aExportDataFilterITO);
					}
				});

		return exportDocId;
	}

	/* External car */

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_EXTERNAL_CAR_LIST)
	public BCiExternalCarBrowseViewOTO getExternalCarBrowseView(BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCiExternalCarItemOTO> externalCarItemList = carDAO.getExternalCarItemList(sessionUser.getCurrentMandantId(), aDataFilter);

		Long externalCarItemCount = carDAO.getExternalCarItemCount(sessionUser.getCurrentMandantId(), aDataFilter);

		BCnPermissionLevel externalCarListExportPermissionLevel = carSecurityResolver.resolveExternalCarListExportPermissionLevel(sessionUser);

		BCiExternalCarBrowseViewOTO externalCarBrowseViewOTO = carTOHelper.fillExternalCarBrowseViewOTO(
				new BCcgdExternalCarBrowseViewOTO(),
				externalCarItemList,
				externalCarItemCount,
				externalCarListExportPermissionLevel);

		return externalCarBrowseViewOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_EXTERNAL_CAR_LIST)
	public BCiGridConfigurationOTO modifyExternalCarGridConfiguration(
			BCnExternalCarGridViewType aViewType,
			BCiGridConfigurationOTO aGridConfigurationOTO) {
		return aGridConfigurationOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.EXPORT_EXTERNAL_CAR_LIST)
	public BCcDataId getExternalCarBrowseExport(BCiExportDataFilterITO<?> aFilter) {
		return createExternalCarBrowseExport(aFilter, null);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.EXPORT_EXTERNAL_CAR_LIST)
	public String getExternalCarBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {

		String pId = this.getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask ->
				createExternalCarBrowseExport(aFilter, aProcessTask));

		return pId;
	}

	/**
	 * Generates the export file for external list
	 *
	 * @param aFilter filter
	 * @param aProcessTask process task
	 * @return identifier of the generated file
	 */
	private BCcDataId createExternalCarBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<BCcDataId> aProcessTask) {

		final BCiSessionUser sessionUser = getSessionUser();
		final BCiCarDAO carDAO = getDaoManager().getCarDAO();

		final BCcDataId mandantId = sessionUser.getCurrentMandantId();

		BCcDataId exportDocId = this.getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {
					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return carDAO.getExternalCarItemList(mandantId, aExportDataFilterITO);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aExportDataFilterITO) {
						return carDAO.getExternalCarItemCount(mandantId, aExportDataFilterITO);
					}
				});

		return exportDocId;
	}


	/* Supportive methods */

	/**
	 * Validates external car
	 *
	 * @param aSessionUser Session user
	 * @param aCarBonusApplicationEO Existing car bonus application
	 * @param aOrderNumber The order number
	 * @param aOpvDataITO The OPV data
	 * @param aDealerEO dealer EO
	 * @param aExternalCarEO external car - leave blank to disable this
	 * 		validation
	 */
	private void validateExternalCar(
			BCiSessionUser aSessionUser,
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			String aOrderNumber,
			BCiCarBonusApplicationOpvDataITO aOpvDataITO,
			BCcDealerEO aDealerEO,
			BCcExternalCarEO aExternalCarEO) {

		if ((aOpvDataITO == null) && (aOrderNumber == null)) {
			throw new IllegalArgumentException("An OPV data or an order number has to be specified!");
		}

		String orderNumber = resolveOrderNumber(aOpvDataITO, aOrderNumber);

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		if (aExternalCarEO != null) {

			/* Validation of the order number */
			if (!BCsObjectUtils.objectsEqual(orderNumber, aExternalCarEO.getOrderNumber())) {
				throw new IllegalArgumentException(
						"The external car is associated with different order number [" + aExternalCarEO.getOrderNumber() + "] (vs. [" + orderNumber
								+ "])");
			}

			/* Validation of the dealer number assignment */
			if (aDealerEO != null && !aExternalCarEO.isIgnoreDealer() && StringUtils.isNotEmpty(aExternalCarEO.getDealerNumber())) {

				boolean success = false;

				List<BCcDealerEO> mainAndSubsidiaryDealerList = BCsCommonDaoUtils.resolveMainAndSubsidiaryDealerList(aDealerEO);
				for (BCcDealerEO dealerEO : mainAndSubsidiaryDealerList) {
					if (BCsCommonUtils.dealerNumbersEqual(dealerEO.getDealerNumber(), aExternalCarEO.getDealerNumber())) {
						success = true;
						break;
					}
				}

				if (!success) {
					String message = BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_CARBELONGSTOANOTHERDEALERGROUP);
					throw BCsExceptionFactory.localizableException(message, BCnMessageType.ERROR);
				}
			}
		}
		else {
			if (aOpvDataITO == null) {
				throw BCsExceptionFactory.localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_NOLCVDCODE),
						BCnMessageType.ERROR);
			}

		}

		List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
				aSessionUser.getCurrentMandantId(),
				null,
				null,
				null,
				orderNumber,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				false,
				null,
				null);

		carBonusApplicationList.remove(aCarBonusApplicationEO);
		if (!carBonusApplicationList.isEmpty()) {
			String message = BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_VINORORDERNUMBERALREADYASSOCIATEDWITHANOTHERCARA);
			throw BCsExceptionFactory.localizableException(message, BCnMessageType.ERROR);
		}
	}

	/**
	 * Validates the customer contract period
	 *
	 * @param aCustomerContractPeriodEO the customer contract period EO
	 * @param aOpvDataITO the OPV data
	 * @param aExternalCarEO the external car
	 * @return the "warning" message or NULL
	 */
	private String validateCustomerContractPeriod(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCiCarBonusApplicationOpvDataITO aOpvDataITO,
			BCcExternalCarEO aExternalCarEO) {

		if ((aExternalCarEO == null) && (aOpvDataITO == null)) {
			throw new IllegalArgumentException("An OPV data or an external car has to be specified!");
		}

		Date salesContractDate = resolveSalesContractDate(aOpvDataITO, aExternalCarEO);
		if (salesContractDate == null) {
			if (aOpvDataITO != null && aOpvDataITO.getSalesContractDate() == null) {
				throw new IllegalArgumentException("The OPV data exists but the sales contract date is empty!");
			}
			else {
				String message = BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_CAREXISTSBUTSALESCONTRACTDATEISEMPTY);
				throw BCsExceptionFactory.localizableException(message, BCnMessageType.ERROR);
			}
		}

		Date currentDate = BCsDateTimeUtils.createCurrentDate();
		if (salesContractDate.after(currentDate)) {
			String message = BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_SALESCONTRACTDATEINFUTURE);
			throw BCsExceptionFactory.localizableException(message, BCnMessageType.ERROR);
		}

		boolean validContract;
		boolean validSalesContractDate;
		boolean validSalesContractDateWarning;
		Integer maxDifferenceBetweenApplicationAndSalesContractDateInDays = 0;

		if (aCustomerContractPeriodEO == null) {
			validContract = false;
			validSalesContractDate = false;
			validSalesContractDateWarning = false;
		}
		else {

			String customerContractUsageType = resolveCustomerContractUsageType(aOpvDataITO, aExternalCarEO);

			if (customerContractUsageType != null) {
				BCcCustomerContractEO customerContractEO = aCustomerContractPeriodEO.getCustomerContract();
				BCcCustomerContractHistoryEO customerContractHistoryEO = customerContractEO.getLastCustomerContractHistory();

				if (!StringUtils.equalsIgnoreCase(
						customerContractUsageType,
						customerContractHistoryEO.getContractUsageType())) {
					throw BCsExceptionFactory.localizableException(
							BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_INVALIDUSAGETYPE),
							BCnMessageType.ERROR);
				}
			}

			if ((salesContractDate.before(aCustomerContractPeriodEO.getValidSince()))
					|| (salesContractDate.after(aCustomerContractPeriodEO.getValidUntil()))) {
				validContract = false;
				validSalesContractDate = false;
				validSalesContractDateWarning = false;
			}
			else {

				BCcCustomerContractEO customerContractEO = aCustomerContractPeriodEO.getCustomerContract();
				BCcCustomerEO customerEO = customerContractEO.getCustomer();

				BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

				BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(customerEO.getMandantId());
				Integer usageOfExpiredCustomerContractInDays = systemConfigurationEO.getUsageOfExpiredCustomerContractInDays();
				maxDifferenceBetweenApplicationAndSalesContractDateInDays = systemConfigurationEO.getMaxDifferenceBetweenApplicationAndSalesContractDateInDays();

				long usageOfExpiredCustomerContractInMillis = usageOfExpiredCustomerContractInDays * BCsDateTimeUtils.MILLISECONDS_PER_DAY;
				long maxDifferenceBetweenApplicationAndSalesContractDateInMillis = maxDifferenceBetweenApplicationAndSalesContractDateInDays
						* BCsDateTimeUtils.MILLISECONDS_PER_DAY;

				Long millis = BCsDateTimeUtils.dateDifference(currentDate, customerContractEO.getValidUntil());
				if (millis > usageOfExpiredCustomerContractInMillis) {
					throw BCsExceptionFactory.localizableException(
							BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_EXPIREDCUSTOMERCONTRACT),
							BCnMessageType.ERROR);
				}
				else {
					validContract = true;
				}

				millis = BCsDateTimeUtils.dateDifference(currentDate, salesContractDate);
				if (millis > maxDifferenceBetweenApplicationAndSalesContractDateInMillis) {
					validSalesContractDate = false;
				}
				else {
					validSalesContractDate = true;
				}
				validSalesContractDateWarning = systemConfigurationEO.isMaxDifferenceBetweenApplicationAndSalesContractDateWarning();
			}
		}

		if (!validContract) {
			String message = BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_SALESCONTRACTDATEINFUTURE1);
			throw BCsExceptionFactory.localizableException(message, BCnMessageType.ERROR);
		}

		if (!validSalesContractDate) {
			String message = BCsLocalizator.getText(
					BCrgPSAFSBundle.CAR_FACADE_TOOOLDSALESCONTRACTDATE,
					maxDifferenceBetweenApplicationAndSalesContractDateInDays);
			if (validSalesContractDateWarning) {
				return message;
			}
			throw BCsExceptionFactory.localizableException(message, BCnMessageType.ERROR);
		}

		return null;
	}

	/**
	 * Validates the car bonus application dealer
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerEO the customer EO
	 * @param aDealerEO the dealer EO
	 */
	private void validateCarBonusApplicationDealer(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO, BCcDealerEO aDealerEO) {

		BCcDealerEO resolvedDealerEO = resolveCarBonusApplicationDealer(aSessionUser, aCustomerEO);
		BCnPermissionLevel dealerModificationPermissionLevel = resolveCarBonusApplicationDealerModificationPermissionLevel(
				aSessionUser,
				aCustomerEO,
				BCnPermissionLevel.ENABLED);

		if (!BCnPermissionLevel.ENABLED.equals(dealerModificationPermissionLevel) && !BCsObjectUtils.objectsEqual(
				aDealerEO,
				resolvedDealerEO)) {
			throw new IllegalArgumentException("The car bonus application dealer cannot be modified for user [" + aSessionUser.getUserId()
					+ "] and customer [" + aCustomerEO.getCustomerId() + "]!");
		}
	}

	/**
	 * Validates the customer contract car model bonus
	 *
	 * @param aCustomerContractPeriodEO Customer contract period
	 * @param aCustomerContractCarModelBonusEO Customer contract car model bonus
	 * @param aOpvDataITO the OPV data
	 * @param aExternalCarEO the external car
	 */
	private void validateCustomerContractCarModelBonus(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BCiCarBonusApplicationOpvDataITO aOpvDataITO,
			BCcExternalCarEO aExternalCarEO) {

		if (!BCsObjectUtils.objectsEqual(aCustomerContractCarModelBonusEO.getCustomerContractPeriod(), aCustomerContractPeriodEO)) {
			throw new IllegalArgumentException("Invalid customer contract car model bonus ["
					+ aCustomerContractCarModelBonusEO.getCustomerContractCarModelBonusId() + "]!");
		}

		String lcdvCode = resolveLcdvCode(aOpvDataITO, aExternalCarEO);
		if (lcdvCode == null) {
			throw new IllegalArgumentException("The sales contract date has to be specified!");
		}

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = resolveCustomerContractCarModelBonus(
				aCustomerContractPeriodEO,
				lcdvCode);

		if (!BCsObjectUtils.objectsEqual(customerContractCarModelBonusEO, aCustomerContractCarModelBonusEO)) {

			String carModelName;
			if (customerContractCarModelBonusEO == null) {
				carModelName = "unknown";
			}
			else {
				BCcCarModelEO carModelEO = customerContractCarModelBonusEO.getCustomerContractConditionCarModel().getCarModel();
				carModelName = carModelEO.getCarModelName();
			}

			throw new IllegalArgumentException(
					"Invalid car model [" + carModelName + "] for given lcdv code [" + lcdvCode + "]!");
		}
	}

	/**
	 * Validates the financing data
	 *
	 * @param aCarBonusApplicationFinancingDataITO the car bonus application financing data
	 * @param aFinancingProviderEO the financing provider
	 * @param aCarBonusApplicationEO the car bonus application
	 */
	private void validateFinancingData(
			BCiSessionUser aSessionUser,
			BCiCarBonusApplicationFinancingDataITO aCarBonusApplicationFinancingDataITO,
			BCcFinancingProviderEO aFinancingProviderEO,
			BCcCarBonusApplicationEO aCarBonusApplicationEO) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCnCarBonusApplicationFinancingType financingType = aCarBonusApplicationFinancingDataITO.getFinancingType();
		String bankProductNumber = BCsCommonUtils.normalizeBankProductNumber(aCarBonusApplicationFinancingDataITO.getBankProductNumber());
		BCcDataId financingProviderId = aCarBonusApplicationFinancingDataITO.getFinancingProviderId();

		if (BCnCarBonusApplicationFinancingType.NONE.equals(aCarBonusApplicationEO.getCarBonusApplicationFinancingType())
				&& !BCnCarBonusApplicationFinancingType.NONE.equals(financingType)) {
			throw new IllegalArgumentException(
					"The NONE financing type cant be changed to [" + financingType + "]");
		}

		if (BCnCarBonusApplicationFinancingType.NONE.equals(financingType)) {
			if (aCarBonusApplicationEO.getCarBonusApplicationId() == null) {
				throw new IllegalArgumentException("Financing type cant be used for new car bonus application!");
			}
			if (bankProductNumber != null) {
				throw new IllegalArgumentException("Bank product number must be null!");
			}
			if (financingProviderId != null) {
				throw new IllegalArgumentException("Financing provider must be null!");
			}
		}
		else if (BCnCarBonusApplicationFinancingType.BANK_PRODUCT.equals(financingType)) {
			if (bankProductNumber == null) {
				throw new IllegalArgumentException("Bank product number cant be null!");
			}
			if (financingProviderId != null) {
				throw new IllegalArgumentException("Financing provider must be null!");
			}
		}
		else if (BCnCarBonusApplicationFinancingType.FINANCING_PROVIDER.equals(financingType)) {
			if (bankProductNumber != null) {
				throw new IllegalArgumentException("Bank product number must be null!");
			}
			if (financingProviderId == null) {
				throw new IllegalArgumentException("Financing provider cant be null!");
			}
		}
		else if (BCnCarBonusApplicationFinancingType.OTHER.equals(financingType)) {
			if (bankProductNumber != null) {
				throw new IllegalArgumentException("Bank product number must be null!");
			}
			if (financingProviderId != null) {
				throw new IllegalArgumentException("Financing provider must be null!");
			}
		}
		else {
			throw new IllegalArgumentException("Unknown financing type [" + financingType + "]!");
		}

		if (!BCsObjectUtils.objectsEqual(
				aFinancingProviderEO != null ? aFinancingProviderEO.getFinancingProviderId() : null,
				financingProviderId,
				true)) {
			throw new IllegalArgumentException("Invalid financing provider!");
		}

		if (aFinancingProviderEO != null
				&& !BCnFinancingProviderContext.CAR_BONUS_APPLICATION.equals(aFinancingProviderEO.getFinancingProviderContext())) {
			throw new IllegalArgumentException("Invalid financing provider context!");
		}

		if (BCnCarBonusApplicationFinancingType.BANK_PRODUCT.equals(financingType)) {

			List<BCcCarBonusApplicationEO> carBonusApplicationList = carDAO.getCarBonusApplicationList(
					aSessionUser.getCurrentMandantId(),
					null,
					null,
					null,
					null,
					bankProductNumber,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					false,
					null,
					null);
			carBonusApplicationList.remove(aCarBonusApplicationEO);
			if (!carBonusApplicationList.isEmpty()) {
				throw BCsExceptionFactory.localizableException(
						BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_BANKPRODUCTALREADYUSED, bankProductNumber),
						BCnMessageType.ERROR);
			}

		}

	}

	private String validateBankProduct(
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCiCarBonusApplicationOpvDataITO aOpvDataITO,
			BCcExternalCarEO aExternalCarEO,
			String aBankProductNumber) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcDataId carBonusApplicationId = aCarBonusApplicationEO == null ? null : aCarBonusApplicationEO.getCarBonusApplicationId();

		String vin = aExternalCarEO == null ? null : aExternalCarEO.getVin();
		String customerContractUsageType = resolveCustomerContractUsageType(aOpvDataITO, aExternalCarEO);
		if (customerContractUsageType == null) {
			customerContractUsageType = aCustomerContractPeriodEO.getCustomerContract().getLastCustomerContractHistory().getContractUsageType();
		}

		if (vin != null) {
			List<BCcExternalBankProductEO> externalBankProductList = systemDAO.getExternalBankProductList(vin, false, null);
			for (BCcExternalBankProductEO externalBankProductEO : externalBankProductList) {
				boolean valid = carCoreService.validateCarBonusApplicationBankProduct(
						carBonusApplicationId,
						externalBankProductEO.getExternalBankProductId(),
						customerContractUsageType,
						false);
				if (!valid) {
					throw BCsExceptionFactory.localizableException(
							BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_INVALIDBANKPRODUCT),
							BCnMessageType.ERROR);
				}
			}
		}

		if (aBankProductNumber != null) {

			boolean found;

			BCcExternalBankProductEO externalBankProductEO = systemDAO.findExternalBankProduct(aBankProductNumber, false);
			if (externalBankProductEO == null) {
				found = false;
			}
			else {
				if (externalBankProductEO.getVin() != null) {

					if (vin != null) {
						found = BCsObjectUtils.objectsEqual(vin, externalBankProductEO.getVin());
					}
					else {
						BCiCarDAO carDAO = daoManager.getCarDAO();

						BCcCarBonusApplicationBankProductEO carBonusApplicationBankProductEO = carDAO.findCarBonusApplicationBankProduct(
								externalBankProductEO.getExternalBankProductId());

						if (carBonusApplicationBankProductEO != null) {
							BCcCarBonusApplicationEO otherCarBonusApplicationEO = carBonusApplicationBankProductEO.getCarBonusApplication();

							found = BCsObjectUtils.objectsEqual(aCarBonusApplicationEO, otherCarBonusApplicationEO);
						}
						else {
							found = true;
						}
					}
				}
				else {
					found = true;
				}

				if (found) {
					boolean valid = carCoreService.validateCarBonusApplicationBankProduct(
							carBonusApplicationId,
							externalBankProductEO.getExternalBankProductId(),
							customerContractUsageType,
							false);
					if (!valid) {
						throw BCsExceptionFactory.localizableException(
								BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_INVALIDBANKPRODUCT),
								BCnMessageType.ERROR);
					}
				}
			}

			if (!found) {
				return BCsLocalizator.getText(BCrgPSAFSBundle.CAR_FACADE_UNKNOWNBANKPRODUCT);
			}
		}

		return null;
	}

	/**
	 * Validates the customer contract car model bonus
	 *
	 * @param aCustomerContractPeriodEO Customer contract period
	 * @param aCustomerContractConditionSpecialBonusEO Customer contract condition special bonus
	 */
	private void validateCustomerContractConditionSpecialBonus(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCcCustomerContractConditionSpecialBonusEO aCustomerContractConditionSpecialBonusEO) {

		BCcCustomerContractConditionEO customerContractConditionEO = aCustomerContractPeriodEO.getCustomerContractCondition();
		List<BCcCustomerContractConditionSpecialBonusEO> customerContractConditionSpecialBonusList = customerContractConditionEO.getCustomerContractConditionSpecialBonusCollection();

		Map<BCcCustomerContractConditionSpecialBonusEO, BCcCustomerContractSpecialBonusEO> customerContractSpecialBonusMap = resolveCustomerContractSpecialBonusMap(
				aCustomerContractPeriodEO);

		for (BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO : customerContractConditionSpecialBonusList) {
			BCcCustomerContractSpecialBonusEO customerContractSpecialBonusEO = customerContractSpecialBonusMap.remove(
					customerContractConditionSpecialBonusEO);
			boolean available = customerContractSpecialBonusEO == null ? customerContractConditionSpecialBonusEO.isAvailable()
					: customerContractSpecialBonusEO.isAvailable();

			if (customerContractConditionSpecialBonusEO.isApplicable() && available
					&& BCsObjectUtils.objectsEqual(customerContractConditionSpecialBonusEO, aCustomerContractConditionSpecialBonusEO)) {
				return;
			}
		}

		throw new IllegalArgumentException("Invalid customer contract condition special bonus ["
				+ aCustomerContractConditionSpecialBonusEO.getCustomerContractConditionSpecialBonusId() + "]!");
	}

	/**
	 * Resolves the order number
	 *
	 * @param aOpvDataITO the OPV data
	 * @param aOrderNumber the order number
	 * @return the order number
	 */
	private String resolveOrderNumber(BCiCarBonusApplicationOpvDataITO aOpvDataITO, String aOrderNumber) {

		if (aOrderNumber != null && aOpvDataITO != null) {
			if (!StringUtils.equalsIgnoreCase(aOrderNumber, aOpvDataITO.getOrderNumber())) {
				throw new IllegalArgumentException("The OPV order number and the selected order number have to be the same!");
			}
		}

		if (aOpvDataITO != null) {
			return aOpvDataITO.getOrderNumber();
		}

		return aOrderNumber;
	}

	/**
	 * Resolves the sales contract date
	 *
	 * @param aOpvDataITO the OPV data
	 * @param aExternalCarEO the external car
	 * @return the sales contract date
	 */
	private Date resolveSalesContractDate(BCiCarBonusApplicationOpvDataITO aOpvDataITO, BCcExternalCarEO aExternalCarEO) {

		if (aExternalCarEO != null) {
			return aExternalCarEO.getSalesContractDate();
		}

		if (aOpvDataITO != null) {
			return aOpvDataITO.getSalesContractDate();
		}

		return null;
	}

	/**
	 * Resolves the LCDV code
	 *
	 * @param aOpvDataITO the OPV data
	 * @param aExternalCarEO the external car
	 * @return the LCDV code
	 */
	private String resolveLcdvCode(BCiCarBonusApplicationOpvDataITO aOpvDataITO, BCcExternalCarEO aExternalCarEO) {
		if (aExternalCarEO != null) {
			return aExternalCarEO.getLcdvCode();
		}

		if (aOpvDataITO != null) {
			return aOpvDataITO.getLcdvCode();
		}

		return null;
	}

	/**
	 * Resolves the customer contract usage type
	 *
	 * @param aOpvDataITO the OPV data
	 * @param aExternalCarEO the external car EO
	 * @return the customer contract usage type
	 */
	private String resolveCustomerContractUsageType(BCiCarBonusApplicationOpvDataITO aOpvDataITO, BCcExternalCarEO aExternalCarEO) {

		if (aExternalCarEO != null) {
			return BCsCommonDaoUtils.resolveCustomerContractUsageType(aExternalCarEO);
		}

		if (aOpvDataITO != null) {
			return aOpvDataITO.getCustomerContractUsageType();
		}

		return null;
	}

	/**
	 * Finds customer contract period for the customer and sales contract date
	 *
	 * @param aCustomerEO Customer EO
	 * @param aSalesContractDate Sales contract date
	 * @return Customer contract period or <code>null</code>
	 */
	private BCcCustomerContractPeriodEO findCustomerContractPeriod(BCcCustomerEO aCustomerEO, Date aSalesContractDate) {

		if (aSalesContractDate == null) {
			return null;
		}

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		BCcCustomerEO customerEO = aCustomerEO.getMasterCustomer() != null ? aCustomerEO.getMasterCustomer() : aCustomerEO;

		BCcCustomerContractPeriodEO customerContractPeriodEO = customerDAO.findCustomerContractPeriod(
				customerEO.getCustomerId(),
				null,
				aSalesContractDate,
				new BCnCustomerContractState[] {
						BCnCustomerContractState.ACTIVE, BCnCustomerContractState.EXPIRED
				});

		return customerContractPeriodEO;
	}

	/**
	 * Resolves customer contract car model bonus
	 *
	 * @param aCustomerContractCarModelBonusEO Customer contract car model bonus
	 * @param aDiscount Discount
	 * @return customer contract car model bonus
	 */
	private BigDecimal resolveCustomerContractCarModelBonus(
			BCcCustomerContractCarModelBonusEO aCustomerContractCarModelBonusEO,
			BigDecimal aDiscount) {
		if (aDiscount == null) {
			throw new IllegalArgumentException("The discount is not specified!");
		}
		if (aDiscount.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalArgumentException("Invalid discount " + aDiscount + "!");
		}

		BCiCustomerContractBonusTypeTOResolver customerContractBonusTypeTOResolver = BCcCustomerContractBonusTypeTOResolver.getResolver(
				aCustomerContractCarModelBonusEO.getCustomerContractConditionCarModel());
		return customerContractBonusTypeTOResolver.resolveCustomerContractCarModelBonus(aCustomerContractCarModelBonusEO, aDiscount);
	}

	private BCcDealerEO resolveCarBonusApplicationDealer(BCiSessionUser aSessionUser, BCcCustomerEO aCustomerEO) {

		BCcDealerEO dealerEO = null;

		if (aSessionUser.getCurrentUserRole().isDealerUserRole()) {
			dealerEO = getDaoManager().getDealerDAO().getDealer(aSessionUser.getCurrentDealerId(), LockMode.NONE);
		}
		else if (!aCustomerEO.getDealer().isMandantDealer()) {
			dealerEO = aCustomerEO.getDealer();
		}

		if (dealerEO != null) {
			BCcDealerEO mainDealerEO = dealerEO.getMainDealer();
			if (mainDealerEO != null) {
				dealerEO = mainDealerEO;
			}
		}

		return dealerEO;
	}

	/**
	 * Resolves the car bonus application dealer modification permission level
	 *
	 * @param aSessionUser the session user
	 * @param aCustomerEO the customer EO
	 * @param aCarBonusApplicationModificationPermissionLevel the modification permission level
	 * @return the permission level
	 */
	private BCnPermissionLevel resolveCarBonusApplicationDealerModificationPermissionLevel(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO,
			BCnPermissionLevel aCarBonusApplicationModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aCarBonusApplicationModificationPermissionLevel)) {
			return BCnPermissionLevel.DISABLED;
		}

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();
		if (currentUserRole.isDealerUserRole()) {
			return BCnPermissionLevel.DISABLED;
		}

		BCcDealerEO dealerEO = aCustomerEO.getDealer();
		if (!dealerEO.isMandantDealer()) {
			return BCnPermissionLevel.DISABLED;
		}

		return BCnPermissionLevel.ENABLED;
	}

	private BCnPermissionLevel resolveViewExternalBankProductListPermissionLevel(BCiSessionUser aSessionUser) {

		BCnUserRole currentUserRole = aSessionUser.getCurrentUserRole();

		if (!BCnUserRole.SUPERVISOR.equals(currentUserRole) && !BCnUserRole.BACK_OFFICE.equals(currentUserRole)) {
			return BCnPermissionLevel.HIDDEN;
		}

		return BCnPermissionLevel.ENABLED;
	}

	private BCcCustomerContractCarModelBonusEO resolveCustomerContractCarModelBonus(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			String aLcdvCode) {

		if (aCustomerContractPeriodEO == null || aLcdvCode == null) {
			return null;
		}

		Map<BCcDataId, BCcCustomerContractCarModelBonusEO> customerContractCarModelBonusMap = aCustomerContractPeriodEO.getCustomerContractCarModelBonusCollection().stream()
				.filter(e -> e.getDiscount() != null)
				.collect(Collectors.toMap(e -> e.getCustomerContractConditionCarModel().getCarModel().getCarModelId(), e -> e));

		BCcDataId carModelId = carCoreService.resolveCarModel(customerContractCarModelBonusMap.keySet(), aLcdvCode);
		if (carModelId == null) {
			return null;
		}

		BCcCustomerContractCarModelBonusEO customerContractCarModelBonusEO = customerContractCarModelBonusMap.get(carModelId);
		return customerContractCarModelBonusEO;
	}

	private List<BCiExternalBankProductOTO> resolveExternalBankProductList(Collection<BCcCarBonusApplicationBankProductEO> aCarBonusApplicationBankProductCollection) {

		List<BCiExternalBankProductOTO> externalBankProductList;
		if (aCarBonusApplicationBankProductCollection != null && !aCarBonusApplicationBankProductCollection.isEmpty()) {

			externalBankProductList = aCarBonusApplicationBankProductCollection.stream()
					.map((Function<BCcCarBonusApplicationBankProductEO, BCiExternalBankProductOTO>)
							aCarBonusApplicationExternalBankProductEO -> systemTOHelper.fillExternalBankProductOTO(
									new BCcgdExternalBankProductOTO(),
									aCarBonusApplicationExternalBankProductEO.getExternalBankProduct()))
					.collect(Collectors.toList());
		}
		else {
			externalBankProductList = Collections.emptyList();
		}

		return externalBankProductList;
	}

	/**
	 * Resolves the list of available customer contract special bonuses
	 *
	 * @param aCustomerContractPeriodEO the customer contract period
	 * @param aCarBonusApplicationEO the car bonus application
	 * @param aCustomerContractSpecialBonusModificationPermissionLevel the permission level
	 * @return the list of available customer contract special bonuses
	 */
	private List<BCiCustomerContractSpecialBonusOTO> resolveAvailableCustomerContractSpecialBonusList(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO,
			BCcCarBonusApplicationEO aCarBonusApplicationEO,
			BCnPermissionLevel aCustomerContractSpecialBonusModificationPermissionLevel) {

		if (aCustomerContractPeriodEO == null) {
			return Collections.emptyList();
		}

		Set<BCcDataId> usedCustomerContractConditionSpecialBonusIdSet = new HashSet<>();
		if (aCarBonusApplicationEO != null) {
			Collection<BCcCarBonusApplicationSpecialBonusEO> carBonusApplicationSpecialBonusCollection = aCarBonusApplicationEO.getCarBonusApplicationSpecialBonusCollection();

			for (BCcCarBonusApplicationSpecialBonusEO carBonusApplicationSpecialBonusEO : carBonusApplicationSpecialBonusCollection) {
				BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO = carBonusApplicationSpecialBonusEO.getCustomerContractConditionSpecialBonus();
				usedCustomerContractConditionSpecialBonusIdSet.add(customerContractConditionSpecialBonusEO.getCustomerContractConditionSpecialBonusId());
			}
		}

		BCcCustomerContractConditionEO customerContractConditionEO = aCustomerContractPeriodEO.getCustomerContractCondition();
		List<BCcCustomerContractConditionSpecialBonusEO> customerContractConditionSpecialBonusCollection = customerContractConditionEO.getCustomerContractConditionSpecialBonusCollection();

		Map<BCcCustomerContractConditionSpecialBonusEO, BCcCustomerContractSpecialBonusEO> customerContractSpecialBonusMap = resolveCustomerContractSpecialBonusMap(
				aCustomerContractPeriodEO);

		List<BCiCustomerContractSpecialBonusOTO> customerContractSpecialBonusList = new ArrayList<>(
				customerContractConditionSpecialBonusCollection.size());
		for (BCcCustomerContractConditionSpecialBonusEO customerContractConditionSpecialBonusEO : customerContractConditionSpecialBonusCollection) {
			if (!customerContractConditionSpecialBonusEO.isApplicable()) {
				continue;
			}

			BCcCustomerContractSpecialBonusEO customerContractSpecialBonusEO = customerContractSpecialBonusMap.remove(
					customerContractConditionSpecialBonusEO);
			boolean available = customerContractSpecialBonusEO == null ? customerContractConditionSpecialBonusEO.isAvailable()
					: customerContractSpecialBonusEO.isAvailable();

			if (available) {
				boolean used = usedCustomerContractConditionSpecialBonusIdSet.contains(customerContractConditionSpecialBonusEO.getCustomerContractConditionSpecialBonusId());

				BCiCustomerContractSpecialBonusOTO customerContractSpecialBonusOTO = customerContractTOHelper.fillCustomerContractSpecialBonusOTO(
						new BCcgdCustomerContractSpecialBonusOTO(),
						customerContractConditionSpecialBonusEO,
						used,
						aCustomerContractSpecialBonusModificationPermissionLevel);
				customerContractSpecialBonusList.add(customerContractSpecialBonusOTO);
			}
		}

		return customerContractSpecialBonusList;
	}

	/**
	 * Resolves the customer contract special bonus map
	 *
	 * @param aCustomerContractPeriodEO the customer contract period EO
	 * @return the customer contract special bonus map
	 */
	private Map<BCcCustomerContractConditionSpecialBonusEO, BCcCustomerContractSpecialBonusEO> resolveCustomerContractSpecialBonusMap(
			BCcCustomerContractPeriodEO aCustomerContractPeriodEO) {

		Collection<BCcCustomerContractSpecialBonusEO> customerContractSpecialBonusCollection = aCustomerContractPeriodEO.getCustomerContractSpecialBonusCollection();
		Map<BCcCustomerContractConditionSpecialBonusEO, BCcCustomerContractSpecialBonusEO> customerContractSpecialBonusMap = new HashMap<>(
				customerContractSpecialBonusCollection.size());
		for (BCcCustomerContractSpecialBonusEO customerContractSpecialBonusEO : customerContractSpecialBonusCollection) {
			customerContractSpecialBonusMap.put(
					customerContractSpecialBonusEO.getCustomerContractConditionSpecialBonus(),
					customerContractSpecialBonusEO);
		}

		return customerContractSpecialBonusMap;
	}

}
