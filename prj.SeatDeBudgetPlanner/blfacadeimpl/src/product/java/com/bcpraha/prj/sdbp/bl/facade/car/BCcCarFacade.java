package com.bcpraha.prj.sdbp.bl.facade.car;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.hibernate.type.BCcEntityIndependentDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCcProgressHolder;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.export.BCiExportDataCommand;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonUtils;
import com.bcpraha.prj.sdbp.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarFilterType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarSelectionDocumentType;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarValueType;
import com.bcpraha.prj.sdbp.bl.common.grid.BCnCarGridViewType;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDefinitionType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCondition;
import com.bcpraha.prj.sdbp.bl.common.to.car.BCiCarItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.core.admin.BCiAdminSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarCoreService.BCiCalculatedCarDateFormula;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarCoreService.BCiCalculatedCarDateFormulaStep;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarCoreService.BCiCalculatedCarDateFormulas;
import com.bcpraha.prj.sdbp.bl.core.car.BCiCarSecurityResolver;
import com.bcpraha.prj.sdbp.bl.core.common.BCiGeneralCarBrandSecurityCondition;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.planning.volume.BCiVolumePlanningCoreService;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.sdbp.bl.core.system.BCnTransactionContext;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCiPlanningParameterCondition;
import com.bcpraha.prj.sdbp.bl.facade.admin.planning.BCiPlanningParameterTOResolver;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdBulkModifyCarDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdCalculatedValueDescriptorOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdCalculationFormulaStepOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdCarBasicDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdCarBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdCarDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdCarOrderDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCcgdCarPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiBulkModifyCarDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCalculatedValueDescriptorOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCalculationFormulaStepOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarBasicDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarBrowseViewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarDetailOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarFilterITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarOrderDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarPlanningDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiCarSelectionResultOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiChangedCarDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCiChangedCarPlanningDataITO;
import com.bcpraha.prj.sdbp.bl.facade.to.car.BCigdBulkModifyCarDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCcgdValueHistoryOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiDateValueHistoryITO;
import com.bcpraha.prj.sdbp.bl.facade.to.common.BCiValueHistoryOTO;
import com.bcpraha.prj.sdbp.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.parameter.BCiPlanningParameterDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarValueHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcTransshipPointEO;

/**
 * <p>
 * Title: {@link BCcCarFacade}
 * </p>
 * <p>
 * Description: Car Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 07.06.2021 9:49
 */
@Service
public class BCcCarFacade extends BCcCommonFacade implements BCiCarFacade {

	private static final String CAR_ID_PARAM_NAME = "aCarId";

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCcCarTOHelper carTOHelper;

	@Autowired
	private BCiCarTOResolver carTOResolver;

	@Autowired
	private BCiPlanningParameterTOResolver planningParameterTOResolver;

	@Autowired
	private BCiCarSecurityResolver carSecurityResolver;

	@Autowired
	private BCiAdminSecurityResolver adminSecurityResolver;

	@Autowired
	private BCiVolumePlanningCoreService volumePlanningCoreService;

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public BCiCarBrowseViewOTO getCarBrowseView(
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO,
			BCiDataFilterITO<?> aDataFilter) {

		BCiSessionUser sessionUser = getSessionUser();
		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		validateCarTransaction(sessionUser, aTransactionId, aCarFilterITO, false);

		BCiPotentialVolumePlanCondition potentialVolumePlanCondition = resolvePotentialVolumePlanCondition(sessionUser, aCarFilterITO);
		BCiPlanningParameterCondition planningParameterCondition = resolvePlanningParameterCondition(aCarFilterITO);

		List<BCiCarItemOTO> carItemList = carDAO.getCarItemList(
				aTransactionId,
				planningParameterCondition.getTransportPlanningParameterId(),
				planningParameterCondition.getStockPlanningParameterId(),
				planningParameterCondition.getCorrectionPlanningParameterId(),
				potentialVolumePlanCondition,
				aDataFilter);
		Long count = carDAO.getCarItemCount(
				aTransactionId,
				planningParameterCondition.getTransportPlanningParameterId(),
				planningParameterCondition.getStockPlanningParameterId(),
				planningParameterCondition.getCorrectionPlanningParameterId(),
				potentialVolumePlanCondition, aDataFilter);

		BCnPermissionLevel carListExportPermissionLevel = carSecurityResolver.resolveCarListExportPermissionLevel(sessionUser);
		BCnPermissionLevel carDataBulkModificationPermissionLevel = carSecurityResolver.resolveCarDataBulkModificationPermissionLevel(
				sessionUser);

		BCiCarBrowseViewOTO carBrowseViewOTO = carTOHelper.fillCarBrowseViewOTO(
				new BCcgdCarBrowseViewOTO(),
				carItemList,
				count,
				carListExportPermissionLevel,
				carDataBulkModificationPermissionLevel);

		return carBrowseViewOTO;
	}

	private BCiPotentialVolumePlanCondition resolvePotentialVolumePlanCondition(BCiSessionUser aSessionUser, BCiCarFilterITO aCarFilterITO) {
		if (aCarFilterITO == null) {
			return null;
		}
		BCnCarFilterType filterType = aCarFilterITO.getFilterType();
		if (!filterType.isPotentialVolumePlanRelated()) {
			return null;
		}

		BCiPotentialVolumePlanCondition potentialVolumePlanCondition = volumePlanningCoreService.createPotentialVolumePlanCondition(
				aSessionUser,
				filterType,
				aCarFilterITO.getPotentialVolumePlanId(),
				aCarFilterITO.getPotentialVolumePlanningSectionIdList(),
				aCarFilterITO.getCarBrand(),
				aCarFilterITO.getCarModelId());
		return potentialVolumePlanCondition;
	}

