package com.bcpraha.prj.sdsc.dal.dao.sale;

import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarBrand;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnCarType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationState;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;
import com.bcpraha.prj.sdsc.bl.common.to.competition.sales.BCiCompetitionSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.sales.BCiSaleRegistrationValidityRestrictionOTO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcSaleEvaluationEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.BCcgSaleEvaluationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcgDealerEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcExternalGsCarEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcExternalUnassignedGsCarEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcSaleRegistrationForGridEO;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcgExternalGsCarEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcgExternalUnassignedGsCarEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcgSaleRegistrationEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.sale.BCcgSaleRegistrationForGridEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.Predicate;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationDAO}
 * </p>
 * <p>
 * Description: Sale registration DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.02.2017 12:43
 */
@Repository
public class BCcSaleRegistrationDAO extends BCcCommonDAO implements BCiSaleRegistrationDAO {

	@Override
	public BCcSaleRegistrationEO findValidSaleRegistration(BCcDataId aDepartmentId, String aCommissionNumber, Integer aCommissionYear) {
		BCcgSaleRegistrationEOMetadata saleRegistrationMetadata = BCcgSaleRegistrationEOMetadata.saleRegistration;
		HibernateQuery<BCcSaleRegistrationEO> query = createDetachedQueryFrom(saleRegistrationMetadata);

		query.where(saleRegistrationMetadata.department.departmentId.eq(aDepartmentId));
		query.where(saleRegistrationMetadata.commissionNumber.eq(aCommissionNumber));
		query.where(saleRegistrationMetadata.commissionYear.eq(aCommissionYear));
		query.where(saleRegistrationMetadata.registrationState.eq(BCnSaleRegistrationState.VALID));

		BCcSaleRegistrationEO saleRegistrationEO = findUniqueByQuery(query, false);
		return saleRegistrationEO;
	}

	@Override
	public BCcSaleRegistrationEO getSalesRegistration(BCcDataId aSalesRegistrationId, LockMode aLockMode) {
		BCcSaleRegistrationEO saleRegistrationEO = resolveData(BCcSaleRegistrationEO.class, aSalesRegistrationId, LockMode.NONE);
		return saleRegistrationEO;
	}

	@Override
	public BCcSaleRegistrationEO insertSaleRegistration(BCcSaleRegistrationEO aSaleRegistrationEO) {
		BCcSaleRegistrationEO saleRegistrationEO = insertData(aSaleRegistrationEO, true);
		return saleRegistrationEO;
	}

	@Override
	public void deleteSaleRegistration(BCcSaleRegistrationEO aSaleRegistrationEO) {
		deleteData(aSaleRegistrationEO);
	}

	@Override
	public List<BCcDataId> getSaleRegistrationIdList(
			BCcDataId aDepartmentId,
			Date aRegistrationStartDate,
			Date aRegistrationEndDate,
			Date aSellingStartDate,
			Date aSellingEndDate,
			Boolean aRegistrationOrSellingDate,
			boolean aOnlyIncompleteSaleRegistrations,
			Boolean aUpdatedCarDataExist,
			Collection<BCcDataId> aSalesmanIdCollection,
			BCcDataId aMinimalSaleRegistrationId,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgSaleRegistrationEOMetadata saleRegistrationMetadata = BCcgSaleRegistrationEOMetadata.saleRegistration;
		HibernateQuery<BCcSaleRegistrationEO> query = createDetachedQueryFrom(saleRegistrationMetadata);

		appendSaleRegistrationConditions(
				query,
				saleRegistrationMetadata,
				aDepartmentId,
				null,
				null,
				null,
				null,
				null,
				aRegistrationStartDate,
				aRegistrationEndDate,
				aSellingStartDate,
				aSellingEndDate,
				aRegistrationOrSellingDate,
				null,
				null,
				null,
				aOnlyIncompleteSaleRegistrations,
				aUpdatedCarDataExist);

		if (aSalesmanIdCollection != null) {
			query.where(saleRegistrationMetadata.salesman.salesmanId.in(aSalesmanIdCollection, true));
		}

		if (aMinimalSaleRegistrationId != null) {
			query.where(saleRegistrationMetadata.saleRegistrationId.gt(aMinimalSaleRegistrationId));
		}
		query.orderBy(saleRegistrationMetadata.saleRegistrationId.asc());

		List<BCcDataId> list = findAll(query.select(saleRegistrationMetadata.saleRegistrationId), aStartIndex, aRecordCount);
		return list;
	}

