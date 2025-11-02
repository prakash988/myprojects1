package com.bcpraha.prj.sdbp.dal.dao.car;

import ext.java.lang.IntegerMetadata;
import ext.java.lang.StringMetadata;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.car.BCiCarBrandCondition;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarValueType;
import com.bcpraha.prj.sdbp.bl.common.common.BCnValueChangeType;
import com.bcpraha.prj.sdbp.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.extsys.BCnExternalApplicationState;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCondition;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.car.BCiCarModelSetItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.car.BCiCarItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.car.BCigdCarItemOTO;
import com.bcpraha.prj.sdbp.dal.common.car.BCcCarIdentification;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcgBudgetAnalysisCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.budget.analysis.BCcgBudgetAnalysisEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcgBaselineBudgetEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarEquipmentEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarSelectionTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarValueHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalCarLogEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalDwhCarEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalDwhCarEquipmentEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcExternalVkfCarNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarEquipmentEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarModelContextEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarModelSetEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarSelectionTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarValueHistoryEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgExternalCarEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgExternalCarLogEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgExternalDwhCarEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgExternalDwhCarEquipmentEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgExternalNadinActionDefinitionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgExternalVkfCarEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgExternalVkfCarNadinActionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcExternalSystemEO;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcgExternalSystemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgPlanningSheetCarModelContextEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgUpeItemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgValueLevelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionStatisticsItemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionTypeEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionTypeGroupEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalVkfApplicationEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalVkfBankActionGroupEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalVkfBankSubventionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.extsys.BCcgExternalVkfIncentiveActionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgStockPlanningParameterCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgStockPlanningParameterCarModelHistoryEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgTransportPlanningParameterCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgTransportPlanningParameterCarModelHistoryEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcgPotentialVolumePlanningSectionItemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcgPotentialVolumePlanningSheetEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcgPotentialVolumePlanningSheetTotalItemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.group.GroupBy;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCarDAO}
 * </p>
 * <p>
 * Description: Car DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.08.2019 13:46
 */
@Repository
public class BCcCarDAO extends BCcCommonDAO implements BCiCarDAO {

	@Override
	public BCcCarModelEO getCarModel(BCcDataId aCarModelId, LockMode aLockMode) {
		return resolveData(BCcCarModelEO.class, aCarModelId, aLockMode);
	}

	@Override
	public BCcCarModelEO findCarModel(BCnCarBrand aCarBrand, String aCarLineCode) {

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(carModelMetadata);

		query.where(carModelMetadata.carBrand.eq(aCarBrand));
		query.where(carModelMetadata.carModelCode.eq(aCarLineCode));

		BCcCarModelEO carModelEO = findUniqueByQuery(query, false);
		return carModelEO;
	}

	@Override
	public BCcCarModelEO insertCarModel(BCcCarModelEO aCarModelEO) {

		Integer sortOrder = aCarModelEO.getSortOrder();
		if (sortOrder == null) {
			BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
			HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(carModelMetadata);
			Integer maxSortOrder = findUniqueByQuery(query.select(carModelMetadata.sortOrder.max()), false);
			if (maxSortOrder == null) {
				maxSortOrder = 0;
			}
			aCarModelEO.setSortOrder(maxSortOrder + 10);
		}

		BCcCarModelEO carModelEO = insertData(aCarModelEO, true);
		return carModelEO;
	}

