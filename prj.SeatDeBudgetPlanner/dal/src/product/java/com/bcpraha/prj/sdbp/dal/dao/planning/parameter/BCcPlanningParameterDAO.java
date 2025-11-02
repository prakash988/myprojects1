package com.bcpraha.prj.sdbp.dal.dao.planning.parameter;

import ext.java.util.DateMetadata;

import java.util.Collection;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterDiscriminator;
import com.bcpraha.prj.sdbp.bl.common.planning.parameter.BCnPlanningParameterType;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiCorrectionPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiStockPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.planning.BCiTransportPlanningParameterItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterCustomerCategoryHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterNadinActionEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterNadinActionHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterPrCodeEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcCorrectionPlanningParameterPrCodeHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterCustomerCategoryHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcStockPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterCarModelEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterCarModelHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcTransportPlanningParameterHistoryEO;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgCorrectionPlanningParameterCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgCorrectionPlanningParameterCustomerCategoryEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgCorrectionPlanningParameterEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgCorrectionPlanningParameterNadinActionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgCorrectionPlanningParameterPrCodeEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgStockPlanningParameterCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgStockPlanningParameterCustomerCategoryEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgStockPlanningParameterEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgTransportPlanningParameterCarModelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.parameter.BCcgTransportPlanningParameterEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgSystemConfigurationEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPlanningParameterDAO}
 * </p>
 * <p>
 * Description: Planning parameter DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.05.2021 13:12
 */
@Repository
public class BCcPlanningParameterDAO extends BCcCommonDAO implements BCiPlanningParameterDAO {

	@Override
	public BCcTransportPlanningParameterEO getTransportPlanningParameter(BCcDataId aTransportPlanningParameterId, LockMode aLockMode) {
		BCcTransportPlanningParameterEO transportPlanningParameterEO = resolveData(
				BCcTransportPlanningParameterEO.class,
				aTransportPlanningParameterId,
				aLockMode);
		return transportPlanningParameterEO;
	}

	@Override
	public List<BCcTransportPlanningParameterEO> getTransportPlanningParameterListInTimePeriod(
			Collection<BCcDataId> aCarModelIdCollection,
			BCcDataId aTransshipPointId,
			Date aValidSince,
			Date aValidUntil,
			Boolean aActive) {

		BCcgTransportPlanningParameterEOMetadata metadata = BCcgTransportPlanningParameterEOMetadata.transportPlanningParameter;
		HibernateQuery<BCcTransportPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		if (aTransshipPointId != null) {
			query.where(metadata.transshipPoint.transshipPointId.eq(aTransshipPointId));
		}
		else {
			query.where(metadata.transshipPoint.isNull());
		}

		BCcgTransportPlanningParameterCarModelEOMetadata carModelMetadata = BCcgTransportPlanningParameterCarModelEOMetadata.transportPlanningParameterCarModel;
		HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(carModelMetadata);

		subQuery.where(carModelMetadata.transportPlanningParameter.eq(metadata));

		if (aCarModelIdCollection == null || aCarModelIdCollection.isEmpty()) {
			query.where(subQuery.notExists());
		}
		else {
			subQuery.where(carModelMetadata.carModel.carModelId.in(aCarModelIdCollection, false));
			query.where(subQuery.exists());
		}

		addValidPeriodPredicate(query, metadata.validSince, metadata.validUntil, aValidSince, aValidUntil);

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		List<BCcTransportPlanningParameterEO> list = findAll(query);

		return list;
	}