	@Override
	public List<BCcSaleRegistrationEO> getSaleRegistrationList(
			BCcDataId aDepartmentId, BCcDataId aCompetitionId,
			BCcDataId aInvalidCompetitionId,
			BCcDataId aSalesmanId,
			String aCommissionNumber,
			Integer aCommissionYear,
			Date aRegistrationStartDate,
			Date aRegistrationEndDate,
			Date aSellingStartDate,
			Date aSellingEndDate,
			Boolean aRegistrationOrSellingDate,
			BCnSaleRegistrationState aSaleRegistrationState,
			Date aRegistrationStateChangedAtStartDate,
			Date aRegistrationStateChangedAtEndDate) {

		BCcgSaleRegistrationEOMetadata saleRegistrationMetadata = BCcgSaleRegistrationEOMetadata.saleRegistration;
		HibernateQuery<BCcSaleRegistrationEO> query = createDetachedQueryFrom(saleRegistrationMetadata);

		appendSaleRegistrationConditions(
				query,
				saleRegistrationMetadata,
				aDepartmentId,
				aCompetitionId,
				aInvalidCompetitionId,
				aSalesmanId,
				aCommissionNumber,
				aCommissionYear,
				aRegistrationStartDate,
				aRegistrationEndDate,
				aSellingStartDate,
				aSellingEndDate,
				aRegistrationOrSellingDate,
				aSaleRegistrationState,
				aRegistrationStateChangedAtStartDate,
				aRegistrationStateChangedAtEndDate,
				false,
				null);

		List<BCcSaleRegistrationEO> list = findAll(query);
		return list;
	}

	@Override
	public Long getSaleRegistrationCount(
			BCcDataId aDepartmentId,
			BCcDataId aCompetitionId,
			BCcDataId aInvalidCompetitionId,
			Date aRegistrationStartDate,
			Date aRegistrationEndDate,
			Date aSellingStartDate,
			Date aSellingEndDate,
			Boolean aRegistrationOrSellingDate,
			BCcDataId aRegionId,
			BCcDataId aDistrictId,
			BCcDataId aSalesmanId,
			BCcDataId aSalesmanGroupDefinitionId,
			BCnCarType aCarType,
			BCnCarBrand aCarBrand) {

		BCcgSaleRegistrationEOMetadata saleRegistrationMetadata = BCcgSaleRegistrationEOMetadata.saleRegistration;
		HibernateQuery<BCcSaleRegistrationEO> query = createDetachedQueryFrom(saleRegistrationMetadata);

		appendSaleRegistrationConditions(
				query,
				saleRegistrationMetadata,
				aDepartmentId,
				aCompetitionId,
				aInvalidCompetitionId,
				null,
				null,
				null,
				aRegistrationStartDate,
				aRegistrationEndDate,
				aSellingStartDate,
				aSellingEndDate,
				aRegistrationOrSellingDate,
				null,
				null,
				null,
				false,
				null);

		if (aSalesmanId != null) {
			query.where(saleRegistrationMetadata.salesman.salesmanId.eq(aSalesmanId));
		}
		if (aRegionId != null || aDistrictId != null) {
			BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
			query.innerJoin(saleRegistrationMetadata.salesman.dealer, dealerMetadata);

			if (aDistrictId != null) {
				query.where(dealerMetadata.district.districtId.eq(aDistrictId));
			}

			if (aRegionId != null) {
				query.where(dealerMetadata.district.region.regionId.eq(aRegionId));
			}
		}
		if (aSalesmanGroupDefinitionId != null) {
			HibernateQuery<BCcDataId> subQuery = BCsCommonDaoUtils.createSalesmanGroupSubQuery(
					aSalesmanGroupDefinitionId, saleRegistrationMetadata.salesman.salesmanId);

			query.where(subQuery.exists());
		}
		if (aCarType != null) {
			query.where(saleRegistrationMetadata.carType.eq(aCarType));
		}
		if (aCarBrand != null) {
			query.where(saleRegistrationMetadata.carBrand.eq(aCarBrand));
		}

		Long count = this.getCount(query);
		return count;
	}