	@Override
	public void deleteCarModel(BCcCarModelEO aCarModelEO) {
		deleteData(aCarModelEO);
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(
			BCcDataId aCarModelSetId,
			Boolean aActive,
			Collection<BCcDataId> aCarModelIdCollection) {
		if (aCarModelSetId == null) {
			throw new IllegalStateException("You need to specify the car model set id");
		}

		HibernateQuery<BCcCarModelEO> query = createCarModelQuery(
				BCcgCarModelEOMetadata.carModel,
				aCarModelSetId,
				aActive,
				aCarModelIdCollection);

		List<BCcCarModelEO> result = findAll(query);
		return result;
	}

	private HibernateQuery<BCcCarModelEO> createCarModelQuery(
			BCcgCarModelEOMetadata aCarModelMetadata,
			BCcDataId aCarModelSetId,
			Boolean aActive,
			Collection<BCcDataId> aCarModelIdCollection) {

		BCcgCarModelContextEOMetadata carModelContextMetadata = BCcgCarModelContextEOMetadata.carModelContext;

		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(aCarModelMetadata);
		query.innerJoin(aCarModelMetadata.carModelContextCollection, carModelContextMetadata)
				.where(carModelContextMetadata.carModelSet.carModelSetId.eq(aCarModelSetId))
				.orderBy(carModelContextMetadata.sortOrder.asc());

		if (aActive != null) {
			query.where(Expressions.anyOf(
					carModelContextMetadata.active.eq(aActive),
					Expressions.allOf(
							carModelContextMetadata.active.isNull(),
							aCarModelMetadata.active.eq(aActive)
					)
			));
		}

		if (aCarModelIdCollection != null) {
			query.where(aCarModelMetadata.carModelId.in(aCarModelIdCollection, false));
		}

		return query;
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(
			BCnCarBrand aCarBrand,
			Collection<BCcDataId> aCarModelSetIdCollection,
			Boolean aActive) {

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(carModelMetadata);

		if (aCarModelSetIdCollection == null) {
			throw new IllegalStateException("You need to specify the car model set id list");
		}
		else {
			BCcgCarModelContextEOMetadata carModelContextMetadata = BCcgCarModelContextEOMetadata.carModelContext;
			HibernateQuery<BCcCarModelEO> subQuery = createDetachedQueryFrom(carModelContextMetadata);

			subQuery.where(carModelContextMetadata.carModel.carModelId.eq(carModelMetadata.carModelId));
			subQuery.where(carModelContextMetadata.carModelSet.carModelSetId.in(aCarModelSetIdCollection, false));

			if (aActive != null) {
				subQuery.where(
						Expressions.anyOf(
								carModelContextMetadata.active.eq(aActive),
								Expressions.allOf(
										carModelContextMetadata.active.isNull(),
										carModelMetadata.active.eq(aActive)
								)
						));
			}

			subQuery.select(carModelContextMetadata.carModelContextId);
			query.where(subQuery.exists());
		}

		if (aCarBrand != null) {
			query.where(carModelMetadata.carBrand.eq(aCarBrand));
		}

		List<BCcCarModelEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCiCarModelItemOTO> getCarModelItemList(Collection<BCnCarBrand> aCarBrandCollection, BCiDataFilterITO<?> aDataFilter) {

		BCcCarModelForGridQueryBuilder queryBuilder = createCarModelForGridQueryBuilder(aCarBrandCollection);
		HibernateQuery<BCiCarModelItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCarModelItemOTO> carModelList = findAll(query, aDataFilter);

		return carModelList;
	}

	@Override
	public Long getCarModelItemCount(Collection<BCnCarBrand> aCarBrandCollection, BCiDataFilterITO<?> aDataFilter) {
		BCcCarModelForGridQueryBuilder queryBuilder = createCarModelForGridQueryBuilder(aCarBrandCollection);
		HibernateQuery<BCiCarModelItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);

		return count;
	}

	private BCcCarModelForGridQueryBuilder createCarModelForGridQueryBuilder(Collection<BCnCarBrand> aCarBrandCollection) {
		return new BCcCarModelForGridQueryBuilder(aCarBrandCollection);
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(BCiCarBrandCondition aCarBrandCondition, Boolean aIsActive) {

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(carModelMetadata);

		BCsCommonDaoUtils.appendCarBrandCondition(query, aCarBrandCondition, carModelMetadata.carBrand);
		if (aIsActive != null) {
			query.where(carModelMetadata.active.eq(aIsActive));
		}

		List<BCcCarModelEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCcDataId> getCarModelIdList() {

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(carModelMetadata);

		List<BCcDataId> result = findAll(query.select(carModelMetadata.carModelId));
		return result;
	}

	@Override
	public boolean resolveIsCarModelReferenced(BCcDataId aCarModelId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgBudgetAnalysisCarModelEOMetadata.budgetAnalysisCarModel,
						BCcgBudgetAnalysisEOMetadata.budgetAnalysis,
						BCcgCarModelContextEOMetadata.carModelContext,
						BCcgPlanningSheetCarModelContextEOMetadata.planningSheetCarModelContext,
						BCcgUpeItemEOMetadata.upeItem,
						BCcgValueLevelEOMetadata.valueLevel,
						BCcgPromoteActionCarModelEOMetadata.promoteActionCarModel,
						BCcgPromoteActionStatisticsItemEOMetadata.promoteActionStatisticsItem,
						BCcgStockPlanningParameterCarModelEOMetadata.stockPlanningParameterCarModel,
						BCcgStockPlanningParameterCarModelHistoryEOMetadata.stockPlanningParameterCarModelHistory,
						BCcgTransportPlanningParameterCarModelEOMetadata.transportPlanningParameterCarModel,
						BCcgTransportPlanningParameterCarModelHistoryEOMetadata.transportPlanningParameterCarModelHistory,
						BCcgPotentialVolumePlanningSectionItemEOMetadata.potentialVolumePlanningSectionItem,
						BCcgPotentialVolumePlanningSheetTotalItemEOMetadata.potentialVolumePlanningSheetTotalItem
				)),
				new ArrayList<>(Arrays.asList(
						BCcgBudgetAnalysisCarModelEOMetadata.budgetAnalysisCarModel.carModel.carModelId,
						BCcgBudgetAnalysisEOMetadata.budgetAnalysis.carModel.carModelId,
						BCcgCarModelContextEOMetadata.carModelContext.carModel.carModelId,
						BCcgPlanningSheetCarModelContextEOMetadata.planningSheetCarModelContext.carModel.carModelId,
						BCcgUpeItemEOMetadata.upeItem.carModel.carModelId,
						BCcgValueLevelEOMetadata.valueLevel.carModel.carModelId,
						BCcgPromoteActionCarModelEOMetadata.promoteActionCarModel.carModel.carModelId,
						BCcgPromoteActionStatisticsItemEOMetadata.promoteActionStatisticsItem.carModel.carModelId,
						BCcgStockPlanningParameterCarModelEOMetadata.stockPlanningParameterCarModel.carModel.carModelId,
						BCcgStockPlanningParameterCarModelHistoryEOMetadata.stockPlanningParameterCarModelHistory.carModel.carModelId,
						BCcgTransportPlanningParameterCarModelEOMetadata.transportPlanningParameterCarModel.carModel.carModelId,
						BCcgTransportPlanningParameterCarModelHistoryEOMetadata.transportPlanningParameterCarModelHistory.carModel.carModelId,
						BCcgPotentialVolumePlanningSectionItemEOMetadata.potentialVolumePlanningSectionItem.carModel.carModelId,
						BCcgPotentialVolumePlanningSheetTotalItemEOMetadata.potentialVolumePlanningSheetTotalItem.carModel.carModelId
				)),
				aCarModelId,
				getQueryDslTemplate()
		);

		return referenced;
	}

	@Override
	public BCcCarModelSetEO getCarModelSet(BCcDataId aCarModelSetId, LockMode aLockMode) {
		return resolveData(BCcCarModelSetEO.class, aCarModelSetId, aLockMode);
	}

	@Override
	public BCcCarModelSetEO findCarModelSet(
			Integer aYear,
			BCnPlanningInstrumentType aPlanningInstrumentType,
			BCnDataSourceType aDataSourceType) {

		BCcgCarModelSetEOMetadata metadata = BCcgCarModelSetEOMetadata.carModelSet;
		HibernateQuery<BCcCarModelSetEO> query = createDetachedQueryFrom(metadata);

		if (aYear != null) {
			query.where(metadata.year.eq(aYear));
		}
		else {
			query.where(metadata.year.isNull());
		}

		if (aPlanningInstrumentType != null) {
			query.where(metadata.planningInstrumentType.eq(aPlanningInstrumentType));
		}
		else {
			query.where(metadata.planningInstrumentType.isNull());
		}

		if (aDataSourceType != null) {
			query.where(metadata.dataSourceType.eq(aDataSourceType));
		}
		else {
			query.where(metadata.dataSourceType.isNull());
		}

		BCcCarModelSetEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcCarModelSetEO insertCarModelSet(BCcCarModelSetEO aCarModelSetEO) {
		BCcCarModelSetEO carModelSetEO = insertData(aCarModelSetEO, true);
		return carModelSetEO;
	}

	@Override
	public void deleteCarModelSet(BCcCarModelSetEO aCarModelSetEO) {
		deleteData(aCarModelSetEO);
	}

	@Override
	public List<BCcCarModelSetEO> getCarModelSetList(
			Integer aMinYear,
			Integer aMaxYear,
			BCnPlanningInstrumentType aPlanningInstrumentType,
			boolean aIsPlanningInstrumentTypeFilterEnabled) {

		BCcgCarModelSetEOMetadata metadata = BCcgCarModelSetEOMetadata.carModelSet;
		HibernateQuery<BCcCarModelSetEO> query = createDetachedQueryFrom(metadata);

		if (aMinYear != null) {
			query.where(metadata.year.goe(aMinYear));
		}

		if (aMaxYear != null) {
			query.where(metadata.year.loe(aMaxYear));
		}

		if (aIsPlanningInstrumentTypeFilterEnabled) {
			if (aPlanningInstrumentType != null) {
				query.where(metadata.planningInstrumentType.eq(aPlanningInstrumentType));
			}
			else {
				query.where(metadata.planningInstrumentType.isNull());
			}
		}
		else if (aPlanningInstrumentType != null) {
			throw new IllegalArgumentException("Planning instrument type filter is not enabled");
		}

		return findAll(query);

	}

	@Override
	public List<BCcCarModelSetEO> getCarModelSetList(Integer aYear) {

		BCcgCarModelSetEOMetadata metadata = BCcgCarModelSetEOMetadata.carModelSet;
		HibernateQuery<BCcCarModelSetEO> query = createDetachedQueryFrom(metadata);

		if (aYear != null) {
			query.where(metadata.year.eq(aYear));
		}

		return findAll(query);
	}

	@Override
	public List<BCiCarModelSetItemOTO> getCarModelSetItemList(BCiDataFilterITO<?> aDataFilter) {

		BCcCarModelSetForGridQueryBuilder queryBuilder = createCarModelSetForGridQueryBuilder();
		HibernateQuery<BCiCarModelSetItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCarModelSetItemOTO> carModelList = findAll(query, aDataFilter);

		return carModelList;
	}

	@Override
	public Long getCarModelSetItemCount(BCiDataFilterITO<?> aDataFilter) {
		BCcCarModelSetForGridQueryBuilder queryBuilder = createCarModelSetForGridQueryBuilder();
		HibernateQuery<BCiCarModelSetItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long carModelSetCount = getCount(query);

		return carModelSetCount;
	}

	private BCcCarModelSetForGridQueryBuilder createCarModelSetForGridQueryBuilder() {
		return new BCcCarModelSetForGridQueryBuilder();
	}

	@Override
	public boolean resolveIsCarModelSetReferenced(BCcDataId aCarModelSetId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(List.of(
						BCcgBaselineBudgetEOMetadata.baselineBudget,
						BCcgPotentialVolumePlanningSheetEOMetadata.potentialVolumePlanningSheet
				)),
				new ArrayList<>(List.of(
						BCcgBaselineBudgetEOMetadata.baselineBudget.carModelSet.carModelSetId,
						BCcgPotentialVolumePlanningSheetEOMetadata.potentialVolumePlanningSheet.carModelSet.carModelSetId
				)),
				aCarModelSetId,
				getQueryDslTemplate()
		);

		return referenced;
	}

	/* Car Model Context */

	@Override
	public BCcCarModelContextEO insertCarModelContext(BCcCarModelContextEO aCarModelContextEO) {
		BCcCarModelContextEO carModelContextEO = insertData(aCarModelContextEO, true);
		carModelContextEO.getCarModel().getCarModelContextCollection().add(carModelContextEO);
		carModelContextEO.getCarModelSet().getCarModelContextCollection().add(carModelContextEO);

		return carModelContextEO;
	}

	@Override
	public void deleteCarModelContext(BCcCarModelContextEO aCarModelContextEO) {
		aCarModelContextEO.getCarModel().getCarModelContextCollection().remove(aCarModelContextEO);
		aCarModelContextEO.getCarModelSet().getCarModelContextCollection().remove(aCarModelContextEO);

		deleteData(aCarModelContextEO);
	}


	/* Car */

	@Override
	public BCcCarEO getCar(BCcDataId aCarId, LockMode aLockMode) {
		BCcCarEO carEO = resolveData(BCcCarEO.class, aCarId, aLockMode);
		return carEO;
	}

	@Override
	public BCcCarEO findCar(String aCommissionNumber, Integer aCommissionYear, String aVin) {

		BCcgCarEOMetadata carMetadata = BCcgCarEOMetadata.car;
		HibernateQuery<BCcCarEO> query = createDetachedQueryFrom(carMetadata);

		if (aCommissionNumber != null) {
			query.where(carMetadata.commissionNumber.eq(aCommissionNumber));
		}

		if (aCommissionYear != null) {
			query.where(carMetadata.commissionYear.eq(aCommissionYear));
		}

		if (aVin != null) {
			query.where(carMetadata.vin.eq(aVin));
		}

		BCcCarEO carEO = findUniqueByQuery(query, false);
		return carEO;
	}

	@Override
	public BCcCarEO insertCar(BCcCarEO aCarEO) {
		BCcCarEO data = insertData(aCarEO, true);
		return data;
	}

	@Override
	public <T> void updateCarValue(
			BCcCarEO aCarEO,
			BCnCarValueType aCarValueType,
			BCnValueChangeType aValueChangeType,
			T aValue,
			String aDescription,
			BCcUserEO aChangeUserEO,
			Date aChangeDate) {

		Object originalValue;

		switch (aCarValueType) {
		case PLANNED_TRANSSHIP_POINT_ARRIVAL_DATE:
			originalValue = aCarEO.getPlannedTransshipPointArrivalDate();
			break;

		case CALCULATED_TRANSSHIP_POINT_ARRIVAL_DATE:
			originalValue = aCarEO.getCalculatedTransshipPointArrivalDate();
			break;

		case CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE:
			originalValue = aCarEO.getCorrectedActualTransshipPointArrivalDate();
			break;

		case PLANNED_TRANSSHIP_POINT_DEPARTURE_DATE:
			originalValue = aCarEO.getPlannedTransshipPointDepartureDate();
			break;

		case CALCULATED_TRANSSHIP_POINT_DEPARTURE_DATE:
			originalValue = aCarEO.getActualTransshipPointDepartureDate();
			break;

		case CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE:
			originalValue = aCarEO.getCorrectedActualTransshipPointDepartureDate();
			break;

		case PLANNED_STOCK_ARRIVAL_DATE:
			originalValue = aCarEO.getPlannedStockArrivalDate();
			break;

		case CALCULATED_STOCK_ARRIVAL_DATE:
			originalValue = aCarEO.getCalculatedStockArrivalDate();
			break;

		case CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE:
			originalValue = aCarEO.getActualStockArrivalDate();
			break;
		case PLANNED_CUSTOMER_DELIVERY_DATE:
			originalValue = aCarEO.getPlannedCustomerDeliveryDate();
			break;
		case CALCULATED_CUSTOMER_DELIVERY_DATE:
			originalValue = aCarEO.getCalculatedCustomerDeliveryDate();
			break;
		default:
			throw new IllegalArgumentException("Unknown car value type [" + aCarValueType + "]!");
		}

		if (BCsObjectUtils.objectsEqual(originalValue, aValue)) {
			return;
		}

		BCcCarValueHistoryEO carValueHistoryEO = new BCcCarValueHistoryEO();
		carValueHistoryEO.setCar(aCarEO);
		carValueHistoryEO.setCarValueType(aCarValueType);
		carValueHistoryEO.setValueChangeType(aValueChangeType);
		carValueHistoryEO.setChangedBy(aChangeUserEO);
		carValueHistoryEO.setChangedAt(aChangeDate);
		carValueHistoryEO.setDescription(aDescription);

		carValueHistoryEO = insertCarValueHistory(carValueHistoryEO);

		switch (aCarValueType) {
		case PLANNED_TRANSSHIP_POINT_ARRIVAL_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setPlannedTransshipPointArrivalDate((Date) aValue);
			aCarEO.setPlannedTransshipPointArrivalDateValueHistory(carValueHistoryEO);
			break;

		case CALCULATED_TRANSSHIP_POINT_ARRIVAL_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setCalculatedTransshipPointArrivalDate((Date) aValue);
			/* HPTASK simon.kohout 23.09.2021 14:11 missing field */
			//aCarEO.setCalculatedTransshipPointArrivalDate(carValueHistoryEO);
			break;

		case CORRECTED_ACTUAL_TRANSSHIP_POINT_ARRIVAL_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setCorrectedActualTransshipPointArrivalDate((Date) aValue);
			aCarEO.setCorrectedActualTransshipPointArrivalDateValueHistory(carValueHistoryEO);
			break;

		case PLANNED_TRANSSHIP_POINT_DEPARTURE_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setPlannedTransshipPointDepartureDate((Date) aValue);
			aCarEO.setPlannedTransshipPointDepartureDateValueHistory(carValueHistoryEO);
			break;

		case CALCULATED_TRANSSHIP_POINT_DEPARTURE_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setCalculatedTransshipPointDepartureDate((Date) aValue);
			/* HPTASK simon.kohout 23.09.2021 14:11 missing field */
			//aCarEO.setCalculatedTransshipPointDepartureDate(carValueHistoryEO);
			break;

		case CORRECTED_ACTUAL_TRANSSHIP_POINT_DEPARTURE_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setCorrectedActualTransshipPointDepartureDate((Date) aValue);
			aCarEO.setCorrectedActualTransshipPointDepartureDateValueHistory(carValueHistoryEO);
			break;

		case PLANNED_STOCK_ARRIVAL_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setPlannedStockArrivalDate((Date) aValue);
			aCarEO.setPlannedStockArrivalDateValueHistory(carValueHistoryEO);
			break;

		case CALCULATED_STOCK_ARRIVAL_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setCalculatedStockArrivalDate((Date) aValue);
			/* HPTASK simon.kohout 23.09.2021 14:11 missing field */
			//aCarEO.setCalculatedStockArrivalDate(carValueHistoryEO);
			break;

		case CORRECTED_ACTUAL_STOCK_ARRIVAL_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setCorrectedActualStockArrivalDate((Date) aValue);
			aCarEO.setCorrectedActualStockArrivalDateValueHistory(carValueHistoryEO);
			break;

		case PLANNED_CUSTOMER_DELIVERY_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setPlannedCustomerDeliveryDate((Date) aValue);
			aCarEO.setPlannedCustomerDeliveryDateValueHistory(carValueHistoryEO);
			break;
		case CALCULATED_CUSTOMER_DELIVERY_DATE:
			carValueHistoryEO.setDateValue((Date) aValue);

			aCarEO.setCalculatedCustomerDeliveryDate((Date) aValue);
			/* HPTASK simon.kohout 23.09.2021 14:11 missing field */
			//aCarEO.setCalculatedCustomerDeliveryDate(carValueHistoryEO);
			break;
		default:
			throw new IllegalArgumentException("Unknown car value type [" + aCarValueType + "]!");
		}
	}

	@Override
	public List<BCiCarItemOTO> getCarItemList(
			BCcDataId aTransactionId,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCarForGridQueryBuilder queryBuilder = createCarForGridQueryBuilder(
				aTransportPlanningParameterId,
				aStockPlanningParameterId,
				aCorrectionPlanningParameterId,
				aPotentialVolumePlanCondition);
		HibernateQuery<BCiCarItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, true, true);

		List<BCiCarItemOTO> list = findAll(query, aDataFilter);

		resolveSelectedCarList(list, aTransactionId);

		return list;
	}

