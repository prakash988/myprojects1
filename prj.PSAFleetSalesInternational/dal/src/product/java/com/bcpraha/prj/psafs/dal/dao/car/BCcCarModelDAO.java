package com.bcpraha.prj.psafs.dal.dao.car;

import ext.java.lang.StringMetadata;
import ext.java.util.DateMetadata;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCcBeanTransformer;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelIdent;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.car.BCnExternalCarModelType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCapReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelSetItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCarModelVersionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCcgdExternalCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.car.BCiExternalCarModelOptionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCalculatedCarModelAttributeConditionsEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelAttributeHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelNumberSequenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelTransactionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcExternalCarModelLogEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelAttributeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelNumberSequenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelSetEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelSetItemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCcgExternalCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCapReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBodyEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCountryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarCustomerSegmentEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarDesignEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarEngineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarFuelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarGearBoxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelSerieEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelSpecialSerieEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarTaxEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarUtilizationEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCommercialCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCommercialCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalLogisticCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCapReferenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarBodyEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarCountryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarCustomerSegmentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarDesignEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarEngineEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarFuelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarGearBoxEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarLineEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelOptionCategoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelSerieEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelSpecialSerieEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelVersionOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarTaxEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarUtilizationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCommercialCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCommercialCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalLogisticCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.fpc.BCcgFpcVehicleEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelOptionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolCarModelVersionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelOptionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelOptionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolRequestCarModelVersionTransactionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolTypeEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.group.GroupBy;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.EnumPath;
import com.querydsl.core.types.dsl.NumberExpression;
import com.querydsl.core.types.dsl.SimpleExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCarModelDAO}
 * </p>
 * <p>
 * Description: Car model DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.09.2020 11:31
 */
@Repository
public class BCcCarModelDAO extends BCcCommonDAO implements BCiCarModelDAO {

	/* Car model */

	@Override
	public BCcCarModelEO getCarModel(BCcDataId aCarModelId, LockMode aLockMode) {
		BCcCarModelEO carModelEO = resolveData(BCcCarModelEO.class, aCarModelId, aLockMode);
		return carModelEO;
	}

	@Override
	public BCiCarModelEO getCarModel(BCiCarModelIdent aCarModelIdent) {
		if (aCarModelIdent.getCarModelId() != null && aCarModelIdent.getCarModelTransactionId() != null) {
			throw new IllegalArgumentException("Invalid car model ident - exactly one id must be not null");
		}

		if (aCarModelIdent.getCarModelId() != null) {
			BCcCarModelEO carModelEO = getCarModel(aCarModelIdent.getCarModelId(), LockMode.NONE);
			return carModelEO;
		}
		else if (aCarModelIdent.getCarModelTransactionId() != null) {
			BCcCarModelTransactionEO carModelEO = getCarModelTransaction(aCarModelIdent.getCarModelTransactionId(), LockMode.NONE);
			return carModelEO;
		}
		else {
			throw new IllegalArgumentException("Invalid car model ident");
		}
	}

	@Override
	public BCcCarModelEO findLastCarModelByName(BCcDataId aMarketMandantId, String aCarModelName) {

		BCcgCarModelEOMetadata metadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		query.where(metadata.carModelName.eq(aCarModelName));

		List<BCcCarModelEO> list = findAll(query);

		BCcCarModelEO carModelEO = list.stream().max(Comparator.comparing(BCcCarModelEO::getYear)).orElse(null);
		return carModelEO;
	}

	@Override
	public BCcCarModelEO findCarModelByCode(BCcDataId aMarketMandantId, String aCarModelCode) {

		BCcgCarModelEOMetadata metadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);

		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		query.where(metadata.carModelCode.eq(aCarModelCode));

		BCcCarModelEO carModelEO = findUniqueByQuery(query, false);

