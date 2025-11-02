package com.bcpraha.prj.sdbp.dal.dao.planning;

import ext.java.util.DateMetadata;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningInstrumentType;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningMonth;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnPlanningSheetState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCiPotentialVolumePlanCarCondition;
import com.bcpraha.prj.sdbp.bl.common.planning.volume.BCnPotentialVolumePlanningSheetState;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.car.BCcgCarModelSetEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcForecastPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcMonthlyPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentInputEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningInstrumentVersionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCarModelContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetCustomerCategoryContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningSheetUserRelationEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningTreeConfigurationEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningTreeItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcPlanningYearEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcUpeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcUpeItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueContextEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcValueLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgForecastPlanningInstrumentEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgForecastPlanningInstrumentInputEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgMonthlyPlanningInstrumentEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgMonthlyPlanningInstrumentInputEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgPlanningInstrumentEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgPlanningInstrumentInputEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgPlanningInstrumentVersionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgPlanningSheetEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgPlanningSheetUserRelationEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgPlanningTreeConfigurationEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgPlanningYearEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgUpeCustomerCategoryContextEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgUpeEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgUpeItemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgValueContextEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.BCcgValueLevelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcPlanningSheetVolumeValueEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetDwhTransmissionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcgPlanningSheetVolumeValueEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.BCcgVolumePlanningSheetEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionCarEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionDealerEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSectionNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcPotentialVolumePlanningSheetTotalItemEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcgPotentialVolumePlanningSectionCarEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcgPotentialVolumePlanningSectionItemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.volume.potential.BCcgPotentialVolumePlanningSheetEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.group.GroupBy;
import com.querydsl.core.types.ExpressionUtils;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPlanningDAO}
 * </p>
 * <p>
 * Description: Planning DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.07.2019 12:31
 */
@Repository
public class BCcPlanningDAO extends BCcCommonDAO implements BCiPlanningDAO {

	@Override
	public BCcValueLevelEO getValueLevel(BCcDataId aCarModelId, BCcDataId aCustomerCategoryId) {

		BCcgValueLevelEOMetadata metadata = BCcgValueLevelEOMetadata.valueLevel;
		HibernateQuery<BCcValueLevelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carModel.carModelId.eqOrNull(aCarModelId));
		query.where(metadata.customerCategory.customerCategoryId.eqOrNull(aCustomerCategoryId));