	/**
	 * Resolves the list of "cars" in the transaction
	 *
	 * @param aSelectedCarList the list of car items
	 * @param aTransactionId the identifier of the transaction
	 */
	private void resolveSelectedCarList(
			List<? extends BCiCarItemOTO> aSelectedCarList,
			BCcDataId aTransactionId) {

		if (aTransactionId == null || aSelectedCarList.isEmpty()) {
			return;
		}

		Map<BCcDataId, ? extends BCiCarItemOTO> selectedCarMap = aSelectedCarList.stream()
				.filter(item -> item.getCarId() != null)
				.collect(Collectors.toMap(BCiCarItemOTO::getCarId, item -> item));

		Set<BCcDataId> carIdSet = selectedCarMap.keySet();

		if (carIdSet.isEmpty()) {
			return;
		}

		BCcgCarSelectionTransactionEOMetadata carSectionTransactionMetadata = BCcgCarSelectionTransactionEOMetadata.carSelectionTransaction;
		HibernateQuery<BCcCarSelectionTransactionEO> query = BCsQueryDslFactory.createDetachedQueryFrom(carSectionTransactionMetadata);

		query.where(carSectionTransactionMetadata.transaction.transactionId.eq(aTransactionId));
		query.where(carSectionTransactionMetadata.car.carId.in(carIdSet, false));

		List<BCcCarSelectionTransactionEO> carSelectionList = findAll(query);

		for (BCcCarSelectionTransactionEO carSelectionTransactionEO : carSelectionList) {

			BCcCarEO carEO = carSelectionTransactionEO.getCar();

			BCiCarItemOTO carItemOTO = selectedCarMap.get(carEO.getCarId());

			((BCigdCarItemOTO) carItemOTO).setIsSelected(true);
		}
	}