	@Override
	public Long getSaleRegistrationSalesmanCount(
			BCcDataId aDepartmentId,
			BCcDataId aCompetitionId,
			BCcDataId aInvalidCompetitionId,
			Date aRegistrationStartDate,
			Date aRegistrationEndDate,
			Date aSellingStartDate,
			Date aSellingEndDate,
			Boolean aRegistrationOrSellingDate) {

		BCcgSaleRegistrationEOMetadata saleRegistrationMetadata = BCcgSaleRegistrationEOMetadata.saleRegistration;
		HibernateQuery<BCcSaleRegistrationEO> query = createDetachedQueryFrom(saleRegistrationMetadata);

		appendSaleRegistrationConditions(
				query,
				saleRegistrationMetadata,
				aDepartmentId,
				aCompetitionId,
				aInvalidCompetitionId,
				null,
				null,
				null,
				aRegistrationStartDate,
				aRegistrationEndDate,
				aSellingStartDate,
				aSellingEndDate,
				aRegistrationOrSellingDate,
				null,
				null,
				null,
				false,
				null);

		Long recordList = findUniqueByQuery(query.select(saleRegistrationMetadata.salesman.salesmanId.countDistinct()), false);
		return recordList;
	}

	private void appendSaleRegistrationConditions(
			HibernateQuery<BCcSaleRegistrationEO> aQuery,
			BCcgSaleRegistrationEOMetadata aSaleRegistrationMetadata,
			BCcDataId aDepartmentId,
			BCcDataId aCompetitionId,
			BCcDataId aInvalidCompetitionId,
			BCcDataId aSalesmanId,
			String aCommissionNumber,
			Integer aCommissionYear,
			Date aRegistrationStartDate,
			Date aRegistrationEndDate,
			Date aSellingStartDate,
			Date aSellingEndDate,
			Boolean aRegistrationOrSellingDate,
			BCnSaleRegistrationState aSaleRegistrationState,
			Date aRegistrationStateChangedAtStartDate,
			Date aRegistrationStateChangedAtEndDate,
			Boolean aOnlyIncompleteSaleRegistrations,
			Boolean aUpdatedCarDataExist) {

		if (aDepartmentId != null) {
			aQuery.where(aSaleRegistrationMetadata.department.departmentId.eq(aDepartmentId));
		}

		if (aCompetitionId != null) {
			appendCompetitionQuery(aQuery, aSaleRegistrationMetadata, aCompetitionId);
		}
		if (aInvalidCompetitionId != null) {
			HibernateQuery<BCcSaleEvaluationEO> subQuery1 = createSaleEvaluationQuery(aCompetitionId, null, aSaleRegistrationMetadata);
			HibernateQuery<BCcSaleEvaluationEO> subQuery2 = createSaleEvaluationQuery(aCompetitionId, 0, aSaleRegistrationMetadata);

			BooleanBuilder disjunction = new BooleanBuilder();
			disjunction.or(subQuery1.notExists());
			disjunction.or(subQuery2.exists());

			aQuery.where(disjunction.getValue());
		}

		if (aSalesmanId != null) {
			aQuery.where(aSaleRegistrationMetadata.salesman.salesmanId.eq(aSalesmanId));
		}

		if (StringUtils.isNotEmpty(aCommissionNumber)) {
			aQuery.where(aSaleRegistrationMetadata.commissionNumber.eq(aCommissionNumber));
		}
		if (aCommissionYear != null) {
			aQuery.where(aSaleRegistrationMetadata.commissionYear.eq(aCommissionYear));
		}

		if (aRegistrationStartDate != null || aRegistrationEndDate != null || aSellingStartDate != null || aSellingEndDate != null) {
			if (aRegistrationOrSellingDate == null) {
				throw new IllegalStateException("aForceDateConditions can not be null!");
			}

			BooleanBuilder booleanBuilder = new BooleanBuilder();

			if (aRegistrationStartDate != null || aRegistrationEndDate != null) {
				Predicate predicate = aSaleRegistrationMetadata.registrationDate.between(aRegistrationStartDate, aRegistrationEndDate);
				if (aRegistrationOrSellingDate) {
					booleanBuilder.or(predicate);
				}
				else {
					booleanBuilder.and(predicate);
				}
			}

			if (aSellingStartDate != null || aSellingEndDate != null) {
				Predicate predicate = aSaleRegistrationMetadata.registrationDate.between(aSellingStartDate, aSellingEndDate);
				if (aRegistrationOrSellingDate) {
					booleanBuilder.or(predicate);
				}
				else {
					booleanBuilder.and(predicate);
				}
			}

			aQuery.where(booleanBuilder.getValue());
		}

		if (aSaleRegistrationState != null) {
			aQuery.where(aSaleRegistrationMetadata.registrationState.eq(aSaleRegistrationState));
		}

		if (aRegistrationStateChangedAtStartDate != null || aRegistrationStateChangedAtEndDate != null) {
			aQuery.where(aSaleRegistrationMetadata.registrationStateChangedAt.between(
					aRegistrationStateChangedAtStartDate, aRegistrationStateChangedAtEndDate));
		}

		if (aOnlyIncompleteSaleRegistrations) {
			BooleanBuilder disjunction = new BooleanBuilder();

			BooleanBuilder conjunction = new BooleanBuilder();
			conjunction.and(aSaleRegistrationMetadata.catalogUpe.isNull());
			conjunction.and(aSaleRegistrationMetadata.invoiceUpe.isNull());

			disjunction.or(conjunction);
			disjunction.or(aSaleRegistrationMetadata.sellingDate.isNull());
			disjunction.or(aSaleRegistrationMetadata.carType.isNull());

			aQuery.where(disjunction.getValue());
		}

		if (aUpdatedCarDataExist != null) {
			if (aUpdatedCarDataExist) {
				aQuery.where(aSaleRegistrationMetadata.externalCarChangedAt.isNull()
						.or(aSaleRegistrationMetadata.externalGsCar.changedAt.gt(aSaleRegistrationMetadata.externalCarChangedAt)));
			}
			else {
				BCcgExternalGsCarEOMetadata externalGsCarMetadata = BCcgExternalGsCarEOMetadata.externalGsCar;
				aQuery.leftJoin(aSaleRegistrationMetadata.externalGsCar, externalGsCarMetadata);

				aQuery.where(externalGsCarMetadata.changedAt.isNull()
						.or(externalGsCarMetadata.changedAt.loe(aSaleRegistrationMetadata.externalCarChangedAt)));
			}
		}
	}