		BCcValueLevelEO valueLevelEO = findUniqueByQuery(query, true);
		return valueLevelEO;
	}

	@Override
	public BCcValueLevelEO insertValueLevel(BCcValueLevelEO aValueLevelEO) {
		return insertData(aValueLevelEO, true);
	}

	@Override
	public List<BCcValueLevelEO> getValueLevelList(
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			boolean aIncludeEmptyCarModel,
			boolean aIncludeEmptyCustomerCategory) {

		BCcgValueLevelEOMetadata metadata = BCcgValueLevelEOMetadata.valueLevel;
		HibernateQuery<BCcValueLevelEO> query = createDetachedQueryFrom(metadata);

		if (aCarModelIdCollection != null) {
			Predicate carModelPredicate = metadata.carModel.carModelId.in(aCarModelIdCollection, false);
			if (aIncludeEmptyCarModel) {
				query.where(ExpressionUtils.or(carModelPredicate, metadata.carModel.isNull()));
			}
			else {
				query.where(carModelPredicate);
			}
		}
		else if (!aIncludeEmptyCarModel) {
			query.where(metadata.carModel.isNotNull());
		}

		if (aCustomerCategoryIdCollection != null) {
			Predicate customerCategoryPredicate = metadata.customerCategory.customerCategoryId.in(aCustomerCategoryIdCollection, false);
			if (aIncludeEmptyCustomerCategory) {
				query.where(ExpressionUtils.or(customerCategoryPredicate, metadata.customerCategory.isNull()));
			}
			else {
				query.where(customerCategoryPredicate);
			}
		}
		else if (!aIncludeEmptyCustomerCategory) {
			query.where(metadata.customerCategory.isNotNull());
		}

		List<BCcValueLevelEO> result = findAll(query);
		return result;

	}

	@Override
	public BCcValueContextEO getValueContext(BCcDataId aValueLevelId, BCnValueContextType aValueContextType) {

		BCcgValueContextEOMetadata metadata = BCcgValueContextEOMetadata.valueContext;
		HibernateQuery<BCcValueContextEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.valueLevel.valueLevelId.eq(aValueLevelId));
		query.where(metadata.valueContextType.eq(aValueContextType));

		BCcValueContextEO valueContextEO = findUniqueByQuery(query, true);
		return valueContextEO;
	}

	@Override
	public BCcValueContextEO insertValueContext(BCcValueContextEO aValueContextEO) {
		BCcValueContextEO valueContextEO = insertData(aValueContextEO, true);
		valueContextEO.getValueLevel().getValueContextCollection().add(valueContextEO);
		return valueContextEO;
	}

	@Override
	public BCcPlanningTreeConfigurationEO getPlanningTreeConfiguration(BCcDataId aPlanningTreeConfigurationId, LockMode aLockMode) {
		return resolveData(BCcPlanningTreeConfigurationEO.class, aPlanningTreeConfigurationId, aLockMode);
	}

	@Override
	public List<BCcPlanningTreeConfigurationEO> getPlanningTreeConfigurationList(
			BCcUserEO aUserEO,
			Boolean aNewerUserConfigurationExist,
			BCcDateRange aCreatedAt,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgPlanningTreeConfigurationEOMetadata metadata = BCcgPlanningTreeConfigurationEOMetadata.planningTreeConfiguration;
		HibernateQuery<BCcPlanningTreeConfigurationEO> query = createDetachedQueryFrom(metadata);

		if (aUserEO != null) {
			query.where(metadata.user.eq(aUserEO));
		}

		if (aNewerUserConfigurationExist != null) {

			BCcgPlanningTreeConfigurationEOMetadata subQueryMetadata = new BCcgPlanningTreeConfigurationEOMetadata(
					"subQueryPlanningTreeConfiguration");
			HibernateQuery<BCcPlanningTreeConfigurationEO> subQuery = createDetachedQueryFrom(subQueryMetadata);

			subQuery.where(subQueryMetadata.user.eq(metadata.user));
			subQuery.where(subQueryMetadata.createdAt.after(metadata.createdAt));
			if (aNewerUserConfigurationExist) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		if (aCreatedAt != null) {
			query.where(metadata.createdAt.between(aCreatedAt));
		}

		List<BCcPlanningTreeConfigurationEO> result = findAll(query, aStartIndex, aRecordCount);
		return result;
	}

	@Override
	public BCcPlanningTreeConfigurationEO insertPlanningTreeConfiguration(BCcPlanningTreeConfigurationEO aPlanningTreeConfigurationEO) {
		return insertData(aPlanningTreeConfigurationEO, true);
	}

	@Override
	public void deletePlanningTreeConfiguration(BCcPlanningTreeConfigurationEO aPlanningTreeConfigurationEO) {
		deleteData(aPlanningTreeConfigurationEO);
	}

	@Override
	public BCcPlanningTreeItemEO insertPlanningTreeItem(BCcPlanningTreeItemEO aPlanningTreeItemEO) {
		BCcPlanningTreeItemEO reloadedPlanningTreeItemEO = insertData(aPlanningTreeItemEO, true);
		reloadedPlanningTreeItemEO.getPlanningTreeConfiguration().getPlanningTreeItemCollection().add(reloadedPlanningTreeItemEO);
		return reloadedPlanningTreeItemEO;
	}

	@Override
	public BCcPlanningYearEO getPlanningYear(BCcDataId aPlanningYearId, LockMode aLockMode) {
		return resolveData(BCcPlanningYearEO.class, aPlanningYearId, aLockMode);
	}

	@Override
	public BCcPlanningYearEO insertPlanningYear(BCcPlanningYearEO aPlanningYearEO) {
		return insertData(aPlanningYearEO, true);
	}

	@Override
	public BCcPlanningYearEO findPlanningYear(int aYear) {
		BCcgPlanningYearEOMetadata metadata = BCcgPlanningYearEOMetadata.planningYear;
		return findUniqueByPredicates(metadata, false, metadata.year.eq(aYear));
	}

	@Override
	public List<BCcPlanningYearEO> getPlanningYearList(Boolean aCarModelSetExist, Integer aMinYear, Integer aMaxYear) {

		BCcgPlanningYearEOMetadata planningYearMetadata = BCcgPlanningYearEOMetadata.planningYear;
		HibernateQuery<BCcPlanningYearEO> query = createDetachedQueryFrom(planningYearMetadata);

		if (aCarModelSetExist != null) {
			BCcgCarModelSetEOMetadata carModelSetMetadata = BCcgCarModelSetEOMetadata.carModelSet;
			HibernateQuery<BCcCarModelSetEO> subQuery = createDetachedQueryFrom(carModelSetMetadata);

			subQuery.select(carModelSetMetadata.carModelSetId)
					.where(planningYearMetadata.year.eq(carModelSetMetadata.year));

			if (aCarModelSetExist) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}

		if (aMinYear != null || aMaxYear != null) {
			query.where(planningYearMetadata.year.between(aMinYear, aMaxYear));
		}

		List<BCcPlanningYearEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcPlanningInstrumentEO getPlanningInstrument(BCcDataId aPlanningInstrumentId, LockMode aLockMode) {
		return resolveData(BCcPlanningInstrumentEO.class, aPlanningInstrumentId, aLockMode);
	}

	@Override
	public BCcPlanningInstrumentEO insertPlanningInstrument(BCcPlanningInstrumentEO aPlanningInstrumentEO) {
		BCcPlanningInstrumentEO reloadedPlanningInstrumentEO = insertData(aPlanningInstrumentEO, true);
		reloadedPlanningInstrumentEO.getPlanningYear().getPlanningInstrumentCollection().add(reloadedPlanningInstrumentEO);
		return reloadedPlanningInstrumentEO;
	}

	@Override
	public BCcMonthlyPlanningInstrumentEO getMonthlyPlanningInstrument(BCcDataId aMonthlyPlanningInstrumentId, LockMode aLockMode) {
		return resolveData(BCcMonthlyPlanningInstrumentEO.class, aMonthlyPlanningInstrumentId, aLockMode);
	}

	@Override
	public BCcMonthlyPlanningInstrumentEO insertMonthlyPlanningInstrument(BCcMonthlyPlanningInstrumentEO aMonthlyPlanningInstrumentEO) {
		return insertData(aMonthlyPlanningInstrumentEO, true);
	}

	@Override
	public List<BCcMonthlyPlanningInstrumentEO> getMonthlyPlanningInstrumentList(BCcDataId aPlanningInstrumentId) {

		BCcgMonthlyPlanningInstrumentEOMetadata metadata = BCcgMonthlyPlanningInstrumentEOMetadata.monthlyPlanningInstrument;
		HibernateQuery<BCcMonthlyPlanningInstrumentEO> query = createDetachedQueryFrom(metadata);

		if (aPlanningInstrumentId != null) {
			query.where(metadata.planningInstrument.planningInstrumentId.eq(aPlanningInstrumentId));
		}

		List<BCcMonthlyPlanningInstrumentEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcForecastPlanningInstrumentEO getForecastPlanningInstrument(BCcDataId aForecastPlanningInstrumentId, LockMode aLockMode) {
		return resolveData(BCcForecastPlanningInstrumentEO.class, aForecastPlanningInstrumentId, aLockMode);
	}

	@Override
	public BCcForecastPlanningInstrumentEO insertForecastPlanningInstrument(BCcForecastPlanningInstrumentEO aForecastPlanningInstrumentEO) {
		return insertData(aForecastPlanningInstrumentEO, true);
	}

	@Override
	public List<BCcForecastPlanningInstrumentEO> getForecastPlanningInstrumentList(BCcDataId aPlanningInstrumentId) {

		BCcgForecastPlanningInstrumentEOMetadata metadata = BCcgForecastPlanningInstrumentEOMetadata.forecastPlanningInstrument;
		HibernateQuery<BCcForecastPlanningInstrumentEO> query = createDetachedQueryFrom(metadata);

		if (aPlanningInstrumentId != null) {
			query.where(metadata.planningInstrument.planningInstrumentId.eq(aPlanningInstrumentId));
		}

		List<BCcForecastPlanningInstrumentEO> result = findAll(query);
		return result;
	}

	@Override
	public <T extends BCcPlanningInstrumentInputEO> T getPlanningInstrumentInput(
			Class<T> aClass, BCcDataId aPlanningInstrumentInputId, LockMode aLockMode) {
		T planningInstrumentEO = resolveData(aClass, aPlanningInstrumentInputId, aLockMode);
		return planningInstrumentEO;
	}

	@Override
	public BCcMonthlyPlanningInstrumentInputEO getMonthlyPlanningInstrumentInput(
			BCcDataId aMonthlyPlanningInstrumentInputId,
			LockMode aLockMode) {

		return resolveData(BCcMonthlyPlanningInstrumentInputEO.class, aMonthlyPlanningInstrumentInputId, aLockMode);
	}

	@Override
	public List<BCcMonthlyPlanningInstrumentInputEO> getMonthlyPlanningInstrumentInputList(BCcDataId aMonthlyPlanningInstrumentId) {

		HibernateQuery<BCcMonthlyPlanningInstrumentInputEO> query = createMonthlyPlanningInstrumentInputQuery(
				aMonthlyPlanningInstrumentId);
		List<BCcMonthlyPlanningInstrumentInputEO> result = findAll(query);
		return result;
	}

	@Override
	public Long getMonthlyPlanningInstrumentInputCount(BCcDataId aMonthlyPlanningInstrumentId) {

		HibernateQuery<BCcMonthlyPlanningInstrumentInputEO> query = createMonthlyPlanningInstrumentInputQuery(
				aMonthlyPlanningInstrumentId);
		Long result = getCount(query);
		return result;
	}

	private HibernateQuery<BCcMonthlyPlanningInstrumentInputEO> createMonthlyPlanningInstrumentInputQuery(BCcDataId aMonthlyPlanningInstrumentId) {

		BCcgMonthlyPlanningInstrumentInputEOMetadata metadata = BCcgMonthlyPlanningInstrumentInputEOMetadata.monthlyPlanningInstrumentInput;
		HibernateQuery<BCcMonthlyPlanningInstrumentInputEO> query = createDetachedQueryFrom(metadata);

		if (aMonthlyPlanningInstrumentId != null) {
			query.where(metadata.monthlyPlanningInstrument.monthlyPlanningInstrumentId.eq(aMonthlyPlanningInstrumentId));
		}

		return query;
	}

	@Override
	public BCcForecastPlanningInstrumentInputEO getForecastPlanningInstrumentInput(
			BCcDataId aForecastPlanningInstrumentInputId,
			LockMode aLockMode) {

		return resolveData(BCcForecastPlanningInstrumentInputEO.class, aForecastPlanningInstrumentInputId, aLockMode);
	}

	@Override
	public BCcForecastPlanningInstrumentInputEO insertForecastPlanningInstrumentInput(BCcForecastPlanningInstrumentInputEO aForecastPlanningInstrumentInputEO) {
		BCcForecastPlanningInstrumentInputEO forecastPlanningInstrumentInputEO = insertData(aForecastPlanningInstrumentInputEO, true);
		return forecastPlanningInstrumentInputEO;
	}

	@Override
	public List<BCcForecastPlanningInstrumentInputEO> getForecastPlanningInstrumentInputList(BCcDataId aForecastPlanningInstrumentId) {

		HibernateQuery<BCcForecastPlanningInstrumentInputEO> query = createForecastPlanningInstrumentInputQuery(
				aForecastPlanningInstrumentId);
		List<BCcForecastPlanningInstrumentInputEO> result = findAll(query);
		return result;
	}

	@Override
	public Long getForecastPlanningInstrumentInputCount(BCcDataId aForecastPlanningInstrumentId) {

		HibernateQuery<BCcForecastPlanningInstrumentInputEO> query = createForecastPlanningInstrumentInputQuery(
				aForecastPlanningInstrumentId);
		Long result = getCount(query);
		return result;
	}

	private HibernateQuery<BCcForecastPlanningInstrumentInputEO> createForecastPlanningInstrumentInputQuery(BCcDataId aForecastPlanningInstrumentId) {

		BCcgForecastPlanningInstrumentInputEOMetadata metadata = BCcgForecastPlanningInstrumentInputEOMetadata.forecastPlanningInstrumentInput;
		HibernateQuery<BCcForecastPlanningInstrumentInputEO> query = createDetachedQueryFrom(metadata);

		if (aForecastPlanningInstrumentId != null) {
			query.where(metadata.forecastPlanningInstrument.forecastPlanningInstrumentId.eq(aForecastPlanningInstrumentId));
		}

		return query;
	}

	@Override
	public BCcMonthlyPlanningInstrumentInputEO insertMonthlyPlanningInstrumentInput(
			BCcMonthlyPlanningInstrumentInputEO aMonthlyPlanningInstrumentInputEO) {

		return insertData(aMonthlyPlanningInstrumentInputEO, true);
	}

	@Override
	public BCcPlanningInstrumentVersionEO getPlanningInstrumentVersion(BCcDataId aPlanningInstrumentVersionId, LockMode aLockMode) {
		return resolveData(BCcPlanningInstrumentVersionEO.class, aPlanningInstrumentVersionId, aLockMode);
	}

	@Override
	public BCcPlanningInstrumentVersionEO insertPlanningInstrumentVersion(BCcPlanningInstrumentVersionEO aPlanningInstrumentVersionEO) {
		BCcPlanningInstrumentVersionEO planningInstrumentVersionEO = insertData(aPlanningInstrumentVersionEO, true);
		planningInstrumentVersionEO.getPlanningInstrumentInput().getPlanningInstrumentVersions().add(planningInstrumentVersionEO);
		return planningInstrumentVersionEO;
	}

	@Override
	public BCcPlanningSheetEO getPlanningSheet(BCcDataId aPlanningSheetId, LockMode aLockMode) {
		return resolveData(BCcPlanningSheetEO.class, aPlanningSheetId, aLockMode);
	}

	@Override
	public List<BCcPlanningSheetEO> getPlanningSheetList(BCcDataId aPlanningInstrumentInputId) {
		BCcgPlanningSheetEOMetadata metadata = BCcgPlanningSheetEOMetadata.planningSheet;
		HibernateQuery<BCcPlanningSheetEO> query = createDetachedQueryFrom(metadata);

		if (aPlanningInstrumentInputId != null) {
			BCcgPlanningInstrumentInputEOMetadata planningInstrumentInputMetadata = BCcgPlanningInstrumentInputEOMetadata.planningInstrumentInput;
			query.leftJoin(metadata.planningInstrumentInput, planningInstrumentInputMetadata);

			BCcgPlanningInstrumentVersionEOMetadata planningInstrumentVersionMetadata = BCcgPlanningInstrumentVersionEOMetadata.planningInstrumentVersion;
			query.leftJoin(metadata.planningInstrumentVersion, planningInstrumentVersionMetadata);

			BCcgPlanningInstrumentInputEOMetadata planningInstrumentInput2Metadata = new BCcgPlanningInstrumentInputEOMetadata("pii2");
			query.leftJoin(planningInstrumentVersionMetadata.planningInstrumentInput, planningInstrumentInput2Metadata);

			BooleanBuilder booleanBuilder = new BooleanBuilder();

			booleanBuilder.or(planningInstrumentInputMetadata.planningInstrumentInputId.eq(aPlanningInstrumentInputId));
			booleanBuilder.or(planningInstrumentInputMetadata.isNull().and(planningInstrumentInput2Metadata.planningInstrumentInputId.eq(
					aPlanningInstrumentInputId)));

			query.where(booleanBuilder);
		}

		List<BCcPlanningSheetEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcPlanningSheetCustomerCategoryContextEO insertPlanningSheetCustomerCategoryContext(BCcPlanningSheetCustomerCategoryContextEO aPlanningSheetCustomerCategoryContextEO) {
		BCcPlanningSheetCustomerCategoryContextEO planningSheetCustomerCategoryContextEO = insertData(
				aPlanningSheetCustomerCategoryContextEO,
				true);

		BCcPlanningSheetEO planningSheetEO = aPlanningSheetCustomerCategoryContextEO.getPlanningSheet();
		planningSheetEO.getCustomerCategoryContextCollection().add(planningSheetCustomerCategoryContextEO);

		return planningSheetCustomerCategoryContextEO;
	}

	@Override
	public BCcPlanningSheetCarModelContextEO insertPlanningSheetCarModelContext(BCcPlanningSheetCarModelContextEO aPlanningSheetCarModelContextEO) {
		BCcPlanningSheetCarModelContextEO planningSheetCarModelContextEO = insertData(
				aPlanningSheetCarModelContextEO,
				true);

		BCcPlanningSheetEO planningSheetEO = aPlanningSheetCarModelContextEO.getPlanningSheet();
		planningSheetEO.getCarModelContextCollection().add(planningSheetCarModelContextEO);

		return planningSheetCarModelContextEO;
	}

	@Override
	public BCcVolumePlanningSheetEO getVolumePlanningSheet(BCcDataId aPlanningSheetId, LockMode aLockMode) {
		BCcVolumePlanningSheetEO volumePlanningSheetEO = resolveData(BCcVolumePlanningSheetEO.class, aPlanningSheetId, aLockMode);
		return volumePlanningSheetEO;
	}

	@Override
	public BCcVolumePlanningSheetEO insertVolumePlanningSheet(BCcVolumePlanningSheetEO aVolumePlanningSheetEO) {
		BCcVolumePlanningSheetEO volumePlanningSheetEO = insertData(aVolumePlanningSheetEO, true);
		if (volumePlanningSheetEO.getPlanningInstrumentVersion() != null) {
			volumePlanningSheetEO.getPlanningInstrumentVersion().getPlanningSheetCollection().add(volumePlanningSheetEO);
		}

		return volumePlanningSheetEO;
	}

	@Override
	public BCcVolumePlanningSheetEO findVolumePlanningSheet(BCcDataId aPlanningInstrumentVersionId, BCnDataSourceType aDataSourceType) {

		BCcgVolumePlanningSheetEOMetadata metadata = BCcgVolumePlanningSheetEOMetadata.volumePlanningSheet;
		HibernateQuery<BCcVolumePlanningSheetEO> query = createDetachedQueryFrom(metadata);

		query.where(
				metadata.planningInstrumentVersion.planningInstrumentVersionId.eq(aPlanningInstrumentVersionId),
				metadata.dataSourceType.eq(aDataSourceType),
				metadata.deleted.isFalse());

		BCcVolumePlanningSheetEO volumePlanningSheetEO = findUniqueByQuery(query, false);
		return volumePlanningSheetEO;
	}

	@Override
	public List<BCcVolumePlanningSheetEO> getVolumePlanningSheetList(
			Integer aYear,
			Collection<BCnPlanningInstrumentType> aPlanningInstrumentTypeCollection,
			Boolean aTransmittedToDwh,
			Collection<BCnPlanningSheetState> aPlanningSheetStateCollection,
			Collection<BCnDataSourceType> aDataSourceTypeCollection,
			BCcDataId aForecastPlanningInstrumentId,
			Boolean aDwhTransmissionDateAscOrder,
			Integer aRecordCount) {

		BCcgVolumePlanningSheetEOMetadata volumePlanningSheetMetadata = BCcgVolumePlanningSheetEOMetadata.volumePlanningSheet;
		HibernateQuery<BCcVolumePlanningSheetEO> query = createDetachedQueryFrom(volumePlanningSheetMetadata);

		BCcgPlanningInstrumentInputEOMetadata planningInstrumentInputMetadata = BCcgPlanningInstrumentInputEOMetadata.planningInstrumentInput;
		query.join(volumePlanningSheetMetadata.planningInstrumentVersion.planningInstrumentInput, planningInstrumentInputMetadata);

		BCcgPlanningInstrumentEOMetadata planningInstrumentMetadata = BCcgPlanningInstrumentEOMetadata.planningInstrument;
		query.join(planningInstrumentInputMetadata.planningInstrument, planningInstrumentMetadata);

		BCcgPlanningYearEOMetadata planningYearMetadata = BCcgPlanningYearEOMetadata.planningYear;
		query.join(planningInstrumentMetadata.planningYear, planningYearMetadata);

		if (aYear != null) {
			query.where(planningInstrumentMetadata.planningYear.year.eq(aYear));
		}

		if (aPlanningInstrumentTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					planningInstrumentMetadata.planningInstrumentType,
					aPlanningInstrumentTypeCollection,
					false));
		}

		if (aTransmittedToDwh != null) {
			if (aTransmittedToDwh) {
				query.where(volumePlanningSheetMetadata.lastVolumePlanningSheetDwhTransmission.transmitted.isTrue());
			}
			else {
				query.where(
						volumePlanningSheetMetadata.lastVolumePlanningSheetDwhTransmission.transmitted.isFalse()
								.or(volumePlanningSheetMetadata.lastVolumePlanningSheetDwhTransmission.transmitted.isNull())
				);
			}
		}

		if (aDataSourceTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(volumePlanningSheetMetadata.dataSourceType, aDataSourceTypeCollection, false));
		}

		if (aPlanningSheetStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(volumePlanningSheetMetadata.state, aPlanningSheetStateCollection, false));
		}

		if (aForecastPlanningInstrumentId != null) {
			BCcgForecastPlanningInstrumentInputEOMetadata forecastPlanningInstrumentInputMetadata = BCcgForecastPlanningInstrumentInputEOMetadata.forecastPlanningInstrumentInput;
			HibernateQuery<Object> subQuery = createDetachedQueryFrom(forecastPlanningInstrumentInputMetadata);

			subQuery.where(volumePlanningSheetMetadata.planningInstrumentInput.planningInstrumentInputId.eq(
					forecastPlanningInstrumentInputMetadata.planningInstrumentInputId));
			subQuery.where(forecastPlanningInstrumentInputMetadata.forecastPlanningInstrument.forecastPlanningInstrumentId.eq(
					aForecastPlanningInstrumentId));

			query.where(subQuery.exists());
		}

		if (aDwhTransmissionDateAscOrder != null) {
			if (aDwhTransmissionDateAscOrder) {
				query.orderBy(volumePlanningSheetMetadata.lastVolumePlanningSheetDwhTransmission.dwhTransmissionDate.asc());
			}
			else {
				query.orderBy(volumePlanningSheetMetadata.lastVolumePlanningSheetDwhTransmission.dwhTransmissionDate.desc());
			}
		}

		query.where(volumePlanningSheetMetadata.deleted.isFalse());

		List<BCcVolumePlanningSheetEO> result = findAll(query, null, aRecordCount);
		return result;
	}

	@Override
	public BCcPlanningSheetVolumeValueEO insertPlanningSheetVolumeValue(BCcPlanningSheetVolumeValueEO aPlanningSheetVolumeValue) {
		return insertData(aPlanningSheetVolumeValue, true);
	}

	@Override
	public void deletePlanningSheetVolumeValue(BCcPlanningSheetVolumeValueEO aPlanningSheetVolumeValue) {
		deleteData(aPlanningSheetVolumeValue);
	}

	@Override
	public List<BCcPlanningSheetVolumeValueEO> getPlanningSheetVolumeValueList(BCcDataId aPlanningSheetId) {

		List<BCcPlanningSheetVolumeValueEO> recordList = getPlanningSheetVolumeValueList(
				aPlanningSheetId,
				null,
				null,
				null,
				null);
		return recordList;
	}

	@Override
	public List<BCcPlanningSheetVolumeValueEO> getPlanningSheetVolumeValueList(
			BCcDataId aPlanningSheetId,
			BCnValueContextType aValueContextType,
			Collection<BCcDataId> aValueLevelIdCollection,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCarModelId) {
		BCcgPlanningSheetVolumeValueEOMetadata metadata = BCcgPlanningSheetVolumeValueEOMetadata.planningSheetVolumeValue;
		HibernateQuery<BCcPlanningSheetVolumeValueEO> query = createDetachedQueryFrom(metadata);

		if (aPlanningSheetId != null) {
			query.where(metadata.volumePlanningSheet.planningSheetId.eq(aPlanningSheetId));
		}

		if (aValueContextType != null || aValueLevelIdCollection != null || aCustomerCategoryId != null || aCarModelId != null) {

			BCcgValueContextEOMetadata valueContextMetadata = BCcgValueContextEOMetadata.valueContext;
			query.leftJoin(metadata.valueContext, valueContextMetadata);

			if (aValueContextType != null) {
				query.where(valueContextMetadata.valueContextType.eq(aValueContextType));
			}

			if (aValueLevelIdCollection != null) {
				query.where(valueContextMetadata.valueLevel.valueLevelId.in(aValueLevelIdCollection, false));
			}

			if (aCustomerCategoryId != null) {
				query.where(valueContextMetadata.valueLevel.customerCategory.customerCategoryId.eq(aCustomerCategoryId));
			}

			if (aCarModelId != null) {
				query.where(valueContextMetadata.valueLevel.carModel.carModelId.eq(aCarModelId));
			}
		}

		List<BCcPlanningSheetVolumeValueEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public List<BCcCarModelEO> getVolumePlanningSheetCarModelList(BCcDataId aPlanningSheetId) {

		BCcgPlanningSheetVolumeValueEOMetadata metadata = BCcgPlanningSheetVolumeValueEOMetadata.planningSheetVolumeValue;
		HibernateQuery<BCcPlanningSheetVolumeValueEO> query = createDetachedQueryFrom(metadata);

		BCcgValueContextEOMetadata valueContextMetadata = BCcgValueContextEOMetadata.valueContext;
		query.join(metadata.valueContext, valueContextMetadata);

		BCcgValueLevelEOMetadata valueLevelMetadata = BCcgValueLevelEOMetadata.valueLevel;
		query.join(valueContextMetadata.valueLevel, valueLevelMetadata);

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		query.join(valueLevelMetadata.carModel, carModelMetadata);

		if (aPlanningSheetId != null) {
			query.where(metadata.volumePlanningSheet.planningSheetId.eq(aPlanningSheetId));
		}

		HibernateQuery<BCcCarModelEO> carModelQuery = query.select(carModelMetadata).distinct();

		List<BCcCarModelEO> recordList = findAll(carModelQuery);
		return recordList;
	}

	@Override
	public List<BCcDataId> getVolumePlanningSheetCustomerCategoryIdList(
			BCnValueContextType aValueContextType,
			BCcDataId aPlanningSheetId,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			boolean aIgnoreEmptyValues) {

		BCcgPlanningSheetVolumeValueEOMetadata metadata = BCcgPlanningSheetVolumeValueEOMetadata.planningSheetVolumeValue;
		HibernateQuery<BCcPlanningSheetVolumeValueEO> query = createDetachedQueryFrom(metadata);

		BCcgValueContextEOMetadata valueContextMetadata = BCcgValueContextEOMetadata.valueContext;
		query.join(metadata.valueContext, valueContextMetadata);

		if (aValueContextType != null) {
			query.where(valueContextMetadata.valueContextType.eq(aValueContextType));
		}

		BCcgValueLevelEOMetadata valueLevelMetadata = BCcgValueLevelEOMetadata.valueLevel;
		query.join(valueContextMetadata.valueLevel, valueLevelMetadata);

		if (aPlanningSheetId != null) {
			query.where(metadata.volumePlanningSheet.planningSheetId.eq(aPlanningSheetId));
		}

		BCcgCustomerCategoryEOMetadata customerCategoryMetadata = BCcgCustomerCategoryEOMetadata.customerCategory;
		query.join(valueLevelMetadata.customerCategory, customerCategoryMetadata);

		if (aCustomerCategoryIdCollection != null) {
			query.where(customerCategoryMetadata.customerCategoryId.in(aCustomerCategoryIdCollection, false));
		}

		if (aIgnoreEmptyValues) {
			query.where(metadata.value.isNotNull());
		}

		HibernateQuery<BCcDataId> customerCategoryIdQuery = query.select(customerCategoryMetadata.customerCategoryId).distinct();
		List<BCcDataId> customerCategoryIdList = findAll(customerCategoryIdQuery);

		return customerCategoryIdList;
	}

	@Override
	public BCcVolumePlanningSheetDwhTransmissionEO insertVolumePlanningSheetDwhTransmission(BCcVolumePlanningSheetDwhTransmissionEO aVolumePlanningSheetDwhTransmissionEO) {
		BCcVolumePlanningSheetDwhTransmissionEO volumePlanningSheetDwhTransmissionEO = insertData(
				aVolumePlanningSheetDwhTransmissionEO,
				true);

		BCcVolumePlanningSheetEO volumePlanningSheetEO = volumePlanningSheetDwhTransmissionEO.getVolumePlanningSheet();
		volumePlanningSheetEO.setLastVolumePlanningSheetDwhTransmission(volumePlanningSheetDwhTransmissionEO);
		volumePlanningSheetEO.getVolumePlanningSheetDwhTransmissionCollection().add(volumePlanningSheetDwhTransmissionEO);

		return volumePlanningSheetDwhTransmissionEO;
	}

	@Override
	public BCcPotentialVolumePlanningSheetEO getPotentialVolumePlanningSheet(BCcDataId aPlanningSheetId, LockMode aLockMode) {
		BCcPotentialVolumePlanningSheetEO potentialVolumePlanningSheetEO = resolveData(
				BCcPotentialVolumePlanningSheetEO.class,
				aPlanningSheetId,
				aLockMode);
		return potentialVolumePlanningSheetEO;
	}

	@Override
	public BCcPotentialVolumePlanningSheetEO insertPotentialVolumePlanningSheet(BCcPotentialVolumePlanningSheetEO aPotentialVolumePlanningSheetEO) {
		return insertData(aPotentialVolumePlanningSheetEO, true);
	}

	@Override
	public List<BCcPotentialVolumePlanningSheetEO> getPotentialVolumePlanningSheetList(
			BCnDataSourceType aDataSourceType,
			BCcDataId aPlanningInstrumentId,
			BCnPotentialVolumePlanningSheetState aPotentialVolumePlanningSheetState,
			Boolean aPotentialVolumePlanningSheetStateChangedAtAscOrder,
			Integer aRecordCount) {

		BCcgPotentialVolumePlanningSheetEOMetadata metadata = BCcgPotentialVolumePlanningSheetEOMetadata.potentialVolumePlanningSheet;
		HibernateQuery<BCcPotentialVolumePlanningSheetEO> query = createDetachedQueryFrom(metadata);

		if (aDataSourceType != null) {
			query.where(metadata.dataSourceType.eq(aDataSourceType));
		}
		if (aPlanningInstrumentId != null) {
			query.where(metadata.planningInstrumentInput.planningInstrument.planningInstrumentId.eq(aPlanningInstrumentId));
		}
		if (aPotentialVolumePlanningSheetState != null) {
			query.where(metadata.potentialVolumePlanningSheetState.eq(aPotentialVolumePlanningSheetState));
		}
		if (aPotentialVolumePlanningSheetStateChangedAtAscOrder != null) {
			if (aPotentialVolumePlanningSheetStateChangedAtAscOrder) {
				query.orderBy(metadata.potentialVolumePlanningSheetStateChangedAt.asc());
			}
			else {
				query.orderBy(metadata.potentialVolumePlanningSheetStateChangedAt.desc());
			}
		}

		List<BCcPotentialVolumePlanningSheetEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcPotentialVolumePlanningSheetTotalItemEO insertPotentialVolumePlanningSheetTotalItemEO(
			BCcPotentialVolumePlanningSheetTotalItemEO aPotentialVolumePlanningSheetTotalItemEO) {

		BCcPotentialVolumePlanningSheetTotalItemEO reloadedPotentialVolumePlanningSheetTotalItemEO = insertData(
				aPotentialVolumePlanningSheetTotalItemEO,
				true);
		reloadedPotentialVolumePlanningSheetTotalItemEO.getPotentialVolumePlanningSheet().getPotentialVolumePlanningSheetTotalItemCollection()
				.add(reloadedPotentialVolumePlanningSheetTotalItemEO);

		return reloadedPotentialVolumePlanningSheetTotalItemEO;
	}

	@Override
	public BCcPotentialVolumePlanningSectionEO insertPotentialVolumePlanningSection(BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO) {

		BCcPotentialVolumePlanningSectionEO reloadedPotentialVolumePlanningSectionEO = insertData(
				aPotentialVolumePlanningSectionEO,
				true);
		reloadedPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet().getPotentialVolumePlanningSectionCollection()
				.add(reloadedPotentialVolumePlanningSectionEO);

		return reloadedPotentialVolumePlanningSectionEO;
	}

	@Override
	public void deletePotentialVolumePlanningSection(BCcPotentialVolumePlanningSectionEO aPotentialVolumePlanningSectionEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				Collections.singletonList(
						BCcgPotentialVolumePlanningSectionCarEOMetadata.potentialVolumePlanningSectionCar),
				Collections.singletonList(
						BCcgPotentialVolumePlanningSectionCarEOMetadata.potentialVolumePlanningSectionCar.potentialVolumePlanningSection.potentialVolumePlanningSectionId),
				aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSectionId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		aPotentialVolumePlanningSectionEO.getPotentialVolumePlanningSheet().getPotentialVolumePlanningSectionCollection()
				.remove(aPotentialVolumePlanningSectionEO);
		deleteData(aPotentialVolumePlanningSectionEO);
	}

	@Override
	public BCcPotentialVolumePlanningSectionItemEO insertPotentialVolumePlanningSectionItem(
			BCcPotentialVolumePlanningSectionItemEO aPotentialVolumePlanningSectionItemEO) {

		BCcPotentialVolumePlanningSectionItemEO reloadedPotentialVolumePlanningSectionItemEO = insertData(
				aPotentialVolumePlanningSectionItemEO,
				true);
		reloadedPotentialVolumePlanningSectionItemEO.getPotentialVolumePlanningSection()
				.getPotentialVolumePlanningSectionItemCollection()
				.add(reloadedPotentialVolumePlanningSectionItemEO);

		return reloadedPotentialVolumePlanningSectionItemEO;
	}

	@Override
	public void deletePotentialVolumePlanningSectionItem(BCcPotentialVolumePlanningSectionItemEO aPotentialVolumePlanningSectionItemEO) {
		aPotentialVolumePlanningSectionItemEO.getPotentialVolumePlanningSection()
				.getPotentialVolumePlanningSectionItemCollection()
				.remove(aPotentialVolumePlanningSectionItemEO);
		deleteData(aPotentialVolumePlanningSectionItemEO);
	}

	@Override
	public BCcPotentialVolumePlanningSectionCarEO insertPotentialVolumePlanningSectionCar(
			BCcPotentialVolumePlanningSectionCarEO aPotentialVolumePlanningSectionCarEO) {

		BCcPotentialVolumePlanningSectionCarEO reloadedPotentialVolumePlanningSectionCarEO = insertData(
				aPotentialVolumePlanningSectionCarEO,
				true);

		return reloadedPotentialVolumePlanningSectionCarEO;
	}

	@Override
	public void deletePotentialVolumePlanningSectionCar(BCcPotentialVolumePlanningSectionCarEO aPotentialVolumePlanningSectionCarEO) {
		deleteData(aPotentialVolumePlanningSectionCarEO);
	}

	@Override
	public List<BCcPotentialVolumePlanningSectionCarEO> getPotentialVolumePlanningSectionCarList(
			BCcDataId aPotentialVolumePlanningSectionId,
			Collection<BCcDataId> aCarIdCollection,
			Collection<BCcDataId> aPotentialVolumePlanningSectionCarIdCollection) {

		BCcgPotentialVolumePlanningSectionCarEOMetadata metadata = BCcgPotentialVolumePlanningSectionCarEOMetadata.potentialVolumePlanningSectionCar;
		HibernateQuery<BCcPotentialVolumePlanningSectionCarEO> query = createDetachedQueryFrom(metadata);

		if (aPotentialVolumePlanningSectionId != null) {
			query.where(metadata.potentialVolumePlanningSection.potentialVolumePlanningSectionId.eq(aPotentialVolumePlanningSectionId));
		}

		if (aCarIdCollection != null) {
			query.where(metadata.car.carId.in(aCarIdCollection, false));
		}
		if (aPotentialVolumePlanningSectionCarIdCollection != null) {
			query.where(metadata.potentialVolumePlanningSectionCarId.in(aPotentialVolumePlanningSectionCarIdCollection, false));
		}

		List<BCcPotentialVolumePlanningSectionCarEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public List<BCcDataId> getPotentialVolumePlanningSectionCarIdList(
			BCcDataId aPotentialVolumePlanningSectionId,
			boolean aCarExist,
			Collection<String> aExcludedCarStatusCodeCollection,
			BCcDateRange aOrderDate,
			String aSellingDealerNumber,
			String aExcludedSellingDealerNumber,
			Collection<Pair<BCnCarBrand, String>> aCarLineCodeCollection,
			Collection<String> aCustomerCategoryCodeCollection,
			Collection<String> aExcludedCustomerCategoryCodeCollection,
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
			BCcDataId aMinimalPotentialVolumePlanningSectionCarId,
			Integer aRecordCount) {

		BCcgPotentialVolumePlanningSectionCarEOMetadata metadata = BCcgPotentialVolumePlanningSectionCarEOMetadata.potentialVolumePlanningSectionCar;
		HibernateQuery<BCcDataId> query = createDetachedQueryFrom(metadata);

		if (aPotentialVolumePlanningSectionId != null) {
			query.where(metadata.potentialVolumePlanningSection.potentialVolumePlanningSectionId.eq(aPotentialVolumePlanningSectionId));
		}

		BCcgCarEOMetadata carMetadata = BCcgCarEOMetadata.car;
		HibernateQuery<Object> subQuery = createDetachedQueryFrom(carMetadata);

		subQuery.where(carMetadata.eq(metadata.car));
		BCsCommonDaoUtils.appendCarConditions(
				subQuery,
				carMetadata,
				null,
				null,
				null,
				aExcludedCarStatusCodeCollection,
				aOrderDate,
				null,
				aSellingDealerNumber,
				aExcludedSellingDealerNumber,
				aCarLineCodeCollection,
				aCustomerCategoryCodeCollection,
				aExcludedCustomerCategoryCodeCollection,
				null,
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

		if (aCarExist) {
			query.where(subQuery.select(carMetadata.carId).exists());
		}
		else {
			query.where(subQuery.select(carMetadata.carId).notExists());
		}

		if (aMinimalPotentialVolumePlanningSectionCarId != null) {
			query.where(metadata.potentialVolumePlanningSectionCarId.gt(aMinimalPotentialVolumePlanningSectionCarId));
		}

		query.orderBy(metadata.potentialVolumePlanningSectionCarId.asc());

		List<BCcDataId> resultList = findAll(query.select(metadata.potentialVolumePlanningSectionCarId), 0, aRecordCount);
		return resultList;
	}

	@Override
	public BCcPotentialVolumePlanningSectionCustomerCategoryEO insertPotentialVolumePlanningSectionCustomerCategory(
			BCcPotentialVolumePlanningSectionCustomerCategoryEO aPotentialVolumePlanningSectionCustomerCategoryEO) {

		BCcPotentialVolumePlanningSectionCustomerCategoryEO reloadedPotentialVolumePlanningSectionCustomerCategoryEO = insertData(
				aPotentialVolumePlanningSectionCustomerCategoryEO,
				true);
		reloadedPotentialVolumePlanningSectionCustomerCategoryEO.getPotentialVolumePlanningSection()
				.getPotentialVolumePlanningSectionCustomerCategoryCollection()
				.add(reloadedPotentialVolumePlanningSectionCustomerCategoryEO);

		return reloadedPotentialVolumePlanningSectionCustomerCategoryEO;
	}

	@Override
	public void deletePotentialVolumePlanningSectionCustomerCategory(BCcPotentialVolumePlanningSectionCustomerCategoryEO aPotentialVolumePlanningSectionCustomerCategoryEO) {
		aPotentialVolumePlanningSectionCustomerCategoryEO.getPotentialVolumePlanningSection()
				.getPotentialVolumePlanningSectionCustomerCategoryCollection()
				.remove(aPotentialVolumePlanningSectionCustomerCategoryEO);
		deleteData(aPotentialVolumePlanningSectionCustomerCategoryEO);
	}

	@Override
	public BCcPotentialVolumePlanningSectionNadinActionEO insertPotentialVolumePlanningSectionNadinAction(
			BCcPotentialVolumePlanningSectionNadinActionEO aPotentialVolumePlanningSectionNadinActionEO) {

		BCcPotentialVolumePlanningSectionNadinActionEO reloadedPotentialVolumePlanningSectionNadinActionEO = insertData(
				aPotentialVolumePlanningSectionNadinActionEO,
				true);
		reloadedPotentialVolumePlanningSectionNadinActionEO.getPotentialVolumePlanningSection()
				.getPotentialVolumePlanningSectionNadinActionCollection()
				.add(reloadedPotentialVolumePlanningSectionNadinActionEO);

		return reloadedPotentialVolumePlanningSectionNadinActionEO;
	}

	@Override
	public void deletePotentialVolumePlanningSectionNadinAction(BCcPotentialVolumePlanningSectionNadinActionEO aPotentialVolumePlanningSectionNadinActionEO) {
		aPotentialVolumePlanningSectionNadinActionEO.getPotentialVolumePlanningSection()
				.getPotentialVolumePlanningSectionNadinActionCollection()
				.remove(aPotentialVolumePlanningSectionNadinActionEO);
		deleteData(aPotentialVolumePlanningSectionNadinActionEO);
	}

	@Override
	public BCcPotentialVolumePlanningSectionDealerEO insertPotentialVolumePlanningSectionDealer(
			BCcPotentialVolumePlanningSectionDealerEO aPotentialVolumePlanningSectionDealerEO) {
		BCcPotentialVolumePlanningSectionDealerEO reloadedPotentialVolumePlanningSectionDealerEO = insertData(
				aPotentialVolumePlanningSectionDealerEO,
				true);
		reloadedPotentialVolumePlanningSectionDealerEO.getPotentialVolumePlanningSection()
				.getPotentialVolumePlanningSectionDealerCollection()
				.add(reloadedPotentialVolumePlanningSectionDealerEO);

		return reloadedPotentialVolumePlanningSectionDealerEO;
	}

	@Override
	public void deletePotentialVolumePlanningSectionDealer(BCcPotentialVolumePlanningSectionDealerEO aPotentialVolumePlanningSectionDealerEO) {
		aPotentialVolumePlanningSectionDealerEO.getPotentialVolumePlanningSection()
				.getPotentialVolumePlanningSectionDealerCollection()
				.remove(aPotentialVolumePlanningSectionDealerEO);
		deleteData(aPotentialVolumePlanningSectionDealerEO);
	}

	@Override
	public BCcPotentialVolumePlanningSectionEO getPotentialVolumePlanningSection(
			BCcDataId aPotentialVolumePlanningSectionId,
			LockMode aLockMode) {

		BCcPotentialVolumePlanningSectionEO potentialVolumePlanningSectionEO = resolveData(
				BCcPotentialVolumePlanningSectionEO.class,
				aPotentialVolumePlanningSectionId,
				aLockMode);
		return potentialVolumePlanningSectionEO;
	}

	@Override
	public Map<BCcDataId, Long> getPotentialVolumePlanningSectionCarModelCountMap(
			Collection<BCcDataId> aPotentialVolumePlanningSectionIdCollection,
			BCiPotentialVolumePlanCarCondition aPotentialVolumePlanCarCondition) {

		BCcgPotentialVolumePlanningSectionCarEOMetadata metadata = BCcgPotentialVolumePlanningSectionCarEOMetadata.potentialVolumePlanningSectionCar;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aPotentialVolumePlanningSectionIdCollection != null) {
			query.where(metadata.potentialVolumePlanningSection.potentialVolumePlanningSectionId.in(
					aPotentialVolumePlanningSectionIdCollection,
					false));
		}

		if (aPotentialVolumePlanCarCondition != null) {
			Boolean isActualCustomerDeliveryDateNull = aPotentialVolumePlanCarCondition.getActualCustomerDeliveryDateNull();
			Boolean isActualTransshipPointDepartureDateNull = aPotentialVolumePlanCarCondition.getActualTransshipPointDepartureDateNull();

			BCcDateRange actualCustomerDeliveryDate = aPotentialVolumePlanCarCondition.getActualCustomerDeliveryDate();
			BCcDateRange actualTransshipPointDepartureDate = aPotentialVolumePlanCarCondition.getActualTransshipPointDepartureDate();

			if (aPotentialVolumePlanCarCondition.isCarRecordUsed()) {
				appendPotentialCarCondition(
						query,
						metadata.car.effectiveActualCustomerDeliveryDate,
						metadata.car.effectiveActualTransshipPointArrivalDate,
						isActualCustomerDeliveryDateNull,
						isActualTransshipPointDepartureDateNull,
						actualCustomerDeliveryDate,
						actualTransshipPointDepartureDate);
			}
			else {
				appendPotentialCarCondition(
						query,
						metadata.effectiveActualCustomerDeliveryDate,
						metadata.effectiveActualTransshipPointArrivalDate,
						isActualCustomerDeliveryDateNull,
						isActualTransshipPointDepartureDateNull,
						actualCustomerDeliveryDate,
						actualTransshipPointDepartureDate);
			}
		}

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		query.join(carModelMetadata).on(metadata.car.carLineCode.eq(carModelMetadata.carModelCode).and(metadata.car.carBrand.eq(carModelMetadata.carBrand)));

		query.groupBy(carModelMetadata.carModelId);

		Map<BCcDataId, Long> result = findTransformedByQuery(
				query,
				GroupBy.groupBy(carModelMetadata.carModelId).as(metadata.car.carId.countDistinct()));

		return result;
	}

	private void appendPotentialCarCondition(
			HibernateQuery<?> aQuery,
			DateMetadata aActualCustomerDeliveryDateMetadata,
			DateMetadata aActualTransshipPointDepartureDateMetadata,
			Boolean aIsActualCustomerDeliveryDateNull,
			Boolean aIsActualTransshipPointDepartureDateNull,
			BCcDateRange aActualCustomerDeliveryDate,
			BCcDateRange aActualTransshipPointDepartureDate) {

		if (aIsActualCustomerDeliveryDateNull != null) {
			if (aIsActualCustomerDeliveryDateNull) {
				aQuery.where(aActualCustomerDeliveryDateMetadata.isNull());
			}
			else {
				aQuery.where(aActualCustomerDeliveryDateMetadata.isNotNull());
			}
		}
		if (aIsActualTransshipPointDepartureDateNull != null) {
			if (aIsActualTransshipPointDepartureDateNull) {
				aQuery.where(aActualTransshipPointDepartureDateMetadata.isNull());
			}
			else {
				aQuery.where(aActualTransshipPointDepartureDateMetadata.isNotNull());
			}
		}

		if (aActualCustomerDeliveryDate != null) {
			aQuery.where(aActualCustomerDeliveryDateMetadata.between(aActualCustomerDeliveryDate));
		}
		if (aActualTransshipPointDepartureDate != null) {
			aQuery.where(aActualTransshipPointDepartureDateMetadata.between(aActualTransshipPointDepartureDate));
		}
	}

	@Override
	public Map<BCcDataId, Integer> getPotentialVolumePlanningSectionTotalPlannedVolumeValueMap(Collection<BCcDataId> aPotentialVolumePlanningSectionIdCollection) {
		BCcgPotentialVolumePlanningSectionItemEOMetadata metadata = BCcgPotentialVolumePlanningSectionItemEOMetadata.potentialVolumePlanningSectionItem;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		if (aPotentialVolumePlanningSectionIdCollection != null) {
			query.where(metadata.potentialVolumePlanningSection.potentialVolumePlanningSectionId.in(
					aPotentialVolumePlanningSectionIdCollection,
					true));
		}

		query.groupBy(metadata.carModel.carModelId);

		Map<BCcDataId, Integer> result = findTransformedByQuery(
				query,
				GroupBy.groupBy(metadata.carModel.carModelId).as(metadata.plannedVolumeValue.sum()));

		return result;
	}

	@Override
	public BCcPlanningSheetUserRelationEO findPlanningSheetUserRelation(
			BCcDataId aUserId,
			BCcDataId aPlanningSheetId) {

		BCcgPlanningSheetUserRelationEOMetadata metadata = BCcgPlanningSheetUserRelationEOMetadata.planningSheetUserRelation;

		BCcPlanningSheetUserRelationEO result = findUniqueByPredicates(
				metadata,
				false,
				metadata.user.userId.eq(aUserId),
				metadata.planningSheet.planningSheetId.eq(aPlanningSheetId));
		return result;
	}

	@Override
	public List<BCcPlanningSheetUserRelationEO> getPlanningSheetUserRelationList(
			BCcDataId aUserId,
			Boolean aFavourite,
			Boolean aLastVisited,
			Integer aResultCount) {

		BCcgPlanningSheetUserRelationEOMetadata metadata = BCcgPlanningSheetUserRelationEOMetadata.planningSheetUserRelation;
		HibernateQuery<BCcPlanningSheetUserRelationEO> query = createDetachedQueryFrom(metadata);

		if (aUserId != null) {
			query.where(metadata.user.userId.eq(aUserId));
		}

		if (aFavourite != null) {
			query.where(metadata.favourite.eq(aFavourite));
		}

		if (aLastVisited != null) {
			query.where(metadata.lastVisited.eq(aLastVisited));
		}

		query.orderBy(metadata.lastVisitDate.desc());

		List<BCcPlanningSheetUserRelationEO> resultList = findAll(query, null, aResultCount);
		return resultList;
	}

	@Override
	public BCcPlanningSheetUserRelationEO insertPlanningSheetUserRelationEO(BCcPlanningSheetUserRelationEO aPlanningSheetUserRelationEO) {
		return insertData(aPlanningSheetUserRelationEO, true);
	}

	@Override
	public BCcUpeEO findUpe(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId,
			boolean aIsDefault,
			boolean aIsActive,
			BCnPlanningInstrumentType aPlanningInstrumentType,
			Integer aYear) {

		if (aIsDefault != (aCustomerCategoryId == null)) {
			throw new IllegalArgumentException("Customer category is valid parameter only for not default upe!");
		}

		BCcgUpeEOMetadata metadata = BCcgUpeEOMetadata.upe;
		HibernateQuery<BCcUpeEO> query = createDetachedQueryFrom(metadata);

		BCcgUpeCustomerCategoryContextEOMetadata upeCustomerCategoryContextMetadata = metadata.upeCustomerCategoryContext;

		query.where(upeCustomerCategoryContextMetadata.customerCategoryStructure.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		if (aCustomerCategoryId != null) {
			query.where(upeCustomerCategoryContextMetadata.customerCategory.customerCategoryId.eq(aCustomerCategoryId));
		}
		query.where(upeCustomerCategoryContextMetadata.isDefault.eq(aIsDefault));
		query.where(upeCustomerCategoryContextMetadata.active.eq(aIsActive));
		query.where(metadata.planningInstrumentType.eq(aPlanningInstrumentType));
		query.where(metadata.year.eq(aYear));

		BCcUpeEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public List<BCcUpeItemEO> getUpeItemList(
			BCcDataId aUpeId,
			Integer aYear,
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCnPlanningMonth> aMonthCollection) {

		BCcgUpeItemEOMetadata metadata = BCcgUpeItemEOMetadata.upeItem;
		HibernateQuery<BCcUpeItemEO> query = createDetachedQueryFrom(metadata);

		if (aUpeId != null) {
			query.where(metadata.upe.upeId.eq(aUpeId));
		}

		if (aYear != null) {
			query.where(metadata.year.eq(aYear));
		}

		if (aCarModelIdCollection != null) {
			query.where(metadata.carModel.carModelId.in(aCarModelIdCollection, false));
		}

		if (aMonthCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.month, aMonthCollection, false));
		}

		List<BCcUpeItemEO> result = findAll(query);
		return result;
	}

}