		return carModelEO;
	}

	@Override
	public BCcCarModelEO findCarModelByName(
			BCcDataId aMarketMandantId,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelName) {

		BCcgCarModelEOMetadata metadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(metadata);

		appendCarModelConditions(query, metadata, aMarketMandantId, aYear, aCarModelType, aCarModelName, true);

		BCcCarModelEO carModelEO = findUniqueByQuery(query, false);
		return carModelEO;
	}

	@Override
	public BCcCarModelEO insertCarModel(BCcCarModelEO aCarModelEO) {
		BCcCarModelEO carModelEO = insertData(aCarModelEO, true);
		return carModelEO;
	}

	@Override
	public void deleteCarModel(BCcCarModelEO aCarModelEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				Collections.singletonList(
						BCcgProtocolAuthorizationCarModelEOMetadata.protocolAuthorizationCarModel),
				Collections.singletonList(
						BCcgProtocolAuthorizationCarModelEOMetadata.protocolAuthorizationCarModel.carModel.carModelId),
				aCarModelEO.getCarModelId(),
				getQueryDslTemplate(),
				getHibernateTemplate());

		deleteData(aCarModelEO);
	}

	@Override
	public BCcCarModelAttributeEO insertCarModelAttribute(BCcCarModelAttributeEO aCarModelAttributeEO) {
		BCcCarModelAttributeEO carModelAttributeEO = insertData(aCarModelAttributeEO, true);

		BCiCarModelEO carModelEO = aCarModelAttributeEO.getEffectiveCarModel();
		carModelEO.getCarModelAttributeCollection().add(carModelAttributeEO);

		return carModelAttributeEO;
	}

	@Override
	public void deleteCarModelAttribute(BCcCarModelAttributeEO aCarModelAttributeEO) {

		BCiCarModelEO carModelEO = aCarModelAttributeEO.getEffectiveCarModel();
		carModelEO.getCarModelAttributeCollection().remove(aCarModelAttributeEO);

		deleteData(aCarModelAttributeEO);
	}

	@Override
	public boolean resolveIsCarModelReferenced(BCcDataId aCarModelId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel,
						BCcgCarModelSetItemEOMetadata.carModelSetItem)),
				new ArrayList<>(Arrays.asList(
						BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel.carModel.carModelId,
						BCcgCarModelSetItemEOMetadata.carModelSetItem.carModel.carModelId)),
				aCarModelId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public boolean resolveIsCarModelUsed(BCcDataId aCarModelId) {

		boolean isUsed = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				Collections.singletonList(BCcgCarModelSetItemEOMetadata.carModelSetItem),
				Collections.singletonList(BCcgCarModelSetItemEOMetadata.carModelSetItem.carModel.carModelId),
				aCarModelId,
				getQueryDslTemplate());

		return isUsed;
	}

	/**
	 * Finds car model number sequence for the market mandant. This one method is used for generating carModelCode and carModelSetCode.
	 *
	 * @param aMarketMandantId Identifier of the market mandant
	 * @param aYear year
	 * @return car model number sequence
	 */
	@Override
	public BCcCarModelNumberSequenceEO findOrCreateCarModelNumberSequence(
			BCcDataId aMarketMandantId,
			BCnCarModelType aCarModelType,
			Integer aYear) {

		BCcCarModelNumberSequenceEO resultEO = findOrCreateNumberSequence(
				BCcgCarModelNumberSequenceEOMetadata.carModelNumberSequence,
				(HibernateQuery<BCcCarModelNumberSequenceEO> aQuery, BCcgCarModelNumberSequenceEOMetadata aMetadata) -> {
					aQuery.where(aMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
					aQuery.where(aMetadata.carModelType.eq(aCarModelType));
					aQuery.where(aMetadata.year.eq(aYear));
				},
				() -> {
					Integer initialCarModelNumber = 1;
					BCcMarketMandantEO marketMandantEO = resolveData(BCcMarketMandantEO.class, aMarketMandantId, LockMode.NONE);

					BCcCarModelNumberSequenceEO carModelNumberSequenceEO = new BCcCarModelNumberSequenceEO();
					carModelNumberSequenceEO.setMarketMandant(marketMandantEO);
					carModelNumberSequenceEO.setCarModelType(aCarModelType);
					carModelNumberSequenceEO.setYear(aYear);
					carModelNumberSequenceEO.setNextCarModelNumber(initialCarModelNumber);
					carModelNumberSequenceEO.setNextCarModelSetNumber(initialCarModelNumber);
					carModelNumberSequenceEO = insertData(carModelNumberSequenceEO, true);

					return carModelNumberSequenceEO;
				});

		return resultEO;
	}

	@Override
	public List<BCcCarModelNumberSequenceEO> getCarModelNumberSequenceList(
			BCcDataId aMarketMandantId,
			BCnCarModelType... aCarModelTypes) {

		BCcgCarModelNumberSequenceEOMetadata metadata = BCcgCarModelNumberSequenceEOMetadata.carModelNumberSequence;
		HibernateQuery<BCcCarModelNumberSequenceEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aCarModelTypes != null && aCarModelTypes.length > 0) {
			query.where(metadata.carModelType.in(aCarModelTypes));
		}

		List<BCcCarModelNumberSequenceEO> carModelNumberSequenceList = findAll(query);
		return carModelNumberSequenceList;
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(Collection<BCcDataId> aCarModelIdCollection) {

		BCcgCarModelEOMetadata metadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aCarModelIdCollection != null && !aCarModelIdCollection.isEmpty()) {
			query.where(metadata.carModelId.in(aCarModelIdCollection));
		}

		List<BCcCarModelEO> carModelList = findAll(query);
		return carModelList;
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(
			BCcDataId aMarketMandantId,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelName) {

		BCcgCarModelEOMetadata metadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(metadata);

		appendCarModelConditions(query, metadata, aMarketMandantId, aYear, aCarModelType, aCarModelName, false);

		return findAll(query);
	}

	private void appendCarModelConditions(
			HibernateQuery<BCcCarModelEO> aQuery,
			BCcgCarModelEOMetadata aMetadata,
			BCcDataId aMarketMandantId,
			Integer aYear,
			BCnCarModelType aCarModelType,
			String aCarModelName,
			boolean aMandatoryAttributes) {

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			aQuery.innerJoin(aMetadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(aQuery, marketMandantMetadata, aMarketMandantId, null, null);
		}
		else if (aMandatoryAttributes) {
			throw new IllegalArgumentException("The marketMandantId hasn't been specified!");
		}

		if (aYear != null) {
			aQuery.where(aMetadata.year.eq(aYear));
		}
		else if (aMandatoryAttributes) {
			throw new IllegalArgumentException("The year hasn't been specified!");
		}

		if (aCarModelType != null) {
			aQuery.where(aMetadata.carModelType.eq(aCarModelType));
		}
		else if (aMandatoryAttributes) {
			throw new IllegalArgumentException("The carModelType hasn't been specified!");
		}

		if (aCarModelName != null) {
			aQuery.where(aMetadata.carModelName.eq(aCarModelName));
		}
		else if (aMandatoryAttributes) {
			throw new IllegalArgumentException("The carModelName hasn't been specified!");
		}

	}

	@Override
	public List<BCcCarModelEO> getCarModelList(
			BCcDataId aMarketMandantId,
			Collection<BCnDataOriginType> aOriginTypeCollection,
			Integer aYear,
			Collection<BCnCarModelType> aCarModelTypeCollection,
			String aCarModelVersionCodePrefix,
			String aCarUtilizationCode,
			Map<BCnCarModelAttributeType, String> aCarModelAttributeMap,
			Collection<BCcDataId> aExcludedCarModelIdCollection,
			String aSearchPattern) {

		BCcgCarModelEOMetadata carModelMetadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(carModelMetadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(carModelMetadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		if (aOriginTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(carModelMetadata.originType, aOriginTypeCollection, false));
		}

		if (aYear != null) {
			query.where(carModelMetadata.year.eq(aYear));
		}

		if (aCarModelTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(carModelMetadata.carModelType, aCarModelTypeCollection, false));
		}

		if (StringUtils.isNotEmpty(aCarModelVersionCodePrefix)) {
			query.where(carModelMetadata.carModelVersionCode.startsWithIgnoreCase(aCarModelVersionCodePrefix));
		}

		if (aCarUtilizationCode != null) {
			BCcgCarModelAttributeEOMetadata carModelAttributeMetadata = BCcgCarModelAttributeEOMetadata.carModelAttribute;
			HibernateQuery<BCcCarModelAttributeEO> subQuery = createDetachedQueryFrom(carModelAttributeMetadata);

			subQuery.where(carModelAttributeMetadata.carModel.eq(carModelMetadata))
					.where(carModelAttributeMetadata.attributeType.eq(BCnCarModelAttributeType.UTILIZATION))
					.where(carModelAttributeMetadata.value.eq(aCarUtilizationCode));
			query.where(subQuery.exists());
		}

		if (aCarModelAttributeMap != null) {
			BCsCarModelDaoUtils.appendCarModelAttributeValueConditions(query, carModelMetadata, aCarModelAttributeMap);
		}

		if (aExcludedCarModelIdCollection != null && !aExcludedCarModelIdCollection.isEmpty()) {
			query.where(carModelMetadata.carModelId.notIn(aExcludedCarModelIdCollection));
		}

		if (StringUtils.isNotEmpty(aSearchPattern)) {
			query.where(carModelMetadata.carModelName.containsIgnoreCase(aSearchPattern)
					.or(carModelMetadata.carModelCode.startsWithIgnoreCase(aSearchPattern)));
		}

		List<BCcCarModelEO> list = findAll(query);

		return list;
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(
			BCcDataId aMarketMandantId,
			BCnCarModelType... aCarModelTypes) {

		HibernateQuery<BCcCarModelEO> query = createCarModelQuery(aMarketMandantId, aCarModelTypes);
		List<BCcCarModelEO> carModelList = findAll(query);
		return carModelList;
	}

	@Override
	public long getCarModelCount(
			BCcDataId aMarketMandantId,
			BCnCarModelType... aCarModelTypes) {

		HibernateQuery<BCcCarModelEO> query = createCarModelQuery(aMarketMandantId, aCarModelTypes);
		long count = getCount(query);
		return count;
	}

	private HibernateQuery<BCcCarModelEO> createCarModelQuery(
			BCcDataId aMarketMandantId,
			BCnCarModelType... aCarModelTypes) {
		BCcgCarModelEOMetadata metadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		if (aCarModelTypes != null && aCarModelTypes.length > 0) {
			query.where(metadata.carModelType.in(aCarModelTypes));
		}

		return query;
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(BCcDataId aCarModelSetId, Collection<String> aCarModelVersionCodeCollection) {

		BCcgCarModelEOMetadata metadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aCarModelSetId != null) {

			BCcgCarModelSetItemEOMetadata carModelSetItemMetadata = BCcgCarModelSetItemEOMetadata.carModelSetItem;
			query.innerJoin(metadata.carModelSetItemCollection, carModelSetItemMetadata);
			query.where(carModelSetItemMetadata.carModelSetItemId.eq(aCarModelSetId));
		}

		if (aCarModelVersionCodeCollection != null) {
			query.where(metadata.carModelVersionCode.in(aCarModelVersionCodeCollection, false));
		}

		List<BCcCarModelEO> carModelList = findAll(query);
		return carModelList;
	}

	@Override
	public List<BCcCarModelEO> getCarModelList(
			BCcDataId aExternalCarModelVersionId,
			BCcDataId aExternalSystemId,
			Boolean aExternalSystemLogExist,
			Boolean aIsExportRequired) {

		BCcgCarModelEOMetadata metadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(metadata);

		appendCarModelVersionAttributeConditions(query, metadata, aExternalCarModelVersionId);

		if (aExternalSystemId != null || aExternalSystemLogExist != null || aIsExportRequired != null) {
			BCcgExternalCarModelEOMetadata externalCarModelMetadata = BCcgExternalCarModelEOMetadata.externalCarModel;
			HibernateQuery<BCcExternalCarModelEO> subQuery = createDetachedQueryFrom(externalCarModelMetadata);

			if (aExternalSystemId != null) {
				subQuery.where(externalCarModelMetadata.externalSystem.externalSystemId.eq(aExternalSystemId));
			}
			if (aExternalSystemLogExist != null) {
				if (aExternalSystemLogExist) {
					subQuery.where(externalCarModelMetadata.lastExternalExportLog.isNotNull());
				}
				else {
					subQuery.where(externalCarModelMetadata.lastExternalExportLog.isNull());
				}
			}
			if (aIsExportRequired != null) {
				subQuery.where(externalCarModelMetadata.isExportRequired.eq(aIsExportRequired));
			}

			subQuery.where(externalCarModelMetadata.carModel.eq(metadata));
			query.where(subQuery.exists());
		}

		List<BCcCarModelEO> carModelList = findAll(query);
		return carModelList;
	}

	@Override
	public List<BCcDataId> getCarModelIdList(BCcDataId aExternalCarModelVersionId, BCcDataId aCarModelSetId) {

		BCcgCarModelEOMetadata metadata = BCcgCarModelEOMetadata.carModel;
		HibernateQuery<BCcCarModelEO> query = createDetachedQueryFrom(metadata);

		appendExternalCarModelVersionConditions(query, metadata.carModelId, aExternalCarModelVersionId);

		if (aCarModelSetId != null) {
			BCcgCarModelSetItemEOMetadata carModelSetItemMetadata = BCcgCarModelSetItemEOMetadata.carModelSetItem;
			HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(carModelSetItemMetadata);

			subQuery.where(carModelSetItemMetadata.carModelSet.carModelSetId.eq(aCarModelSetId));
			subQuery.where(carModelSetItemMetadata.carModel.eq(metadata));

			query.where(subQuery.exists());
		}

		List<BCcDataId> list = findAll(query.select(metadata.carModelId));
		return list;
	}

	private void appendExternalCarModelVersionConditions(
			HibernateQuery<?> aQuery,
			BCcgDataIdMetadata aCarModelIdMetadata,
			BCcDataId aExternalCarModelVersionId) {

		if (aExternalCarModelVersionId == null) {
			return;
		}

		BCcgCarModelVersionEOMetadata carModelVersionMetadata = new BCcgCarModelVersionEOMetadata("cmvsq");
		HibernateQuery<Object> carModelVersionSubQuery = createDetachedQueryFrom(carModelVersionMetadata);

		carModelVersionSubQuery.where(carModelVersionMetadata.carModel.carModelId.eq(aCarModelIdMetadata));
		carModelVersionSubQuery.where(carModelVersionMetadata.externalCarModelVersion.externalCarModelVersionId.eq(aExternalCarModelVersionId));

		BCcgCarModelEOMetadata carModelMetadata = new BCcgCarModelEOMetadata("cmsq");
		HibernateQuery<Object> carModelSubQuery = createDetachedQueryFrom(carModelMetadata);
		carModelSubQuery.where(carModelMetadata.carModelId.eq(aCarModelIdMetadata));

		appendCarModelVersionAttributeConditions(carModelSubQuery, carModelMetadata, aExternalCarModelVersionId);

		aQuery.where(carModelVersionSubQuery.exists().or(carModelSubQuery.exists()));
	}

	private void appendCarModelVersionAttributeConditions(
			HibernateQuery<?> aQuery,
			BCcgCarModelEOMetadata aCarModelMetadata,
			BCcDataId aExternalCarModelVersionId) {

		if (aExternalCarModelVersionId == null) {
			return;
		}

		BCcExternalCarModelVersionEO externalCarModelVersionEO = getExternalCarModelVersion(aExternalCarModelVersionId, LockMode.NONE);
		aQuery.where(aCarModelMetadata.marketMandant.marketMandantId.eq(externalCarModelVersionEO.getMarketMandantId()));

		BCsCarModelDaoUtils.appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.CAR_LINE,
				aCarModelMetadata,
				externalCarModelVersionEO.getCarLineCode(),
				"cl");
		BCsCarModelDaoUtils.appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.BODY,
				aCarModelMetadata,
				externalCarModelVersionEO.getCarBodyCode(),
				"b");
		BCsCarModelDaoUtils.appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.DESIGN,
				aCarModelMetadata,
				externalCarModelVersionEO.getCarDesignCode(),
				"d");
		BCsCarModelDaoUtils.appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.ENGINE,
				aCarModelMetadata,
				externalCarModelVersionEO.getCarEngineCode(),
				"e");
		BCsCarModelDaoUtils.appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.GEAR_BOX,
				aCarModelMetadata,
				externalCarModelVersionEO.getCarGearBoxCode(),
				"gb");
		BCsCarModelDaoUtils.appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.COUNTRY,
				aCarModelMetadata,
				externalCarModelVersionEO.getCarCountryCode(),
				"c");
		BCsCarModelDaoUtils.appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.CUSTOMER_SEGMENT,
				aCarModelMetadata,
				externalCarModelVersionEO.getCarCustomerSegmentCode(),
				"cs");
		BCsCarModelDaoUtils.appendCarModelYearAttributeValueCondition(
				aQuery,
				aCarModelMetadata,
				externalCarModelVersionEO.getCarModelYearCode(),
				externalCarModelVersionEO.getCarModelYearVersionCode(),
				"my");
		BCsCarModelDaoUtils.appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.FUEL,
				aCarModelMetadata,
				externalCarModelVersionEO.getCarFuelCode(),
				"f");
		BCsCarModelDaoUtils.appendCarModelAttributeValueCondition(
				aQuery,
				BCnCarModelAttributeType.UTILIZATION,
				aCarModelMetadata,
				externalCarModelVersionEO.getCarUtilizationCode(),
				"u");
	}

	@Override
	public List<BCiCarModelFlatItemOTO> getCarModelItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnCarModelDefinitionType aCarModelDefinitionType, BCiDataFilterITO<?> aDataFilter) {

		BCcCarModelForGridQueryBuilder queryBuilder = createCarModelForGridQueryBuilder(aMarketMandantCondition, aCarModelDefinitionType);
		HibernateQuery<BCiCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCarModelFlatItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getCarModelItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCarModelForGridQueryBuilder queryBuilder = createCarModelForGridQueryBuilder(aMarketMandantCondition, aCarModelDefinitionType);
		HibernateQuery<BCiCarModelFlatItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcCarModelForGridQueryBuilder createCarModelForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCnCarModelDefinitionType aCarModelDefinitionType) {
		return new BCcCarModelForGridQueryBuilder(aMarketMandantCondition, aCarModelDefinitionType);
	}

	@Override
	public BCcCalculatedCarModelAttributeConditionsEO insertCalculatedCarModelAttributeConditions(BCcCalculatedCarModelAttributeConditionsEO aCalculatedCarModelAttributeConditionsEO) {
		BCcCalculatedCarModelAttributeConditionsEO calculatedCarModelAttributeConditionsEO = insertData(
				aCalculatedCarModelAttributeConditionsEO,
				true);

		BCcCarModelEO carModelEO = aCalculatedCarModelAttributeConditionsEO.getCarModel();
		carModelEO.setCalculatedCarModelAttributeConditions(calculatedCarModelAttributeConditionsEO);

		return calculatedCarModelAttributeConditionsEO;
	}

	@Override
	public void deleteCalculatedCarModelAttributeConditions(BCcCalculatedCarModelAttributeConditionsEO aCalculatedCarModelAttributeConditionsEO) {

		BCcCarModelEO carModelEO = aCalculatedCarModelAttributeConditionsEO.getCarModel();
		carModelEO.setCalculatedCarModelAttributeConditions(null);

		deleteData(aCalculatedCarModelAttributeConditionsEO);
	}

	@Override
	public BCcCarModelHistoryEO insertCarModelHistory(BCcCarModelHistoryEO aCarModelHistoryEO) {
		BCcCarModelHistoryEO carModelHistoryEO = insertData(aCarModelHistoryEO, true);
		carModelHistoryEO.getCarModel().getCarModelHistoryCollection().add(aCarModelHistoryEO);
		return carModelHistoryEO;
	}

	@Override
	public List<BCiCarModelHistoryItemOTO> getCarModelHistoryItemList(BCcDataId aCarModelId, BCiDataFilterITO<?> aDataFilter) {
		BCcCarModelHistoryForGridQueryBuilder queryBuilder = createCarModelHistoryForGridQueryBuilder(aCarModelId);
		HibernateQuery<BCiCarModelHistoryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCarModelHistoryItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getCarModelHistoryItemCount(BCcDataId aCarModelId, BCiDataFilterITO<?> aDataFilter) {
		BCcCarModelHistoryForGridQueryBuilder queryBuilder = createCarModelHistoryForGridQueryBuilder(aCarModelId);
		HibernateQuery<BCiCarModelHistoryItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcCarModelHistoryForGridQueryBuilder createCarModelHistoryForGridQueryBuilder(BCcDataId aCarModelId) {
		return new BCcCarModelHistoryForGridQueryBuilder(aCarModelId);
	}

	@Override
	public BCcCarModelAttributeHistoryEO insertCarModelAttributeHistory(BCcCarModelAttributeHistoryEO aCarModelAttributeHistoryEO) {
		BCcCarModelAttributeHistoryEO carModelAttributeHistoryEO = insertData(aCarModelAttributeHistoryEO, true);
		carModelAttributeHistoryEO.getCarModelHistory().getCarModelAttributeHistoryCollection().add(carModelAttributeHistoryEO);
		return carModelAttributeHistoryEO;
	}

	@Override
	public BCcExternalCarModelEO getExternalCarModel(BCcDataId aExternalCarModelId, LockMode aLockMode) {
		BCcExternalCarModelEO externalCarModelEO = resolveData(
				BCcExternalCarModelEO.class,
				aExternalCarModelId,
				aLockMode);
		return externalCarModelEO;
	}

	@Override
	public BCcExternalCarModelEO insertExternalCarModel(BCcExternalCarModelEO aExternalCarModelEO) {
		BCcExternalCarModelEO externalCarModelEO = insertData(aExternalCarModelEO, true);
		externalCarModelEO.getCarModel().getExternalCarModelCollection().add(externalCarModelEO);
		return externalCarModelEO;
	}

	@Override
	public List<BCcDataId> getExternalCarModelIdList(
			BCcDataId aMarketMandantId,
			String aExternalSystemCode,
			BCnExternalCarModelType aExternalCarModelType,
			Boolean aIsExportRequired,
			BCcDataId aLastExternalSystemLogId) {

		BCcgExternalCarModelEOMetadata metadata = BCcgExternalCarModelEOMetadata.externalCarModel;
		HibernateQuery<BCcExternalCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.carModel.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aExternalSystemCode != null) {
			query.where(metadata.externalSystem.externalSystemCode.eq(aExternalSystemCode));
		}
		if (aExternalCarModelType != null) {
			query.where(metadata.externalCarModelType.eq(aExternalCarModelType));
		}
		if (aIsExportRequired != null) {
			query.where(metadata.isExportRequired.eq(aIsExportRequired));
		}
		if (aLastExternalSystemLogId != null) {
			query.where(metadata.lastExternalExportLog.externalSystemLog.externalSystemLogId.eq(aLastExternalSystemLogId));
		}

		List<BCcDataId> result = findAll(query.select(metadata.externalCarModelId));
		return result;
	}

	@Override
	public BCcExternalCarModelLogEO insertExternalCarModelLog(BCcExternalCarModelLogEO aExternalCarModelLogEO) {
		BCcExternalCarModelLogEO externalCarModelLogEO = insertData(aExternalCarModelLogEO, true);
		externalCarModelLogEO.getExternalCarModel().getExternalLogCollection().add(externalCarModelLogEO);

		return externalCarModelLogEO;
	}

	@Override
	public void deleteExternalCarModelLog(BCcExternalCarModelLogEO aExternalCarModelLogEO) {
		BCsCommonDaoUtils.releaseExternalSystemExportLog(
				aExternalCarModelLogEO.getExternalCarModel(),
				aExternalCarModelLogEO);
		deleteData(aExternalCarModelLogEO);
	}

	/* Car model set */

	@Override
	public BCcCarModelSetEO getCarModelSet(BCcDataId aCarModelSetId, LockMode aLockMode) {
		BCcCarModelSetEO carModelSetEO = resolveData(BCcCarModelSetEO.class, aCarModelSetId, aLockMode);
		return carModelSetEO;
	}

	@Override
	public BCcCarModelSetEO findCarModelSet(BCcDataId aMarketMandantId, String aCarModelSetCode) {

		BCcgCarModelSetEOMetadata metadata = BCcgCarModelSetEOMetadata.carModelSet;
		HibernateQuery<BCcCarModelSetEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		query.where(metadata.carModelSetCode.eq(aCarModelSetCode));

		BCcCarModelSetEO carModelSetEO = findUniqueByQuery(query, false);
		return carModelSetEO;
	}

	@Override
	public BCcCarModelSetEO findCarModelSetByAvailableForDealers(BCcDataId aMarketMandantId) {
		BCcgCarModelSetEOMetadata metadata = BCcgCarModelSetEOMetadata.carModelSet;
		HibernateQuery<BCcCarModelSetEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		query.where(metadata.isAvailableForDealers.isTrue());

		BCcCarModelSetEO carModelSetEO = findUniqueByQuery(query, false);
		return carModelSetEO;
	}

	@Override
	public BCcCarModelSetEO findCarModelSetByName(BCcDataId aMarketMandantId, Integer aYear, String aCarModelSetName) {
		BCcgCarModelSetEOMetadata metadata = BCcgCarModelSetEOMetadata.carModelSet;
		HibernateQuery<BCcCarModelSetEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carModelSetName.eq(aCarModelSetName));
		query.where(metadata.year.eq(aYear));

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		BCcCarModelSetEO carModelSetEO = findUniqueByQuery(query, false);
		return carModelSetEO;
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
	public boolean resolveIsCarModelSetReferenced(BCcDataId aCarModelSetId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				Collections.singletonList(BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition),
				Collections.singletonList(BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition.carModelSet.carModelSetId),
				aCarModelSetId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public boolean resolveIsCarModelSetUsed(BCcDataId aCarModelSetId) {

		boolean isUsed = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				Collections.singletonList(BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition),
				Collections.singletonList(BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition.carModelSet.carModelSetId),
				aCarModelSetId,
				getQueryDslTemplate());

		return isUsed;
	}

	@Override
	public List<BCiCarModelSetItemOTO> getCarModelSetItemList(
			BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {

		BCcCarModelSetForGridQueryBuilder queryBuilder = createCarModelSetForGridQueryBuilder(aMarketMandantCondition);
		HibernateQuery<BCiCarModelSetItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCarModelSetItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getCarModelSetItemCount(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {

		BCcCarModelSetForGridQueryBuilder queryBuilder = createCarModelSetForGridQueryBuilder(aMarketMandantCondition);
		HibernateQuery<BCiCarModelSetItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcCarModelSetForGridQueryBuilder createCarModelSetForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		return new BCcCarModelSetForGridQueryBuilder(aMarketMandantCondition);
	}

	@Override
	public List<BCcCarModelSetEO> getCarModelSetList(
			BCcDataId aMarketMandantId,
			Set<BCnDataOriginType> aOriginTypeCollection, Integer aYear,
			BCnCarModelType... aCarModelSetTypes) {

		HibernateQuery<BCcCarModelSetEO> query = createCarModelSetQuery(
				aMarketMandantId,
				aOriginTypeCollection,
				aYear,
				aCarModelSetTypes);

		List<BCcCarModelSetEO> list = findAll(query);
		return list;
	}

	@Override
	public long getCarModelSetCount(
			BCcDataId aMarketMandantId,
			Set<BCnDataOriginType> aOriginTypeCollection, Integer aYear,
			BCnCarModelType... aCarModelSetTypes) {

		HibernateQuery<BCcCarModelSetEO> query = createCarModelSetQuery(
				aMarketMandantId,
				aOriginTypeCollection,
				aYear,
				aCarModelSetTypes);

		long count = getCount(query);
		return count;
	}

	private HibernateQuery<BCcCarModelSetEO> createCarModelSetQuery(
			BCcDataId aMarketMandantId,
			Set<BCnDataOriginType> aOriginTypeCollection, Integer aYear,
			BCnCarModelType... aCarModelSetTypes) {

		BCcgCarModelSetEOMetadata metadata = BCcgCarModelSetEOMetadata.carModelSet;
		HibernateQuery<BCcCarModelSetEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		if (aOriginTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.originType, aOriginTypeCollection, false));
		}

		if (aYear != null) {
			query.where(metadata.year.eq(aYear));
		}

		if (aCarModelSetTypes != null && aCarModelSetTypes.length > 0) {
			query.where(metadata.carModelSetType.in(aCarModelSetTypes));
		}

		return query;
	}

	@Override
	public List<Integer> getCarModelSetYearList(
			BCcDataId aMarketMandantId, BCnCarModelType aCarModelSetType, BCnProtocolState aProtocolState) {

		BCcgCarModelSetEOMetadata metadata = BCcgCarModelSetEOMetadata.carModelSet;
		HibernateQuery<BCcCarModelSetEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		if (aCarModelSetType != null) {
			query.where(metadata.carModelSetType.eq(aCarModelSetType));
		}

		if (aProtocolState != null) {

			BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
			HibernateQuery<BCcProtocolEO> protocolQuery = createDetachedQueryFrom(protocolMetadata);

			BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
			protocolQuery.innerJoin(protocolMetadata.protocolBaseCondition, protocolBaseConditionMetadata);

			protocolQuery.where(protocolMetadata.protocolState.eq(aProtocolState));
			protocolQuery.where(metadata.carModelSetId.eq(protocolBaseConditionMetadata.carModelSet.carModelSetId));

			query.where(protocolQuery.exists());
		}

		query.select(metadata.year).distinct();

		List<Integer> result = findAll(query.select(metadata.year).distinct());

		return result;
	}

	@Override
	public BCcCarModelSetItemEO insertCarModelSetItem(BCcCarModelSetItemEO aCarModelSetItemEO) {

		BCcCarModelSetEO carModelSetEO = aCarModelSetItemEO.getCarModelSet();
		BCcCarModelEO carModelEO = aCarModelSetItemEO.getCarModel();

		BCcCarModelSetItemEO carModelSetItemEO = insertData(aCarModelSetItemEO, true);

		carModelSetEO.getCarModelSetItemCollection().add(aCarModelSetItemEO);
		carModelEO.getCarModelSetItemCollection().add(aCarModelSetItemEO);

		return carModelSetItemEO;
	}

	@Override
	public void deleteCarModelSetItem(BCcCarModelSetItemEO aCarModelSetItemEO) {
		BCcCarModelSetEO carModelSetEO = aCarModelSetItemEO.getCarModelSet();
		BCcCarModelEO carModelEO = aCarModelSetItemEO.getCarModel();

		carModelSetEO.getCarModelSetItemCollection().remove(aCarModelSetItemEO);
		carModelEO.getCarModelSetItemCollection().remove(aCarModelSetItemEO);

		deleteData(aCarModelSetItemEO);
	}

	@Override
	public BCcCarModelTransactionEO getCarModelTransaction(
			BCcDataId aCarModelTransactionId, LockMode aLockMode) {
		BCcCarModelTransactionEO carModelTransactionEO = resolveData(BCcCarModelTransactionEO.class, aCarModelTransactionId, aLockMode);
		return carModelTransactionEO;
	}

	@Override
	public BCcCarModelTransactionEO insertCarModelTransaction(BCcCarModelTransactionEO aCarModelTransactionEO) {

		BCcCarModelTransactionEO carModelTransactionEO = insertData(aCarModelTransactionEO, true);

		return carModelTransactionEO;
	}

	@Override
	public void deleteCarModelTransaction(BCcCarModelTransactionEO aCarModelTransactionEO) {
		deleteData(aCarModelTransactionEO);
	}

	@Override
	public List<BCcCarModelTransactionEO> getCarModelTransactionList(BCcDataId aCarModelId) {

		BCcgCarModelTransactionEOMetadata metadata = BCcgCarModelTransactionEOMetadata.carModelTransaction;

		HibernateQuery<BCcCarModelTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aCarModelId != null) {
			query.where(metadata.carModel.carModelId.eq(aCarModelId));
		}

		List<BCcCarModelTransactionEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcCarModelVersionEO getCarModelVersion(BCcDataId aCarModelVersionId, LockMode aLockMode) {
		BCcCarModelVersionEO carModelVersionEO = resolveData(BCcCarModelVersionEO.class, aCarModelVersionId, aLockMode);
		return carModelVersionEO;
	}

	@Override
	public List<BCcCarModelVersionEO> getCarModelVersionList(BCcDataId aExternalCarModelVersionId) {

		BCcgCarModelVersionEOMetadata metadata = BCcgCarModelVersionEOMetadata.carModelVersion;
		HibernateQuery<BCcCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarModelVersion.externalCarModelVersionId.eq(aExternalCarModelVersionId));

		List<BCcCarModelVersionEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public List<BCcCarModelVersionEO> getCarModelVersionList(
			BCcDataId aMarketMandantId,
			Collection<BCnProtocolState> aProtocolStateList,
			BCcDateRange aProtocolValidSinceDateRange,
			BCcDateRange aProtocolValidUntilDateRange,
			Boolean aIsDeleted,
			BCcDataId aLastCarModelVersionEO,
			int aRecordCount) {

		BCcgCarModelVersionEOMetadata metadata = BCcgCarModelVersionEOMetadata.carModelVersion;
		HibernateQuery<BCcCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aProtocolStateList != null || aProtocolValidSinceDateRange != null
				|| aProtocolValidUntilDateRange != null || aIsDeleted != null) {

			BCcgProtocolCarModelEOMetadata protocolCarModelMetadata = BCcgProtocolCarModelEOMetadata.protocolCarModel;
			HibernateQuery<BCcProtocolCarModelEO> protocolCarModelSubQuery = createDetachedQueryFrom(protocolCarModelMetadata);

			protocolCarModelSubQuery.where(protocolCarModelMetadata.protocolBaseConditionCarModel.carModel.eq(metadata.carModel));

			if (aMarketMandantId != null) {
				BCcgProtocolEOMetadata protocolMetadata = BCcgProtocolEOMetadata.protocol;
				BCcgProtocolBaseConditionEOMetadata protocolBaseConditionMetadata = BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition;
				BCcgProtocolTypeEOMetadata protocolTypeMetadata = BCcgProtocolTypeEOMetadata.protocolType;
				BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;

				protocolCarModelSubQuery.leftJoin(protocolCarModelMetadata.protocol, protocolMetadata);
				protocolCarModelSubQuery.leftJoin(protocolMetadata.protocolBaseCondition, protocolBaseConditionMetadata);
				protocolCarModelSubQuery.leftJoin(protocolBaseConditionMetadata.protocolType, protocolTypeMetadata);
				protocolCarModelSubQuery.leftJoin(protocolTypeMetadata.marketMandant, marketMandantMetadata);

				protocolCarModelSubQuery.where(marketMandantMetadata.marketMandantId.eq(aMarketMandantId));
			}

			if (aProtocolStateList != null) {
				protocolCarModelSubQuery.where(protocolCarModelMetadata.protocol.protocolState.in(aProtocolStateList));
			}

			if (aProtocolValidSinceDateRange != null) {
				protocolCarModelSubQuery.where(protocolCarModelMetadata.protocol.validSince.between(aProtocolValidSinceDateRange));
			}

			if (aProtocolValidUntilDateRange != null) {
				protocolCarModelSubQuery.where(protocolCarModelMetadata.protocol.validUntil.between(aProtocolValidUntilDateRange));
			}

			if (aIsDeleted != null) {
				protocolCarModelSubQuery.where(protocolCarModelMetadata.isDeleted.eq(aIsDeleted));
			}

			query.where(protocolCarModelSubQuery.exists());

		}

		if (aLastCarModelVersionEO != null) {
			query.where(metadata.carModelVersionId.gt(aLastCarModelVersionEO));
		}

		query.orderBy(metadata.carModelVersionId.asc());

		List<BCcCarModelVersionEO> resultList = findAll(query, null, aRecordCount);
		return resultList;
	}

	@Override
	public BCcCarModelVersionEO findCarModelVersion(
			BCcDataId aCarModelId,
			BCcDataId aExternalCarModelVersionId) {

		BCcgCarModelVersionEOMetadata metadata = BCcgCarModelVersionEOMetadata.carModelVersion;
		HibernateQuery<BCcCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carModel.carModelId.eq(aCarModelId));
		query.where(metadata.externalCarModelVersion.externalCarModelVersionId.eq(aExternalCarModelVersionId));

		BCcCarModelVersionEO carModelVersionEO = findUniqueByQuery(query, false);
		return carModelVersionEO;
	}

	@Override
	public BCcCarModelVersionEO findCarModelVersionByProtocolBaseCondition(
			BCcDataId aProtocolBaseConditionId,
			BCcDataId aExternalCarModelVersionId) {

		BCcgCarModelVersionEOMetadata metadata = BCcgCarModelVersionEOMetadata.carModelVersion;
		HibernateQuery<BCcCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarModelVersion.externalCarModelVersionId.eq(aExternalCarModelVersionId));

		BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
		HibernateQuery<BCcProtocolBaseConditionCarModelEO> subQuery = createDetachedQueryFrom(protocolBaseConditionCarModelMetadata);

		subQuery.where(protocolBaseConditionCarModelMetadata.carModel.eq(metadata.carModel));
		subQuery.where(protocolBaseConditionCarModelMetadata.protocolBaseCondition.protocolBaseConditionId.eq(aProtocolBaseConditionId));

		query.where(subQuery.exists());

		BCcCarModelVersionEO carModelVersionEO = findUniqueByQuery(query, false);
		return carModelVersionEO;
	}

	@Override
	public BCcCarModelVersionEO insertCarModelVersion(BCcCarModelVersionEO aCarModelVersionEO) {
		BCcCarModelVersionEO carModelVersionEO = insertData(aCarModelVersionEO, true);

		BCiCarModelEO carModelEO = carModelVersionEO.getEffectiveCarModel();
		carModelEO.getCarModelVersionCollection().add(carModelVersionEO);
		return carModelVersionEO;
	}

	@Override
	public void deleteCarModelVersion(BCcCarModelVersionEO aCarModelVersionEO) {
		BCiCarModelEO carModelEO = aCarModelVersionEO.getEffectiveCarModel();
		carModelEO.getCarModelVersionCollection().remove(aCarModelVersionEO);

		deleteData(aCarModelVersionEO);
	}

	@Override
	public boolean resolveIsCarModelVersionReferenced(BCcDataId aCarModelVersionId) {
		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgProtocolCarModelVersionEOMetadata.protocolCarModelVersion,
						BCcgProtocolRequestCarModelVersionEOMetadata.protocolRequestCarModelVersion,
						BCcgProtocolCarModelVersionTransactionEOMetadata.protocolCarModelVersionTransaction,
						BCcgProtocolRequestCarModelVersionTransactionEOMetadata.protocolRequestCarModelVersionTransaction)),
				new ArrayList<>(Arrays.asList(
						BCcgProtocolCarModelVersionEOMetadata.protocolCarModelVersion.carModelVersion.carModelVersionId,
						BCcgProtocolRequestCarModelVersionEOMetadata.protocolRequestCarModelVersion.carModelVersion.carModelVersionId,
						BCcgProtocolCarModelVersionTransactionEOMetadata.protocolCarModelVersionTransaction.carModelVersion.carModelVersionId,
						BCcgProtocolRequestCarModelVersionTransactionEOMetadata.protocolRequestCarModelVersionTransaction.carModelVersion.carModelVersionId)),
				aCarModelVersionId,
				getQueryDslTemplate());
		return referenced;
	}

	@Override
	public List<BCiCarModelVersionItemOTO> getCarModelVersionItemList(BCcDataId aCarModelId, BCiDataFilterITO<?> aDataFilter) {
		BCcCarModelVersionForGridQueryBuilder queryBuilder = createCarModelVersionForGridQueryBuilder(aCarModelId);
		HibernateQuery<BCiCarModelVersionItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiCarModelVersionItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getCarModelVersionItemCount(BCcDataId aCarModelId, BCiDataFilterITO<?> aDataFilter) {
		BCcCarModelVersionForGridQueryBuilder queryBuilder = createCarModelVersionForGridQueryBuilder(aCarModelId);
		HibernateQuery<BCiCarModelVersionItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcCarModelVersionForGridQueryBuilder createCarModelVersionForGridQueryBuilder(BCcDataId aCarModelId) {
		BCcCarModelVersionForGridQueryBuilder queryBuilder = new BCcCarModelVersionForGridQueryBuilder(aCarModelId);
		return queryBuilder;
	}

	@Override
	public BCcCarModelOptionEO getCarModelOption(BCcDataId aCarModelOptionId, LockMode aLockMode) {
		BCcCarModelOptionEO carModelOptionEO = resolveData(
				BCcCarModelOptionEO.class,
				aCarModelOptionId,
				aLockMode);
		return carModelOptionEO;
	}

	@Override
	public BCcCarModelOptionEO findCarModelOption(BCcDataId aCarModelId, BCcDataId aExternalCarModelOptionId) {

		BCcgCarModelOptionEOMetadata metadata = BCcgCarModelOptionEOMetadata.carModelOption;
		HibernateQuery<BCcCarModelOptionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carModel.carModelId.eq(aCarModelId));
		query.where(metadata.externalCarModelOption.externalCarModelOptionId.eq(aExternalCarModelOptionId));

		BCcCarModelOptionEO carModelOptionEO = findUniqueByQuery(query, false);
		return carModelOptionEO;
	}

	@Override
	public BCcCarModelOptionEO insertCarModelOption(BCcCarModelOptionEO aCarModelOptionEO) {
		BCcCarModelOptionEO carModelOptionEO = insertData(aCarModelOptionEO, true);

		BCiCarModelEO carModelEO = aCarModelOptionEO.getEffectiveCarModel();
		carModelEO.getCarModelOptionCollection().add(carModelOptionEO);

		return carModelOptionEO;
	}

	@Override
	public void deleteCarModelOption(BCcCarModelOptionEO aCarModelOptionEO) {
		BCiCarModelEO effectiveCarModelEO = aCarModelOptionEO.getEffectiveCarModel();
		effectiveCarModelEO.getCarModelOptionCollection().remove(aCarModelOptionEO);

		deleteData(aCarModelOptionEO);
	}

	@Override
	public boolean resolveIsCarModelOptionReferenced(BCcDataId aCarModelOptionId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				new ArrayList<>(Arrays.asList(
						BCcgProtocolCarModelOptionEOMetadata.protocolCarModelOption,
						BCcgProtocolRequestCarModelOptionEOMetadata.protocolRequestCarModelOption,
						BCcgProtocolCarModelOptionTransactionEOMetadata.protocolCarModelOptionTransaction,
						BCcgProtocolRequestCarModelOptionTransactionEOMetadata.protocolRequestCarModelOptionTransaction)),
				new ArrayList<>(Arrays.asList(
						BCcgProtocolCarModelOptionEOMetadata.protocolCarModelOption.carModelOption.carModelOptionId,
						BCcgProtocolRequestCarModelOptionEOMetadata.protocolRequestCarModelOption.carModelOption.carModelOptionId,
						BCcgProtocolCarModelOptionTransactionEOMetadata.protocolCarModelOptionTransaction.carModelOption.carModelOptionId,
						BCcgProtocolRequestCarModelOptionTransactionEOMetadata.protocolRequestCarModelOptionTransaction.carModelOption.carModelOptionId)),
				aCarModelOptionId,
				getQueryDslTemplate());
		return referenced;
	}

	@Override
	public BCcExternalCarModelVersionEO findExternalCarModelVersion(BCcDataId aMarketMandantId, String aCarModelVersionCode) {

		BCcgExternalCarModelVersionEOMetadata metadata = BCcgExternalCarModelVersionEOMetadata.externalCarModelVersion;
		HibernateQuery<BCcExternalCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carModelVersionCode.eq(aCarModelVersionCode));

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		BCcExternalCarModelVersionEO externalCarModelVersionEO = findUniqueByQuery(query, false);

		return externalCarModelVersionEO;
	}

	@Override
	public BCcExternalCarModelVersionEO getExternalCarModelVersion(BCcDataId aExternalCarModelVersionId, LockMode aLockMode) {
		BCcExternalCarModelVersionEO externalCarModelVersionEO = resolveData(
				BCcExternalCarModelVersionEO.class,
				aExternalCarModelVersionId,
				aLockMode);
		return externalCarModelVersionEO;
	}

	@Override
	public BCcExternalCarModelVersionEO insertExternalCarModelVersion(BCcExternalCarModelVersionEO aExternalCarModelVersionEO) {
		BCcExternalCarModelVersionEO externalCarModelVersionEO = insertData(aExternalCarModelVersionEO, true);

		return externalCarModelVersionEO;
	}

	@Override
	public void deleteExternalCarModelVersion(BCcExternalCarModelVersionEO aExternalCarModelVersionEO) {

		List<BCcExternalCarModelVersionOptionEO> carModelVersionOptionList = getExternalCarModelVersionOptionList(
				null,
				aExternalCarModelVersionEO.getExternalCarModelVersionId(),
				null,
				null,
				null,
				null,
				null);

		for (BCcExternalCarModelVersionOptionEO externalCarModelVersionOptionEO : carModelVersionOptionList) {
			deleteExternalCarModelVersionOption(externalCarModelVersionOptionEO);
		}

		deleteData(aExternalCarModelVersionEO);
	}

	@Override
	public List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMarketMandantId,
			BCcDataId aFpcMarketMandantId,
			BCnCarModelDefinitionType aCarModelDefinitionType,
			BCcDateRange aFpcStartDateOrder,
			Boolean aFpcStartDateOrderNullable,
			BCcDateRange aFpcEndDateOrder,
			Boolean aFpcEndDateOrderNullable,
			BCcDateRange aFpcStartDateSales,
			Boolean aFpcStartDateSalesNullable,
			BCcDateRange aFpcEndDateSales,
			Boolean aFpcEndDateSalesNullable,
			Collection<BCnCarModelAttributeState> aCarModelAttributeStateCollection,
			BCcDataId aMinimalExternalCarModelVersionId,
			Integer aRecordCount) {

		BCcgExternalCarModelVersionEOMetadata metadata = BCcgExternalCarModelVersionEOMetadata.externalCarModelVersion;
		HibernateQuery<BCcExternalCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		if (aFpcStartDateOrder != null || aFpcEndDateOrder != null || aFpcStartDateSales != null || aFpcEndDateSales != null) {
			BCcgFpcVehicleEOMetadata fpcVehicleMetadata = BCcgFpcVehicleEOMetadata.fpcVehicle;

			if (aFpcMarketMandantId != null && !BCsObjectUtils.objectsEqual(aFpcMarketMandantId, aMarketMandantId)) {
				query.join(fpcVehicleMetadata).on(metadata.carModelVersionCode.eq(fpcVehicleMetadata.bmvsCode)
						.and(fpcVehicleMetadata.marketMandant.marketMandantId.eq(aFpcMarketMandantId)));
			}
			else {
				query.join(fpcVehicleMetadata).on(metadata.marketMandant.eq(fpcVehicleMetadata.marketMandant)
						.and(metadata.carModelVersionCode.eq(fpcVehicleMetadata.bmvsCode)));
			}

			appendFpcVehicleDateCondition(
					query,
					fpcVehicleMetadata,
					aVehicleEOMetadata -> aVehicleEOMetadata.startDateOrder,
					aFpcStartDateOrder,
					aFpcStartDateOrderNullable);
			appendFpcVehicleDateCondition(
					query,
					fpcVehicleMetadata,
					aVehicleEOMetadata -> aVehicleEOMetadata.endDateOrder,
					aFpcEndDateOrder,
					aFpcEndDateOrderNullable);
			appendFpcVehicleDateCondition(
					query,
					fpcVehicleMetadata,
					aVehicleEOMetadata -> aVehicleEOMetadata.startDateSales,
					aFpcStartDateSales,
					aFpcStartDateSalesNullable);
			appendFpcVehicleDateCondition(
					query,
					fpcVehicleMetadata,
					aVehicleEOMetadata -> aVehicleEOMetadata.endDateSales,
					aFpcEndDateSales,
					aFpcEndDateSalesNullable);
		}

		if (aCarModelDefinitionType != null) {
			query.where(metadata.carModelDefinitionType.eq(aCarModelDefinitionType));
		}

		if (aCarModelAttributeStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.state, aCarModelAttributeStateCollection, false));
		}

		if (aMinimalExternalCarModelVersionId != null) {
			query.where(metadata.externalCarModelVersionId.gt(aMinimalExternalCarModelVersionId));
		}
		query.orderBy(metadata.externalCarModelVersionId.asc());

		List<BCcExternalCarModelVersionEO> list = findAll(query, null, aRecordCount);
		return list;
	}

	private void appendFpcVehicleDateCondition(
			HibernateQuery<?> aQuery,
			BCcgFpcVehicleEOMetadata aMetadata,
			Function<BCcgFpcVehicleEOMetadata, DateMetadata> aFieldResolver,
			BCcDateRange aDateRange,
			Boolean aIsNullable) {

		if (aDateRange == null) {
			return;
		}

		DateMetadata fieldMetadata = aFieldResolver.apply(aMetadata);
		if (Boolean.TRUE.equals(aIsNullable)) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.or(fieldMetadata.between(aDateRange));
			booleanBuilder.or(fieldMetadata.isNull());
			aQuery.where(booleanBuilder);
		}
		else {
			aQuery.where(fieldMetadata.between(aDateRange));
		}

	}

	@Override
	public List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMarketMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncomplete,
			BCnCarModelAttributeState[] aCarModelAttributeStates) {

		BCcgExternalCarModelVersionEOMetadata metadata = BCcgExternalCarModelVersionEOMetadata.externalCarModelVersion;
		HibernateQuery<BCcExternalCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		if (aImportStartDate != null || aImportEndDate != null) {
			query.where(metadata.importDate.between(aImportStartDate, aImportEndDate));
		}

		if (aCarModelAttributeStates != null && aCarModelAttributeStates.length > 0) {
			query.where(metadata.state.in(aCarModelAttributeStates));
		}
		if (aIncomplete != null) {
			query.where(metadata.incomplete.eq(aIncomplete));
		}
		if (aExternalSystemLogIdCollection != null) {
			query.where(metadata.lastExternalSystemLog.externalSystemLogId.in(aExternalSystemLogIdCollection, false));
		}

		query.orderBy(metadata.carModelYearCode.asc());
		query.orderBy(metadata.carModelYearVersionCode.asc());
		query.orderBy(metadata.externalCarModelVersionId.asc());

		List<BCcExternalCarModelVersionEO> list = findAll(query);

		return list;
	}

	@Override
	public List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMarketMandantId,
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aCarModelAttributeConditionMap,
			Boolean aIncomplete, BCnCarModelAttributeState... aCarModelAttributeStates) {

		BCcgExternalCarModelVersionEOMetadata metadata = BCcgExternalCarModelVersionEOMetadata.externalCarModelVersion;
		HibernateQuery<BCcExternalCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}
		if (aIncomplete != null) {
			query.where(metadata.incomplete.eq(aIncomplete));
		}
		if (aCarModelAttributeStates != null && aCarModelAttributeStates.length > 0) {
			query.where(metadata.state.in(aCarModelAttributeStates));
		}

		appendCarModelAttributeConditions(query, metadata, aCarModelAttributeConditionMap);

		query.orderBy(metadata.sortOrder.asc());
		query.orderBy(metadata.externalCarModelVersionId.asc());

		List<BCcExternalCarModelVersionEO> list = findAll(query);

		return list;
	}

	private void appendCarModelAttributeConditions(
			HibernateQuery<?> aQuery,
			BCcgExternalCarModelVersionEOMetadata aMetadata,
			Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> aCarModelAttributeConditionMap) {

		if (aCarModelAttributeConditionMap == null) {
			return;
		}

		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carLineCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.CAR_LINE));

		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carBodyCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.BODY));

		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carDesignCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.DESIGN));

		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carEngineCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.ENGINE));

		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carGearBoxCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.GEAR_BOX));

		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carCountryCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.COUNTRY));

		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carCustomerSegmentCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.CUSTOMER_SEGMENT));

		BCiCarModelAttributeCondition carModelYearCondition = aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.MODEL_YEAR);
		if (carModelYearCondition != null) {
			if (carModelYearCondition.getIncludeCodeCollection() != null && !carModelYearCondition.getIncludeCodeCollection().isEmpty()) {

				BooleanBuilder booleanBuilder = new BooleanBuilder();
				for (String code : carModelYearCondition.getIncludeCodeCollection()) {
					booleanBuilder.or(createCarModelYearCodePredicate(aMetadata, code));
				}

				if (booleanBuilder.hasValue()) {
					aQuery.where(booleanBuilder.getValue());
				}
			}

			if (carModelYearCondition.getExcludeCodeCollection() != null && !carModelYearCondition.getExcludeCodeCollection().isEmpty()) {

				BooleanBuilder booleanBuilder = new BooleanBuilder();
				for (String code : carModelYearCondition.getExcludeCodeCollection()) {
					booleanBuilder.or(createCarModelYearCodePredicate(aMetadata, code));
				}

				Predicate value = booleanBuilder.getValue();
				if (value != null) {
					aQuery.where(value.not());
				}
			}
		}

		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carFuelCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.FUEL));
		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carUtilizationCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.UTILIZATION));
		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.commercialCarModelCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL));
		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.commercialCarModelVersionCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.COMMERCIAL_CAR_MODEL_VERSION));
		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.logisticCarModelVersionCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.LOGISTIC_CAR_MODEL_VERSION));
		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carModelSerieCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.SERIE));
		appendCarModelVersionAttributeCodeCondition(
				aQuery,
				aMetadata.carModelSpecialSerieCode,
				aCarModelAttributeConditionMap.get(BCnCarModelAttributeType.SPECIAL_SERIE));
	}

	private void appendCarModelVersionAttributeCodeCondition(
			HibernateQuery<?> aQuery,
			StringMetadata aPropertyMetadata,
			BCiCarModelAttributeCondition aCarModelAttributeCondition) {

		if (aCarModelAttributeCondition == null) {
			return;
		}

		Collection<String> includeCodeCollection = aCarModelAttributeCondition.getIncludeCodeCollection();
		if (includeCodeCollection != null && !includeCodeCollection.isEmpty()) {
			aQuery.where(aPropertyMetadata.in(includeCodeCollection, false));
		}
		Collection<String> excludeCodeCollection = aCarModelAttributeCondition.getExcludeCodeCollection();
		if (excludeCodeCollection != null && !excludeCodeCollection.isEmpty()) {
			aQuery.where(aPropertyMetadata.in(excludeCodeCollection, false).not());
		}
	}

	private Predicate createCarModelYearCodePredicate(BCcgExternalCarModelVersionEOMetadata aMetadata, String aCarModelYearCode) {

		if (aCarModelYearCode == null || aCarModelYearCode.length() != 2) {
			throw new IllegalArgumentException("Invalid car model year code [" + aCarModelYearCode + "]");
		}

		String carModelYearCode = aCarModelYearCode.substring(0, 1);
		String carModelYearVersionCode = aCarModelYearCode.substring(1, 2);

		BooleanBuilder booleanBuilder = new BooleanBuilder(aMetadata.carModelYearCode.eq(carModelYearCode));

		if (!StringUtils.equals(carModelYearVersionCode, "*")) {
			booleanBuilder.and(aMetadata.carModelYearVersionCode.eq(carModelYearVersionCode));
		}

		return booleanBuilder.getValue();
	}

	@Override
	public List<BCcExternalCarModelVersionEO> getExternalCarModelVersionList(
			BCcDataId aMarketId,
			Collection<String> aCarModelVersionCodeCollection) {

		BCcgExternalCarModelVersionEOMetadata metadata = BCcgExternalCarModelVersionEOMetadata.externalCarModelVersion;
		HibernateQuery<BCcExternalCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, null, aMarketId, null);
		}

		if (aCarModelVersionCodeCollection != null) {
			query.where(metadata.carModelVersionCode.in(aCarModelVersionCodeCollection, false));
		}

		return findAll(query);
	}

	@Override
	public Map<BCcExternalCarModelOptionEO, BCiExternalCarModelOptionItemOTO> getExternalCarModelOptionMap(
			BCcDataId aCarModelId,
			BCcDataId aCarModelTransactionId,
			Boolean aIncomplete, Boolean aIsPriceNull) {

		BCcgExternalCarModelVersionOptionEOMetadata metadata = BCcgExternalCarModelVersionOptionEOMetadata.externalCarModelVersionOption;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		BCcgExternalCarModelOptionEOMetadata externalCarModelOptionMetadata = BCcgExternalCarModelOptionEOMetadata.externalCarModelOption;
		query.join(metadata.externalCarModelOption, externalCarModelOptionMetadata);

		BCcgCarModelVersionEOMetadata carModelVersionMetadata = BCcgCarModelVersionEOMetadata.carModelVersion;
		query.join(carModelVersionMetadata).on(carModelVersionMetadata.externalCarModelVersion.eq(metadata.externalCarModelVersion));

		if (aCarModelId != null) {
			query.where(carModelVersionMetadata.carModel.carModelId.eq(aCarModelId));
		}
		if (aCarModelTransactionId != null) {
			query.where(carModelVersionMetadata.carModelTransaction.carModelTransactionId.eq(aCarModelTransactionId));
		}
		if (aIncomplete != null) {
			query.where(metadata.incomplete.eq(aIncomplete));
		}
		if (aIsPriceNull != null) {
			if (aIsPriceNull) {
				query.where(metadata.maximalPrice.isNull().and(metadata.minimalPrice.isNull()));
			}
			else {
				query.where(metadata.maximalPrice.isNotNull().and(metadata.minimalPrice.isNotNull()));
			}
		}

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(5);

		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_EXTERNAL_CAR_MODEL_OPTION_ITEM_OTO.MINIMAL_VALID_SINCE,
				createAggregatedNullExpression(metadata.validSince, metadata.validSince.min(), Date.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_EXTERNAL_CAR_MODEL_OPTION_ITEM_OTO.MAXIMAL_VALID_UNTIL,
				createAggregatedNullExpression(metadata.validUntil, metadata.validUntil.max(), Date.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_EXTERNAL_CAR_MODEL_OPTION_ITEM_OTO.MINIMAL_PRICE,
				createAggregatedNullExpression(metadata.minimalPrice, metadata.minimalPrice.min(), BigDecimal.class));
		fieldProjectionMap.put(
				BCcgTOMetadata.CAR_EXTERNAL_CAR_MODEL_OPTION_ITEM_OTO.MAXIMAL_PRICE,
				createAggregatedNullExpression(metadata.maximalPrice, metadata.maximalPrice.max(), BigDecimal.class));

		query.groupBy(externalCarModelOptionMetadata);
		Map<BCcExternalCarModelOptionEO, BCiExternalCarModelOptionItemOTO> result = findTransformedByQuery(
				query,
				GroupBy.groupBy(externalCarModelOptionMetadata).as(new BCcBeanTransformer<>(
						BCcgdExternalCarModelOptionItemOTO.class,
						fieldProjectionMap)));

		return result;
	}

	private <S extends Comparable<S>> Expression<S> createAggregatedNullExpression(
			SimpleExpression<S> aExpression,
			Expression<S> aOperation,
			Class<S> aClass) {

		NumberExpression<Integer> expression = new CaseBuilder().when(aExpression.isNull()).then(1).otherwise(0);
		SimpleExpression<S> resultExpression = new CaseBuilder().when(expression.max().eq(1)).then(BCsCommonDaoUtils.createNullExpression(aClass)).otherwise(
				aOperation);

		return resultExpression;
	}

	@Override
	public BCcExternalCarLineEO findExternalCarLine(BCcDataId aMarketMandantId, String aCarLineCode) {

		BCcgExternalCarLineEOMetadata metadata = BCcgExternalCarLineEOMetadata.externalCarLine;
		HibernateQuery<BCcExternalCarLineEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carLineCode.eq(aCarLineCode));

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		BCcExternalCarLineEO externalCarLineEO = findUniqueByQuery(query, false);

		return externalCarLineEO;
	}

	@Override
	public BCcExternalCarLineEO getExternalCarLine(BCcDataId aCarLineId, LockMode aLockMode) {

		BCcExternalCarLineEO externalCarLineEO = resolveData(BCcExternalCarLineEO.class, aCarLineId, aLockMode);
		return externalCarLineEO;
	}

	@Override
	public BCcExternalCarLineEO insertExternalCarLine(BCcExternalCarLineEO aExternalCarLineEO) {
		BCcExternalCarLineEO externalCarLineEO = insertData(aExternalCarLineEO, true);
		return externalCarLineEO;
	}

	@Override
	public void deleteExternalCarLine(BCcExternalCarLineEO aExternalCarLineEO) {

		List<BCcExternalCarBodyEO> externalCarBodyList = getExternalCarBodyList(
				null,
				aExternalCarLineEO.getExternalCarLineId(),
				null,
				null,
				null,
				null);
		List<BCcExternalCarCountryEO> externalCarCountryList = getExternalCarCountryList(
				null,
				aExternalCarLineEO.getExternalCarLineId(),
				null,
				null,
				null,
				null);
		List<BCcExternalCarCustomerSegmentEO> externalCarCustomerSegmentList = getExternalCarCustomerSegmentList(
				null,
				aExternalCarLineEO.getExternalCarLineId(),
				null,
				null,
				null,
				null);
		List<BCcExternalCarDesignEO> externalCarDesignList = getExternalCarDesignList(
				null,
				aExternalCarLineEO.getExternalCarLineId(),
				null,
				null,
				null,
				null);
		List<BCcExternalCarEngineEO> externalCarEngineList = getExternalCarEngineList(
				null,
				aExternalCarLineEO.getExternalCarLineId(),
				null,
				null,
				null,
				null);
		List<BCcExternalCarGearBoxEO> externalCarGearBoxList = getExternalCarGearBoxList(
				null,
				aExternalCarLineEO.getExternalCarLineId(),
				null,
				null,
				null,
				null);

		deleteDataCollection(externalCarBodyList);
		deleteDataCollection(externalCarCountryList);
		deleteDataCollection(externalCarCustomerSegmentList);
		deleteDataCollection(externalCarDesignList);
		deleteDataCollection(externalCarEngineList);
		deleteDataCollection(externalCarGearBoxList);

		deleteData(aExternalCarLineEO);
	}

	private void deleteDataCollection(Collection<? extends BCcCommonPersistentEO> aDataCollection) {
		for (BCcCommonPersistentEO commonPersistentEO : aDataCollection) {
			deleteData(commonPersistentEO);
		}
	}

	@Override
	public List<BCcExternalCarLineEO> getExternalCarLineList(
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aMarketMandantIdCollection, Date aImportStartDate,
			Date aImportEndDate,
			Boolean aIncomplete,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		BCcgExternalCarLineEOMetadata metadata = BCcgExternalCarLineEOMetadata.externalCarLine;
		HibernateQuery<BCcExternalCarLineEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aMarketMandantIdCollection != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);

			if (aMarketMandantId != null) {
				appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
			}
			if (aMarketMandantIdCollection != null) {
				query.where(marketMandantMetadata.marketMandantId.in(aMarketMandantIdCollection, false));
			}

		}

		if (aIncomplete != null) {
			query.where(metadata.incomplete.eq(aIncomplete));
		}
		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates,
				aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carLineCode,
				metadata.carLineName);

		List<BCcExternalCarLineEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcExternalCarBodyEO findExternalCarBody(
			BCcDataId aCarLineId,
			String aCarBodyCode) {

		BCcgExternalCarBodyEOMetadata metadata = BCcgExternalCarBodyEOMetadata.externalCarBody;
		HibernateQuery<BCcExternalCarBodyEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));
		query.where(metadata.carBodyCode.eq(aCarBodyCode));

		BCcExternalCarBodyEO externalCarBodyEO = findUniqueByQuery(query, false);

		return externalCarBodyEO;
	}

	@Override
	public BCcExternalCarBodyEO insertExternalCarBody(BCcExternalCarBodyEO aExternalCarBodyEO) {
		BCcExternalCarBodyEO externalCarBodyEO = insertData(aExternalCarBodyEO, true);

		return externalCarBodyEO;
	}

	@Override
	public List<BCcExternalCarBodyEO> getExternalCarBodyList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		BCcgExternalCarBodyEOMetadata metadata = BCcgExternalCarBodyEOMetadata.externalCarBody;
		HibernateQuery<BCcExternalCarBodyEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carBodyCode,
				metadata.carBodyName);

		List<BCcExternalCarBodyEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcExternalCarCountryEO findExternalCarCountry(
			BCcDataId aCarLineId,
			String aCarCountryCode) {

		BCcgExternalCarCountryEOMetadata metadata = BCcgExternalCarCountryEOMetadata.externalCarCountry;
		HibernateQuery<BCcExternalCarCountryEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));
		query.where(metadata.carCountryCode.eq(aCarCountryCode));

		BCcExternalCarCountryEO externalCarCountryEO = findUniqueByQuery(query, false);

		return externalCarCountryEO;
	}

	@Override
	public BCcExternalCarCountryEO insertExternalCarCountry(BCcExternalCarCountryEO aExternalCarCountryEO) {
		BCcExternalCarCountryEO externalCarCountryEO = insertData(aExternalCarCountryEO, true);

		return externalCarCountryEO;
	}

	@Override
	public List<BCcExternalCarCountryEO> getExternalCarCountryList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		BCcgExternalCarCountryEOMetadata metadata = BCcgExternalCarCountryEOMetadata.externalCarCountry;
		HibernateQuery<BCcExternalCarCountryEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carCountryCode,
				metadata.carCountryName);

		List<BCcExternalCarCountryEO> list = findAll(query);

		return list;
	}

	@Override
	public Integer resolveExternalCarCountryMaxSortOrder(BCcDataId aMarketMandantId) {

		BCcgExternalCarCountryEOMetadata metadata = BCcgExternalCarCountryEOMetadata.externalCarCountry;
		HibernateQuery<BCcExternalCarCountryEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.externalCarLine.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		List<Integer> recordList = findAll(query.select(metadata.sortOrder.max()));
		if (recordList.isEmpty()) {
			return null;
		}

		Integer sortOrder = recordList.get(0);
		return sortOrder;
	}

	@Override
	public BCcExternalCarCustomerSegmentEO findExternalCarCustomerSegment(
			BCcDataId aCarLineId,
			String aCarCustomerSegmentCode) {

		BCcgExternalCarCustomerSegmentEOMetadata metadata = BCcgExternalCarCustomerSegmentEOMetadata.externalCarCustomerSegment;
		HibernateQuery<BCcExternalCarCustomerSegmentEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));
		query.where(metadata.carCustomerSegmentCode.eq(aCarCustomerSegmentCode));

		BCcExternalCarCustomerSegmentEO externalCarCustomerSegmentEO = findUniqueByQuery(query, false);

		return externalCarCustomerSegmentEO;

	}

	@Override
	public BCcExternalCarCustomerSegmentEO insertExternalCarCustomerSegment(BCcExternalCarCustomerSegmentEO aExternalCarCustomerSegmentEO) {

		BCcExternalCarCustomerSegmentEO externalCarCustomerSegmentEO = insertData(aExternalCarCustomerSegmentEO, true);
		return externalCarCustomerSegmentEO;
	}

	@Override
	public List<BCcExternalCarCustomerSegmentEO> getExternalCarCustomerSegmentList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		BCcgExternalCarCustomerSegmentEOMetadata metadata = BCcgExternalCarCustomerSegmentEOMetadata.externalCarCustomerSegment;
		HibernateQuery<BCcExternalCarCustomerSegmentEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carCustomerSegmentCode,
				metadata.carCustomerSegmentName);

		List<BCcExternalCarCustomerSegmentEO> list = findAll(query);

		return list;
	}

	@Override
	public Integer resolveExternalCarCustomerSegmentMaxSortOrder(BCcDataId aMarketMandantId) {

		BCcgExternalCarCustomerSegmentEOMetadata metadata = BCcgExternalCarCustomerSegmentEOMetadata.externalCarCustomerSegment;
		HibernateQuery<BCcExternalCarCustomerSegmentEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.externalCarLine.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		List<Integer> recordList = findAll(query.select(metadata.sortOrder.max()));
		if (recordList.isEmpty()) {
			return null;
		}

		Integer sortOrder = recordList.get(0);
		return sortOrder;

	}

	@Override
	public BCcExternalCarDesignEO findExternalCarDesign(
			BCcDataId aCarLineId,
			String aCarDesignCode) {

		BCcgExternalCarDesignEOMetadata metadata = BCcgExternalCarDesignEOMetadata.externalCarDesign;
		HibernateQuery<BCcExternalCarDesignEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));
		query.where(metadata.carDesignCode.eq(aCarDesignCode));

		BCcExternalCarDesignEO externalCarDesignEO = findUniqueByQuery(query, false);

		return externalCarDesignEO;
	}

	@Override
	public BCcExternalCarDesignEO insertExternalCarDesign(BCcExternalCarDesignEO aExternalCarDesignEO) {
		BCcExternalCarDesignEO externalCarDesignEO = insertData(aExternalCarDesignEO, true);

		return externalCarDesignEO;
	}

	@Override
	public List<BCcExternalCarDesignEO> getExternalCarDesignList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		BCcgExternalCarDesignEOMetadata metadata = BCcgExternalCarDesignEOMetadata.externalCarDesign;
		HibernateQuery<BCcExternalCarDesignEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates,
				aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carDesignCode,
				metadata.carDesignName);

		List<BCcExternalCarDesignEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcExternalCarEngineEO findExternalCarEngine(
			BCcDataId aCarLineId,
			String aCarEngineCode) {

		BCcgExternalCarEngineEOMetadata metadata = BCcgExternalCarEngineEOMetadata.externalCarEngine;
		HibernateQuery<BCcExternalCarEngineEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));

		query.where(metadata.carEngineCode.eq(aCarEngineCode));

		BCcExternalCarEngineEO externalCarEngineEO = findUniqueByQuery(query, false);

		return externalCarEngineEO;
	}

	@Override
	public BCcExternalCarEngineEO insertExternalCarEngine(BCcExternalCarEngineEO aExternalCarEngineEO) {
		BCcExternalCarEngineEO externalCarEngineEO = insertData(aExternalCarEngineEO, true);

		return externalCarEngineEO;
	}

	@Override
	public List<BCcExternalCarEngineEO> getExternalCarEngineList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		BCcgExternalCarEngineEOMetadata metadata = BCcgExternalCarEngineEOMetadata.externalCarEngine;
		HibernateQuery<BCcExternalCarEngineEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carEngineCode,
				metadata.carEngineName);

		List<BCcExternalCarEngineEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcExternalCarFuelEO findExternalCarFuel(BCcDataId aMarketMandantId, String aCarFuelCode) {

		BCcgExternalCarFuelEOMetadata metadata = BCcgExternalCarFuelEOMetadata.externalCarFuel;
		HibernateQuery<BCcExternalCarFuelEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		query.where(metadata.carFuelCode.eq(aCarFuelCode));

		BCcExternalCarFuelEO externalCarFuelEO = findUniqueByQuery(query, false);

		return externalCarFuelEO;
	}

	@Override
	public BCcExternalCarFuelEO insertExternalCarFuel(BCcExternalCarFuelEO aExternalCarFuelEO) {
		BCcExternalCarFuelEO externalCarFuelEO = insertData(aExternalCarFuelEO, true);

		return externalCarFuelEO;
	}

	@Override
	public List<BCcExternalCarFuelEO> getExternalCarFuelList(
			BCcDataId aMarketMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		BCcgExternalCarFuelEOMetadata metadata = BCcgExternalCarFuelEOMetadata.externalCarFuel;
		HibernateQuery<BCcExternalCarFuelEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carFuelCode,
				metadata.carFuelName);

		List<BCcExternalCarFuelEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcExternalCarGearBoxEO findExternalCarGearBox(
			BCcDataId aCarLineId,
			String aCarGearBoxCode) {

		BCcgExternalCarGearBoxEOMetadata metadata = BCcgExternalCarGearBoxEOMetadata.externalCarGearBox;
		HibernateQuery<BCcExternalCarGearBoxEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));
		query.where(metadata.carGearBoxCode.eq(aCarGearBoxCode));

		BCcExternalCarGearBoxEO externalCarGearBoxEO = findUniqueByQuery(query, false);

		return externalCarGearBoxEO;

	}

	@Override
	public BCcExternalCarGearBoxEO insertExternalCarGearBox(BCcExternalCarGearBoxEO aExternalCarGearBoxEO) {

		BCcExternalCarGearBoxEO externalCarGearBoxEO = insertData(aExternalCarGearBoxEO, true);
		return externalCarGearBoxEO;
	}

	@Override
	public List<BCcExternalCarGearBoxEO> getExternalCarGearBoxList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		BCcgExternalCarGearBoxEOMetadata metadata = BCcgExternalCarGearBoxEOMetadata.externalCarGearBox;
		HibernateQuery<BCcExternalCarGearBoxEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carGearBoxCode,
				metadata.carGearBoxName);

		List<BCcExternalCarGearBoxEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcExternalCarTaxEO findExternalCarTax(BCcDataId aMarketMandantId, String aCarTaxCode) {

		BCcgExternalCarTaxEOMetadata metadata = BCcgExternalCarTaxEOMetadata.externalCarTax;
		HibernateQuery<BCcExternalCarTaxEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		query.where(metadata.carTaxCode.eq(aCarTaxCode));

		BCcExternalCarTaxEO externalCarTaxEO = findUniqueByQuery(query, false);

		return externalCarTaxEO;
	}

	@Override
	public BCcExternalCarTaxEO insertExternalCarTax(BCcExternalCarTaxEO aExternalCarTaxEO) {
		BCcExternalCarTaxEO externalCarTaxEO = insertData(aExternalCarTaxEO, true);

		return externalCarTaxEO;
	}

	@Override
	public List<BCcExternalCarTaxEO> getExternalCarTaxList(
			BCcDataId aMarketMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		BCcgExternalCarTaxEOMetadata metadata = BCcgExternalCarTaxEOMetadata.externalCarTax;
		HibernateQuery<BCcExternalCarTaxEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carTaxCode,
				metadata.carTaxName);

		List<BCcExternalCarTaxEO> list = findAll(query);

		return list;
	}

	@Override
	public Integer resolveExternalCarTaxMaxSortOrder(BCcDataId aMarketMandantId) {

		BCcgExternalCarTaxEOMetadata metadata = BCcgExternalCarTaxEOMetadata.externalCarTax;
		HibernateQuery<BCcExternalCarTaxEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		List<Integer> recordList = findAll(query.select(metadata.sortOrder.max()));
		if (recordList.isEmpty()) {
			return null;
		}

		Integer sortOrder = recordList.get(0);
		return sortOrder;
	}

	@Override
	public BCcExternalCarUtilizationEO findExternalCarUtilization(BCcDataId aMarketMandantId, String aCarUtilizationCode) {

		BCcgExternalCarUtilizationEOMetadata metadata = BCcgExternalCarUtilizationEOMetadata.externalCarUtilization;
		HibernateQuery<BCcExternalCarUtilizationEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		query.where(metadata.carUtilizationCode.eq(aCarUtilizationCode));

		BCcExternalCarUtilizationEO externalCarUtilizationEO = findUniqueByQuery(query, false);

		return externalCarUtilizationEO;
	}

	@Override
	public BCcExternalCarUtilizationEO insertExternalCarUtilization(BCcExternalCarUtilizationEO aExternalCarUtilizationEO) {
		BCcExternalCarUtilizationEO externalCarUtilizationEO = insertData(aExternalCarUtilizationEO, true);

		return externalCarUtilizationEO;
	}

	@Override
	public List<BCcExternalCarUtilizationEO> getExternalCarUtilizationList(
			BCcDataId aMarketMandantId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates, String aSearchPattern) {

		BCcgExternalCarUtilizationEOMetadata metadata = BCcgExternalCarUtilizationEOMetadata.externalCarUtilization;
		HibernateQuery<BCcExternalCarUtilizationEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carUtilizationCode,
				metadata.carUtilizationName);

		List<BCcExternalCarUtilizationEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcExternalCommercialCarModelEO findExternalCommercialCarModel(BCcDataId aCarLineId, String aCommercialCarModelCode) {

		BCcgExternalCommercialCarModelEOMetadata metadata = BCcgExternalCommercialCarModelEOMetadata.externalCommercialCarModel;
		HibernateQuery<BCcExternalCommercialCarModelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));
		query.where(metadata.commercialCarModelCode.eq(aCommercialCarModelCode));

		BCcExternalCommercialCarModelEO externalCommercialCarModelEO = findUniqueByQuery(query, false);
		return externalCommercialCarModelEO;
	}

	@Override
	public BCcExternalCommercialCarModelEO findExternalCommercialCarModel(
			BCcDataId aMarketMandantId,
			String aCarLineCode,
			String aCommercialCarModelCode) {

		BCcgExternalCommercialCarModelEOMetadata metadata = BCcgExternalCommercialCarModelEOMetadata.externalCommercialCarModel;
		HibernateQuery<BCcExternalCommercialCarModelEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.externalCarLine.carLineCode.eq(aCarLineCode));
		query.where(metadata.commercialCarModelCode.eq(aCommercialCarModelCode));

		BCcExternalCommercialCarModelEO externalCommercialCarModelEO = findUniqueByQuery(query, false);
		return externalCommercialCarModelEO;
	}

	@Override
	public BCcExternalCommercialCarModelEO insertExternalCommercialCarModel(BCcExternalCommercialCarModelEO aExternalCommercialCarModelEO) {
		BCcExternalCommercialCarModelEO externalCommercialCarModelEO = insertData(aExternalCommercialCarModelEO, true);
		return externalCommercialCarModelEO;
	}

	@Override
	public List<BCcExternalCommercialCarModelEO> getExternalCommercialCarModelList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId, Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		BCcgExternalCommercialCarModelEOMetadata metadata = BCcgExternalCommercialCarModelEOMetadata.externalCommercialCarModel;
		HibernateQuery<BCcExternalCommercialCarModelEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates, aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.commercialCarModelCode,
				metadata.commercialCarModelName);

		List<BCcExternalCommercialCarModelEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcExternalCommercialCarModelVersionEO findExternalCommercialCarModelVersion(
			BCcDataId aCarLineId,
			String aCommercialCarModelVersionCode) {

		BCcgExternalCommercialCarModelVersionEOMetadata metadata = BCcgExternalCommercialCarModelVersionEOMetadata.externalCommercialCarModelVersion;
		HibernateQuery<BCcExternalCommercialCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));
		query.where(metadata.commercialCarModelVersionCode.eq(aCommercialCarModelVersionCode));

		BCcExternalCommercialCarModelVersionEO externalCommercialCarModelVersionEO = findUniqueByQuery(query, false);
		return externalCommercialCarModelVersionEO;
	}

	@Override
	public BCcExternalCommercialCarModelVersionEO insertExternalCommercialCarModelVersion(BCcExternalCommercialCarModelVersionEO aExternalCommercialCarModelVersionEO) {
		BCcExternalCommercialCarModelVersionEO externalCommercialCarModelVersionEO = insertData(aExternalCommercialCarModelVersionEO, true);
		return externalCommercialCarModelVersionEO;
	}

	@Override
	public List<BCcExternalCommercialCarModelVersionEO> getExternalCommercialCarModelVersionList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelVersionAttributeStates,
			String aSearchPattern) {

		BCcgExternalCommercialCarModelVersionEOMetadata metadata = BCcgExternalCommercialCarModelVersionEOMetadata.externalCommercialCarModelVersion;
		HibernateQuery<BCcExternalCommercialCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelVersionAttributeStates, aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.commercialCarModelVersionCode,
				metadata.commercialCarModelVersionName);

		List<BCcExternalCommercialCarModelVersionEO> list = findAll(query);
		return list;
	}

	/* Logistic car model version */

	@Override
	public BCcExternalLogisticCarModelVersionEO findExternalLogisticCarModelVersion(
			BCcDataId aCarLineId,
			String aLogisticCarModelVersionCode) {

		BCcgExternalLogisticCarModelVersionEOMetadata metadata = BCcgExternalLogisticCarModelVersionEOMetadata.externalLogisticCarModelVersion;
		HibernateQuery<BCcExternalLogisticCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));
		query.where(metadata.logisticCarModelVersionCode.eq(aLogisticCarModelVersionCode));

		BCcExternalLogisticCarModelVersionEO externalLogisticCarModelVersionEO = findUniqueByQuery(query, false);
		return externalLogisticCarModelVersionEO;
	}

	@Override
	public BCcExternalLogisticCarModelVersionEO insertExternalLogisticCarModelVersion(BCcExternalLogisticCarModelVersionEO aExternalLogisticCarModelVersionEO) {
		BCcExternalLogisticCarModelVersionEO externalLogisticCarModelVersionEO = insertData(aExternalLogisticCarModelVersionEO, true);
		return externalLogisticCarModelVersionEO;
	}

	@Override
	public List<BCcExternalLogisticCarModelVersionEO> getExternalLogisticCarModelVersionList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelVersionAttributeStates,
			String aSearchPattern) {

		BCcgExternalLogisticCarModelVersionEOMetadata metadata = BCcgExternalLogisticCarModelVersionEOMetadata.externalLogisticCarModelVersion;
		HibernateQuery<BCcExternalLogisticCarModelVersionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelVersionAttributeStates,
				aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.logisticCarModelVersionCode,
				metadata.logisticCarModelVersionName);

		List<BCcExternalLogisticCarModelVersionEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcExternalCarModelSerieEO findExternalCarModelSerie(BCcDataId aCarLineId, String aCarModelSerieCode) {
		BCcgExternalCarModelSerieEOMetadata metadata = BCcgExternalCarModelSerieEOMetadata.externalCarModelSerie;
		HibernateQuery<BCcExternalCarModelSerieEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));
		query.where(metadata.carModelSerieCode.eq(aCarModelSerieCode));

		BCcExternalCarModelSerieEO externalCarModelSerieEO = findUniqueByQuery(query, false);
		return externalCarModelSerieEO;
	}

	@Override
	public BCcExternalCarModelSerieEO insertExternalCarModelSerie(BCcExternalCarModelSerieEO aExternalCarModelSerieEO) {
		BCcExternalCarModelSerieEO externalCarModelSerieEO = insertData(aExternalCarModelSerieEO, true);
		return externalCarModelSerieEO;
	}

	@Override
	public List<BCcExternalCarModelSerieEO> getExternalCarModelSerieList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		BCcgExternalCarModelSerieEOMetadata metadata = BCcgExternalCarModelSerieEOMetadata.externalCarModelSerie;
		HibernateQuery<BCcExternalCarModelSerieEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates,
				aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carModelSerieCode,
				metadata.carModelSerieName);

		List<BCcExternalCarModelSerieEO> list = findAll(query);
		return list;

	}

	@Override
	public BCcExternalCarModelSpecialSerieEO findExternalCarModelSpecialSerie(BCcDataId aCarLineId, String aCarModelSpecialSerieCode) {
		BCcgExternalCarModelSpecialSerieEOMetadata metadata = BCcgExternalCarModelSpecialSerieEOMetadata.externalCarModelSpecialSerie;
		HibernateQuery<BCcExternalCarModelSpecialSerieEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarLine.externalCarLineId.eq(aCarLineId));
		query.where(metadata.carModelSpecialSerieCode.eq(aCarModelSpecialSerieCode));

		BCcExternalCarModelSpecialSerieEO externalCarModelSpecialSerieEO = findUniqueByQuery(query, false);
		return externalCarModelSpecialSerieEO;
	}

	@Override
	public BCcExternalCarModelSpecialSerieEO insertExternalCarModelSpecialSerie(BCcExternalCarModelSpecialSerieEO aExternalCarModelSpecialSerieEO) {
		BCcExternalCarModelSpecialSerieEO externalCarModelSpecialSerieEO = insertData(aExternalCarModelSpecialSerieEO, true);
		return externalCarModelSpecialSerieEO;
	}

	@Override
	public List<BCcExternalCarModelSpecialSerieEO> getExternalCarModelSpecialSerieList(
			BCcDataId aMarketMandantId,
			BCcDataId aCarLineId,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern) {

		BCcgExternalCarModelSpecialSerieEOMetadata metadata = BCcgExternalCarModelSpecialSerieEOMetadata.externalCarModelSpecialSerie;
		HibernateQuery<BCcExternalCarModelSpecialSerieEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null || aCarLineId != null) {
			BCcgExternalCarLineEOMetadata externalCarLineMetadata = BCcgExternalCarLineEOMetadata.externalCarLine;
			query.innerJoin(metadata.externalCarLine, externalCarLineMetadata);
			appendExternalCarLineQuery(query, aMarketMandantId, aCarLineId, externalCarLineMetadata);
		}

		appendExternalCarModelAttributeQuery(
				query,
				aImportStartDate,
				aImportEndDate,
				aCarModelAttributeStates,
				aSearchPattern,
				metadata.importDate,
				metadata.state,
				metadata.carModelSpecialSerieCode,
				metadata.carModelSpecialSerieName);

		List<BCcExternalCarModelSpecialSerieEO> list = findAll(query);
		return list;
	}

	@Override
	public BCcExternalCarModelOptionCategoryEO findExternalCarModelOptionCategory(
			BCcDataId aMarketMandantId,
			String aCarModelOptionCategoryCode) {

		BCcgExternalCarModelOptionCategoryEOMetadata metadata = BCcgExternalCarModelOptionCategoryEOMetadata.externalCarModelOptionCategory;
		HibernateQuery<BCcExternalCarModelOptionCategoryEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.carModelOptionCategoryCode.eq(aCarModelOptionCategoryCode));

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		BCcExternalCarModelOptionCategoryEO externalCarModelOptionCategoryEO = findUniqueByQuery(query, false);

		return externalCarModelOptionCategoryEO;
	}

	@Override
	public BCcExternalCarModelOptionCategoryEO getExternalCarModelOptionCategory(
			BCcDataId aExternalCarModelOptionCategoryId, LockMode aLockMode) {
		BCcExternalCarModelOptionCategoryEO externalCarModelOptionCategoryEO = resolveData(
				BCcExternalCarModelOptionCategoryEO.class,
				aExternalCarModelOptionCategoryId,
				aLockMode);
		return externalCarModelOptionCategoryEO;
	}

	@Override
	public BCcExternalCarModelOptionCategoryEO insertExternalCarModelOptionCategory(BCcExternalCarModelOptionCategoryEO aExternalCarModelOptionCategoryEO) {
		BCcExternalCarModelOptionCategoryEO externalCarModelOptionCategoryEO = insertData(aExternalCarModelOptionCategoryEO, true);

		return externalCarModelOptionCategoryEO;
	}

	@Override
	public void deleteExternalCarModelOptionCategory(BCcExternalCarModelOptionCategoryEO aExternalCarModelOptionCategoryEO) {

		BCcgExternalCarModelOptionEOMetadata metadata = BCcgExternalCarModelOptionEOMetadata.externalCarModelOption;
		BCsQueryDslDaoUtils.processReferencedData(
				metadata,
				metadata.externalCarModelOptionCategory.externalCarModelOptionCategoryId,
				aExternalCarModelOptionCategoryEO.getExternalCarModelOptionCategoryId(),
				aExternalCarModelOptionEO -> aExternalCarModelOptionEO.setExternalCarModelOptionCategory(null),
				getQueryDslTemplate());

		deleteData(aExternalCarModelOptionCategoryEO);
	}

	@Override
	public List<BCcExternalCarModelOptionCategoryEO> getExternalCarModelOptionCategoryList(
			BCcDataId aMarketMandantId, Boolean aIncomplete) {

		BCcgExternalCarModelOptionCategoryEOMetadata metadata = BCcgExternalCarModelOptionCategoryEOMetadata.externalCarModelOptionCategory;
		HibernateQuery<BCcExternalCarModelOptionCategoryEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aIncomplete != null) {
			query.where(metadata.incomplete.eq(aIncomplete));
		}

		List<BCcExternalCarModelOptionCategoryEO> list = findAll(query);
		return list;

	}

	@Override
	public BCcExternalCarModelOptionEO findExternalCarModelOption(BCcDataId aMarketMandantId, String aCarModelOptionCode) {

		BCcgExternalCarModelOptionEOMetadata metadata = BCcgExternalCarModelOptionEOMetadata.externalCarModelOption;
		HibernateQuery<BCcExternalCarModelOptionEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		query.where(metadata.carModelOptionCode.eq(aCarModelOptionCode));

		BCcExternalCarModelOptionEO externalCarModelOptionEO = findUniqueByQuery(query, false);

		return externalCarModelOptionEO;
	}

	@Override
	public BCcExternalCarModelOptionEO getExternalCarModelOption(BCcDataId aExternalCarModelOptionId, LockMode aLockMode) {
		BCcExternalCarModelOptionEO externalCarModelOptionEO = resolveData(
				BCcExternalCarModelOptionEO.class,
				aExternalCarModelOptionId,
				aLockMode);
		return externalCarModelOptionEO;
	}

	@Override
	public BCcExternalCarModelOptionEO insertExternalCarModelOption(BCcExternalCarModelOptionEO aExternalCarModelOptionEO) {
		BCcExternalCarModelOptionEO externalCarModelOptionEO = insertData(aExternalCarModelOptionEO, true);
		return externalCarModelOptionEO;
	}

	@Override
	public void deleteExternalCarModelOption(BCcExternalCarModelOptionEO aExternalCarModelOptionEO) {

		List<BCcExternalCarModelVersionOptionEO> externalCarModelVersionOptionList = getExternalCarModelVersionOptionList(
				null,
				null,
				Set.of(aExternalCarModelOptionEO.getExternalCarModelOptionId()),
				null,
				null,
				null,
				null);

		for (BCcExternalCarModelVersionOptionEO externalCarModelVersionOptionEO : externalCarModelVersionOptionList) {
			deleteExternalCarModelVersionOption(externalCarModelVersionOptionEO);
		}

		deleteData(aExternalCarModelOptionEO);
	}

	@Override
	public List<BCcExternalCarModelOptionEO> getExternalCarModelOptionList(
			BCcDataId aMarketMandantId,
			BCcDataId aProtocolBaseConditionId,
			Boolean aIncomplete) {

		BCcgExternalCarModelOptionEOMetadata metadata = BCcgExternalCarModelOptionEOMetadata.externalCarModelOption;
		HibernateQuery<BCcExternalCarModelOptionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}
		if (aProtocolBaseConditionId != null) {

			BCcgProtocolBaseConditionCarModelEOMetadata protocolBaseConditionCarModelMetadata = BCcgProtocolBaseConditionCarModelEOMetadata.protocolBaseConditionCarModel;
			HibernateQuery<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelSubQuery = createDetachedQueryFrom(
					protocolBaseConditionCarModelMetadata);

			BCcgCarModelOptionEOMetadata carModelOptionMetadata = BCcgCarModelOptionEOMetadata.carModelOption;
			protocolBaseConditionCarModelSubQuery.join(
					protocolBaseConditionCarModelMetadata.carModel.carModelOptionCollection,
					carModelOptionMetadata);

			protocolBaseConditionCarModelSubQuery.where(carModelOptionMetadata.externalCarModelOption.eq(metadata));
			protocolBaseConditionCarModelSubQuery.where(protocolBaseConditionCarModelMetadata.protocolBaseCondition.protocolBaseConditionId.eq(
					aProtocolBaseConditionId));

			query.where(protocolBaseConditionCarModelSubQuery.exists());
		}
		if (aIncomplete != null) {
			query.where(metadata.incomplete.eq(aIncomplete));
		}

		List<BCcExternalCarModelOptionEO> list = findAll(query);
		return list;

	}

	@Override
	public BCcExternalCarModelVersionOptionEO findExternalCarModelVersionOption(
			BCcDataId aExternalCarModelVersionId, BCcDataId aExternalCarModelOptionId) {

		BCcgExternalCarModelVersionOptionEOMetadata metadata = BCcgExternalCarModelVersionOptionEOMetadata.externalCarModelVersionOption;
		HibernateQuery<BCcExternalCarModelVersionOptionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalCarModelVersion.externalCarModelVersionId.eq(aExternalCarModelVersionId));
		query.where(metadata.externalCarModelOption.externalCarModelOptionId.eq(aExternalCarModelOptionId));

		BCcExternalCarModelVersionOptionEO externalCarModelVersionOptionEO = findUniqueByQuery(query, false);
		return externalCarModelVersionOptionEO;
	}

	@Override
	public BCcExternalCarModelVersionOptionEO insertExternalCarModelVersionOption(BCcExternalCarModelVersionOptionEO aExternalCarModelVersionOptionEO) {
		BCcExternalCarModelVersionOptionEO externalCarModelVersionOptionEO = insertData(aExternalCarModelVersionOptionEO, true);
		return externalCarModelVersionOptionEO;
	}

	@Override
	public void deleteExternalCarModelVersionOption(BCcExternalCarModelVersionOptionEO aExternalCarModelVersionOptionEO) {
		deleteData(aExternalCarModelVersionOptionEO);
	}

	@Override
	public List<BCcExternalCarModelVersionOptionEO> getExternalCarModelVersionOptionList(
			BCcDataId aMarketMandantId,
			BCcDataId aExternalCarModelVersionId,
			Collection<BCcDataId> aExternalCarModelOptionIdCollection, Date aImportStartDate,
			Date aImportEndDate,
			Boolean aIncomplete,
			BCnCarModelAttributeState[] aCarModelAttributeStates) {

		BCcgExternalCarModelVersionOptionEOMetadata metadata = BCcgExternalCarModelVersionOptionEOMetadata.externalCarModelVersionOption;
		HibernateQuery<BCcExternalCarModelVersionOptionEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			query.innerJoin(metadata.externalCarModelVersion.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);
		}

		if (aExternalCarModelVersionId != null) {
			query.where(metadata.externalCarModelVersion.externalCarModelVersionId.eq(aExternalCarModelVersionId));
		}

		if (aExternalCarModelOptionIdCollection != null) {
			query.where(metadata.externalCarModelOption.externalCarModelOptionId.in(aExternalCarModelOptionIdCollection, false));
		}

		if (aImportStartDate != null || aImportEndDate != null) {
			query.where(metadata.importDate.between(aImportStartDate, aImportEndDate));
		}
		if (aIncomplete != null) {
			query.where(metadata.incomplete.eq(aIncomplete));
		}

		if (aCarModelAttributeStates != null && aCarModelAttributeStates.length > 0) {
			query.where(metadata.state.in(aCarModelAttributeStates));
		}
		query.orderBy(metadata.externalCarModelVersionOptionId.asc());

		List<BCcExternalCarModelVersionOptionEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcExternalCapReferenceEO findExternalCapReference(BCcDataId aMarketMandantId, String aCapIdent, String aCapCode) {

		BCcgExternalCapReferenceEOMetadata metadata = BCcgExternalCapReferenceEOMetadata.externalCapReference;
		HibernateQuery<BCcExternalCapReferenceEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.marketMandant, marketMandantMetadata);
		appendMarketMandantQuery(query, marketMandantMetadata, aMarketMandantId, null, null);

		query.where(metadata.capIdent.eq(aCapIdent));
		query.where(metadata.capCode.eq(aCapCode));

		BCcExternalCapReferenceEO externalCapReferenceEO = findUniqueByQuery(query, false);

		return externalCapReferenceEO;
	}

	@Override
	public BCcExternalCapReferenceEO insertExternalCapReferenceEO(BCcExternalCapReferenceEO aExternalCapReferenceEO) {
		BCcExternalCapReferenceEO externalCapReferenceEO = insertData(aExternalCapReferenceEO, true);

		return externalCapReferenceEO;
	}

	@Override
	public List<BCiCapReferenceItemOTO> getCapReferenceItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcCapReferenceForGridQueryBuilder queryBuilder = createCapReferenceForGridQueryBuilder(aMarketMandantCondition);
		HibernateQuery<BCiCapReferenceItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCapReferenceItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getCapReferenceItemCount(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {

		BCcCapReferenceForGridQueryBuilder queryBuilder = createCapReferenceForGridQueryBuilder(aMarketMandantCondition);
		HibernateQuery<BCiCapReferenceItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcCapReferenceForGridQueryBuilder createCapReferenceForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		return new BCcCapReferenceForGridQueryBuilder(aMarketMandantCondition);
	}

	private void appendExternalCarLineQuery(
			HibernateQuery<?> aQuery,
			BCcDataId aMarketMandantId,
			BCcDataId aExternalCarLineId,
			BCcgExternalCarLineEOMetadata aExternalCarLineMetadata) {

		if (aMarketMandantId != null) {
			BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
			aQuery.innerJoin(aExternalCarLineMetadata.marketMandant, marketMandantMetadata);
			appendMarketMandantQuery(aQuery, marketMandantMetadata, aMarketMandantId, null, null);
		}

		if (aExternalCarLineId != null) {
			aQuery.where(aExternalCarLineMetadata.externalCarLineId.eq(aExternalCarLineId));
		}
	}

	private void appendExternalCarModelAttributeQuery(
			HibernateQuery<?> aQuery,
			Date aImportStartDate,
			Date aImportEndDate,
			BCnCarModelAttributeState[] aCarModelAttributeStates,
			String aSearchPattern,
			DateMetadata aImportDateField,
			EnumPath<BCnCarModelAttributeState> aStateField,
			StringMetadata aAttributeCodeField,
			StringMetadata aAttributeNameField) {

		if (aImportStartDate != null || aImportEndDate != null) {
			aQuery.where(aImportDateField.between(aImportStartDate, aImportEndDate));
		}

		if (StringUtils.isNotEmpty(aSearchPattern)) {
			aQuery.where((aAttributeCodeField.containsIgnoreCase(aSearchPattern)).or(aAttributeNameField.containsIgnoreCase(aSearchPattern)));
		}

		if (aCarModelAttributeStates != null && aCarModelAttributeStates.length > 0) {
			aQuery.where(BCsQueryPredicateUtils.createInPredicate(aStateField, aCarModelAttributeStates, false));
		}
	}

	private void appendMarketMandantQuery(
			HibernateQuery<?> aQuery,
			BCcgMarketMandantEOMetadata aMarketMandantMetadata,
			BCcDataId aMarketMandantId,
			BCcDataId aMarketId,
			BCcDataId aMandantId) {

		if (aMarketMandantId != null) {
			aQuery.where(aMarketMandantMetadata.marketMandantId.eq(aMarketMandantId));
		}

		if (aMarketId != null) {
			aQuery.where(aMarketMandantMetadata.market.marketId.eq(aMarketId));
		}

		if (aMandantId != null) {
			aQuery.where(aMarketMandantMetadata.mandant.mandantId.eq(aMandantId));
		}

	}
}
