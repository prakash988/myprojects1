package com.bcpraha.prj.psafs.dal.dao.dealer;

import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerPersonItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactParticipantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerLogEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcExternalDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerPersonEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgExternalDealerPersonEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalesAreaEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.DateTimeExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcDealerDAO}
 * </p>
 * <p>
 * Description: Dealer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/8/2020 9:40 AM
 */
@Repository
public class BCcDealerDAO extends BCcCommonDAO implements BCiDealerDAO {
	@Override
	public BCcDealerEO getDealer(BCcDataId aDealerId, LockMode aLockMode) {
		BCcDealerEO dealerEO = resolveData(BCcDealerEO.class, aDealerId, aLockMode);
		return dealerEO;
	}

	@Override
	public BCcDealerEO findDealerByRrdiNumber(BCcDataId aMarketMandantId, String aRrdiNumber) {

		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.rrdiNumber.eq(aRrdiNumber));

		BCcDealerEO dealerEO = findUniqueByQuery(query, false);
		return dealerEO;
	}

	@Override
	public BCcDealerEO findDealerByFrrBrsNumber(BCcDataId aMarketMandantId, String aFrrBrsNumber) {
		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.frrBrsNumber.startsWithIgnoreCase(aFrrBrsNumber));

		BCcDealerEO dealerEO = findUniqueByQuery(query, false);
		return dealerEO;
	}

	@Override
	public BCcDealerEO findDealerByWebDacNumber(BCcDataId aMarketMandantId, String aWebDacNumber) {
		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.webDacNumber.eq(aWebDacNumber));
		query.where(metadata.active.eq(true));

		BCcDealerEO dealerEO = findUniqueByQuery(query, false);
		return dealerEO;
	}

	@Override
	public BCcDealerEO insertDealer(BCcDealerEO aDealerEO) {
		BCcDealerEO dealerEO = insertData(aDealerEO, true);
		return dealerEO;
	}

	@Override
	public void deleteDealer(BCcDealerEO aDealerEO) {
		deleteData(aDealerEO);
	}

	@Override
	public List<BCcDealerEO> getDealerListForUser(
			BCcDataId aMandantId,
			BCcDataId aUserId,
			Boolean aDealerPersonActive,
			Boolean aUserActive) {

		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.mandant.mandantId.eq(aMandantId));

		// Sub-query
		BCcgDealerPersonEOMetadata dealerPersonMetadata = BCcgDealerPersonEOMetadata.dealerPerson;
		HibernateQuery<BCcDealerPersonEO> subQuery = createDetachedQueryFrom(dealerPersonMetadata);

		if (aDealerPersonActive != null) {
			subQuery.where(dealerPersonMetadata.active.eq(aDealerPersonActive));
		}

		subQuery.where(dealerPersonMetadata.dealer.dealerId.eq(metadata.dealerId));

		if (aUserActive != null) {
			subQuery.where(dealerPersonMetadata.user.active.eq(aUserActive));
		}

		subQuery.where(dealerPersonMetadata.user.userId.eq(aUserId));

		subQuery.select(dealerPersonMetadata.dealerPersonId);
		query.where(subQuery.exists());

		List<BCcDealerEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCcDealerEO> getDealerList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aMarketMandantId,
			List<BCcDataId> aDealerIdList,
			Collection<BCcDataId> aExcludedDealerIdCollection,
			String aFrrBrsNumber,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			Boolean aActive,
			String aSearchPattern) {

		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDealerListQuery(
				metadata,
				aMarketMandantCondition,
				aMarketId,
				aMandantId,
				aMarketMandantId,
				aDealerIdList,
				aExcludedDealerIdCollection,
				aFrrBrsNumber,
				aMainDealerId,
				aIncludeMainDealer,
				aOnlyMainDealer,
				aActive,
				aSearchPattern);

		List<BCcDealerEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public List<BCcDataId> getDealerIdList(
			BCcDataId aMarketMandantId,
			Boolean aActive,
			BCcDateRange aTerminatedAt,
			BCcDataId aMinimalDealerId,
			Integer aRecordCount) {

		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		if (aMinimalDealerId != null) {
			query.where(metadata.dealerId.gt(aMinimalDealerId));
		}

		BooleanBuilder booleanBuilder = new BooleanBuilder();
		if (aTerminatedAt != null) {
			BCcgSalesAreaEOMetadata salesAreaMetadata = BCcgSalesAreaEOMetadata.salesArea;
			query.leftJoin(metadata.salesArea, salesAreaMetadata);

			BCcgDealerSalesAreaEOMetadata dealerSalesAreaMetadata = BCcgDealerSalesAreaEOMetadata.dealerSalesArea;
			query.leftJoin(dealerSalesAreaMetadata).on(dealerSalesAreaMetadata.dealer.eq(metadata).and(salesAreaMetadata.eq(
					dealerSalesAreaMetadata.salesArea)));

			booleanBuilder.or(salesAreaMetadata.isNull());
			booleanBuilder.or(dealerSalesAreaMetadata.isNull());
			booleanBuilder.or(dealerSalesAreaMetadata.validUntil.between(aTerminatedAt));
			booleanBuilder.or(salesAreaMetadata.validUntil.between(aTerminatedAt));

			DateTimeExpression<Date> terminatedAtExpression = new CaseBuilder().when(metadata.usedBusinessType.eq(BCnDealerBusinessType.NEW_CARS))
					.then(metadata.newCarsActivitiesTerminatedAt)
					.otherwise(metadata.commercialCarsActivitiesTerminatedAt);

			booleanBuilder.or(terminatedAtExpression.between(aTerminatedAt.getStartDate(), aTerminatedAt.getEndDate()));
			query.where(booleanBuilder);
		}

		query.orderBy(metadata.dealerId.asc());

		return findAll(query.select(metadata.dealerId));
	}

	@Override
	public List<BCcDataId> getDealerIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aMarketMandantId,
			BCcDataId aMainDealerId,
			List<BCcDataId> aDealerIdList,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			Boolean aActive,
			String aSearchPattern) {

		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDealerListQuery(
				metadata,
				aMarketMandantCondition,
				aMarketId,
				aMandantId,
				aMarketMandantId,
				aDealerIdList,
				null,
				null,
				aMainDealerId,
				aIncludeMainDealer,
				aOnlyMainDealer,
				aActive,
				aSearchPattern);

		List<BCcDataId> recordList = findAll(query.select(metadata.dealerId));
		return recordList;
	}

	@Override
	public Long countDealers(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aMarketMandantId,
			List<BCcDataId> aDealerIdList,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			Boolean aActive,
			String aSearchPattern) {

		BCcgDealerEOMetadata metadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDealerListQuery(
				metadata,
				aMarketMandantCondition,
				aMarketId,
				aMandantId,
				aMarketMandantId,
				aDealerIdList,
				null,
				null,
				aMainDealerId,
				aIncludeMainDealer,
				aOnlyMainDealer,
				aActive,
				aSearchPattern);

		Long result = this.getCount(query);
		return result;
	}

	private HibernateQuery<BCcDealerEO> createDealerListQuery(
			BCcgDealerEOMetadata aMetadata,
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aMarketId,
			BCcDataId aMandantId,
			BCcDataId aMarketMandantId,
			List<BCcDataId> aDealerIdList,
			Collection<BCcDataId> aExcludedDealerIdCollection,
			String aFrrBrsNumber,
			BCcDataId aMainDealerId,
			Boolean aIncludeMainDealer,
			Boolean aOnlyMainDealer,
			Boolean aActive,
			String aSearchPattern) {

		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(aMetadata);

		BCsCommonDaoUtils.appendMarketMandantCondition(query, aMarketMandantCondition, aMetadata.marketMandant, null);

		if (aMarketId != null) {
			query.where(aMetadata.marketMandant.market.marketId.eq(aMarketId));
		}

		if (aMandantId != null) {
			query.where(aMetadata.marketMandant.mandant.mandantId.eq(aMandantId));
		}

		if (aMarketMandantId != null) {
			query.where(aMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aDealerIdList != null) {
			query.where(aMetadata.dealerId.in(aDealerIdList, false));
		}
		if (aExcludedDealerIdCollection != null && !aExcludedDealerIdCollection.isEmpty()) {
			query.where(aMetadata.dealerId.notIn(aExcludedDealerIdCollection));
		}
		if (aFrrBrsNumber != null) {
			query.where(aMetadata.frrBrsNumber.startsWithIgnoreCase(aFrrBrsNumber));
		}
		if (aMainDealerId != null) {
			BooleanExpression expression = aMetadata.mainDealer.dealerId.eq(aMainDealerId);
			if (Boolean.TRUE.equals(aIncludeMainDealer)) {
				expression = expression.or(aMetadata.dealerId.eq(aMainDealerId));
			}
			query.where(expression);
		}

		if (Boolean.TRUE.equals(aOnlyMainDealer)) {
			BCcgDealerEOMetadata mainDealer = new BCcgDealerEOMetadata("mainDealer");
			query.leftJoin(aMetadata.mainDealer, mainDealer);
			query.where(mainDealer.dealerId.isNull());
		}

		if (aActive != null) {
			query.where(aMetadata.active.eq(aActive));
		}

		if ((aSearchPattern != null) && (aSearchPattern.length() > 0)) {
			query.where(aMetadata.dealerNumber.startsWithIgnoreCase(aSearchPattern)
					.or(aMetadata.dealerName.containsIgnoreCase(aSearchPattern))
					.or(aMetadata.city.startsWithIgnoreCase(aSearchPattern)));
		}

		return query;
	}

	@Override
	public BCiDealerItemOTO getDealerItem(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCcDataId aDealerId) {

		BCcDealerForGridQueryBuilder queryBuilder = createDealerForGridQueryBuilder(aMarketMandantCondition, null);
		HibernateQuery<BCiDealerItemOTO> query = queryBuilder.buildQuery(aDealerId);

		List<BCiDealerItemOTO> list = findAll(query);

		if (list.isEmpty()) {
			return null;
		}

		return list.get(0);
	}

	@Override
	public List<BCiDealerItemOTO> getDealerItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcDealerForGridQueryBuilder queryBuilder = createDealerForGridQueryBuilder(
				aMarketMandantCondition,
				aDealerIdList);
		HibernateQuery<BCiDealerItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiDealerItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getDealerItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList,
			BCiDataFilterITO<?> aDataFilter) {

		BCcDealerForGridQueryBuilder queryBuilder = createDealerForGridQueryBuilder(
				aMarketMandantCondition,
				aDealerIdList);
		HibernateQuery<BCiDealerItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcDealerForGridQueryBuilder createDealerForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList) {

		BCcDealerForGridQueryBuilder queryBuilder = new BCcDealerForGridQueryBuilder(aMarketMandantCondition, aDealerIdList);

		return queryBuilder;

	}

	@Override
	public BCcExternalDealerEO insertExternalDealer(BCcExternalDealerEO aExternalDealerEO) {
		BCcExternalDealerEO externalDealerEO = insertData(aExternalDealerEO, true);
		return externalDealerEO;
	}

	@Override
	public BCcExternalDealerLogEO insertExternalDealerLog(BCcExternalDealerLogEO aExternalDealerLogEO) {
		BCcExternalDealerLogEO externalDealerLogEO = insertData(aExternalDealerLogEO, true);
		externalDealerLogEO.getExternalDealer().getExternalLogCollection().add(externalDealerLogEO);

		return externalDealerLogEO;
	}

	@Override
	public BCcDealerPersonEO getDealerPerson(BCcDataId aDealerPersonId, LockMode aLockMode) {
		BCcDealerPersonEO dealerPersonEO = resolveData(BCcDealerPersonEO.class, aDealerPersonId, aLockMode);
		return dealerPersonEO;
	}

	@Override
	public BCcDealerPersonEO findDealerPerson(BCcDataId aDealerId, String aFirstName, String aLastName) {

		BCcgDealerPersonEOMetadata metadata = BCcgDealerPersonEOMetadata.dealerPerson;
		HibernateQuery<BCcDealerPersonEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.dealer.dealerId.eq(aDealerId));
		query.where(metadata.firstName.eq(aFirstName));
		query.where(metadata.lastName.eq(aLastName));

		List<BCcDealerPersonEO> dealerPersonList = findAll(query);
		if (dealerPersonList.size() == 1) {
			return dealerPersonList.get(0);
		}
		else {
			return null;
		}
	}

	@Override
	public BCcDealerPersonEO findDealerPerson(BCcDataId aDealerId, BCcDataId aUserId) {
		BCcgDealerPersonEOMetadata metadata = BCcgDealerPersonEOMetadata.dealerPerson;
		HibernateQuery<BCcDealerPersonEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.dealer.dealerId.eq(aDealerId));
		query.where(metadata.user.userId.eq(aUserId));

		BCcDealerPersonEO dealerPersonEO = findUniqueByQuery(query, false);
		return dealerPersonEO;
	}

	@Override
	public BCcDealerPersonEO findDealerPerson(BCcDataId aMarketId, BCcDataId aMandantId, BCcDataId aUserId) {
		BCcgDealerPersonEOMetadata metadata = BCcgDealerPersonEOMetadata.dealerPerson;
		HibernateQuery<BCcDealerPersonEO> query = createDetachedQueryFrom(metadata);

		BCcgMarketMandantEOMetadata marketMandantMetadata = BCcgMarketMandantEOMetadata.marketMandant;
		query.innerJoin(metadata.dealer.marketMandant, marketMandantMetadata);

		query.where(marketMandantMetadata.market.marketId.eq(aMarketId));
		query.where(marketMandantMetadata.mandant.mandantId.eq(aMandantId));
		query.where(metadata.user.userId.eq(aUserId));

		BCcDealerPersonEO dealerPersonEO = findUniqueByQuery(query, false);
		return dealerPersonEO;
	}

	@Override
	public List<BCcDealerPersonEO> resolveDealerPersonList(BCcDataId aUserId) {

		BCcgDealerPersonEOMetadata metadata = BCcgDealerPersonEOMetadata.dealerPerson;
		HibernateQuery<BCcDealerPersonEO> query = createDetachedQueryFrom(metadata);

		if (aUserId != null) {
			query.where(metadata.user.userId.eq(aUserId));
		}

		List<BCcDealerPersonEO> dealerPersonList = findAll(query);
		return dealerPersonList;
	}

	@Override
	public boolean resolveIsDealerPersonReferenced(BCcDataId aDealerPersonId) {

		boolean referenced = BCsQueryDslDaoUtils.resolveIsDataReferenced(
				Collections.singletonList(BCcgContactParticipantEOMetadata.contactParticipant),
				Collections.singletonList(
						BCcgContactParticipantEOMetadata.contactParticipant.dealerPerson.dealerPersonId),
				aDealerPersonId,
				getQueryDslTemplate());

		return referenced;
	}

	@Override
	public BCcDealerPersonEO insertDealerPerson(BCcDealerPersonEO aDealerPersonEO) {
		BCcDealerPersonEO dealerPersonEO = insertData(aDealerPersonEO, true);

		BCcDealerEO dealerEO = dealerPersonEO.getDealer();
		dealerEO.getDealerPersonCollection().add(dealerPersonEO);

		return dealerPersonEO;
	}

	@Override
	public void deleteDealerPerson(BCcDealerPersonEO aDealerPersonEO) {
		BCcDealerEO dealerEO = aDealerPersonEO.getDealer();
		dealerEO.getDealerPersonCollection().remove(aDealerPersonEO);

		deleteData(aDealerPersonEO);
	}

	@Override
	public List<BCcDealerPersonEO> resolveDealerPersonList(
			BCcDataId aDealerId,
			String aSearchPattern,
			Boolean aActive,
			Boolean aUserAttached) {

		BCcgDealerPersonEOMetadata metadata = BCcgDealerPersonEOMetadata.dealerPerson;
		HibernateQuery<BCcDealerPersonEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.dealer.dealerId.eq(aDealerId));

		if ((aSearchPattern != null) && (aSearchPattern.length() > 0)) {
			query.where(metadata.firstName.startsWithIgnoreCase(aSearchPattern).or(metadata.lastName.startsWithIgnoreCase(aSearchPattern)));
		}

		if (aActive != null) {
			query.where(metadata.active.eq(aActive));
		}

		if (aUserAttached != null) {
			if (aUserAttached) {
				query.where(metadata.user.isNotNull());
			}
			else {
				query.where(metadata.user.isNull());
			}
		}

		List<BCcDealerPersonEO> dealerPersonList = findAll(query.orderBy(metadata.lastName.asc()).orderBy(metadata.firstName.asc()));
		return dealerPersonList;
	}

	@Override
	public Long countDealerPersons(BCcDataId aMandantId, BCcDataId aDealerId) {

		BCcgDealerPersonEOMetadata metadata = BCcgDealerPersonEOMetadata.dealerPerson;
		HibernateQuery<BCcDealerPersonEO> query = createDetachedQueryFrom(metadata);

		if (aMandantId != null) {
			query.where(metadata.dealer.marketMandant.mandant.mandantId.eq(aMandantId));
		}

		if (aDealerId != null) {
			query.where(metadata.dealer.dealerId.eq(aDealerId));
		}

		Long result = getCount(query);
		return result;
	}

	@Override
	public List<BCiDealerPersonItemOTO> getDealerPersonItemList(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		BCcDealerPersonForGridQueryBuilder queryBuilder = createDealerPersonForGridQueryBuilder(aDealerId);
		HibernateQuery<BCiDealerPersonItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiDealerPersonItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getDealerPersonItemCount(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		BCcDealerPersonForGridQueryBuilder queryBuilder = createDealerPersonForGridQueryBuilder(aDealerId);
		HibernateQuery<BCiDealerPersonItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long result = getCount(query);
		return result;
	}

	private BCcDealerPersonForGridQueryBuilder createDealerPersonForGridQueryBuilder(BCcDataId aDealerId) {
		BCcDealerPersonForGridQueryBuilder queryBuilder = new BCcDealerPersonForGridQueryBuilder(aDealerId);
		return queryBuilder;
	}

	@Override
	public BCcExternalDealerPersonEO findExternalDealerPerson(BCcDataId aExternalSystemId, String aExternalDealerPersonIdent) {

		BCcgExternalDealerPersonEOMetadata metadata = BCcgExternalDealerPersonEOMetadata.externalDealerPerson;
		HibernateQuery<BCcExternalDealerPersonEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalDataIdent.eq(aExternalDealerPersonIdent));
		query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));

		BCcExternalDealerPersonEO externalDealerPersonEO = findUniqueByQuery(query, false);
		return externalDealerPersonEO;
	}

	@Override
	public String findLastExternalDealerPersonIdent(BCcDataId aExternalSystemId) {

		BCcgExternalDealerPersonEOMetadata metadata = BCcgExternalDealerPersonEOMetadata.externalDealerPerson;
		HibernateQuery<BCcExternalDealerPersonEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.externalSystem.externalSystemId.eq(aExternalSystemId));

		String result = findUniqueByQuery(query.select(metadata.externalDataIdent.max()), false);

		return result;
	}

	@Override
	public BCcExternalDealerPersonEO insertExternalDealerPerson(BCcExternalDealerPersonEO aExternalDealerPersonEO) {

		BCcExternalDealerPersonEO externalDealerPersonEO = insertData(aExternalDealerPersonEO, true);
		BCcDealerPersonEO dealerPersonEO = externalDealerPersonEO.getDealerPerson();
		dealerPersonEO.getExternalDealerPersonCollection().add(externalDealerPersonEO);

		return externalDealerPersonEO;
	}

	@Override
	public BCcDealerDocumentEO getDealerDocument(BCcDataId aDealerDocumentId, LockMode aLockMode) {
		BCcDealerDocumentEO dealerDocumentEO = resolveData(BCcDealerDocumentEO.class, aDealerDocumentId, aLockMode);
		return dealerDocumentEO;
	}

	@Override
	public BCcDealerDocumentEO insertDealerDocument(BCcDealerDocumentEO aDealerDocumentEO) {
		BCcDealerDocumentEO dealerDocumentEO = insertData(aDealerDocumentEO, true);

		BCcDealerEO dealerEO = dealerDocumentEO.getDealer();
		dealerEO.getDealerDocumentCollection().add(dealerDocumentEO);

		return dealerDocumentEO;
	}

	@Override
	public void deleteDealerDocument(BCcDealerDocumentEO aDealerDocumentEO) {
		BCcDealerEO dealerEO = aDealerDocumentEO.getDealer();
		dealerEO.getDealerDocumentCollection().remove(aDealerDocumentEO);

		deleteData(aDealerDocumentEO);
	}

	@Override
	public List<BCiDealerDocumentItemOTO> getDealerDocumentItemList(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		BCcDealerDocumentQueryBuilder queryBuilder = createDealerDocumentQueryBuilder(aDealerId);
		HibernateQuery<BCiDealerDocumentItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiDealerDocumentItemOTO> list = findAll(query, aDataFilter);
		return list;
	}

	@Override
	public Long getDealerDocumentItemCount(BCcDataId aDealerId, BCiDataFilterITO<?> aDataFilter) {

		BCcDealerDocumentQueryBuilder queryBuilder = createDealerDocumentQueryBuilder(aDealerId);
		HibernateQuery<BCiDealerDocumentItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = this.getCount(query);
		return count;
	}

	private BCcDealerDocumentQueryBuilder createDealerDocumentQueryBuilder(BCcDataId aDealerId) {
		BCcDealerDocumentQueryBuilder queryBuilder = new BCcDealerDocumentQueryBuilder(aDealerId);
		return queryBuilder;
	}

	@Override
	public BCcDealerSalesAreaEO insertDealerSalesArea(BCcDealerSalesAreaEO aDealerSalesAreaEO) {
		BCcDealerSalesAreaEO dealerSalesAreaEO = insertData(aDealerSalesAreaEO, true);
		dealerSalesAreaEO.getDealer().getDealerSalesAreaCollection().add(aDealerSalesAreaEO);
		return dealerSalesAreaEO;
	}

	@Override
	public void deleteDealerSalesArea(BCcDealerSalesAreaEO aDealerSalesAreaEO) {
		aDealerSalesAreaEO.getDealer().getDealerSalesAreaCollection().remove(aDealerSalesAreaEO);
		deleteData(aDealerSalesAreaEO);
	}
}