	private void appendCompetitionQuery(
			HibernateQuery<BCcSaleRegistrationEO> aQuery, BCcgSaleRegistrationEOMetadata aSaleRegistrationMetadata, BCcDataId aCompetitionId) {

		HibernateQuery<BCcSaleEvaluationEO> saleEvaluationSubQuery = createSaleEvaluationQuery(
				aCompetitionId, null, aSaleRegistrationMetadata);
		aQuery.where(saleEvaluationSubQuery.exists());
	}

	private HibernateQuery<BCcSaleEvaluationEO> createSaleEvaluationQuery(
			BCcDataId aCompetitionId, Integer aSaleEvaluationPoints, BCcgSaleRegistrationEOMetadata aSaleRegistrationMetadata) {

		BCcgSaleEvaluationEOMetadata saleEvaluationMetadata = BCcgSaleEvaluationEOMetadata.saleEvaluation;
		HibernateQuery<BCcSaleEvaluationEO> query = createDetachedQueryFrom(saleEvaluationMetadata);

		query.where(saleEvaluationMetadata.saleRegistration.saleRegistrationId.eq(aSaleRegistrationMetadata.saleRegistrationId));

		if (aCompetitionId != null) {
			query.where(saleEvaluationMetadata.saleEvaluationGroup.salesCompetition.competitionId.eq(aCompetitionId));
		}

		if (aSaleEvaluationPoints != null) {
			query.where(saleEvaluationMetadata.points.eq(aSaleEvaluationPoints));
		}

		return query;
	}