	@Override
	public Long getCarItemCount(
			BCcDataId aTransactionId,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCiDataFilterITO<?> aDataFilter) {
		BCcCarForGridQueryBuilder queryBuilder = createCarForGridQueryBuilder(
				aTransportPlanningParameterId,
				aStockPlanningParameterId,
				aCorrectionPlanningParameterId,
				aPotentialVolumePlanCondition);
		HibernateQuery<BCiCarItemOTO> query = queryBuilder.buildQuery(aTransactionId, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	@Override
	public List<BCcDataId> getCarIdItemList(
			BCcDataId aExcludedTransactionId,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCiDataFilterITO<?> aDataFilter) {

		/* HPTASK simon.kohout 20.09.2021 15:58 need to be tested... */
		BCcCarForGridQueryBuilder queryBuilder = createCarForGridQueryBuilder(
				aTransportPlanningParameterId,
				aStockPlanningParameterId,
				aCorrectionPlanningParameterId,
				aPotentialVolumePlanCondition);
		HibernateQuery<BCiCarItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);
		ComparableExpression<BCcDataId> carIdExpression = queryBuilder.getCarIdExpression();

		if (aExcludedTransactionId != null) {
			BCcgCarSelectionTransactionEOMetadata carSelectionMetadata = BCcgCarSelectionTransactionEOMetadata.carSelectionTransaction;
			HibernateQuery<BCcCarSelectionTransactionEO> subQuery = createDetachedQueryFrom(carSelectionMetadata);

			subQuery.where(carSelectionMetadata.car.carId.eq(carIdExpression));
			subQuery.where(carSelectionMetadata.transaction.transactionId.eq(aExcludedTransactionId));

			query.where(subQuery.select(carSelectionMetadata.carSelectionTransactionId).notExists());
		}

		List<BCcDataId> resultList = findAll(query.select(carIdExpression));
		return resultList;
	}

	private BCcCarForGridQueryBuilder createCarForGridQueryBuilder(
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition) {
		return new BCcCarForGridQueryBuilder(
				aTransportPlanningParameterId,
				aStockPlanningParameterId,
				aCorrectionPlanningParameterId,
				aPotentialVolumePlanCondition);
	}

	@Override
	public List<BCcDataId> getCarIdList(
			Collection<String> aExcludedCarStatusCodeCollection,
			BCcDateRange aOrderDate,
			BCcDateRange aProductionDate,
			String aSellingDealerNumber,
			String aExcludedSellingDealerNumber,
			Collection<BCcDataId> aTransshipPontIdCollection,
			Collection<Pair<BCnCarBrand, String>> aCarLineCodeCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aExcludedCustomerCategoryCodeCollection,
			Collection<String> aPrCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			Collection<String> aExcludedNadinActionCodeCollection,
			Collection<BCcDataId> aSellingDealerIdCollection,
			Collection<BCcDataId> aExcludedSellingDealerIdCollection,
			Collection<BCcDataId> aSupplierDealerIdCollection,
			Collection<BCcDataId> aExcludedSupplierDealerIdCollection,
			Boolean aIsReservedBySeat,
			Boolean aIsCustomerAssignmentDateNull,
			BCcDateRange aArrivedToImporterDate,
			BCcDateRange aCurrentTransshipPointDepartureDate,
			BCcDateRange aCurrentStockArrivalDate,
			BCcDateRange aCurrentCustomerDeliveryDate,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition,
			BCcDataId aMinimalCarId,
			Integer aRecordCount) {

		BCcgCarEOMetadata metadata = BCcgCarEOMetadata.car;
		HibernateQuery<BCcCarEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendCarConditions(
				query,
				metadata,
				aTransshipPontIdCollection,
				null,
				null,
				aExcludedCarStatusCodeCollection,
				aOrderDate,
				aProductionDate,
				aSellingDealerNumber,
				aExcludedSellingDealerNumber,
				aCarLineCodeCollection,
				aCustomerCategoryCodeCollection,
				aExcludedCustomerCategoryCodeCollection,
				aPrCodeCollection,
				aNadinActionCodeCollection,
				aExcludedNadinActionCodeCollection,
				aSellingDealerIdCollection,
				aExcludedSellingDealerIdCollection,
				aSupplierDealerIdCollection,
				aExcludedSupplierDealerIdCollection,
				aIsReservedBySeat,
				aIsCustomerAssignmentDateNull,
				aArrivedToImporterDate,
				aCurrentTransshipPointDepartureDate,
				aCurrentStockArrivalDate,
				aCurrentCustomerDeliveryDate,
				null,
				null,
				null);
		BCsCommonDaoUtils.appendPotentialVolumePlanCondition(query, null, metadata, aPotentialVolumePlanCondition);

		query.orderBy(metadata.carId.asc());
		if (aMinimalCarId != null) {
			query.where(metadata.carId.gt(aMinimalCarId));
		}

		List<BCcDataId> carIdList = findAll(query.select(metadata.carId), null, aRecordCount);
		return carIdList;
	}

	@Override
	public List<BCcCarEO> getCarList(
			Collection<BCcDataId> aCarIdCollection,
			String aSellingDealerNumber,
			String aExcludedSellingDealerNumber,
			Collection<String> aVinCollection,
			Collection<Pair<BCnCarBrand, String>> aCarLineCodeCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aExcludedCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			Collection<String> aExcludedNadinActionCodeCollection,
			Boolean aIsReservedBySeat,
			Boolean aIsCustomerAssignmentDateNull,
			BCcDateRange aArrivedToImporterDate,
			BCcDateRange aCurrentTransshipPointDepartureDate,
			BCcDateRange aCurrentStockArrivalDate,
			BCcDateRange aCurrentCustomerDeliveryDate,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition) {

		BCcgCarEOMetadata metadata = BCcgCarEOMetadata.car;
		HibernateQuery<BCcCarEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendCarConditions(
				query,
				metadata,
				null,
				aCarIdCollection,
				aVinCollection,
				null,
				null,
				null,
				aSellingDealerNumber,
				aExcludedSellingDealerNumber,
				aCarLineCodeCollection,
				aCustomerCategoryCodeCollection,
				aExcludedCustomerCategoryCodeCollection,
				null,
				aNadinActionCodeCollection,
				aExcludedNadinActionCodeCollection,
				null,
				null,
				null,
				null,
				aIsReservedBySeat,
				aIsCustomerAssignmentDateNull,
				aArrivedToImporterDate,
				aCurrentTransshipPointDepartureDate,
				aCurrentStockArrivalDate,
				aCurrentCustomerDeliveryDate,
				aTransportPlanningParameterId,
				aStockPlanningParameterId,
				aCorrectionPlanningParameterId);

		BCsCommonDaoUtils.appendPotentialVolumePlanCondition(query, null, metadata, aPotentialVolumePlanCondition);

		List<BCcCarEO> carList = findAll(query);
		return carList;
	}

	@Override
	public Long getCarCount(
			BCcDateRange aProductionDate,
			Collection<BCcDataId> aTransshipPontIdCollection,
			Collection<Pair<BCnCarBrand, String>> aCarLineCodeCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aPrCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDateRange aCurrentTransshipPointArrivalDate,
			BCcDateRange aCurrentTransshipPointDepartureDate,
			BCcDateRange aCurrentStockArrivalDate,
			BCcDateRange aCurrentCustomerDeliveryDate,
			Boolean aIsEffectiveActualTransshipPointArrivalDateNull,
			Boolean aIsEffectiveActualTransshipPointDepartureDateNull,
			Boolean aIsEffectiveStockArrivalDateNull,
			Boolean aIsEffectiveActualCustomerDeliveryDateNull,
			BCcDataId aTransportPlanningParameterId,
			BCcDataId aStockPlanningParameterId,
			BCcDataId aCorrectionPlanningParameterId,
			BCiPotentialVolumePlanCondition aPotentialVolumePlanCondition) {

		BCcgCarEOMetadata metadata = BCcgCarEOMetadata.car;
		HibernateQuery<BCcCarEO> query = createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendCarConditions(
				query,
				metadata,
				aTransshipPontIdCollection,
				null,
				null,
				null,
				null,
				aProductionDate,
				null,
				null,
				aCarLineCodeCollection,
				aCustomerCategoryCodeCollection,
				null,
				aPrCodeCollection,
				aNadinActionCodeCollection,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				aCurrentTransshipPointDepartureDate,
				aCurrentStockArrivalDate,
				aCurrentCustomerDeliveryDate,
				aTransportPlanningParameterId,
				aStockPlanningParameterId,
				aCorrectionPlanningParameterId);

		if (aCurrentTransshipPointArrivalDate != null) {
			query.where(metadata.currentTransshipPointArrivalDate.between(aCurrentTransshipPointArrivalDate));
		}

		if (aIsEffectiveActualTransshipPointArrivalDateNull != null) {
			query.where(metadata.effectiveActualTransshipPointArrivalDate.isNullOrNot(aIsEffectiveActualTransshipPointArrivalDateNull));
		}
		if (aIsEffectiveActualTransshipPointDepartureDateNull != null) {
			query.where(metadata.effectiveActualTransshipPointDepartureDate.isNullOrNot(aIsEffectiveActualTransshipPointDepartureDateNull));
		}
		if (aIsEffectiveStockArrivalDateNull != null) {
			query.where(metadata.effectiveStockArrivalDate.isNullOrNot(aIsEffectiveStockArrivalDateNull));
		}
		if (aIsEffectiveActualCustomerDeliveryDateNull != null) {
			query.where(metadata.effectiveActualCustomerDeliveryDate.isNullOrNot(aIsEffectiveActualCustomerDeliveryDateNull));
		}

		BCsCommonDaoUtils.appendPotentialVolumePlanCondition(query, null, metadata, aPotentialVolumePlanCondition);

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCcCarEquipmentEO insertCarEquipment(BCcCarEquipmentEO aCarEquipmentEO) {
		BCcCarEquipmentEO result = insertData(aCarEquipmentEO, true);
		result.getCar().getCarEquipmentCollection().add(result);
		return result;
	}

	@Override
	public void deleteCarEquipment(BCcCarEquipmentEO aCarEquipmentEO) {
		aCarEquipmentEO.getCar().getCarEquipmentCollection().remove(aCarEquipmentEO);
		deleteData(aCarEquipmentEO);
	}

	@Override
	public BCcCarNadinActionEO insertCarNadinAction(BCcCarNadinActionEO aCarNadinActionEO) {
		BCcCarNadinActionEO result = insertData(aCarNadinActionEO, true);
		result.getCar().getCarNadinActionCollection().add(result);
		return result;
	}

	@Override
	public void deleteCarNadinAction(BCcCarNadinActionEO aCarNadinActionEO) {
		aCarNadinActionEO.getCar().getCarNadinActionCollection().remove(aCarNadinActionEO);
		deleteData(aCarNadinActionEO);
	}

	@Override
	public List<BCcDataId> getSelectedCarIdList(BCcDataId aTransactionId) {

		BCcgCarSelectionTransactionEOMetadata metadata = BCcgCarSelectionTransactionEOMetadata.carSelectionTransaction;
		HibernateQuery<BCcCarSelectionTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		List<BCcDataId> carIdList = findAll(query.select(metadata.car.carId));

		return carIdList;
	}

	@Override
	public BCcCarSelectionTransactionEO findCarSelectionTransaction(BCcDataId aCarId, BCcDataId aTransactionId) {

		BCcgCarSelectionTransactionEOMetadata metadata = BCcgCarSelectionTransactionEOMetadata.carSelectionTransaction;
		HibernateQuery<BCcCarSelectionTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.car.carId.eq(aCarId));
		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		BCcCarSelectionTransactionEO carSelectionTransactionEO = findUniqueByQuery(query, false);
		return carSelectionTransactionEO;
	}

	@Override
	public BCcCarSelectionTransactionEO insertCarSelectionTransaction(BCcCarSelectionTransactionEO aCarSelectionTransactionEO) {
		BCcCarSelectionTransactionEO carSelectionTransactionEO = insertData(aCarSelectionTransactionEO, true);
		return carSelectionTransactionEO;
	}

	@Override
	public void deleteCarSelectionTransaction(BCcCarSelectionTransactionEO aCarSelectionTransactionEO) {
		deleteData(aCarSelectionTransactionEO);
	}

	@Override
	public List<BCcCarSelectionTransactionEO> getCarSelectionTransactionList(
			BCcDataId aTransactionId,
			Collection<BCcDataId> aCarIdCollection) {

		BCcgCarSelectionTransactionEOMetadata metadata = BCcgCarSelectionTransactionEOMetadata.carSelectionTransaction;
		HibernateQuery<BCcCarSelectionTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		if (aCarIdCollection != null) {
			query.where(metadata.car.carId.in(aCarIdCollection));
		}

		List<BCcCarSelectionTransactionEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public Long getCarSelectionTransactionCount(BCcDataId aTransactionId) {

		BCcgCarSelectionTransactionEOMetadata metadata = BCcgCarSelectionTransactionEOMetadata.carSelectionTransaction;
		HibernateQuery<BCcCarSelectionTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		Long result = getCount(query.select(metadata.carSelectionTransactionId));
		return result;
	}

	/* Car value history */

	@Override
	public BCcCarValueHistoryEO insertCarValueHistory(BCcCarValueHistoryEO aCarValueHistoryEO) {
		BCcCarValueHistoryEO carValueHistoryEO = insertData(aCarValueHistoryEO, true);
		return carValueHistoryEO;
	}

	@Override
	public List<BCcCarValueHistoryEO> getCarValueHistoryList(BCcDataId aCarId, BCnCarValueType aCarValueType) {

		BCcgCarValueHistoryEOMetadata metadata = BCcgCarValueHistoryEOMetadata.carValueHistory;
		HibernateQuery<BCcCarValueHistoryEO> query = createDetachedQueryFrom(metadata);

		if (aCarId != null) {
			query.where(metadata.car.carId.eq(aCarId));
		}
		if (aCarValueType != null) {
			query.where(metadata.carValueType.eq(aCarValueType));
		}

		query.orderBy(metadata.changedAt.desc());

		List<BCcCarValueHistoryEO> carValueHistoryList = findAll(query);
		return carValueHistoryList;
	}

	@Override
	public BCcCarPlanningParameterEO insertCarPlanningParameter(BCcCarPlanningParameterEO aCarPlanningParameterEO) {
		BCcCarPlanningParameterEO reloadedCarPlanningParameter = insertData(aCarPlanningParameterEO, true);
		reloadedCarPlanningParameter.getCar().getCarPlanningParameterCollection().add(reloadedCarPlanningParameter);
		return reloadedCarPlanningParameter;
	}

	@Override
	public void deleteCarPlanningParameter(BCcCarPlanningParameterEO aCarPlanningParameterEO) {
		aCarPlanningParameterEO.getCar().getCarPlanningParameterCollection().remove(aCarPlanningParameterEO);
		deleteData(aCarPlanningParameterEO);
	}

	/* External car */

	@Override
	public BCcExternalCarEO insertExternalCar(BCcExternalCarEO aExternalCarEO) {
		BCcExternalCarEO data = insertData(aExternalCarEO, true);
		data.getCar().getExternalCarCollection().add(data);
		return data;
	}

	/* External car log */

	@Override
	public BCcExternalCarLogEO insertExternalCarLog(BCcExternalCarLogEO aExternalCarLogEO) {
		BCcExternalCarLogEO data = insertData(aExternalCarLogEO, true);
		return data;
	}

	@Override
	public Long countExternalCarLogs(BCcDataId aExternalSystemLogId) {

		BCcgExternalCarLogEOMetadata metadata = BCcgExternalCarLogEOMetadata.externalCarLog;
		HibernateQuery<BCcExternalCarLogEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalSystemLog.externalSystemLogId.eq(aExternalSystemLogId));

		Long count = this.getCount(query);
		return count;
	}

	/* External systems (car data) */

	@Override
	public List<BCcExternalDwhCarEO> getExternalDwhCarList(
			boolean aOnlyNewOrUpdatedCars,
			String aLastCommissionNumber,
			Integer aLastCommissionYear,
			int aRecordCount) {

		BCcgExternalDwhCarEOMetadata metadata = BCcgExternalDwhCarEOMetadata.externalDwhCar;
		HibernateQuery<BCcExternalDwhCarEO> query = createExternalDwhCarListQuery(metadata, aOnlyNewOrUpdatedCars);

		if (aLastCommissionNumber != null) {
			BooleanExpression expression = metadata.commissionNumber.gt(aLastCommissionNumber);
			if (aLastCommissionYear != null) {
				expression = expression.or(
						metadata.commissionNumber.eq(aLastCommissionNumber).and(metadata.commissionYear.gt(aLastCommissionYear)));
			}
			query.where(expression);
		}
		query.orderBy(metadata.commissionNumber.asc(), metadata.commissionYear.asc());

		List<BCcExternalDwhCarEO> result = findAll(query, 0, aRecordCount);
		return result;
	}

	@Override
	public Long countExternalDwhCars(boolean aOnlyNewOrUpdatedCars) {
		HibernateQuery<BCcExternalDwhCarEO> query = createExternalDwhCarListQuery(
				BCcgExternalDwhCarEOMetadata.externalDwhCar,
				aOnlyNewOrUpdatedCars);

		Long count = this.getCount(query);
		return count;
	}

	private HibernateQuery<BCcExternalDwhCarEO> createExternalDwhCarListQuery(
			BCcgExternalDwhCarEOMetadata aExternalDwhCarMetadata,
			boolean aOnlyNewOrUpdatedCars) {

		BCcDataId externalSystemId = getExternalSystemId(BCnExternalSystemType.DWH.getItemCode());
		BCcgCarEOMetadata carMetadata = BCcgCarEOMetadata.car;
		BCcgExternalCarEOMetadata externalCarMetadata = BCcgExternalCarEOMetadata.externalCar;

		HibernateQuery<BCcExternalDwhCarEO> query = createDetachedQueryFrom(aExternalDwhCarMetadata);

		query.leftJoin(aExternalDwhCarMetadata.car, carMetadata);
		query.leftJoin(carMetadata.externalCarCollection, externalCarMetadata)
				.on(externalCarMetadata.externalSystem.externalSystemId.eq(externalSystemId));

		if (aOnlyNewOrUpdatedCars) {
			/* HPTASK simon.kohout 21.10.2021 21:55 ? */
			query.where(externalCarMetadata.externalCarChangedAt.isNull()
					.or(externalCarMetadata.externalCarChangedAt.eq(aExternalDwhCarMetadata.changedAt).not()));
		}

		return query;
	}

	@Override
	public Map<BCcCarIdentification, List<BCcExternalDwhCarEquipmentEO>> getExternalDwhCarEquipmentMap(Collection<BCcCarIdentification> aCarIdentificationCollection) {

		BCcgExternalDwhCarEquipmentEOMetadata metadata = BCcgExternalDwhCarEquipmentEOMetadata.externalDwhCarEquipment;
		HibernateQuery<BCcExternalDwhCarEquipmentEO> query = createDetachedQueryFrom(metadata);

		if (aCarIdentificationCollection != null) {
			if (aCarIdentificationCollection.isEmpty()) {
				return Collections.emptyMap();
			}

			Predicate carIdentificationPredicate = createCarIdentificationPredicate(
					metadata.commissionNumber,
					metadata.commissionYear,
					aCarIdentificationCollection);

			query.where(carIdentificationPredicate);
		}

		List<BCcExternalDwhCarEquipmentEO> recordList = findAll(query);

		Map<BCcCarIdentification, List<BCcExternalDwhCarEquipmentEO>> map = recordList.stream()
				.collect(Collectors.groupingBy(e -> BCcCarIdentification.of(e.getCommissionNumber(), e.getCommissionYear()), Collectors.toList()));
		return map;
	}

	@Override
	public Long getExternalVkfCarCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Boolean aUpeExists) {

		BCcgExternalVkfCarEOMetadata metadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		appendExternalVkfCarRestrictions(
				query,
				metadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelId == null ? null : List.of(aCarModelId),
				aCustomerCategoryCodeCollection,
				null,
				aUpeExists);

		Long count = getCount(query);
		return count;
	}