	private BCiPlanningParameterCondition resolvePlanningParameterCondition(BCiCarFilterITO aCarFilterITO) {

		BCiPlanningParameterCondition planningParameterCondition = planningParameterTOResolver.createPlanningParameterCondition(
				aCarFilterITO != null ? aCarFilterITO.getPlanningParameterDefinitionType() : null,
				aCarFilterITO != null ? aCarFilterITO.getPlanningParameterId() : null);

		return planningParameterCondition;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public BCiGridConfigurationOTO modifyCarGridConfiguration(BCnCarGridViewType aViewType, BCiGridConfigurationOTO aGridConfiguration) {
		modifyCarFilter(getSessionUser(), aViewType, aGridConfiguration.getSimpleCriteria());
		return aGridConfiguration;
	}

	private void modifyCarFilter(BCiSessionUser aSessionUser, BCnCarGridViewType aViewType, BCiAbstractFilterNode aGridFilter) {
		if (BCnCarGridViewType.DEFAULT.equals(aViewType)) {
			return;
		}

		if (BCnCarGridViewType.SELECTION.equals(aViewType)) {
			BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.IS_SELECTED,
					BCnComparisonOperator.EQUALS,
					true));
			return;
		}

		BCcFilterLogicalNode logicalNode = (BCcFilterLogicalNode) aGridFilter;
		Date endDate = normalizeValidSince(aSessionUser, BCsDateTimeUtils.createCurrentDate(), false);
		if (BCnCarGridViewType.DELAYED_TRANSSHIP_POINT_ARRIVAL.equals(aViewType)) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_TRANSSHIP_POINT_ARRIVAL_DATE,
					BCnComparisonOperator.LESS_THAN_OR_EQUALS,
					endDate));
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE,
					BCnComparisonOperator.IS_NULL,
					null));
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE,
					BCnComparisonOperator.IS_NULL,
					null));
		}
		else if (BCnCarGridViewType.DELAYED_TRANSSHIP_POINT_DEPARTURE.equals(aViewType)) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_TRANSSHIP_POINT_DEPARTURE_DATE,
					BCnComparisonOperator.LESS_THAN_OR_EQUALS,
					endDate));
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE,
					BCnComparisonOperator.IS_NULL,
					null));
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE,
					BCnComparisonOperator.IS_NULL,
					null));
		}
		else if (BCnCarGridViewType.DELAYED_STOCK_ARRIVAL.equals(aViewType)) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_STOCK_ARRIVAL_DATE,
					BCnComparisonOperator.LESS_THAN_OR_EQUALS,
					endDate));
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.ACTUAL_STOCK_ARRIVAL_DATE,
					BCnComparisonOperator.IS_NULL,
					null));
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE,
					BCnComparisonOperator.IS_NULL,
					null));
		}
		else if (BCnCarGridViewType.DELAYED_CUSTOMER_DELIVERY.equals(aViewType)) {
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.CURRENT_CUSTOMER_DELIVERY_DATE,
					BCnComparisonOperator.LESS_THAN_OR_EQUALS,
					endDate));
			logicalNode.getChildList().add(BCsFilterUtils.createCondition(
					BCcgTOMetadata.CAR_CAR_ITEM_OTO.REPORTED_CUSTOMER_DELIVERY_DATE,
					BCnComparisonOperator.IS_NULL,
					null));
		}

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.EXPORT_CAR_LIST)
	public String getCarBrowseExportAsyncProcess(
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO,
			BCiExportDataFilterITO<?> aFilter) {
		String pId = getTransactionalAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				processTask -> createCarBrowseExport(getSessionUser(), aTransactionId, aCarFilterITO, aFilter, processTask));
		return pId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.EXPORT_CAR_LIST)
	public BCcDataId getCarBrowseExport(BCcDataId aTransactionId, BCiCarFilterITO aCarFilterITO, BCiExportDataFilterITO<?> aFilter) {
		return createCarBrowseExport(getSessionUser(), aTransactionId, aCarFilterITO, aFilter, null);
	}

	/**
	 * @param aSessionUser session user
	 * @param aTransactionId transaction identifier
	 * @param aCarFilterITO car filter ITO
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	private BCcDataId createCarBrowseExport(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO,
			BCiExportDataFilterITO<?> aFilter,
			BCcProcessTask<BCcDataId> aProcessTask) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		validateCarTransaction(aSessionUser, aTransactionId, aCarFilterITO, false);

		BCiPotentialVolumePlanCondition potentialVolumePlanCondition = resolvePotentialVolumePlanCondition(aSessionUser, aCarFilterITO);
		BCiPlanningParameterCondition planningParameterCondition = resolvePlanningParameterCondition(aCarFilterITO);

		BCcDataId exportDocId = getDataExportExecutor().exportData(
				aFilter,
				aProcessTask,
				new BCiExportDataCommand<>() {

					@Override
					public List<? extends BCiOutputDataObject> getData(BCiExportDataFilterITO<?> aFilter) {
						return carDAO.getCarItemList(
								aTransactionId,
								planningParameterCondition.getTransportPlanningParameterId(),
								planningParameterCondition.getStockPlanningParameterId(),
								planningParameterCondition.getCorrectionPlanningParameterId(),
								potentialVolumePlanCondition,
								aFilter);
					}

					@Override
					public Long getCount(BCiExportDataFilterITO<?> aFilter) {
						return carDAO.getCarItemCount(aTransactionId,
								planningParameterCondition.getTransportPlanningParameterId(),
								planningParameterCondition.getStockPlanningParameterId(),
								planningParameterCondition.getCorrectionPlanningParameterId(),
								potentialVolumePlanCondition, aFilter);
					}
				});

		return exportDocId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public BCcDataId startCarSelectionTransaction(BCiCarFilterITO aCarFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCcDataId contextDataId = resolveCarTransactionContextDataId(aCarFilterITO);
		BCcTransactionEO transactionEO = createTransaction(sessionUser, BCnTransactionContext.CAR_LIST, contextDataId);
		return transactionEO.getTransactionId();
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public void closeCarSelectionTransaction(BCcDataId aTransactionId, BCiCarFilterITO aCarFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.PESSIMISTIC_WRITE);
		validateCarTransaction(sessionUser, transactionEO.getTransactionId(), aCarFilterITO, true);

		systemDAO.deleteTransaction(transactionEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public void selectCar(BCcDataId aTransactionId, BCiCarFilterITO aCarFilterITO, BCcDataId aCarId) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarEO carEO = carDAO.getCar(aCarId, LockMode.NONE);
		BCcTransactionEO transactionEO = validateCarTransaction(getSessionUser(), aTransactionId, aCarFilterITO, true);

		carTOResolver.selectCar(carEO, transactionEO);
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public void deselectCar(BCcDataId aTransactionId, BCiCarFilterITO aCarFilterITO, BCcDataId aCarId) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		BCcCarEO carEO = carDAO.getCar(aCarId, LockMode.NONE);
		BCcTransactionEO transactionEO = validateCarTransaction(getSessionUser(), aTransactionId, aCarFilterITO, true);

		carTOResolver.deselectCar(carEO, transactionEO);
	}

	private BCcTransactionEO validateCarTransaction(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO,
			boolean aTransactionRequired) {

		if (aTransactionId == null) {
			if (aTransactionRequired) {
				throw new IllegalArgumentException("Transaction id can not be null!");
			}
			return null;
		}

		BCcDataId contextId = resolveCarTransactionContextDataId(aCarFilterITO);
		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcTransactionEO transactionEO = systemDAO.getTransaction(aTransactionId, LockMode.NONE);
		validateTransaction(aSessionUser, transactionEO, BCnTransactionContext.CAR_LIST, contextId);

		return transactionEO;
	}

	private BCcDataId resolveCarTransactionContextDataId(BCiCarFilterITO aCarFilterITO) {
		BCcDataId contextId;
		if (aCarFilterITO == null) {
			contextId = null;
		}
		else {
			String contextDescriptor = BCsCommonUtils.concatenateValues(
					";",
					aCarFilterITO.getFilterType() != null ? aCarFilterITO.getFilterType().toString() : null,
					aCarFilterITO.getPotentialVolumePlanId() != null ? aCarFilterITO.getPotentialVolumePlanId().getValue() : null,
					aCarFilterITO.getPotentialVolumePlanningSectionIdList() != null
							? aCarFilterITO.getPotentialVolumePlanningSectionIdList().stream().map(BCcDataId::getValue).collect(Collectors.joining(","))
							: null,
					aCarFilterITO.getCarBrand() != null ? aCarFilterITO.getCarBrand().getItemCode() : null,
					aCarFilterITO.getCarModelId() != null ? aCarFilterITO.getCarModelId().getValue() : null);
			contextId = new BCcEntityIndependentDataId(contextDescriptor);
		}

		return contextId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public String getSelectAllCarsAsyncProcess(BCcDataId aTransactionId, BCiCarFilterITO aCarFilterITO, BCiDataFilterITO<?> aDataFilter) {

		validateCarTransaction(getSessionUser(), aTransactionId, aCarFilterITO, true);

		String processId = getAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> selectAllCars(getSessionUser(), aTransactionId, aCarFilterITO, aDataFilter, aProcessTask));

		return processId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public void selectAllCars(BCcDataId aTransactionId, BCiCarFilterITO aCarFilterITO, BCiDataFilterITO<?> aDataFilter) {

		validateCarTransaction(getSessionUser(), aTransactionId, aCarFilterITO, true);
		selectAllCars(getSessionUser(), aTransactionId, aCarFilterITO, aDataFilter, null);
	}

	private void selectAllCars(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO, BCiDataFilterITO<?> aDataFilter,
			BCcProcessTask<Void> aProcessTask) {

		((BCigdDataFilterITO<?>) aDataFilter).setStartIndex(null);
		((BCigdDataFilterITO<?>) aDataFilter).setRecordCount(null);

		BCiCarDAO carDAO = getDaoManager().getCarDAO();
		BCiPotentialVolumePlanCondition potentialVolumePlanCondition = resolvePotentialVolumePlanCondition(aSessionUser, aCarFilterITO);
		BCiPlanningParameterCondition planningParameterCondition = resolvePlanningParameterCondition(aCarFilterITO);

		carTOResolver.selectCars(
				aTransactionId,
				aProcessTask,
				() -> carDAO.getCarIdItemList(
						aTransactionId,
						planningParameterCondition.getTransportPlanningParameterId(),
						planningParameterCondition.getStockPlanningParameterId(),
						planningParameterCondition.getCorrectionPlanningParameterId(),
						potentialVolumePlanCondition,
						aDataFilter));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public String getSelectCarsAsyncProcess(
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO,
			BCcDataId aDocumentId,
			BCnCarSelectionDocumentType aCarSelectionDocumentType) {

		BCiSessionUser sessionUser = getSessionUser();

		validateCarTransaction(sessionUser, aTransactionId, aCarFilterITO, true);
		BCiPotentialVolumePlanCondition potentialVolumePlanCondition = resolvePotentialVolumePlanCondition(sessionUser, aCarFilterITO);
		BCiPlanningParameterCondition planningParameterCondition = resolvePlanningParameterCondition(aCarFilterITO);
		String processId = getAsyncProcessExecutor().<BCiCarSelectionResultOTO>createAsyncProcessTask(
				(aProcessTask) -> {

					BCiCarSelectionResultOTO carSelectionResultOTO = carTOResolver.selectCars(
							aTransactionId,
							potentialVolumePlanCondition,
							planningParameterCondition,
							aDocumentId,
							aCarSelectionDocumentType,
							aProcessTask);
					aProcessTask.setData(carSelectionResultOTO);
				});

		return processId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public BCiCarSelectionResultOTO selectCars(
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO,
			BCcDataId aDocumentId,
			BCnCarSelectionDocumentType aCarSelectionDocumentType) {

		BCiSessionUser sessionUser = getSessionUser();

		validateCarTransaction(sessionUser, aTransactionId, aCarFilterITO, true);
		BCiPotentialVolumePlanCondition potentialVolumePlanCondition = resolvePotentialVolumePlanCondition(sessionUser, aCarFilterITO);
		BCiPlanningParameterCondition planningParameterCondition = resolvePlanningParameterCondition(aCarFilterITO);
		BCiCarSelectionResultOTO carSelectionResultOTO = carTOResolver.selectCars(
				aTransactionId,
				potentialVolumePlanCondition,
				planningParameterCondition,
				aDocumentId,
				aCarSelectionDocumentType,
				null);

		return carSelectionResultOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public String getSelectCarsAsyncProcess(
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO,
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId) {

		validateCarTransaction(getSessionUser(), aTransactionId, aCarFilterITO, true);
		if (aCarFilterITO != null) {
			throw new IllegalArgumentException("Car filter is not supported!");
		}

		String processId = getAsyncProcessExecutor().<Void>createAsyncProcessTask(
				(aProcessTask) -> carTOResolver.selectCars(
						aTransactionId,
						aProcessTask,
						() -> planningParameterTOResolver.resolveAffectedCarIdList(aPlanningParameterDefinitionType, aPlanningParameterId)));
		return processId;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_LIST)
	public void selectCars(
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO,
			BCnPlanningParameterDefinitionType aPlanningParameterDefinitionType,
			BCcDataId aPlanningParameterId) {

		validateCarTransaction(getSessionUser(), aTransactionId, aCarFilterITO, true);
		if (aCarFilterITO != null) {
			throw new IllegalArgumentException("Car filter is not supported!");
		}

		carTOResolver.selectCars(
				aTransactionId,
				null,
				() -> planningParameterTOResolver.resolveAffectedCarIdList(aPlanningParameterDefinitionType, aPlanningParameterId));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.BULK_MODIFY_CAR_DATA)
	public String getDeleteCarSelectionAsyncProcess(BCcDataId aTransactionId, BCiCarFilterITO aCarFilterITO) {

		validateCarTransaction(getSessionUser(), aTransactionId, aCarFilterITO, true);
		carTOResolver.deselectCars(aTransactionId, null);

		String processId = getAsyncProcessExecutor().<Void>createAsyncProcessTask((aProcessTask) -> carTOResolver.deselectCars(
				aTransactionId,
				aProcessTask));

		return processId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.BULK_MODIFY_CAR_DATA)
	public void deleteCarSelection(BCcDataId aTransactionId, BCiCarFilterITO aCarFilterITO) {

		validateCarTransaction(getSessionUser(), aTransactionId, aCarFilterITO, true);
		carTOResolver.deselectCars(aTransactionId, null);

	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.BULK_MODIFY_CAR_DATA)
	public BCiBulkModifyCarDataOTO getBulkModifyCarData(BCcDataId aTransactionId, BCiCarFilterITO aCarFilterITO) {

		BCiSessionUser sessionUser = getSessionUser();

		validateCarTransaction(sessionUser, aTransactionId, aCarFilterITO, true);

		Long selectedCarCount = getDaoManager().getCarDAO().getCarSelectionTransactionCount(aTransactionId);

		BCnPermissionLevel correctedActualStockArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolveCorrectedActualStockArrivalDateModificationPermissionLevel(sessionUser, null);
		BCnPermissionLevel correctedActualTransshipPointArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolveCorrectedActualTransshipPointArrivalDateModificationPermissionLevel(sessionUser, null);
		BCnPermissionLevel correctedActualTransshipPointDepartureDateModificationPermissionLevel =
				carSecurityResolver.resolveCorrectedActualTransshipPointDepartureDateModificationPermissionLevel(sessionUser, null);
		BCnPermissionLevel plannedCustomerDeliveryDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedCustomerDeliveryDateModificationPermissionLevel(sessionUser, null);
		BCnPermissionLevel plannedStockArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedStockArrivalDateModificationPermissionLevel(sessionUser, null);
		BCnPermissionLevel plannedTransshipPointArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(sessionUser, null);
		BCnPermissionLevel plannedTransshipPointDepartureDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedTransshipPointDepartureDateModificationPermissionLevel(sessionUser, null);

		BCigdBulkModifyCarDataOTO bulkModifyCarDataOTO = carTOHelper.fillBulkModifyCarDataOTO(
				new BCcgdBulkModifyCarDataOTO(),
				selectedCarCount.intValue(),
				correctedActualStockArrivalDateModificationPermissionLevel,
				correctedActualTransshipPointArrivalDateModificationPermissionLevel,
				correctedActualTransshipPointDepartureDateModificationPermissionLevel,
				plannedCustomerDeliveryDateModificationPermissionLevel,
				plannedStockArrivalDateModificationPermissionLevel,
				plannedTransshipPointArrivalDateModificationPermissionLevel,
				plannedTransshipPointDepartureDateModificationPermissionLevel);

		return bulkModifyCarDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.BULK_MODIFY_CAR_DATA)
	public String getBulkModifyCarDataAsyncProcess(
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO,
			BCiChangedCarDataITO aChangedCarDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		validateCarData(sessionUser, aTransactionId, aCarFilterITO, aChangedCarDataITO);

		String processId = getAsyncProcessExecutor().<Integer>createAsyncProcessTask(
				(aProcessTask) -> bulkModifyCarData(aTransactionId, aChangedCarDataITO, aProcessTask));
		return processId;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.BULK_MODIFY_CAR_DATA)
	public void bulkModifyCarData(BCcDataId aTransactionId, BCiCarFilterITO aCarFilterITO, BCiChangedCarDataITO aChangedCarDataITO) {

		BCiSessionUser sessionUser = getSessionUser();
		validateCarData(sessionUser, aTransactionId, aCarFilterITO, aChangedCarDataITO);

		bulkModifyCarData(aTransactionId, aChangedCarDataITO, null);
	}

	private void validateCarData(
			BCiSessionUser aSessionUser,
			BCcDataId aTransactionId,
			BCiCarFilterITO aCarFilterITO,
			BCiChangedCarDataITO aChangedCarDataITO) {

		validateCarTransaction(aSessionUser, aTransactionId, aCarFilterITO, true);

		BCnPermissionLevel plannedTransshipPointArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(aSessionUser, null);
		BCnPermissionLevel correctedActualTransshipPointArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolveCorrectedActualTransshipPointArrivalDateModificationPermissionLevel(aSessionUser, null);
		BCnPermissionLevel plannedTransshipPointDepartureDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedTransshipPointDepartureDateModificationPermissionLevel(aSessionUser, null);
		BCnPermissionLevel correctedActualTransshipPointDepartureDateModificationPermissionLevel =
				carSecurityResolver.resolveCorrectedActualTransshipPointDepartureDateModificationPermissionLevel(aSessionUser, null);
		BCnPermissionLevel plannedStockArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedStockArrivalDateModificationPermissionLevel(aSessionUser, null);
		BCnPermissionLevel correctedActualStockArrivalDateModificationPermissionLevel =
				carSecurityResolver.resolveCorrectedActualStockArrivalDateModificationPermissionLevel(aSessionUser, null);
		BCnPermissionLevel plannedCustomerDeliveryDateModificationPermissionLevel =
				carSecurityResolver.resolvePlannedCustomerDeliveryDateModificationPermissionLevel(aSessionUser, null);

		validateDateValueHistoryITO(
				aChangedCarDataITO.getPlannedTransshipPointArrivalDateValue(),
				plannedTransshipPointArrivalDateModificationPermissionLevel,
				"plannedTransshipPointArrivalDate");
		validateDateValueHistoryITO(
				aChangedCarDataITO.getCorrectedActualTransshipPointArrivalDateValue(),
				correctedActualTransshipPointArrivalDateModificationPermissionLevel,
				"correctedActualTransshipPointArrivalDate");
		validateDateValueHistoryITO(
				aChangedCarDataITO.getPlannedTransshipPointDepartureDateValue(),
				plannedTransshipPointDepartureDateModificationPermissionLevel,
				"plannedTransshipPointDepartureDate");
		validateDateValueHistoryITO(
				aChangedCarDataITO.getCorrectedActualTransshipPointDepartureDateValue(),
				correctedActualTransshipPointDepartureDateModificationPermissionLevel,
				"correctedActualTransshipPointDepartureDate");
		validateDateValueHistoryITO(
				aChangedCarDataITO.getPlannedStockArrivalDateValue(),
				plannedStockArrivalDateModificationPermissionLevel,
				"plannedStockArrivalDate");
		validateDateValueHistoryITO(
				aChangedCarDataITO.getCorrectedActualStockArrivalDateValue(),
				correctedActualStockArrivalDateModificationPermissionLevel,
				"correctedActualStockArrivalDate");
		validateDateValueHistoryITO(
				aChangedCarDataITO.getPlannedCustomerDeliveryDateValue(),
				plannedCustomerDeliveryDateModificationPermissionLevel,
				"plannedCustomerDeliveryDate");
	}

	private void validateDateValueHistoryITO(
			BCiDateValueHistoryITO aDateValueHistoryITO,
			BCnPermissionLevel aModificationPermissionLevel,
			String aFieldName) {

		if (!BCnPermissionLevel.ENABLED.equals(aModificationPermissionLevel) && aDateValueHistoryITO != null) {
			throw new BCxInvalidDataException("The \"" + aFieldName + "\" can't be modified!");
		}
	}

	private void bulkModifyCarData(BCcDataId aTransactionId, BCiChangedCarDataITO aChangedCarDataITO, BCcProcessTask<Integer> aProcessTask) {

		final BCiSessionUser sessionUser = getSessionUser();
		final BCiCarDAO carDAO = getDaoManager().getCarDAO();
		final BCiPlanningParameterResolver planningParameterResolver = getApplicationContext().getBean(
				BCiPlanningParameterResolver.class);

		final List<BCcDataId> carIdList = getTransactionalConcurrencyMediator().execute(
				() -> carDAO.getSelectedCarIdList(aTransactionId),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Car modification");
		final BCiProgressHolder progressHolder = aProcessTask == null ? null : new BCcProgressHolder(aProcessTask, carIdList.size() + 1L);

		for (BCcDataId carId : carIdList) {
			if (aProcessTask != null) {
				progressHolder.update();
			}
			getTransactionalConcurrencyMediator().execute(
					() -> carTOResolver.modifyCarData(
							sessionUser,
							carId,
							aChangedCarDataITO.getPlannedTransshipPointArrivalDateValue(),
							aChangedCarDataITO.getCorrectedActualTransshipPointArrivalDateValue(),
							aChangedCarDataITO.getPlannedTransshipPointDepartureDateValue(),
							aChangedCarDataITO.getCorrectedActualTransshipPointDepartureDateValue(),
							aChangedCarDataITO.getPlannedStockArrivalDateValue(),
							aChangedCarDataITO.getCorrectedActualStockArrivalDateValue(),
							aChangedCarDataITO.getPlannedCustomerDeliveryDateValue(),
							planningParameterResolver,
							true),
					BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
					"Car modification");
		}
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR, paramName = CAR_ID_PARAM_NAME)
	public BCiCarDetailOTO getCarDetail(BCcDataId aCarId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarEO carEO = carDAO.getCar(aCarId, LockMode.NONE);

		BCnPermissionLevel carBasicDataViewingPermissionLevel = carSecurityResolver.resolveCarBasicDataViewingPermissionLevel(
				sessionUser,
				aCarId);
		BCnPermissionLevel carOrderDataViewingPermissionLevel = carSecurityResolver.resolveCarOrderDataViewingPermissionLevel(
				sessionUser,
				aCarId);
		BCnPermissionLevel carPlanningDataViewingPermissionLevel = carSecurityResolver.resolveCarPlanningDataViewingPermissionLevel(
				sessionUser,
				aCarId);

		BCiCarDetailOTO carDetailOTO = carTOHelper.fillCarDetailOTO(
				new BCcgdCarDetailOTO(),
				carEO,
				carBasicDataViewingPermissionLevel,
				carOrderDataViewingPermissionLevel,
				carPlanningDataViewingPermissionLevel);

		return carDetailOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_BASIC_DATA, paramName = CAR_ID_PARAM_NAME)
	public BCiCarBasicDataOTO getCarBasicData(BCcDataId aCarId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarEO carEO = carDAO.getCar(aCarId, LockMode.NONE);

		BCiCarBasicDataOTO carBasicDataOTO = carTOHelper.fillCarBasicDataOTO(new BCcgdCarBasicDataOTO(), carEO);

		return carBasicDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_ORDER_DATA, paramName = CAR_ID_PARAM_NAME)
	public BCiCarOrderDataOTO getCarOrderData(BCcDataId aCarId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcCarEO carEO = carDAO.getCar(aCarId, LockMode.NONE);

		BCiCarOrderDataOTO carOrderDataOTO = carTOHelper.fillCarOrderDataOTO(new BCcgdCarOrderDataOTO(), carEO);

		return carOrderDataOTO;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.VIEW_CAR_PLANNING_DATA, paramName = CAR_ID_PARAM_NAME)
	public BCiCarPlanningDataOTO getCarPlanningData(BCcDataId aCarId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCiPlanningParameterResolver planningParameterResolver = getApplicationContext().getBean(
				BCiPlanningParameterResolver.class);
		BCcCarEO carEO = carDAO.getCar(aCarId, LockMode.NONE);

		BCiCalculatedCarDateFormulas calculatedCarDateFormulas = carCoreService.getCalculatedCarDateFormulas(
				sessionUser, aCarId, planningParameterResolver);

		BCiCalculatedValueDescriptorOTO calculatedTransshipPointArrivalDateDescriptor = resolveCalculatedValueDescriptor(
				sessionUser, calculatedCarDateFormulas.getCalculatedTransshipPointArrivalDateFormula());
		BCiCalculatedValueDescriptorOTO calculatedTransshipPointDepartureDateDescriptor = resolveCalculatedValueDescriptor(
				sessionUser, calculatedCarDateFormulas.getCalculatedTransshipPointDepartureDateFormula());
		BCiCalculatedValueDescriptorOTO calculatedStockArrivalDateDescriptor = resolveCalculatedValueDescriptor(
				sessionUser, calculatedCarDateFormulas.getCalculatedStockArrivalDateFormula());
		BCiCalculatedValueDescriptorOTO calculatedCustomerDeliveryDateDescriptor = resolveCalculatedValueDescriptor(
				sessionUser, calculatedCarDateFormulas.getCalculatedCustomerDeliveryDateFormula());

		List<BCiValueHistoryOTO<Date>> plannedTransshipPointArrivalDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.PLANNED_TRANSSHIP_POINT_ARRIVAL_DATE);
		List<BCiValueHistoryOTO<Date>> calculatedTransshipPointArrivalDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.CALCULATED_TRANSSHIP_POINT_ARRIVAL_DATE);
		List<BCiValueHistoryOTO<Date>> correctedActualTransshipPointArrivalDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE);
		List<BCiValueHistoryOTO<Date>> plannedTransshipPointDepartureDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.PLANNED_TRANSSHIP_POINT_DEPARTURE_DATE);
		List<BCiValueHistoryOTO<Date>> calculatedTransshipPointDepartureDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.CALCULATED_TRANSSHIP_POINT_DEPARTURE_DATE);
		List<BCiValueHistoryOTO<Date>> correctedActualTransshipPointDepartureDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE);
		List<BCiValueHistoryOTO<Date>> plannedStockArrivalDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.PLANNED_STOCK_ARRIVAL_DATE);
		List<BCiValueHistoryOTO<Date>> calculatedStockArrivalDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.CALCULATED_STOCK_ARRIVAL_DATE);
		List<BCiValueHistoryOTO<Date>> correctedActualStockArrivalDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE);
		List<BCiValueHistoryOTO<Date>> plannedCustomerDeliveryDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.PLANNED_CUSTOMER_DELIVERY_DATE);
		List<BCiValueHistoryOTO<Date>> calculatedCustomerDeliveryDateValueHistoryList = resolveCarValueHistoryList(
				aCarId,
				BCnCarValueType.CALCULATED_CUSTOMER_DELIVERY_DATE);

		BCnPermissionLevel plannedTransshipPointArrivalDateModificationPermissionLevel = carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(
				sessionUser,
				aCarId);
		BCnPermissionLevel correctedActualTransshipPointArrivalDateModificationPermissionLevel = carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(
				sessionUser,
				aCarId);
		BCnPermissionLevel plannedTransshipPointDepartureDateModificationPermissionLevel = carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(
				sessionUser,
				aCarId);
		BCnPermissionLevel correctedActualTransshipPointDepartureDateModificationPermissionLevel = carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(
				sessionUser,
				aCarId);
		BCnPermissionLevel plannedStockArrivalDateModificationPermissionLevel = carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(
				sessionUser,
				aCarId);
		BCnPermissionLevel correctedActualStockArrivalDateModificationPermissionLevel = carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(
				sessionUser,
				aCarId);
		BCnPermissionLevel plannedCustomerDeliveryDateModificationPermissionLevel = carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(
				sessionUser,
				aCarId);
		BCnPermissionLevel carPlanningDataModificationPermissionLevel = carSecurityResolver.resolvePlannedTransshipPointArrivalDateModificationPermissionLevel(
				sessionUser,
				aCarId);

		BCiCarPlanningDataOTO carPlanningDataOTO = carTOHelper.fillCarPlanningDataOTO(
				new BCcgdCarPlanningDataOTO(),
				carEO,
				plannedTransshipPointArrivalDateValueHistoryList,
				calculatedTransshipPointArrivalDateDescriptor,
				calculatedTransshipPointArrivalDateValueHistoryList,
				correctedActualTransshipPointArrivalDateValueHistoryList,
				plannedTransshipPointDepartureDateValueHistoryList,
				calculatedTransshipPointDepartureDateDescriptor,
				calculatedTransshipPointDepartureDateValueHistoryList,
				correctedActualTransshipPointDepartureDateValueHistoryList,
				plannedStockArrivalDateValueHistoryList,
				calculatedStockArrivalDateDescriptor,
				calculatedStockArrivalDateValueHistoryList,
				correctedActualStockArrivalDateValueHistoryList,
				plannedCustomerDeliveryDateValueHistoryList,
				calculatedCustomerDeliveryDateDescriptor,
				calculatedCustomerDeliveryDateValueHistoryList,
				plannedTransshipPointArrivalDateModificationPermissionLevel,
				correctedActualTransshipPointArrivalDateModificationPermissionLevel,
				plannedTransshipPointDepartureDateModificationPermissionLevel,
				correctedActualTransshipPointDepartureDateModificationPermissionLevel,
				plannedStockArrivalDateModificationPermissionLevel,
				correctedActualStockArrivalDateModificationPermissionLevel,
				plannedCustomerDeliveryDateModificationPermissionLevel,
				carPlanningDataModificationPermissionLevel);

		return carPlanningDataOTO;
	}

	private BCiCalculatedValueDescriptorOTO resolveCalculatedValueDescriptor(
			BCiSessionUser aSessionUser,
			BCiCalculatedCarDateFormula aCalculatedCarDateFormula) {

		if (aCalculatedCarDateFormula == null) {
			return null;
		}

		BCiPlanningParameterDAO planningParameterDAO = getDaoManager().getPlanningParameterDAO();

		List<BCiCalculationFormulaStepOTO> calculationFormulaStepList = aCalculatedCarDateFormula.getFormulaStepList().stream()
				.map((Function<BCiCalculatedCarDateFormulaStep, BCiCalculationFormulaStepOTO>) aCalculatedCarDateFormulaStep -> {

					BCcDataId planningParameterId = aCalculatedCarDateFormulaStep.getPlanningParameterId();
					String planningParameterCode = null;
					BCnPermissionLevel planningParameterViewingPermission = BCnPermissionLevel.HIDDEN;

					if (planningParameterId != null) {
						BCnPlanningParameterDefinitionType planningParameterDefinitionType = aCalculatedCarDateFormulaStep.getPlanningParameterDefinitionType();
						if (BCnPlanningParameterDefinitionType.TRANSPORT.equals(planningParameterDefinitionType)) {
							BCcTransportPlanningParameterEO transportPlanningParameterEO = planningParameterDAO.getTransportPlanningParameter(
									planningParameterId,
									LockMode.NONE);
							planningParameterCode = transportPlanningParameterEO.getTransportPlanningParameterCode();
							planningParameterViewingPermission = adminSecurityResolver.resolveTransportPlanningParameterViewingPermissionLevel(
									aSessionUser,
									planningParameterId);
						}
						else if (BCnPlanningParameterDefinitionType.STOCK.equals(planningParameterDefinitionType)) {
							BCcStockPlanningParameterEO stockPlanningParameterEO = planningParameterDAO.getStockPlanningParameter(
									planningParameterId,
									LockMode.NONE);
							planningParameterCode = stockPlanningParameterEO.getStockPlanningParameterCode();
							planningParameterViewingPermission = adminSecurityResolver.resolveStockPlanningParameterViewingPermissionLevel(
									aSessionUser,
									planningParameterId);
						}
						else if (BCnPlanningParameterDefinitionType.CORRECTION.equals(planningParameterDefinitionType)) {
							BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = planningParameterDAO.getCorrectionPlanningParameter(
									planningParameterId,
									LockMode.NONE);
							planningParameterCode = correctionPlanningParameterEO.getCorrectionPlanningParameterCode();
							planningParameterViewingPermission = adminSecurityResolver.resolveCorrectionPlanningParameterViewingPermissionLevel(
									aSessionUser,
									planningParameterId);
						}
						else {
							throw new IllegalStateException("Unknown Planning Parameter Definition Type");
						}
					}

					return carTOHelper.fillCalculationFormulaStepOTO(
							new BCcgdCalculationFormulaStepOTO(),
							aCalculatedCarDateFormulaStep,
							planningParameterCode,
							planningParameterViewingPermission);
				})
				.collect(Collectors.toList());

		return carTOHelper.fillCalculatedValueDescriptorOTO(
				new BCcgdCalculatedValueDescriptorOTO(),
				aCalculatedCarDateFormula,
				calculationFormulaStepList);
	}

	/**
	 * Resolves the list of car values
	 *
	 * @param aCarId The identifier of the car
	 * @param aCarValueType The car value type
	 * @return the list of car values
	 */
	private List<BCiValueHistoryOTO<Date>> resolveCarValueHistoryList(BCcDataId aCarId, BCnCarValueType aCarValueType) {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarValueHistoryEO> carValueHistoryList = carDAO.getCarValueHistoryList(aCarId, aCarValueType);

		List<BCiValueHistoryOTO<Date>> valueHistoryList = new ArrayList<>(carValueHistoryList.size());
		for (BCcCarValueHistoryEO carValueHistoryEO : carValueHistoryList) {

			BCiValueHistoryOTO<Date> valueHistoryOTO = carTOHelper.fillValueHistoryOTO(new BCcgdValueHistoryOTO<>(), carValueHistoryEO);
			valueHistoryList.add(valueHistoryOTO);
		}

		return valueHistoryList;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.CAR_SECURITY_ACTION.MODIFY_CAR_PLANNING_DATA, paramName = "aChangedCarPlanningDataITO.carId")
	public void modifyCarPlanningData(BCiChangedCarPlanningDataITO aChangedCarPlanningDataITO) {
		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		/* Data loading */
		BCcDataId carId = aChangedCarPlanningDataITO.getCarId();
		BCcCarEO carEO = carDAO.getCar(carId, LockMode.PESSIMISTIC_WRITE);

		/* Update data */
		carEO.setChangeTimestamp(aChangedCarPlanningDataITO.getChangeTimestamp());

		carTOResolver.modifyCarData(
				sessionUser,
				carId,
				aChangedCarPlanningDataITO.getPlannedTransshipPointArrivalDateValue(),
				aChangedCarPlanningDataITO.getCorrectedActualTransshipPointArrivalDateValue(),
				aChangedCarPlanningDataITO.getPlannedTransshipPointDepartureDateValue(),
				aChangedCarPlanningDataITO.getCorrectedActualTransshipPointDepartureDateValue(),
				aChangedCarPlanningDataITO.getPlannedStockArrivalDateValue(),
				aChangedCarPlanningDataITO.getCorrectedActualStockArrivalDateValue(),
				aChangedCarPlanningDataITO.getPlannedCustomerDeliveryDateValue(),
				null,
				false);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailableFilterTransshipPointNameList() {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcTransshipPointEO> transshipPointList = systemDAO.getTransshipPointList();

		List<String> resultList = transshipPointList.stream()
				.map(BCcTransshipPointEO::getTransshipPointName)
				.sorted()
				.collect(Collectors.toList());

		return resultList;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailableFilterCustomerCategoryCodeList() {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<String> customerCategoryLeafCodeList = customerDAO.getCustomerCategoryLeafCodeList(true);

		return customerCategoryLeafCodeList;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<BCnCarBrand> getAvailableFilterCarBrandList() {
		BCiSessionUser sessionUser = getSessionUser();

		BCiGeneralCarBrandSecurityCondition baselineBudgetSecurityCondition = carSecurityResolver.resolveCarSecurityCondition(
				sessionUser,
				false);

		return carTOResolver.getAvailableCarBrandList(baselineBudgetSecurityCondition.getCarBrandCondition());
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public List<String> getAvailableFilterCarModelCodeList() {

		BCiCarDAO carDAO = getDaoManager().getCarDAO();

		List<BCcCarModelEO> carModelList = carDAO.getCarModelList(null, null);
		List<String> carModelCodeList = carModelList.stream()
				.map(BCcCarModelEO::getCarModelCode)
				.sorted()
				.distinct()
				.collect(Collectors.toList());

		return carModelCodeList;
	}
}