	@Override
	public Map<String, Long> getCarLineCodeSaleRegistrationCountMap(BCcDataId aCompetitionId) {
		BCcgSaleEvaluationEOMetadata saleEvaluationMetadata = BCcgSaleEvaluationEOMetadata.saleEvaluation;
		HibernateQuery<BCcSaleEvaluationEO> query = createDetachedQueryFrom(saleEvaluationMetadata);

		query.where(saleEvaluationMetadata.saleEvaluationGroup.salesCompetition.competitionId.eq(aCompetitionId));

		Map<String, Long> map = getAsKeyValueProjection(
				query, saleEvaluationMetadata.saleRegistration.carModelCode.substring(1, 3), saleEvaluationMetadata.saleEvaluationId.count());

		return map;
	}

	@Override
	public Map<String, Long> getCustomerCategoryCodeSaleRegistrationCountMap(BCcDataId aCompetitionId) {
		BCcgSaleEvaluationEOMetadata saleEvaluationMetadata = BCcgSaleEvaluationEOMetadata.saleEvaluation;
		HibernateQuery<BCcSaleEvaluationEO> query = createDetachedQueryFrom(saleEvaluationMetadata);

		query.where(saleEvaluationMetadata.saleEvaluationGroup.salesCompetition.competitionId.eq(aCompetitionId));

		Map<String, Long> map = getAsKeyValueProjection(
				query, saleEvaluationMetadata.saleRegistration.customerCategoryCode, saleEvaluationMetadata.saleEvaluationId.count());

		return map;
	}

	@Override
	public Long getAvailableSaleRegistrationCount(
			Collection<BCiSaleRegistrationValidityRestrictionOTO> aSaleRegistrationValidityRestrictionCollection) {

		BCcgExternalGsCarEOMetadata externalGsCarMetadata = BCcgExternalGsCarEOMetadata.externalGsCar;
		HibernateQuery<BCcExternalGsCarEO> query = createDetachedQueryFrom(externalGsCarMetadata);

		if (aSaleRegistrationValidityRestrictionCollection != null && !aSaleRegistrationValidityRestrictionCollection.isEmpty()) {
			BooleanBuilder disjunction = new BooleanBuilder();
			for (BCiSaleRegistrationValidityRestrictionOTO saleRegistrationValidityRestrictionOTO : aSaleRegistrationValidityRestrictionCollection) {
				appendExternalCarRestriction(
						disjunction,
						externalGsCarMetadata,
						saleRegistrationValidityRestrictionOTO.getSellingStartDate(),
						saleRegistrationValidityRestrictionOTO.getSellingEndDate(),
						saleRegistrationValidityRestrictionOTO.getCarBrand(),
						saleRegistrationValidityRestrictionOTO.getCustomerCategoryCodeSet(),
						saleRegistrationValidityRestrictionOTO.getCarLineCodeSet(),
						saleRegistrationValidityRestrictionOTO.getExcludedCarLineCodeSet(),
						saleRegistrationValidityRestrictionOTO.getRequiredPrCodeSet(),
						saleRegistrationValidityRestrictionOTO.getInvalidCustomerNameSet());
			}
			query.where(disjunction.getValue());
		}

		Long count = getCount(query);
		return count;
	}

	private void appendExternalCarRestriction(
			BooleanBuilder aDisjunction,
			BCcgExternalGsCarEOMetadata aExternalGsCarMetadata,
			Date aSellingStartDate,
			Date aSellingEndDate,
			BCnCarBrand aCarBrand,
			Set<String> aCustomerCategoryCodeSet,
			Set<String> aCarLineCodeSet,
			Set<String> aExcludedCarLineCodeSet,
			Set<String> aRequiredPrCodeSet,
			Set<String> aExcludedCustomerNameSet) {

		BooleanBuilder conjunction = new BooleanBuilder();

		if (aSellingStartDate != null || aSellingEndDate != null) {
			conjunction.and(aExternalGsCarMetadata.sellingDate.between(aSellingStartDate, aSellingEndDate));
		}
		if (aCustomerCategoryCodeSet != null) {
			conjunction.and(aExternalGsCarMetadata.customerCategoryCode.in(aCustomerCategoryCodeSet, true));
		}
		if (aCarBrand != null) {
			conjunction.and(aExternalGsCarMetadata.carBrand.eq(aCarBrand));
		}
		if (aCarLineCodeSet != null && !aCarLineCodeSet.isEmpty()) {
			BooleanBuilder disjunction = new BooleanBuilder();
			for (String carLineCode : aCarLineCodeSet) {
				disjunction.or(aExternalGsCarMetadata.carModelCode.startsWithIgnoreCase(carLineCode));
			}
			conjunction.and(disjunction);
		}
		if (aExcludedCarLineCodeSet != null && !aExcludedCarLineCodeSet.isEmpty()) {
			for (String excludedCarLineCode : aExcludedCarLineCodeSet) {
				conjunction.and(aExternalGsCarMetadata.carModelCode.startsWithIgnoreCase(excludedCarLineCode).not());
			}
		}
		if (aRequiredPrCodeSet != null && !aRequiredPrCodeSet.isEmpty()) {
			for (String prCode : aRequiredPrCodeSet) {
				conjunction.and(aExternalGsCarMetadata.carPrCodes.containsIgnoreCase(prCode));
			}
		}
		if (aExcludedCustomerNameSet != null && !aExcludedCustomerNameSet.isEmpty()) {
			BooleanBuilder disjunction = new BooleanBuilder();
			for (String customerName : aExcludedCustomerNameSet) {
				disjunction.or(aExternalGsCarMetadata.customerName1.likeIgnoreCase(customerName));
			}
			conjunction.and(disjunction.not().getValue());
		}

		aDisjunction.or(conjunction);
	}