	@Override
	public Map<BCcDataId, Long> getExternalVkfCarCountMap(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Boolean aUpeExists) {

		BCcgExternalVkfCarEOMetadata metadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		appendExternalVkfCarRestrictions(
				query,
				metadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelIdCollection,
				aCustomerCategoryCodeCollection,
				null,
				aUpeExists);

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		query.join(carModelMetadata).on(metadata.carBrand.eq(carModelMetadata.carBrand).and(metadata.carModelCode.eq(carModelMetadata.carModelCode)));

		query = query.clone(this.currentSession());

		return query.select(carModelMetadata.carModelId, metadata.count())
				.groupBy(carModelMetadata)
				.transform(GroupBy.groupBy(carModelMetadata.carModelId).as(metadata.count()));
	}

	@Override
	public BigDecimal getExternalVkfCarUpeSum(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection) {

		BCcgExternalVkfCarEOMetadata metadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		appendExternalVkfCarRestrictions(
				query,
				metadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelId == null ? null : List.of(aCarModelId),
				aCustomerCategoryCodeCollection,
				null,
				null);

		BigDecimal sum = findUniqueByQuery(query.select(metadata.upe.sum()), true);
		return sum;
	}

	@Override
	public Map<BCcDataId, BigDecimal> getExternalVkfCarUpeSumMap(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<String> aCustomerCategoryCodeCollection) {

		BCcgExternalVkfCarEOMetadata metadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		appendExternalVkfCarRestrictions(
				query,
				metadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelIdCollection,
				aCustomerCategoryCodeCollection,
				null,
				null);

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		query.join(carModelMetadata).on(metadata.carBrand.eq(carModelMetadata.carBrand).and(metadata.carModelCode.eq(carModelMetadata.carModelCode)));

		query = query.clone(this.currentSession());

		return query.select(carModelMetadata.carModelId, metadata.upe.sum())
				.groupBy(carModelMetadata)
				.transform(GroupBy.groupBy(carModelMetadata.carModelId).as(metadata.upe.sum()));
	}