	@Override
	public List<BCcTransportPlanningParameterEO> getTransportPlanningParameterList(Boolean aActive) {

		BCcgTransportPlanningParameterEOMetadata metadata = BCcgTransportPlanningParameterEOMetadata.transportPlanningParameter;
		HibernateQuery<BCcTransportPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		List<BCcTransportPlanningParameterEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcTransportPlanningParameterEO findTransportPlanningParameter(
			BCcDataId aCarModelId,
			BCcDataId aTransshipPointId,
			Date aRelevantDate,
			Boolean aActive) {

		BCcgTransportPlanningParameterEOMetadata metadata = BCcgTransportPlanningParameterEOMetadata.transportPlanningParameter;
		HibernateQuery<BCcTransportPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		BCcgTransportPlanningParameterCarModelEOMetadata carModelMetadata = BCcgTransportPlanningParameterCarModelEOMetadata.transportPlanningParameterCarModel;
		HibernateQuery<BCcTransportPlanningParameterCarModelEO> carModelSubQuery = createDetachedQueryFrom(carModelMetadata);
		carModelSubQuery.where(carModelMetadata.transportPlanningParameter.eq(metadata));

		if (aCarModelId == null) {
			query.where(carModelSubQuery.notExists());
		}
		else {
			carModelSubQuery.where(carModelMetadata.carModel.carModelId.eq(aCarModelId));
			query.where(carModelSubQuery.exists());
		}

		query.where(metadata.transshipPoint.transshipPointId.eqOrNull(aTransshipPointId));

		BooleanBuilder booleanBuilder = new BooleanBuilder();

		Predicate datePredicate = booleanBuilder.andAnyOf(
						metadata.validSince.isNull()
								.and(metadata.validUntil.isNotNull())
								.and(metadata.validUntil.goe(aRelevantDate)),
						metadata.validSince.isNotNull()
								.and(metadata.validUntil.isNull())
								.and(metadata.validSince.loe(aRelevantDate)),
						metadata.validSince.isNotNull()
								.and(metadata.validUntil.isNotNull())
								.and(metadata.validSince.loe(aRelevantDate))
								.and(metadata.validUntil.goe(aRelevantDate)),
						metadata.validSince.isNull()
								.and(metadata.validUntil.isNull()))
				.getValue();

		query.where(datePredicate);

		query.where(metadata.active.eqOrNull(aActive));

		BCcTransportPlanningParameterEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcTransportPlanningParameterEO getDefaultTransportPlanningParameter() {

		BCcgTransportPlanningParameterEOMetadata metadata = BCcgTransportPlanningParameterEOMetadata.transportPlanningParameter;
		HibernateQuery<BCcTransportPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.active.isTrue());
		query.where(metadata.isDefault.isTrue());
		query.where(metadata.validSince.isNull());
		query.where(metadata.validUntil.isNull());

		BCcTransportPlanningParameterEO result = findUniqueByQuery(query, true);
		return result;
	}

	@Override
	public BCcTransportPlanningParameterEO insertTransportPlanningParameter(BCcTransportPlanningParameterEO aTransportPlanningParameterEO) {
		BCcTransportPlanningParameterEO transportPlanningParameterEO = insertData(aTransportPlanningParameterEO, true);
		return transportPlanningParameterEO;
	}

	@Override
	public void deleteTransportPlanningParameter(BCcTransportPlanningParameterEO aTransportPlanningParameterEO) {
		deleteData(aTransportPlanningParameterEO);
	}

	@Override
	public String generateTransportPlanningParameterCode() {

		BCcgSystemConfigurationEOMetadata metadata = BCcgSystemConfigurationEOMetadata.systemConfiguration;
		HibernateQuery<BCcSystemConfigurationEO> query = createDetachedQueryFrom(metadata);

		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByQuery(query, true);

		String transportPlanningParameterCode = String.format("%06d", systemConfigurationEO.getNextTransportPlanningParameterNumber());
		systemConfigurationEO.setNextTransportPlanningParameterNumber(systemConfigurationEO.getNextTransportPlanningParameterNumber() + 1);

		return transportPlanningParameterCode;
	}

	@Override
	public List<BCiTransportPlanningParameterItemOTO> getTransportPlanningParameterItemList(
			BCiDataFilterITO<?> aDataFilter) {

		BCcTransportPlanningParameterForGridQueryBuilder queryBuilder = createTransportPlanningParameterForGridQueryBuilder();
		HibernateQuery<BCiTransportPlanningParameterItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiTransportPlanningParameterItemOTO> list = findAll(query, aDataFilter);

		return list;

	}

	@Override
	public Long getTransportPlanningParameterCount(BCiDataFilterITO<?> aDataFilter) {

		BCcTransportPlanningParameterForGridQueryBuilder queryBuilder = createTransportPlanningParameterForGridQueryBuilder();
		HibernateQuery<BCiTransportPlanningParameterItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcTransportPlanningParameterForGridQueryBuilder createTransportPlanningParameterForGridQueryBuilder() {
		return new BCcTransportPlanningParameterForGridQueryBuilder();
	}

	@Override
	public BCcTransportPlanningParameterCarModelEO insertTransportPlanningParameterCarModel(BCcTransportPlanningParameterCarModelEO aTransportPlanningParameterCarModelEO) {
		BCcTransportPlanningParameterCarModelEO transportPlanningParameterCarModelEO = insertData(
				aTransportPlanningParameterCarModelEO,
				true);
		transportPlanningParameterCarModelEO.getTransportPlanningParameter().getTransportPlanningParameterCarModelCollection().add(
				transportPlanningParameterCarModelEO);

		return transportPlanningParameterCarModelEO;
	}

	@Override
	public void deleteTransportPlanningParameterCarModel(BCcTransportPlanningParameterCarModelEO aTransportPlanningParameterCarModelEO) {
		aTransportPlanningParameterCarModelEO.getTransportPlanningParameter().getTransportPlanningParameterCarModelCollection().remove(
				aTransportPlanningParameterCarModelEO);
		deleteData(aTransportPlanningParameterCarModelEO);
	}

	@Override
	public BCcTransportPlanningParameterHistoryEO insertTransportPlanningParameterHistory(BCcTransportPlanningParameterHistoryEO aTransportPlanningParameterHistoryEO) {
		BCcTransportPlanningParameterHistoryEO transportPlanningParameterHistoryEO = insertData(aTransportPlanningParameterHistoryEO, true);
		transportPlanningParameterHistoryEO.getTransportPlanningParameter().getTransportPlanningParameterHistoryCollection().add(
				aTransportPlanningParameterHistoryEO);

		return transportPlanningParameterHistoryEO;
	}

	@Override
	public BCcTransportPlanningParameterCarModelHistoryEO insertTransportPlanningParameterCarModelHistory(
			BCcTransportPlanningParameterCarModelHistoryEO aTransportPlanningParameterCarModelHistoryEO) {
		BCcTransportPlanningParameterCarModelHistoryEO transportPlanningParameterCarModelHistoryEO = insertData(
				aTransportPlanningParameterCarModelHistoryEO,
				true);
		transportPlanningParameterCarModelHistoryEO.getTransportPlanningParameterHistory().getTransportPlanningParameterCarModelHistoryCollection().add(
				transportPlanningParameterCarModelHistoryEO);

		return transportPlanningParameterCarModelHistoryEO;
	}

	@Override
	public BCcStockPlanningParameterEO getStockPlanningParameter(BCcDataId aStockPlanningParameterId, LockMode aLockMode) {
		BCcStockPlanningParameterEO stockPlanningParameterEO = resolveData(
				BCcStockPlanningParameterEO.class,
				aStockPlanningParameterId,
				aLockMode);
		return stockPlanningParameterEO;
	}

	@Override
	public BCcStockPlanningParameterEO findStockPlanningParameter(
			BCcDataId aCarModelId,
			BCcDataId aCustomerCategoryId,
			Date aRelevantDate,
			Boolean aActive) {

		BCcgStockPlanningParameterEOMetadata metadata = BCcgStockPlanningParameterEOMetadata.stockPlanningParameter;
		HibernateQuery<BCcStockPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		BCcgStockPlanningParameterCarModelEOMetadata carModelMetadata = BCcgStockPlanningParameterCarModelEOMetadata.stockPlanningParameterCarModel;
		HibernateQuery<BCcStockPlanningParameterCarModelEO> carModelSubQuery = createDetachedQueryFrom(carModelMetadata);
		carModelSubQuery.where(carModelMetadata.stockPlanningParameter.eq(metadata));

		if (aCarModelId == null) {
			query.where(carModelSubQuery.notExists());
		}
		else {
			carModelSubQuery.where(carModelMetadata.carModel.carModelId.eq(aCarModelId));
			query.where(carModelSubQuery.exists());
		}

		BCcgStockPlanningParameterCustomerCategoryEOMetadata customerCategoryMetadata = BCcgStockPlanningParameterCustomerCategoryEOMetadata.stockPlanningParameterCustomerCategory;
		HibernateQuery<BCcStockPlanningParameterCustomerCategoryEO> customerCategorySubQuery = createDetachedQueryFrom(customerCategoryMetadata);
		customerCategorySubQuery.where(customerCategoryMetadata.stockPlanningParameter.eq(metadata));

		if (aCustomerCategoryId == null) {
			query.where(customerCategorySubQuery.notExists());
		}
		else {
			customerCategorySubQuery.where(customerCategoryMetadata.customerCategory.customerCategoryId.eq(aCustomerCategoryId));
			query.where(customerCategorySubQuery.exists());
		}

		BooleanBuilder booleanBuilder = new BooleanBuilder();

		Predicate datePredicate = booleanBuilder.andAnyOf(
						metadata.validSince.isNull()
								.and(metadata.validUntil.isNotNull())
								.and(metadata.validUntil.goe(aRelevantDate)),
						metadata.validSince.isNotNull()
								.and(metadata.validUntil.isNull())
								.and(metadata.validSince.loe(aRelevantDate)),
						metadata.validSince.isNotNull()
								.and(metadata.validUntil.isNotNull())
								.and(metadata.validSince.loe(aRelevantDate))
								.and(metadata.validUntil.goe(aRelevantDate)),
						metadata.validSince.isNull()
								.and(metadata.validUntil.isNull()))
				.getValue();

		query.where(datePredicate);

		query.where(metadata.active.eqOrNull(aActive));

		BCcStockPlanningParameterEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public BCcStockPlanningParameterEO getDefaultStockPlanningParameter() {

		BCcgStockPlanningParameterEOMetadata metadata = BCcgStockPlanningParameterEOMetadata.stockPlanningParameter;
		HibernateQuery<BCcStockPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.active.isTrue());
		query.where(metadata.isDefault.isTrue());
		query.where(metadata.validSince.isNull());
		query.where(metadata.validUntil.isNull());

		BCcStockPlanningParameterEO result = findUniqueByQuery(query, true);
		return result;
	}

	@Override
	public List<BCcStockPlanningParameterEO> getStockPlanningParameterListInTimePeriod(
			Collection<BCcDataId> aCarModelIdCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Date aValidSince,
			Date aValidUntil,
			Boolean aActive) {

		BCcgStockPlanningParameterEOMetadata metadata = BCcgStockPlanningParameterEOMetadata.stockPlanningParameter;
		HibernateQuery<BCcStockPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		BCcgStockPlanningParameterCarModelEOMetadata carModelMetadata = BCcgStockPlanningParameterCarModelEOMetadata.stockPlanningParameterCarModel;
		HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(carModelMetadata);

		subQuery.where(carModelMetadata.stockPlanningParameter.eq(metadata));

		if (aCarModelIdCollection == null || aCarModelIdCollection.isEmpty()) {
			query.where(subQuery.notExists());
		}
		else {
			subQuery.where(carModelMetadata.carModel.carModelId.in(aCarModelIdCollection, false));
			query.where(subQuery.exists());
		}

		BCcgStockPlanningParameterCustomerCategoryEOMetadata customerCategoryMetadata = BCcgStockPlanningParameterCustomerCategoryEOMetadata.stockPlanningParameterCustomerCategory;
		HibernateQuery<BCcDataId> customerCategorySubQuery = createDetachedQueryFrom(customerCategoryMetadata);

		customerCategorySubQuery.where(customerCategoryMetadata.stockPlanningParameter.eq(metadata));

		if (aCustomerCategoryIdCollection == null || aCustomerCategoryIdCollection.isEmpty()) {
			query.where(customerCategorySubQuery.notExists());
		}
		else {
			customerCategorySubQuery.where(customerCategoryMetadata.customerCategory.customerCategoryId.in(aCustomerCategoryIdCollection, false));
			query.where(customerCategorySubQuery.exists());
		}

		addValidPeriodPredicate(query, metadata.validSince, metadata.validUntil, aValidSince, aValidUntil);

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		List<BCcStockPlanningParameterEO> list = findAll(query);

		return list;
	}

	@Override
	public List<BCcStockPlanningParameterEO> getStockPlanningParameterList(Boolean aActive) {

		BCcgStockPlanningParameterEOMetadata metadata = BCcgStockPlanningParameterEOMetadata.stockPlanningParameter;
		HibernateQuery<BCcStockPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		List<BCcStockPlanningParameterEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcStockPlanningParameterEO insertStockPlanningParameter(BCcStockPlanningParameterEO aStockPlanningParameterEO) {
		BCcStockPlanningParameterEO stockPlanningParameterEO = insertData(aStockPlanningParameterEO, true);
		return stockPlanningParameterEO;
	}

	@Override
	public void deleteStockPlanningParameter(BCcStockPlanningParameterEO aStockPlanningParameterEO) {
		deleteData(aStockPlanningParameterEO);
	}

	@Override
	public String generateStockPlanningParameterCode() {

		BCcgSystemConfigurationEOMetadata metadata = BCcgSystemConfigurationEOMetadata.systemConfiguration;
		HibernateQuery<BCcSystemConfigurationEO> query = createDetachedQueryFrom(metadata);

		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByQuery(query, true);

		String stockPlanningParameterCode = String.format("%06d", systemConfigurationEO.getNextStockPlanningParameterNumber());
		systemConfigurationEO.setNextStockPlanningParameterNumber(systemConfigurationEO.getNextStockPlanningParameterNumber() + 1);

		return stockPlanningParameterCode;
	}

	@Override
	public BCcStockPlanningParameterCarModelEO insertStockPlanningParameterCarModel(BCcStockPlanningParameterCarModelEO aStockPlanningParameterCarModelEO) {
		BCcStockPlanningParameterCarModelEO stockPlanningParameterCarModelEO = insertData(aStockPlanningParameterCarModelEO, true);
		stockPlanningParameterCarModelEO.getStockPlanningParameter().getStockPlanningParameterCarModelCollection().add(
				stockPlanningParameterCarModelEO);

		return stockPlanningParameterCarModelEO;
	}

	@Override
	public void deleteStockPlanningParameterCarModel(BCcStockPlanningParameterCarModelEO aStockPlanningParameterCarModelEO) {
		aStockPlanningParameterCarModelEO.getStockPlanningParameter().getStockPlanningParameterCarModelCollection()
				.remove(aStockPlanningParameterCarModelEO);
		deleteData(aStockPlanningParameterCarModelEO);
	}

	@Override
	public BCcStockPlanningParameterCustomerCategoryEO insertStockPlanningParameterCustomerCategory(
			BCcStockPlanningParameterCustomerCategoryEO aStockPlanningParameterCustomerCategoryEO) {

		BCcStockPlanningParameterCustomerCategoryEO stockPlanningParameterCustomerCategoryEO = insertData(
				aStockPlanningParameterCustomerCategoryEO,
				true);
		stockPlanningParameterCustomerCategoryEO.getStockPlanningParameter().getStockPlanningParameterCustomerCategoryCollection().add(
				stockPlanningParameterCustomerCategoryEO);

		return stockPlanningParameterCustomerCategoryEO;
	}

	@Override
	public void deleteStockPlanningParameterCustomerCategory(
			BCcStockPlanningParameterCustomerCategoryEO aStockPlanningParameterCustomerCategoryEO) {

		aStockPlanningParameterCustomerCategoryEO.getStockPlanningParameter().getStockPlanningParameterCustomerCategoryCollection()
				.remove(aStockPlanningParameterCustomerCategoryEO);
		deleteData(aStockPlanningParameterCustomerCategoryEO);
	}

	@Override
	public BCcStockPlanningParameterHistoryEO insertStockPlanningParameterHistory(
			BCcStockPlanningParameterHistoryEO aStockPlanningParameterHistoryEO) {

		BCcStockPlanningParameterHistoryEO stockPlanningParameterHistoryEO = insertData(aStockPlanningParameterHistoryEO, true);
		stockPlanningParameterHistoryEO.getStockPlanningParameter().getStockPlanningParameterHistoryCollection()
				.add(aStockPlanningParameterHistoryEO);

		return stockPlanningParameterHistoryEO;
	}

	@Override
	public BCcStockPlanningParameterCarModelHistoryEO insertStockPlanningParameterCarModelHistory(
			BCcStockPlanningParameterCarModelHistoryEO aStockPlanningParameterCarModelHistoryEO) {

		BCcStockPlanningParameterCarModelHistoryEO stockPlanningParameterCarModelHistoryEO = insertData(
				aStockPlanningParameterCarModelHistoryEO, true);
		stockPlanningParameterCarModelHistoryEO.getStockPlanningParameterHistory().getStockPlanningParameterCarModelHistoryCollection()
				.add(stockPlanningParameterCarModelHistoryEO);

		return stockPlanningParameterCarModelHistoryEO;
	}

	@Override
	public BCcStockPlanningParameterCustomerCategoryHistoryEO insertStockPlanningParameterCustomerCategoryHistory(
			BCcStockPlanningParameterCustomerCategoryHistoryEO aStockPlanningParameterCustomerCategoryHistoryEO) {

		BCcStockPlanningParameterCustomerCategoryHistoryEO stockPlanningParameterCustomerCategoryHistoryEO = insertData(
				aStockPlanningParameterCustomerCategoryHistoryEO, true);
		stockPlanningParameterCustomerCategoryHistoryEO.getStockPlanningParameterHistory().getStockPlanningParameterCustomerCategoryHistoryCollection()
				.add(stockPlanningParameterCustomerCategoryHistoryEO);

		return stockPlanningParameterCustomerCategoryHistoryEO;
	}

	@Override
	public List<BCiStockPlanningParameterItemOTO> getStockPlanningParameterItemList(BCiDataFilterITO<?> aDataFilter) {
		BCcStockPlanningParameterForGridQueryBuilder queryBuilder = createStockPlanningParameterForGridQueryBuilder();
		HibernateQuery<BCiStockPlanningParameterItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiStockPlanningParameterItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getStockPlanningParameterCount(BCiDataFilterITO<?> aDataFilter) {
		BCcStockPlanningParameterForGridQueryBuilder queryBuilder = createStockPlanningParameterForGridQueryBuilder();
		HibernateQuery<BCiStockPlanningParameterItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	@Override
	public BCcCorrectionPlanningParameterEO getCorrectionPlanningParameter(
			BCcDataId aCorrectionPlanningParameterId, LockMode aLockMode) {
		BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = resolveData(
				BCcCorrectionPlanningParameterEO.class,
				aCorrectionPlanningParameterId,
				aLockMode);
		return correctionPlanningParameterEO;
	}

	@Override
	public BCcCorrectionPlanningParameterEO findCorrectionPlanningParameter(
			BCnPlanningParameterDiscriminator aPlanningParameterDiscriminator,
			BCnPlanningParameterType aPlanningParameterType,
			BCcDataId aCustomerCategoryId,
			String aNadinAction,
			String aPrCode,
			String aCarModelCode,
			String aCarModelExtensionCode,
			Date aRelevantDate,
			boolean aActive) {

		BCcgCorrectionPlanningParameterEOMetadata metadata = BCcgCorrectionPlanningParameterEOMetadata.correctionPlanningParameter;
		HibernateQuery<BCcCorrectionPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.planningParameterDiscriminator.eq(aPlanningParameterDiscriminator));
		query.where(metadata.planningParameterType.eq(aPlanningParameterType));

		if (BCnPlanningParameterDiscriminator.CUSTOMER_CATEGORY.equals(aPlanningParameterDiscriminator)) {
			BCcgCorrectionPlanningParameterCustomerCategoryEOMetadata customerCategoryMetadata = BCcgCorrectionPlanningParameterCustomerCategoryEOMetadata.correctionPlanningParameterCustomerCategory;
			HibernateQuery<BCcCorrectionPlanningParameterCustomerCategoryEO> customerCategorySubQuery = createDetachedQueryFrom(
					customerCategoryMetadata);
			customerCategorySubQuery.where(customerCategoryMetadata.correctionPlanningParameter.eq(metadata));

			if (aCustomerCategoryId == null) {
				query.where(customerCategorySubQuery.notExists());
			}
			else {
				customerCategorySubQuery.where(customerCategoryMetadata.customerCategory.customerCategoryId.eq(aCustomerCategoryId));
				query.where(customerCategorySubQuery.exists());
			}
		}
		else if (BCnPlanningParameterDiscriminator.NADIN_ACTION.equals(aPlanningParameterDiscriminator)) {
			BCcgCorrectionPlanningParameterNadinActionEOMetadata nadinActionMetadata = BCcgCorrectionPlanningParameterNadinActionEOMetadata.correctionPlanningParameterNadinAction;
			HibernateQuery<BCcCorrectionPlanningParameterNadinActionEO> nadinActionSubQuery = createDetachedQueryFrom(nadinActionMetadata);
			nadinActionSubQuery.where(nadinActionMetadata.correctionPlanningParameter.eq(metadata));

			if (aNadinAction == null) {
				query.where(nadinActionSubQuery.notExists());
			}
			else {
				nadinActionSubQuery.where(nadinActionMetadata.externalNadinActionDefinition.nadinActionCode.eq(aNadinAction));
				query.where(nadinActionSubQuery.exists());
			}
		}
		else if (BCnPlanningParameterDiscriminator.PR_CODE.equals(aPlanningParameterDiscriminator)) {
			BCcgCorrectionPlanningParameterPrCodeEOMetadata prCodeMetadata = BCcgCorrectionPlanningParameterPrCodeEOMetadata.correctionPlanningParameterPrCode;
			HibernateQuery<BCcCorrectionPlanningParameterPrCodeEO> prCodeSubQuery = createDetachedQueryFrom(prCodeMetadata);
			prCodeSubQuery.where(prCodeMetadata.correctionPlanningParameter.eq(metadata));

			if (aPrCode == null) {
				query.where(prCodeSubQuery.notExists());
			}
			else {
				prCodeSubQuery.where(prCodeMetadata.prCode.eq(aPrCode));
				query.where(prCodeSubQuery.exists());
			}
		}
		else if (BCnPlanningParameterDiscriminator.CAR_MODEL.equals(aPlanningParameterDiscriminator)) {

			Predicate includedCarModelPredicate = Expressions.anyOf(
					createCorrectionPlanningParameterCarModelPredicate(
							metadata,
							null,
							null,
							false,
							true),
					createCorrectionPlanningParameterCarModelPredicate(
							metadata,
							aCarModelCode,
							aCarModelExtensionCode,
							true,
							true));
			Predicate excludedCarModelPredicate = Expressions.anyOf(
					createCorrectionPlanningParameterCarModelPredicate(
							metadata,
							null,
							null,
							false,
							false),
					createCorrectionPlanningParameterCarModelPredicate(
							metadata,
							aCarModelCode,
							aCarModelExtensionCode,
							true,
							false));

			query.where(includedCarModelPredicate);
			query.where(excludedCarModelPredicate);
		}
		else {
			throw new IllegalArgumentException("Unknown discriminator [" + aPlanningParameterDiscriminator + "]");
		}

		BooleanBuilder booleanBuilder = new BooleanBuilder();

		Predicate datePredicate = booleanBuilder.andAnyOf(
						metadata.validSince.isNull()
								.and(metadata.validUntil.isNotNull())
								.and(metadata.validUntil.goe(aRelevantDate)),
						metadata.validSince.isNotNull()
								.and(metadata.validUntil.isNull())
								.and(metadata.validSince.loe(aRelevantDate)),
						metadata.validSince.isNotNull()
								.and(metadata.validUntil.isNotNull())
								.and(metadata.validSince.loe(aRelevantDate))
								.and(metadata.validUntil.goe(aRelevantDate)),
						metadata.validSince.isNull()
								.and(metadata.validUntil.isNull()))
				.getValue();

		query.where(datePredicate);

		query.where(metadata.active.eqOrNull(aActive));

		BCcCorrectionPlanningParameterEO result = findUniqueByQuery(query, false);
		return result;

	}

	private BooleanExpression createCorrectionPlanningParameterCarModelPredicate(
			BCcgCorrectionPlanningParameterEOMetadata aCorrectionPlanningParameterMetadata,
			String aCarModelCode,
			String aCarModelExtensionCode,
			boolean aConditionExists,
			boolean aIsIncluded) {

		BCcgCorrectionPlanningParameterCarModelEOMetadata carModelMetadata = BCcgCorrectionPlanningParameterCarModelEOMetadata.correctionPlanningParameterCarModel;
		HibernateQuery<BCcCorrectionPlanningParameterCarModelEO> carModelSubQuery = createDetachedQueryFrom(carModelMetadata);
		carModelSubQuery.where(carModelMetadata.correctionPlanningParameter.eq(aCorrectionPlanningParameterMetadata));
		carModelSubQuery.where(carModelMetadata.isIncluded.eq(aIsIncluded));

		if (aConditionExists) {
			if (aCarModelCode != null) {
				carModelSubQuery.where(Expressions.asString(aCarModelCode).likeIgnoreCase(carModelMetadata.carModelCode));
			}
			else {
				carModelSubQuery.where(carModelMetadata.carModelCode.isNull());
			}

			if (aCarModelExtensionCode != null) {
				carModelSubQuery.where(Expressions.asString(aCarModelExtensionCode).likeIgnoreCase(carModelMetadata.carModelExtensionCode));
			}
			else {
				carModelSubQuery.where(carModelMetadata.carModelExtensionCode.isNull());
			}

			return aIsIncluded ? carModelSubQuery.exists() : carModelSubQuery.notExists();
		}
		else {
			return carModelSubQuery.notExists();
		}
	}

	@Override
	public List<BCcCorrectionPlanningParameterEO> findCorrectionPlanningParameterListInTimePeriod(
			BCnPlanningParameterDiscriminator aPlanningParameterDiscriminator,
			Collection<String> aNadinActionCodeCollection,
			Collection<String> aPrCodeCollection,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Date aValidSince,
			Date aValidUntil,
			Boolean aActive) {

		BCcgCorrectionPlanningParameterEOMetadata metadata = BCcgCorrectionPlanningParameterEOMetadata.correctionPlanningParameter;
		HibernateQuery<BCcCorrectionPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		if (aPlanningParameterDiscriminator != null) {
			query.where(metadata.planningParameterDiscriminator.eq(aPlanningParameterDiscriminator));
		}

		BCcgCorrectionPlanningParameterNadinActionEOMetadata nadinActionMetadata = BCcgCorrectionPlanningParameterNadinActionEOMetadata.correctionPlanningParameterNadinAction;
		HibernateQuery<BCcDataId> nadinActionSubQuery = createDetachedQueryFrom(nadinActionMetadata);

		nadinActionSubQuery.where(nadinActionMetadata.correctionPlanningParameter.eq(metadata));

		if (aNadinActionCodeCollection == null || aNadinActionCodeCollection.isEmpty()) {
			query.where(nadinActionSubQuery.notExists());
		}
		else {
			nadinActionSubQuery.where(nadinActionMetadata.externalNadinActionDefinition.nadinActionCode.in(
					aNadinActionCodeCollection,
					false));
			query.where(nadinActionSubQuery.exists());
		}

		BCcgCorrectionPlanningParameterPrCodeEOMetadata prCodeMetadata = BCcgCorrectionPlanningParameterPrCodeEOMetadata.correctionPlanningParameterPrCode;
		HibernateQuery<BCcDataId> prCodeSubQuery = createDetachedQueryFrom(prCodeMetadata);

		prCodeSubQuery.where(prCodeMetadata.correctionPlanningParameter.eq(metadata));

		if (aPrCodeCollection == null || aPrCodeCollection.isEmpty()) {
			query.where(prCodeSubQuery.notExists());
		}
		else {
			prCodeSubQuery.where(prCodeMetadata.prCode.in(aPrCodeCollection, false));
			query.where(prCodeSubQuery.exists());
		}

		BCcgCorrectionPlanningParameterCustomerCategoryEOMetadata customerCategoryMetadata = BCcgCorrectionPlanningParameterCustomerCategoryEOMetadata.correctionPlanningParameterCustomerCategory;
		HibernateQuery<BCcDataId> customerCategorySubQuery = createDetachedQueryFrom(customerCategoryMetadata);

		customerCategorySubQuery.where(customerCategoryMetadata.correctionPlanningParameter.eq(metadata));

		if (aCustomerCategoryIdCollection == null || aCustomerCategoryIdCollection.isEmpty()) {
			query.where(customerCategorySubQuery.notExists());
		}
		else {
			customerCategorySubQuery.where(customerCategoryMetadata.customerCategory.customerCategoryId.in(aCustomerCategoryIdCollection, false));
			query.where(customerCategorySubQuery.exists());
		}

		addValidPeriodPredicate(query, metadata.validSince, metadata.validUntil, aValidSince, aValidUntil);

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		List<BCcCorrectionPlanningParameterEO> list = findAll(query);

		return list;
	}

	@Override
	public List<BCcCorrectionPlanningParameterEO> getCorrectionPlanningParameterList(
			Boolean aActive,
			BCnPlanningParameterDiscriminator aPlanningParameterDiscriminator) {

		BCcgCorrectionPlanningParameterEOMetadata metadata = BCcgCorrectionPlanningParameterEOMetadata.correctionPlanningParameter;
		HibernateQuery<BCcCorrectionPlanningParameterEO> query = createDetachedQueryFrom(metadata);

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}
		if (aPlanningParameterDiscriminator != null) {
			query.where(metadata.planningParameterDiscriminator.eq(aPlanningParameterDiscriminator));
		}

		List<BCcCorrectionPlanningParameterEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcCorrectionPlanningParameterEO insertCorrectionPlanningParameter(BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO) {
		BCcCorrectionPlanningParameterEO correctionPlanningParameterEO = insertData(aCorrectionPlanningParameterEO, true);
		return correctionPlanningParameterEO;
	}

	@Override
	public void deleteCorrectionPlanningParameter(BCcCorrectionPlanningParameterEO aCorrectionPlanningParameterEO) {
		deleteData(aCorrectionPlanningParameterEO);
	}

	@Override
	public String generateCorrectionPlanningParameterCode() {
		BCcgSystemConfigurationEOMetadata metadata = BCcgSystemConfigurationEOMetadata.systemConfiguration;
		HibernateQuery<BCcSystemConfigurationEO> query = createDetachedQueryFrom(metadata);

		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByQuery(query, true);

		String correctionPlanningParameterCode = String.format("%06d", systemConfigurationEO.getNextCorrectionPlanningParameterNumber());
		systemConfigurationEO.setNextCorrectionPlanningParameterNumber(systemConfigurationEO.getNextCorrectionPlanningParameterNumber() + 1);

		return correctionPlanningParameterCode;
	}

	private BCcStockPlanningParameterForGridQueryBuilder createStockPlanningParameterForGridQueryBuilder() {
		return new BCcStockPlanningParameterForGridQueryBuilder();
	}

	@Override
	public List<BCiCorrectionPlanningParameterItemOTO> getCorrectionPlanningParameterItemList(BCiDataFilterITO<?> aDataFilter) {
		BCcCorrectionPlanningParameterForGridQueryBuilder queryBuilder = createCorrectionPlanningParameterForGridQueryBuilder();
		HibernateQuery<BCiCorrectionPlanningParameterItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCorrectionPlanningParameterItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getCorrectionPlanningParameterCount(BCiDataFilterITO<?> aDataFilter) {
		BCcCorrectionPlanningParameterForGridQueryBuilder queryBuilder = createCorrectionPlanningParameterForGridQueryBuilder();
		HibernateQuery<BCiCorrectionPlanningParameterItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcCorrectionPlanningParameterForGridQueryBuilder createCorrectionPlanningParameterForGridQueryBuilder() {
		return new BCcCorrectionPlanningParameterForGridQueryBuilder();
	}

	@Override
	public BCcCorrectionPlanningParameterHistoryEO insertCorrectionPlanningParameterHistory(BCcCorrectionPlanningParameterHistoryEO aCorrectionPlanningParameterHistoryEO) {
		BCcCorrectionPlanningParameterHistoryEO correctionPlanningParameterHistoryEO = insertData(aCorrectionPlanningParameterHistoryEO, true);
		correctionPlanningParameterHistoryEO.getCorrectionPlanningParameter().getCorrectionPlanningParameterHistoryCollection().add(
				correctionPlanningParameterHistoryEO);
		return correctionPlanningParameterHistoryEO;
	}

	@Override
	public BCcCorrectionPlanningParameterNadinActionEO insertCorrectionPlanningParameterNadinAction(
			BCcCorrectionPlanningParameterNadinActionEO aCorrectionPlanningParameterNadinActionEO) {

		BCcCorrectionPlanningParameterNadinActionEO correctionPlanningParameterNadinActionEO = insertData(
				aCorrectionPlanningParameterNadinActionEO,
				true);
		correctionPlanningParameterNadinActionEO.getCorrectionPlanningParameter().getCorrectionPlanningParameterNadinActionCollection().add(
				correctionPlanningParameterNadinActionEO);

		return correctionPlanningParameterNadinActionEO;
	}

	@Override
	public void deleteCorrectionPlanningParameterNadinAction(BCcCorrectionPlanningParameterNadinActionEO aCorrectionPlanningParameterNadinActionEO) {

		aCorrectionPlanningParameterNadinActionEO.getCorrectionPlanningParameter().getCorrectionPlanningParameterNadinActionCollection().remove(
				aCorrectionPlanningParameterNadinActionEO);
		deleteData(aCorrectionPlanningParameterNadinActionEO);
	}

	@Override
	public BCcCorrectionPlanningParameterNadinActionHistoryEO insertCorrectionPlanningParameterNadinActionHistory(
			BCcCorrectionPlanningParameterNadinActionHistoryEO aCorrectionPlanningParameterNadinActionHistoryEO) {

		BCcCorrectionPlanningParameterNadinActionHistoryEO correctionPlanningParameterNadinActionHistoryEO = insertData(
				aCorrectionPlanningParameterNadinActionHistoryEO,
				true);
		correctionPlanningParameterNadinActionHistoryEO.getCorrectionPlanningParameterHistory().getCorrectionPlanningParameterNadinActionHistoryCollection().add(
				correctionPlanningParameterNadinActionHistoryEO);

		return correctionPlanningParameterNadinActionHistoryEO;
	}

	@Override
	public BCcCorrectionPlanningParameterPrCodeEO insertCorrectionPlanningParameterPrCode(BCcCorrectionPlanningParameterPrCodeEO aCorrectionPlanningParameterPrCodeEO) {

		BCcCorrectionPlanningParameterPrCodeEO correctionPlanningParameterPrCodeEO = insertData(
				aCorrectionPlanningParameterPrCodeEO,
				true);
		correctionPlanningParameterPrCodeEO.getCorrectionPlanningParameter().getCorrectionPlanningParameterPrCodeCollection().add(
				correctionPlanningParameterPrCodeEO);

		return correctionPlanningParameterPrCodeEO;
	}

	@Override
	public void deleteCorrectionPlanningParameterPrCode(BCcCorrectionPlanningParameterPrCodeEO aCorrectionPlanningParameterPrCodeEO) {

		aCorrectionPlanningParameterPrCodeEO.getCorrectionPlanningParameter().getCorrectionPlanningParameterPrCodeCollection().remove(
				aCorrectionPlanningParameterPrCodeEO);
		deleteData(aCorrectionPlanningParameterPrCodeEO);
	}

	@Override
	public List<String> getCorrectionPlanningParameterPrCodeValueList() {

		BCcgCorrectionPlanningParameterPrCodeEOMetadata metadata = BCcgCorrectionPlanningParameterPrCodeEOMetadata.correctionPlanningParameterPrCode;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		query.orderBy(metadata.prCode.asc());

		List<String> prCodeList = findAll(query.select(metadata.prCode).distinct());
		return prCodeList;
	}

	@Override
	public BCcCorrectionPlanningParameterPrCodeHistoryEO insertCorrectionPlanningParameterPrCodeHistory(
			BCcCorrectionPlanningParameterPrCodeHistoryEO aCorrectionPlanningParameterPrCodeHistoryEO) {

		BCcCorrectionPlanningParameterPrCodeHistoryEO correctionPlanningParameterPrCodeHistoryEO = insertData(
				aCorrectionPlanningParameterPrCodeHistoryEO,
				true);
		correctionPlanningParameterPrCodeHistoryEO.getCorrectionPlanningParameterHistory().getCorrectionPlanningParameterPrCodeHistoryCollection().add(
				correctionPlanningParameterPrCodeHistoryEO);

		return correctionPlanningParameterPrCodeHistoryEO;
	}

	@Override
	public BCcCorrectionPlanningParameterCustomerCategoryEO insertCorrectionPlanningParameterCustomerCategory(
			BCcCorrectionPlanningParameterCustomerCategoryEO aCorrectionPlanningParameterCustomerCategoryEO) {

		BCcCorrectionPlanningParameterCustomerCategoryEO correctionPlanningParameterCustomerCategoryEO = insertData(
				aCorrectionPlanningParameterCustomerCategoryEO,
				true);
		correctionPlanningParameterCustomerCategoryEO.getCorrectionPlanningParameter().getCorrectionPlanningParameterCustomerCategoryCollection().add(
				correctionPlanningParameterCustomerCategoryEO);

		return correctionPlanningParameterCustomerCategoryEO;
	}

	@Override
	public void deleteCorrectionPlanningParameterCustomerCategory(BCcCorrectionPlanningParameterCustomerCategoryEO aCorrectionPlanningParameterCustomerCategoryEO) {

		aCorrectionPlanningParameterCustomerCategoryEO.getCorrectionPlanningParameter().getCorrectionPlanningParameterCustomerCategoryCollection().remove(
				aCorrectionPlanningParameterCustomerCategoryEO);
		deleteData(aCorrectionPlanningParameterCustomerCategoryEO);
	}

	@Override
	public BCcCorrectionPlanningParameterCustomerCategoryHistoryEO insertCorrectionPlanningParameterCustomerCategoryHistory(
			BCcCorrectionPlanningParameterCustomerCategoryHistoryEO aCorrectionPlanningParameterCustomerCategoryHistoryEO) {

		BCcCorrectionPlanningParameterCustomerCategoryHistoryEO correctionPlanningParameterCustomerCategoryHistoryEO = insertData(
				aCorrectionPlanningParameterCustomerCategoryHistoryEO,
				true);
		correctionPlanningParameterCustomerCategoryHistoryEO.getCorrectionPlanningParameterHistory().getCorrectionPlanningParameterCustomerCategoryHistoryCollection().add(
				correctionPlanningParameterCustomerCategoryHistoryEO);

		return correctionPlanningParameterCustomerCategoryHistoryEO;
	}

	@Override
	public BCcCorrectionPlanningParameterCarModelEO insertCorrectionPlanningParameterCarModel(
			BCcCorrectionPlanningParameterCarModelEO aCorrectionPlanningParameterCarModelEO) {

		BCcCorrectionPlanningParameterCarModelEO correctionPlanningParameterCarModelEO = insertData(
				aCorrectionPlanningParameterCarModelEO,
				true);
		correctionPlanningParameterCarModelEO.getCorrectionPlanningParameter().getCorrectionPlanningParameterCarModelCollection().add(
				correctionPlanningParameterCarModelEO);

		return correctionPlanningParameterCarModelEO;
	}

	@Override
	public void deleteCorrectionPlanningParameterCarModel(BCcCorrectionPlanningParameterCarModelEO aCorrectionPlanningParameterCarModelEO) {

		aCorrectionPlanningParameterCarModelEO.getCorrectionPlanningParameter().getCorrectionPlanningParameterCarModelCollection().remove(
				aCorrectionPlanningParameterCarModelEO);
		deleteData(aCorrectionPlanningParameterCarModelEO);
	}

	@Override
	public BCcCorrectionPlanningParameterCarModelHistoryEO insertCorrectionPlanningParameterCarModelHistory(
			BCcCorrectionPlanningParameterCarModelHistoryEO aCorrectionPlanningParameterCarModelHistoryEO) {

		BCcCorrectionPlanningParameterCarModelHistoryEO correctionPlanningParameterCarModelHistoryEO = insertData(
				aCorrectionPlanningParameterCarModelHistoryEO,
				true);
		correctionPlanningParameterCarModelHistoryEO.getCorrectionPlanningParameterHistory().getCorrectionPlanningParameterCarModelHistoryCollection().add(
				correctionPlanningParameterCarModelHistoryEO);

		return correctionPlanningParameterCarModelHistoryEO;
	}

	private <T> HibernateQuery<T> addValidPeriodPredicate(
			HibernateQuery<T> aQuery,
			DateMetadata aValidSinceMetadata,
			DateMetadata aValidUntilMetadata,
			Date aValidSince,
			Date aValidUntil) {

		if (aValidSince != null || aValidUntil != null) {

			BooleanBuilder disjunction = new BooleanBuilder();

			if (aValidSince != null) {
				disjunction.or(aValidSinceMetadata.isNull().and(aValidUntilMetadata.isNotNull()).and(aValidUntilMetadata.goe(aValidSince)));
			}
			else {
				disjunction.or(aValidSinceMetadata.isNotNull().and(aValidSinceMetadata.loe(aValidUntil)));
				disjunction.or(aValidSinceMetadata.isNull());
			}

			if (aValidUntil != null) {
				disjunction.or(aValidSinceMetadata.isNotNull().and(aValidUntilMetadata.isNull()).and(aValidSinceMetadata.loe(aValidUntil)));
			}
			else {
				disjunction.or(aValidUntilMetadata.isNotNull().and(aValidUntilMetadata.goe(aValidSince)));
				disjunction.or(aValidUntilMetadata.isNull());
			}

			if (aValidSince != null && aValidUntil != null) {
				disjunction.or(aValidSinceMetadata.isNotNull().and(aValidUntilMetadata.isNotNull()).and(aValidSinceMetadata.loe(aValidUntil)).and(
						aValidUntilMetadata.goe(aValidSince)));
			}

			disjunction.or(aValidSinceMetadata.isNull().and(aValidUntilMetadata.isNull()));

			aQuery.where(disjunction.getValue());
		}
		return aQuery;
	}
}