	@Override
	public BCcExternalGsCarEO findExternalGsCar(String aCommissionNumber, Integer aCommissionYear) {
		BCcgExternalGsCarEOMetadata externalGsCarMetadata = BCcgExternalGsCarEOMetadata.externalGsCar;
		HibernateQuery<BCcExternalGsCarEO> query = createDetachedQueryFrom(externalGsCarMetadata);

		query.where(externalGsCarMetadata.commissionNumber.eq(aCommissionNumber));
		query.where(externalGsCarMetadata.commissionYear.eq(aCommissionYear));

		BCcExternalGsCarEO externalGsCarEO = findUniqueByQuery(query, false);

		return externalGsCarEO;
	}

	@Override
	public BCcExternalGsCarEO findExternalGsCar(String aVin) {
		BCcgExternalGsCarEOMetadata externalGsCarMetadata = BCcgExternalGsCarEOMetadata.externalGsCar;
		HibernateQuery<BCcExternalGsCarEO> query = createDetachedQueryFrom(externalGsCarMetadata);

		query.where(externalGsCarMetadata.vin.eq(aVin));

		BCcExternalGsCarEO externalGsCarEO = findUniqueByQuery(query, false);

		return externalGsCarEO;
	}

	@Override
	public List<BCcExternalGsCarEO> getExternalGsCarList(
			BCcDataId aAssignedSalesmanId,
			String aSalesmanNumber,
			Date aSellingDateFrom,
			Date aSellingDateTo,
			Collection<String> aDealerNumberCollection,
			String aCustomerCategoryCode,
			BCcDataId aDepartmentId,
			Boolean aValidSaleRegistrationExist) {

		BCcgExternalGsCarEOMetadata externalGsCarMetadata = BCcgExternalGsCarEOMetadata.externalGsCar;
		HibernateQuery<BCcExternalGsCarEO> query = createDetachedQueryFrom(externalGsCarMetadata);

		if (aSalesmanNumber != null) {
			query.where(externalGsCarMetadata.salesmanNumber.eq(aSalesmanNumber));
		}

		if (aSellingDateFrom != null) {
			query.where(externalGsCarMetadata.sellingDate.goe(aSellingDateFrom));
		}

		if (aSellingDateTo != null) {
			query.where(externalGsCarMetadata.sellingDate.loe(aSellingDateTo));
		}

		if (aDealerNumberCollection != null) {
			query.where(externalGsCarMetadata.dealerNumber.in(aDealerNumberCollection, false));
		}

		if (StringUtils.isNotEmpty(aCustomerCategoryCode)) {
			query.where(externalGsCarMetadata.customerCategoryCode.eq(aCustomerCategoryCode));
		}

		if (aAssignedSalesmanId != null) {
			BCcgExternalUnassignedGsCarEOMetadata externalUnassignedGsCarMetadata = BCcgExternalUnassignedGsCarEOMetadata.externalUnassignedGsCar;
			HibernateQuery<BCcExternalUnassignedGsCarEO> subQuery = createDetachedQueryFrom(externalUnassignedGsCarMetadata);

			subQuery.where(externalUnassignedGsCarMetadata.commissionNumber.eq(externalGsCarMetadata.commissionNumber));
			subQuery.where(externalUnassignedGsCarMetadata.commissionYear.eq(externalGsCarMetadata.commissionYear));
			subQuery.where(externalUnassignedGsCarMetadata.salesman.salesmanId.eq(aAssignedSalesmanId));

			subQuery.select(externalUnassignedGsCarMetadata.unassignedGsCarId);

			query.where(subQuery.notExists());
		}

		if (aValidSaleRegistrationExist != null) {
			BCcgSaleRegistrationEOMetadata saleRegistrationMetadata = BCcgSaleRegistrationEOMetadata.saleRegistration;
			HibernateQuery<BCcSaleRegistrationEO> subQuery = createDetachedQueryFrom(saleRegistrationMetadata);

			subQuery.where(saleRegistrationMetadata.registrationState.eq(BCnSaleRegistrationState.VALID));

			if (aDepartmentId != null) {
				subQuery.where(saleRegistrationMetadata.department.departmentId.eq(aDepartmentId));
			}

			subQuery.where(saleRegistrationMetadata.commissionNumber.eq(externalGsCarMetadata.commissionNumber));
			subQuery.where(saleRegistrationMetadata.commissionYear.eq(externalGsCarMetadata.commissionYear));

			subQuery.select(saleRegistrationMetadata.saleRegistrationId);

			if (aValidSaleRegistrationExist) {
				query.where(subQuery.exists());
			}
			else {
				query.where(subQuery.notExists());
			}
		}
		else if (aDepartmentId != null) {
			throw new IllegalArgumentException("aValidSaleRegistrationExist can not be null !");
		}

		query.orderBy(externalGsCarMetadata.sellingDate.desc());

		List<BCcExternalGsCarEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public BCcExternalUnassignedGsCarEO insertExternalUnassignedGsCar(BCcExternalUnassignedGsCarEO aExternalUnassignedGsCarEO) {
		BCcExternalUnassignedGsCarEO externalUnassignedGsCarEO = insertData(aExternalUnassignedGsCarEO, true);
		return externalUnassignedGsCarEO;
	}

	@Override
	public List<BCcSaleRegistrationForGridEO> getSaleRegistrationForGridList(
			BCcDataId aDepartmentId, String aCommissionNumber, Integer aCommissionYear, String aVin) {

		BCcgSaleRegistrationForGridEOMetadata saleRegistrationForGridMetadata = BCcgSaleRegistrationForGridEOMetadata.saleRegistrationForGrid;
		HibernateQuery<BCcSaleRegistrationForGridEO> query = createDetachedQueryFrom(saleRegistrationForGridMetadata);

		if (aVin == null && (aCommissionNumber == null || aCommissionYear == null)) {
			throw new IllegalArgumentException("Invalid sale registration identifiers!");
		}

		if (aDepartmentId != null) {
			query.where(saleRegistrationForGridMetadata.departmentId.eq(aDepartmentId));
		}

		if (aCommissionNumber != null) {
			query.where(saleRegistrationForGridMetadata.commissionNumber.eq(aCommissionNumber));
		}

		if (aCommissionYear != null) {
			query.where(saleRegistrationForGridMetadata.commissionYear.eq(aCommissionYear));
		}

		if (aVin != null) {
			query.where(saleRegistrationForGridMetadata.vin.eq(aVin));
		}

		List<BCcSaleRegistrationForGridEO> list = findAll(query);

		return list;
	}

	@Override
	public BCcSaleRegistrationForGridEO getSaleRegistrationForGrid(BCcDataId aSaleRegistrationId) {
		BCcSaleRegistrationForGridEO saleRegistrationForGridEO = resolveData(
				BCcSaleRegistrationForGridEO.class,
				aSaleRegistrationId,
				LockMode.NONE);
		return saleRegistrationForGridEO;
	}

	@Override
	public List<BCiSaleRegistrationItemOTO> getSaleRegistrationItemList(
			BCcDataId aDepartmentId, BCcDataId aSalesmanId,
			Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			BCiDataFilterITO<?> aDataFilter) {

		BCcSaleRegistrationForGridQueryBuilder queryBuilder = createSaleRegistrationForGridQueryBuilder(
				aDepartmentId, aSalesmanId, aYear, aSaleRegistrationFilterType);

		HibernateQuery<BCiSaleRegistrationItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiSaleRegistrationItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getSaleRegistrationCount(
			BCcDataId aDepartmentId,
			BCcDataId aSalesmanId,
			Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			BCiDataFilterITO<?> aDataFilter) {

		BCcSaleRegistrationForGridQueryBuilder queryBuilder = createSaleRegistrationForGridQueryBuilder(
				aDepartmentId, aSalesmanId, aYear, aSaleRegistrationFilterType);

		HibernateQuery<BCiSaleRegistrationItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	@Override
	public BCiRecordPositionInResultSetOTO getSaleRegistrationPositionByFilter(
			BCcDataId aSaleRegistrationId,
			BCcDataId aDepartmentId, BCcDataId aSalesmanId,
			Integer aYear,
			BCnSaleRegistrationFilterType aSaleRegistrationFilterType,
			BCiDataFilterITO<?> aDataFilter) {

		BCcSaleRegistrationForGridQueryBuilder queryBuilder = createSaleRegistrationForGridQueryBuilder(
				aDepartmentId, aSalesmanId, aYear, aSaleRegistrationFilterType);

		HibernateQuery<BCiSaleRegistrationItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, true);

		BCcgSaleRegistrationForGridEOMetadata saleRegistrationForGridMetadata = queryBuilder.getSaleRegistrationForGridMetadata();

		BCiRecordPositionInResultSetOTO recordPositionInResultSetOTO = resolveRecordPositionInResultSet(
				query.select(saleRegistrationForGridMetadata.saleRegistrationId),
				saleRegistrationForGridMetadata.saleRegistrationId,
				aSaleRegistrationId,
				aDataFilter.getRecordCount());

		return recordPositionInResultSetOTO;
	}

	@Override
	public List<BCiCompetitionSaleRegistrationItemOTO> getCompetitionSaleRegistrationItemList(
			BCcDataId aDepartmentId, BCcDataId aSalesmanId, BCcDataId aCompetitionId, BCiDataFilterITO<?> aDataFilter) {

		BCcCompetitionSaleRegistrationForGridQueryBuilder queryBuilder = createCompetitionSaleRegistrationQueryBuilder(
				aDepartmentId, aSalesmanId, aCompetitionId);

		HibernateQuery<BCiCompetitionSaleRegistrationItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, true, true);

		List<BCiCompetitionSaleRegistrationItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getCompetitionSaleRegistrationCount(
			BCcDataId aDepartmentId, BCcDataId aSalesmanId, BCcDataId aCompetitionId, BCiDataFilterITO<?> aDataFilter) {

		BCcCompetitionSaleRegistrationForGridQueryBuilder queryBuilder = createCompetitionSaleRegistrationQueryBuilder(
				aDepartmentId, aSalesmanId, aCompetitionId);

		HibernateQuery<BCiCompetitionSaleRegistrationItemOTO> query = queryBuilder.buildQuery(
				null, aDataFilter, false, false);

		Long count = getCount(query);
		return count;
	}

	private BCcSaleRegistrationForGridQueryBuilder createSaleRegistrationForGridQueryBuilder(
			BCcDataId aDepartmentId, BCcDataId aSalesmanId, Integer aYear, BCnSaleRegistrationFilterType aSaleRegistrationFilterType) {

		BCcSaleRegistrationForGridQueryBuilder queryBuilder = new BCcSaleRegistrationForGridQueryBuilder(
				aDepartmentId, aSalesmanId, aYear, aSaleRegistrationFilterType);

		return queryBuilder;
	}

	private BCcCompetitionSaleRegistrationForGridQueryBuilder createCompetitionSaleRegistrationQueryBuilder(
			BCcDataId aDepartmentId, BCcDataId aSalesmanId, BCcDataId aCompetitionId) {

		BCcCompetitionSaleRegistrationForGridQueryBuilder queryBuilder = new BCcCompetitionSaleRegistrationForGridQueryBuilder(
				aDepartmentId, aSalesmanId, aCompetitionId);

		return queryBuilder;
	}

}