	@Override
	public Long getExternalVkfCarApplicationCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Boolean aIsAkDateEmpty,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Boolean aIsAeDateEmpty,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Boolean aIsInvoiceDateEmpty,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			boolean aIncentiveApplicationExist,
			Boolean aIncentiveActionCompleteness) {

		HibernateQuery<Object> query = createExternalVkfCarApplicationQuery(
				BCcgExternalVkfCarEOMetadata.externalVkfCar,
				aAkDateStartDate,
				aAkDateEndDate,
				aIsAkDateEmpty,
				aAeDateStartDate,
				aAeDateEndDate,
				aIsAeDateEmpty,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				aIsInvoiceDateEmpty,
				aCarModelId,
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				aPromoteActionId,
				aExternalApplicationStateCollection,
				aIncentiveApplicationExist,
				aIncentiveActionCompleteness,
				null);

		Long count = this.getCount(query);
		return count;
	}

	@Override
	public BigDecimal getExternalVkfCarApplicationUpeSum(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			boolean aIncentiveApplicationExist,
			Boolean aIncentiveActionCompleteness) {

		BCcgExternalVkfCarEOMetadata externalVkfCarEOMetadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createExternalVkfCarApplicationQuery(
				externalVkfCarEOMetadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelId,
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				aPromoteActionId,
				aExternalApplicationStateCollection,
				aIncentiveApplicationExist,
				aIncentiveActionCompleteness,
				null);

		BigDecimal sum = findUniqueByQuery(query.select(externalVkfCarEOMetadata.upe.sum()), true);
		return sum;
	}

	@Override
	public Long getExternalVkfCarApplicationUpeCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			boolean aIncentiveApplicationExist,
			Boolean aIncentiveActionCompleteness) {

		BCcgExternalVkfCarEOMetadata externalVkfCarEOMetadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createExternalVkfCarApplicationQuery(
				externalVkfCarEOMetadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelId,
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				aPromoteActionId,
				aExternalApplicationStateCollection,
				aIncentiveApplicationExist,
				aIncentiveActionCompleteness,
				true);

		Long count = this.getCount(query);
		return count;
	}

	private HibernateQuery<Object> createExternalVkfCarApplicationQuery(
			BCcgExternalVkfCarEOMetadata aExternalVkfCarEOMetadata,
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Boolean aIsAkDateEmpty,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Boolean aIsAeDateEmpty,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Boolean aIsInvoiceDateEmpty,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			boolean aIncentiveApplicationExist,
			Boolean aIncentiveActionCompleteness,
			Boolean aUpeExists) {

		HibernateQuery<Object> query = createDetachedQueryFrom(aExternalVkfCarEOMetadata);

		appendExternalVkfCarRestrictions(
				query,
				aExternalVkfCarEOMetadata,
				aAkDateStartDate,
				aAkDateEndDate,
				aIsAkDateEmpty,
				aAeDateStartDate,
				aAeDateEndDate,
				aIsAeDateEmpty,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				aIsInvoiceDateEmpty,
				aCarModelId == null ? null : List.of(aCarModelId),
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				aUpeExists);

		if (aIncentiveActionCompleteness != null) {
			appendExternalIncentiveActionCompletenessCondition(
					query,
					aExternalVkfCarEOMetadata,
					aPromoteActionId,
					aExternalApplicationStateCollection,
					aIncentiveActionCompleteness,
					"iac");
		}

		BCcgExternalVkfApplicationEOMetadata externalVkfApplicationMetadata = BCcgExternalVkfApplicationEOMetadata.externalVkfApplication;
		HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(externalVkfApplicationMetadata);
		subQuery.select(externalVkfApplicationMetadata.vkfApplicationIdent);

		if (aPromoteActionId != null) {
			subQuery.where(externalVkfApplicationMetadata.externalVkfIncentiveAction.promoteAction.promoteActionId.eq(aPromoteActionId));
		}
		if (aExternalApplicationStateCollection != null) {
			subQuery.where(BCsQueryPredicateUtils.createInPredicate(
					externalVkfApplicationMetadata.applicationState,
					aExternalApplicationStateCollection,
					false));
		}

		subQuery.where(externalVkfApplicationMetadata.externalVkfCar.eq(aExternalVkfCarEOMetadata));
		query.where(aIncentiveApplicationExist ? subQuery.exists() : subQuery.notExists());

		return query;
	}

	@Override
	public Long getExternalVkfCarApplicationDealerCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection) {

		BCcgExternalVkfCarEOMetadata metadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		appendExternalVkfCarRestrictions(
				query,
				metadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelId == null ? null : List.of(aCarModelId),
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				null);

		BCcgExternalVkfApplicationEOMetadata externalVkfApplicationMetadata = BCcgExternalVkfApplicationEOMetadata.externalVkfApplication;
		query.join(externalVkfApplicationMetadata).on(externalVkfApplicationMetadata.externalVkfCar.eq(metadata));
		appendExternalVkfApplicationRestrictions(
				query,
				externalVkfApplicationMetadata,
				aPromoteActionId,
				null,
				null,
				aExternalApplicationStateCollection);

		Long count = findUniqueByQuery(query.select(externalVkfApplicationMetadata.dealerNumber.countDistinct()), true);
		return count;
	}

	@Override
	public BigDecimal getExternalVkfCarApplicationAmountSum(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			Boolean aIncentiveActionCompleteness) {

		BCcgExternalVkfCarEOMetadata metadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		appendExternalVkfCarRestrictions(
				query,
				metadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelId == null ? null : List.of(aCarModelId),
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				null);

		if (aIncentiveActionCompleteness != null) {
			appendExternalIncentiveActionCompletenessCondition(
					query,
					metadata,
					aPromoteActionId,
					aExternalApplicationStateCollection,
					aIncentiveActionCompleteness,
					"eicacc");
		}

		BCcgExternalVkfApplicationEOMetadata externalVkfApplicationMetadata = BCcgExternalVkfApplicationEOMetadata.externalVkfApplication;
		query.join(externalVkfApplicationMetadata).on(externalVkfApplicationMetadata.externalVkfCar.eq(metadata));
		appendExternalVkfApplicationRestrictions(
				query,
				externalVkfApplicationMetadata,
				aPromoteActionId,
				aPromoteActionDataSourceTypeCollection,
				aPromoteActionTypeGroupIdCollection,
				aExternalApplicationStateCollection);

		BigDecimal sum = findUniqueByQuery(query.select(externalVkfApplicationMetadata.amount.sum()), true);
		return sum;
	}

	@Override
	public Map<BCcDataId, BigDecimal> getExternalVkfCarApplicationAmountSumMap(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			Boolean aIncentiveActionCompleteness) {

		BCcgExternalVkfCarEOMetadata metadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		appendExternalVkfCarRestrictions(
				query,
				metadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelIdCollection,
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				null);

		if (aIncentiveActionCompleteness != null) {
			appendExternalIncentiveActionCompletenessCondition(
					query,
					metadata,
					aPromoteActionId,
					aExternalApplicationStateCollection,
					aIncentiveActionCompleteness,
					"eicacc");
		}

		BCcgExternalVkfApplicationEOMetadata externalVkfApplicationMetadata = BCcgExternalVkfApplicationEOMetadata.externalVkfApplication;
		query.join(externalVkfApplicationMetadata).on(externalVkfApplicationMetadata.externalVkfCar.eq(metadata));
		appendExternalVkfApplicationRestrictions(
				query,
				externalVkfApplicationMetadata,
				aPromoteActionId,
				aPromoteActionDataSourceTypeCollection,
				aPromoteActionTypeGroupIdCollection,
				aExternalApplicationStateCollection);

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		query.join(carModelMetadata).on(metadata.carBrand.eq(carModelMetadata.carBrand).and(metadata.carModelCode.eq(carModelMetadata.carModelCode)));

		query = query.clone(this.currentSession());

		return query.select(carModelMetadata.carModelId, externalVkfApplicationMetadata.amount.sum())
				.groupBy(carModelMetadata)
				.transform(GroupBy.groupBy(carModelMetadata.carModelId).as(externalVkfApplicationMetadata.amount.sum()));
	}

	@Override
	public Long getExternalVkfCarBankSubventionCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			boolean aBankSubventionExist,
			Boolean aBankSubventionCompleteness) {

		HibernateQuery<Object> query = createExternalVkfCarBankSubventionQuery(
				BCcgExternalVkfCarEOMetadata.externalVkfCar,
				aAkDateStartDate,
				aAkDateEndDate,
				aAeDateStartDate,
				aAeDateEndDate,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				aCarModelId,
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				aPromoteActionId,
				aBankSubventionExist,
				aBankSubventionCompleteness,
				null);

		Long count = this.getCount(query);
		return count;
	}

	@Override
	public BigDecimal getExternalVkfCarBankSubventionUpeSum(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			boolean aBankSubventionExist,
			Boolean aBankSubventionCompleteness) {

		BCcgExternalVkfCarEOMetadata externalVkfCarMetadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createExternalVkfCarBankSubventionQuery(
				externalVkfCarMetadata,
				aAkDateStartDate,
				aAkDateEndDate,
				aAeDateStartDate,
				aAeDateEndDate,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				aCarModelId,
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				aPromoteActionId,
				aBankSubventionExist,
				aBankSubventionCompleteness,
				null);

		BigDecimal sum = findUniqueByQuery(query.select(externalVkfCarMetadata.upe.sum()), true);
		return sum;
	}

	@Override
	public Long getExternalVkfCarBankSubventionUpeCount(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			boolean aBankSubventionExist,
			Boolean aBankSubventionCompleteness) {

		BCcgExternalVkfCarEOMetadata externalVkfCarMetadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createExternalVkfCarBankSubventionQuery(
				externalVkfCarMetadata,
				aAkDateStartDate,
				aAkDateEndDate,
				aAeDateStartDate,
				aAeDateEndDate,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				aCarModelId,
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				aPromoteActionId,
				aBankSubventionExist,
				aBankSubventionCompleteness,
				true);

		Long count = this.getCount(query);
		return count;
	}

	private HibernateQuery<Object> createExternalVkfCarBankSubventionQuery(
			BCcgExternalVkfCarEOMetadata aExternalVkfCarMetadata,
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			boolean aBankSubventionExist,
			Boolean aBankSubventionCompleteness,
			Boolean aUpeExists) {

		HibernateQuery<Object> query = createDetachedQueryFrom(aExternalVkfCarMetadata);

		appendExternalVkfCarRestrictions(
				query,
				aExternalVkfCarMetadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelId == null ? null : List.of(aCarModelId),
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				aUpeExists);

		if (aBankSubventionCompleteness != null) {
			appendExternalBankActionGroupCompletenessCondition(
					query,
					aExternalVkfCarMetadata,
					aPromoteActionId,
					aBankSubventionCompleteness,
					"bscs");
		}

		BCcgExternalVkfBankSubventionEOMetadata externalVkfBankSubventionMetadata = BCcgExternalVkfBankSubventionEOMetadata.externalVkfBankSubvention;

		HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(externalVkfBankSubventionMetadata);
		subQuery.select(externalVkfBankSubventionMetadata.vkfBankSubventionIdent);

		if (aPromoteActionId != null) {
			subQuery.where(externalVkfBankSubventionMetadata.externalVkfBankActionGroup.promoteAction.promoteActionId.eq(aPromoteActionId));
		}
		subQuery.where(externalVkfBankSubventionMetadata.externalVkfCar.eq(aExternalVkfCarMetadata));
		query.where(aBankSubventionExist ? subQuery.exists() : subQuery.notExists());

		return query;
	}

	@Override
	public BigDecimal getExternalVkfCarBankSubventionAmountSum(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			BCcDataId aCarModelId,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection,
			Boolean aBankSubventionCompleteness) {

		BCcgExternalVkfCarEOMetadata metadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		appendExternalVkfCarRestrictions(
				query,
				metadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelId == null ? null : List.of(aCarModelId),
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				null);

		if (aBankSubventionCompleteness != null) {
			appendExternalBankActionGroupCompletenessCondition(
					query,
					metadata,
					aPromoteActionId,
					aBankSubventionCompleteness,
					"eicacc");
		}

		BCcgExternalVkfBankSubventionEOMetadata externalVkfBankSubventionMetadata = BCcgExternalVkfBankSubventionEOMetadata.externalVkfBankSubvention;
		query.join(externalVkfBankSubventionMetadata).on(externalVkfBankSubventionMetadata.externalVkfCar.eq(metadata));

		if (aPromoteActionId != null || aPromoteActionDataSourceTypeCollection != null || aPromoteActionTypeGroupIdCollection != null) {

			BCcgPromoteActionEOMetadata promoteActionMetadata = BCcgPromoteActionEOMetadata.promoteAction;
			query.join(promoteActionMetadata).on(externalVkfBankSubventionMetadata.externalVkfBankActionGroup.promoteAction.eq(
					promoteActionMetadata));

			appendPromoteActionRestrictions(
					query,
					promoteActionMetadata,
					aPromoteActionId,
					aPromoteActionDataSourceTypeCollection,
					aPromoteActionTypeGroupIdCollection);
		}

		BigDecimal sum = findUniqueByQuery(query.select(externalVkfBankSubventionMetadata.amount.sum()), true);
		return sum;
	}

	@Override
	public Map<BCcDataId, BigDecimal> getExternalVkfCarBankSubventionAmountSumMap(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			BCcDataId aPromoteActionId,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection,
			Boolean aBankSubventionCompleteness) {

		BCcgExternalVkfCarEOMetadata metadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		appendExternalVkfCarRestrictions(
				query,
				metadata,
				aAkDateStartDate,
				aAkDateEndDate,
				null,
				aAeDateStartDate,
				aAeDateEndDate,
				null,
				aInvoiceDateStartDate,
				aInvoiceDateEndDate,
				null,
				aCarModelIdCollection,
				aCustomerCategoryCodeCollection,
				aNadinActionCodeCollection,
				null);

		if (aBankSubventionCompleteness != null) {
			appendExternalBankActionGroupCompletenessCondition(
					query,
					metadata,
					aPromoteActionId,
					aBankSubventionCompleteness,
					"eicacc");
		}

		BCcgExternalVkfBankSubventionEOMetadata externalVkfBankSubventionMetadata = BCcgExternalVkfBankSubventionEOMetadata.externalVkfBankSubvention;
		query.join(externalVkfBankSubventionMetadata).on(externalVkfBankSubventionMetadata.externalVkfCar.eq(metadata));

		if (aPromoteActionId != null || aPromoteActionDataSourceTypeCollection != null || aPromoteActionTypeGroupIdCollection != null) {

			BCcgPromoteActionEOMetadata promoteActionMetadata = BCcgPromoteActionEOMetadata.promoteAction;
			query.join(promoteActionMetadata).on(externalVkfBankSubventionMetadata.externalVkfBankActionGroup.promoteAction.eq(
					promoteActionMetadata));

			appendPromoteActionRestrictions(
					query,
					promoteActionMetadata,
					aPromoteActionId,
					aPromoteActionDataSourceTypeCollection,
					aPromoteActionTypeGroupIdCollection);
		}

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		query.join(carModelMetadata).on(metadata.carBrand.eq(carModelMetadata.carBrand).and(metadata.carModelCode.eq(carModelMetadata.carModelCode)));

		query = query.clone(this.currentSession());

		return query.select(carModelMetadata.carModelId, externalVkfBankSubventionMetadata.amount.sum())
				.groupBy(carModelMetadata)
				.transform(GroupBy.groupBy(carModelMetadata.carModelId).as(externalVkfBankSubventionMetadata.amount.sum()));
	}

	@Override
	public List<String> getExternalVkfNadinCodeList(
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Boolean aExternalNadinActionDefinitionExist,
			Integer aExternalNadinActionDefinitionStartYear,
			Integer aExternalNadinActionDefinitionEndYear) {

		BCcgExternalVkfCarNadinActionEOMetadata externalVkfCarNadinActionMetadata = BCcgExternalVkfCarNadinActionEOMetadata.externalVkfCarNadinAction;
		HibernateQuery<String> query = createDetachedQueryFrom(externalVkfCarNadinActionMetadata);

		if (aAkDateStartDate != null || aAkDateEndDate != null || aAeDateStartDate != null || aAeDateEndDate != null
				|| aInvoiceDateStartDate != null || aInvoiceDateEndDate != null) {
			BCcgExternalVkfCarEOMetadata externalVkfCarMetadata = BCcgExternalVkfCarEOMetadata.externalVkfCar;
			query.join(externalVkfCarMetadata).on(externalVkfCarNadinActionMetadata.externalVkfCar.eq(externalVkfCarMetadata));

			appendExternalVkfCarRestrictions(
					query,
					externalVkfCarMetadata,
					aAkDateStartDate,
					aAkDateEndDate,
					null,
					aAeDateStartDate,
					aAeDateEndDate,
					null,
					aInvoiceDateStartDate,
					aInvoiceDateEndDate,
					null,
					null,
					null,
					null,
					null);

		}
		if (aExternalNadinActionDefinitionExist != null) {
			BCcgExternalNadinActionDefinitionEOMetadata externalNadinActionDefinitionMetadata = BCcgExternalNadinActionDefinitionEOMetadata.externalNadinActionDefinition;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(externalNadinActionDefinitionMetadata).select(
					externalNadinActionDefinitionMetadata.nadinActionDefinitionId);

			subQuery.where(externalNadinActionDefinitionMetadata.nadinActionCode.eq(externalVkfCarNadinActionMetadata.nadinActionCode));
			if (aExternalNadinActionDefinitionStartYear != null) {
				subQuery.where(externalNadinActionDefinitionMetadata.year.goe(aExternalNadinActionDefinitionStartYear));
			}

			if (aExternalNadinActionDefinitionEndYear != null) {
				subQuery.where(externalNadinActionDefinitionMetadata.year.loe(aExternalNadinActionDefinitionEndYear));
			}

			if (aExternalNadinActionDefinitionExist) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}
		else if (aExternalNadinActionDefinitionStartYear != null || aExternalNadinActionDefinitionEndYear != null) {
			throw new IllegalArgumentException("The planning year filter can not be applied without the 'aExternalNadinActionDefinitionExist'");
		}

		query.orderBy(externalVkfCarNadinActionMetadata.nadinActionCode.asc());

		List<String> result = findAll(query.select(externalVkfCarNadinActionMetadata.nadinActionCode).distinct());
		return result;
	}

	@Override
	public Map<BCcCarIdentification, List<BCcExternalVkfCarNadinActionEO>> getExternalVkfCarNadinActionMap(Collection<BCcCarIdentification> aCarIdentificationCollection) {
		BCcgExternalVkfCarNadinActionEOMetadata metadata = BCcgExternalVkfCarNadinActionEOMetadata.externalVkfCarNadinAction;
		HibernateQuery<BCcExternalVkfCarNadinActionEO> query = createDetachedQueryFrom(metadata);

		if (aCarIdentificationCollection != null) {
			if (aCarIdentificationCollection.isEmpty()) {
				return Collections.emptyMap();
			}

			Predicate carIdentificationPredicate = createCarIdentificationPredicate(
					metadata.commissionNumber,
					metadata.commissionYear,
					aCarIdentificationCollection);

			query.where(carIdentificationPredicate);
		}

		List<BCcExternalVkfCarNadinActionEO> recordList = findAll(query);

		Map<BCcCarIdentification, List<BCcExternalVkfCarNadinActionEO>> map = recordList.stream()
				.collect(Collectors.groupingBy(e -> BCcCarIdentification.of(e.getCommissionNumber(), e.getCommissionYear()), Collectors.toList()));
		return map;
	}

	@Override
	public List<String> getPrCodeList() {
		BCcgCarEquipmentEOMetadata metadata = BCcgCarEquipmentEOMetadata.carEquipment;
		HibernateQuery<String> query = createDetachedQueryFrom(metadata);

		query.orderBy(metadata.carPrCode.asc());
		List<String> prCodeList = findAll(query.select(metadata.carPrCode).distinct());
		return prCodeList;
	}

	private BCcDataId getExternalSystemId(String aExternalSystemCode) {

		BCcgExternalSystemEOMetadata metadata = BCcgExternalSystemEOMetadata.externalSystem;
		HibernateQuery<BCcExternalSystemEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.externalSystemCode.eq(aExternalSystemCode));

		BCcDataId result = findUniqueByQuery(query.select(metadata.externalSystemId), false);
		return result;
	}

	private Predicate createCarIdentificationPredicate(
			StringMetadata aCommissionNumberMetadata,
			IntegerMetadata aCommissionYearMetadata,
			Collection<BCcCarIdentification> aCarIdentificationCollection) {

		BooleanBuilder booleanBuilder = new BooleanBuilder();

		for (BCcCarIdentification carIdentification : aCarIdentificationCollection) {
			booleanBuilder.or(
					aCommissionNumberMetadata.eq(carIdentification.getCommissionNumber())
							.and(aCommissionYearMetadata.eq(carIdentification.getCommissionYear())));
		}

		return booleanBuilder;
	}

	private void appendExternalVkfCarRestrictions(
			HibernateQuery<?> aQuery,
			BCcgExternalVkfCarEOMetadata aMetadata,
			Date aAkDateStartDate,
			Date aAkDateEndDate,
			Boolean aIsAkDateEmpty,
			Date aAeDateStartDate,
			Date aAeDateEndDate,
			Boolean aIsAeDateEmpty,
			Date aInvoiceDateStartDate,
			Date aInvoiceDateEndDate,
			Boolean aIsInvoiceDateEmpty,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aNadinActionCodeCollection,
			Boolean aUpeExists) {

		if (aAkDateStartDate != null || aAkDateEndDate != null) {
			aQuery.where(aMetadata.akDate.between(aAkDateStartDate, aAkDateEndDate));
		}
		if (aIsAkDateEmpty != null) {
			if (aIsAkDateEmpty) {
				aQuery.where(aMetadata.akDate.isNull());
			}
			else {
				aQuery.where(aMetadata.akDate.isNotNull());
			}
		}

		if (aAeDateStartDate != null || aAeDateEndDate != null) {
			aQuery.where(aMetadata.aeDate.between(aAeDateStartDate, aAeDateEndDate));
		}
		if (aIsAeDateEmpty != null) {
			if (aIsAeDateEmpty) {
				aQuery.where(aMetadata.aeDate.isNull());
			}
			else {
				aQuery.where(aMetadata.aeDate.isNotNull());
			}
		}

		if (aInvoiceDateStartDate != null || aInvoiceDateEndDate != null) {
			aQuery.where(aMetadata.invoiceDate.between(aInvoiceDateStartDate, aInvoiceDateEndDate));
		}
		if (aIsInvoiceDateEmpty != null) {
			if (aIsInvoiceDateEmpty) {
				aQuery.where(aMetadata.invoiceDate.isNull());
			}
			else {
				aQuery.where(aMetadata.invoiceDate.isNotNull());
			}
		}

		if (aCarModelIdCollection != null) {
			BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
			aQuery.join(carModelMetadata).on(aMetadata.carBrand.eq(carModelMetadata.carBrand).and(aMetadata.carModelCode.eq(carModelMetadata.carModelCode)));
			aQuery.where(carModelMetadata.carModelId.in(aCarModelIdCollection));
		}
		if (aCustomerCategoryCodeCollection != null) {
			aQuery.where(aMetadata.customerCategoryCode.in(aCustomerCategoryCodeCollection, false));
		}
		if (aNadinActionCodeCollection != null) {
			BCcgExternalVkfCarNadinActionEOMetadata externalVkfCarNadinActionMetadata = BCcgExternalVkfCarNadinActionEOMetadata.externalVkfCarNadinAction;
			HibernateQuery<BCcExternalVkfCarNadinActionEO> subQuery = createDetachedQueryFrom(externalVkfCarNadinActionMetadata);

			subQuery.where(externalVkfCarNadinActionMetadata.externalVkfCar.eq(aMetadata));
			subQuery.where(externalVkfCarNadinActionMetadata.nadinActionCode.in(aNadinActionCodeCollection, false));

			aQuery.where(subQuery.exists());
		}
		if (aUpeExists != null) {

			BooleanExpression upeExistsExpression = aMetadata.upe.isNotNull().and(aMetadata.upe.gt(BigDecimal.ZERO));
			aQuery.where(aUpeExists ? upeExistsExpression : upeExistsExpression.not());
		}
	}

	private void appendExternalVkfApplicationRestrictions(
			HibernateQuery<?> aQuery,
			BCcgExternalVkfApplicationEOMetadata aMetadata,
			BCcDataId aPromoteActionId,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection) {

		if (aPromoteActionId != null || aPromoteActionDataSourceTypeCollection != null || aPromoteActionTypeGroupIdCollection != null) {

			BCcgPromoteActionEOMetadata promoteActionMetadata = BCcgPromoteActionEOMetadata.promoteAction;
			aQuery.join(promoteActionMetadata).on(aMetadata.externalVkfIncentiveAction.promoteAction.eq(promoteActionMetadata));

			appendPromoteActionRestrictions(
					aQuery,
					promoteActionMetadata,
					aPromoteActionId,
					aPromoteActionDataSourceTypeCollection,
					aPromoteActionTypeGroupIdCollection);
		}

		if (aExternalApplicationStateCollection != null) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(
					aMetadata.applicationState,
					aExternalApplicationStateCollection,
					false));
		}
	}

	private void appendExternalIncentiveActionCompletenessCondition(
			HibernateQuery<?> aQuery,
			BCcgExternalVkfCarEOMetadata aMetadata,
			BCcDataId aPromoteActionId,
			Collection<BCnExternalApplicationState> aExternalApplicationStateCollection,
			boolean aIncentiveActionCompleteness,
			String aMetadataPrefix) {

		BCcgExternalVkfIncentiveActionEOMetadata externalVkfIncentiveActionMetadata = new BCcgExternalVkfIncentiveActionEOMetadata(
				aMetadataPrefix + "evia");
		HibernateQuery<Long> subQuery = createDetachedQueryFrom(externalVkfIncentiveActionMetadata);

		if (aPromoteActionId != null) {
			subQuery.where(externalVkfIncentiveActionMetadata.promoteAction.promoteActionId.eq(aPromoteActionId));
		}

		BCcgExternalVkfApplicationEOMetadata externalVkfApplicationMetadata = new BCcgExternalVkfApplicationEOMetadata(
				aMetadataPrefix + "evaj");
		subQuery.join(externalVkfApplicationMetadata)
				.on(externalVkfApplicationMetadata.externalVkfIncentiveAction.eq(externalVkfIncentiveActionMetadata));
		subQuery.where(externalVkfApplicationMetadata.externalVkfCar.eq(aMetadata));

		if (aExternalApplicationStateCollection != null) {
			subQuery.where(BCsQueryPredicateUtils.createInPredicate(
					externalVkfApplicationMetadata.applicationState,
					aExternalApplicationStateCollection,
					false));
		}

		subQuery.where(externalVkfApplicationMetadata.amount.isNull()
				.or(externalVkfApplicationMetadata.amount.eq(BigDecimal.ZERO)));

		aQuery.where(aIncentiveActionCompleteness
				? subQuery.notExists()
				: subQuery.exists());
	}

	private void appendExternalBankActionGroupCompletenessCondition(
			HibernateQuery<?> aQuery,
			BCcgExternalVkfCarEOMetadata aMetadata,
			BCcDataId aPromoteActionId,
			boolean aBankActionGroupCompleteness,
			String aMetadataPrefix) {

		BCcgExternalVkfBankActionGroupEOMetadata externalVkfBankActionGroupMetadata = new BCcgExternalVkfBankActionGroupEOMetadata(
				aMetadataPrefix + "evbg");
		HibernateQuery<Long> subQuery = createDetachedQueryFrom(externalVkfBankActionGroupMetadata);

		if (aPromoteActionId != null) {
			subQuery.where(externalVkfBankActionGroupMetadata.promoteAction.promoteActionId.eq(aPromoteActionId));
		}

		BCcgExternalVkfBankSubventionEOMetadata externalVkfBankSubventionMetadata = new BCcgExternalVkfBankSubventionEOMetadata(
				aMetadataPrefix + "evbs");
		subQuery.join(externalVkfBankSubventionMetadata)
				.on(externalVkfBankSubventionMetadata.externalVkfBankActionGroup.eq(externalVkfBankActionGroupMetadata));
		subQuery.where(externalVkfBankSubventionMetadata.externalVkfCar.eq(aMetadata));

		subQuery.where(externalVkfBankSubventionMetadata.amount.isNull()
				.or(externalVkfBankSubventionMetadata.amount.eq(BigDecimal.ZERO)));

		aQuery.where(aBankActionGroupCompleteness
				? subQuery.notExists()
				: subQuery.exists());
	}

	private void appendPromoteActionRestrictions(
			HibernateQuery<?> aQuery,
			BCcgPromoteActionEOMetadata aPromoteActionMetadata,
			BCcDataId aPromoteActionId,
			Collection<BCnDataSourceType> aPromoteActionDataSourceTypeCollection,
			Collection<BCcDataId> aPromoteActionTypeGroupIdCollection) {

		if (aPromoteActionId != null) {
			aQuery.where(aPromoteActionMetadata.promoteActionId.eq(aPromoteActionId));
		}
		if (aPromoteActionDataSourceTypeCollection != null || aPromoteActionTypeGroupIdCollection != null) {
			if (aPromoteActionDataSourceTypeCollection != null) {
				aQuery.where(BCsQueryPredicateUtils.createInPredicate(
						aPromoteActionMetadata.dataSourceType,
						aPromoteActionDataSourceTypeCollection,
						false));
			}
			if (aPromoteActionTypeGroupIdCollection != null) {
				BCcgPromoteActionTypeEOMetadata promoteActionTypeMetadata = BCcgPromoteActionTypeEOMetadata.promoteActionType;
				BCcgPromoteActionTypeGroupEOMetadata promoteActionTypeGroupMetadata = BCcgPromoteActionTypeGroupEOMetadata.promoteActionTypeGroup;

				aQuery.join(aPromoteActionMetadata.promoteActionType, promoteActionTypeMetadata);
				aQuery.join(promoteActionTypeMetadata.promoteActionTypeGroup, promoteActionTypeGroupMetadata);

				aQuery.where(promoteActionTypeGroupMetadata.promoteActionTypeGroupId.in(aPromoteActionTypeGroupIdCollection, false));
			}
		}
	}

}
