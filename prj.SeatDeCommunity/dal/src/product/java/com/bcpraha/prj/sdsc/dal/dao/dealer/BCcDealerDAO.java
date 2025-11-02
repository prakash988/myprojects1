package com.bcpraha.prj.sdsc.dal.dao.dealer;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.dealer.BCcgDealerEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcDealerPartnershipEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcExternalGsDealerEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgDealerPartnershipEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgExternalGsDealerEOMetadata;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgExternalGsDealerGroupEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcDealerDAO}
 * </p>
 * <p>
 * Description: Dealer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2404 $
 * @date 2.6.2016 21:52:03
 */
@Repository
public class BCcDealerDAO extends BCcCommonDAO implements BCiDealerDAO {

	@Override
	public BCcDealerEO getDealer(BCcDataId aDealerId, LockMode aLockMode) {
		BCcDealerEO dealerEO = resolveData(BCcDealerEO.class, aDealerId, aLockMode);
		return dealerEO;
	}

	@Override
	public BCcDealerEO findDealer(String aDealerNumber) {
		BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(dealerMetadata);

		if (aDealerNumber == null) {
			return null;
		}

		query.where(dealerMetadata.dealerNumber.eq(aDealerNumber));

		BCcDealerEO dealerEO = findUniqueByQuery(query, false);
		return dealerEO;
	}

	@Override
	public BCcDealerEO findDealer(Long aExternalGsDealerIdent) {
		BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(dealerMetadata);

		if (aExternalGsDealerIdent == null) {
			query.where(dealerMetadata.externalDealer.isNull());
		}
		else {
			query.where(dealerMetadata.externalDealer.dealerIdent.eq(aExternalGsDealerIdent));
		}

		BCcDealerEO dealerEO = findUniqueByQuery(query, false);
		return dealerEO;
	}

	@Override
	public BCcDealerEO insertDealer(BCcDealerEO aDealerEO) {
		BCcDealerEO dealerEO = insertData(aDealerEO, true);
		return dealerEO;
	}

	@Override
	public List<BCcDealerEO> getDealerList() {
		BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(dealerMetadata);

		List<BCcDealerEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcDataId> getDealerIdList() {
		BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
		HibernateQuery<BCcDealerEO> query = createDetachedQueryFrom(dealerMetadata);

		List<BCcDataId> list = findAll(query.select(dealerMetadata.dealerId));
		return list;
	}

	/* Dealer partnership */

	@Override
	public BCcDealerPartnershipEO findDealerPartnership(Integer aYear, Long aExternalDealerGroupIdent) {
		BCcgDealerPartnershipEOMetadata dealerPartnershipMetadata = BCcgDealerPartnershipEOMetadata.dealerPartnership;
		HibernateQuery<BCcDealerPartnershipEO> query = createDetachedQueryFrom(dealerPartnershipMetadata);

		query.where(dealerPartnershipMetadata.year.eq(aYear));
		query.where(dealerPartnershipMetadata.externalDealerPartnershipIdent.eq(aExternalDealerGroupIdent));

		BCcDealerPartnershipEO dealerPartnershipEO = findUniqueByQuery(query, false);
		return dealerPartnershipEO;

	}

	@Override
	public BCcDealerPartnershipEO getDealerPartnership(BCcDataId aDealerPartnershipId, LockMode aLockMode) {
		BCcDealerPartnershipEO dealerPartnershipEO = resolveData(BCcDealerPartnershipEO.class, aDealerPartnershipId, aLockMode);
		return dealerPartnershipEO;
	}

	@Override
	public BCcDealerPartnershipEO insertDealerPartnership(BCcDealerPartnershipEO aDealerPartnershipEO) {
		BCcDealerPartnershipEO dealerPartnershipEO = insertData(aDealerPartnershipEO, true);

		for (BCcDealerEO dealerEO : dealerPartnershipEO.getDealerCollection()) {
			dealerEO.getDealerPartnershipCollection().add(dealerPartnershipEO);
		}

		return dealerPartnershipEO;
	}

	@Override
	public void deleteDealerPartnership(BCcDealerPartnershipEO aDealerPartnershipEO) {
		for (BCcDealerEO dealerEO : aDealerPartnershipEO.getDealerCollection()) {
			dealerEO.getDealerPartnershipCollection().remove(aDealerPartnershipEO);
		}

		deleteData(aDealerPartnershipEO);
	}

	@Override
	public List<BCcDealerPartnershipEO> getDealerPartnershipList() {
		BCcgDealerPartnershipEOMetadata dealerPartnershipMetadata = BCcgDealerPartnershipEOMetadata.dealerPartnership;
		HibernateQuery<BCcDealerPartnershipEO> query = createDetachedQueryFrom(dealerPartnershipMetadata);

		List<BCcDealerPartnershipEO> list = findAll(query);
		return list;
	}

	@Override
	public List<BCcDataId> getDealerPartnershipIdList() {
		BCcgDealerPartnershipEOMetadata dealerPartnershipMetadata = BCcgDealerPartnershipEOMetadata.dealerPartnership;
		HibernateQuery<BCcDealerPartnershipEO> query = createDetachedQueryFrom(dealerPartnershipMetadata);

		List<BCcDataId> result = findAll(query.select(dealerPartnershipMetadata.dealerPartnershipId));
		return result;
	}

	@Override
	public BCcExternalGsDealerEO findExternalGsDealer(Long aDealerIdent) {
		BCcgExternalGsDealerEOMetadata externalGsDealerMetadata = BCcgExternalGsDealerEOMetadata.externalGsDealer;
		HibernateQuery<BCcExternalGsDealerEO> query = createDetachedQueryFrom(externalGsDealerMetadata);

		query.where(externalGsDealerMetadata.dealerIdent.eq(aDealerIdent));

		BCcExternalGsDealerEO externalGsDealerEO = findUniqueByQuery(query, false);
		return externalGsDealerEO;
	}

	@Override
	public BCcExternalGsDealerEO findExternalGsDealer(String aDealerNumber) {
		BCcgExternalGsDealerEOMetadata externalGsDealerMetadata = BCcgExternalGsDealerEOMetadata.externalGsDealer;
		HibernateQuery<BCcExternalGsDealerEO> query = createDetachedQueryFrom(externalGsDealerMetadata);

		query.where(externalGsDealerMetadata.dealerNumber.eq(aDealerNumber));

		BCcExternalGsDealerEO externalGsDealerEO = findUniqueByQuery(query, false);
		return externalGsDealerEO;
	}

	@Override
	public List<BCcExternalGsDealerEO> getExternalGsDealerList(Long aDealerGroupId, Integer aYear) {
		BCcgExternalGsDealerEOMetadata externalGsDealerMetadata = BCcgExternalGsDealerEOMetadata.externalGsDealer;
		HibernateQuery<BCcExternalGsDealerEO> query = createDetachedQueryFrom(externalGsDealerMetadata);

		BCcgExternalGsDealerGroupEOMetadata externalGsDealerGroupMetadata = BCcgExternalGsDealerGroupEOMetadata.externalGsDealerGroup;
		HibernateQuery<BCcExternalGsDealerEO> subQuery = createDetachedQueryFrom(externalGsDealerGroupMetadata);

		subQuery.where(externalGsDealerGroupMetadata.dealer.dealerIdent.eq(externalGsDealerMetadata.dealerIdent));
		subQuery.where(externalGsDealerGroupMetadata.dealerGroupIdent.eq(aDealerGroupId));
		subQuery.where(externalGsDealerGroupMetadata.year.eq(aYear));

		query.where(subQuery.exists());

		List<BCcExternalGsDealerEO> recordList = findAll(query);
		return recordList;
	}

	@Override
	public List<BCcExternalGsDealerEO> getExternalGsDealerList(Boolean aIsADealer, Boolean aDealerExist) {
		BCcgExternalGsDealerEOMetadata externalGsDealerMetadata = BCcgExternalGsDealerEOMetadata.externalGsDealer;
		HibernateQuery<BCcExternalGsDealerEO> query = createDetachedQueryFrom(externalGsDealerMetadata);

		appendExternalGsDealerCondition(query, externalGsDealerMetadata, aIsADealer, aDealerExist);

		List<BCcExternalGsDealerEO> list = findAll(query);
		return list;
	}

	@Override
	public List<String> getExternalGsDealerNumberList(Boolean aIsADealer, Boolean aDealerExist) {
		BCcgExternalGsDealerEOMetadata externalGsDealerMetadata = BCcgExternalGsDealerEOMetadata.externalGsDealer;
		HibernateQuery<BCcExternalGsDealerEO> query = createDetachedQueryFrom(externalGsDealerMetadata);

		appendExternalGsDealerCondition(query, externalGsDealerMetadata, aIsADealer, aDealerExist);

		List<String> result = findAll(query.select(externalGsDealerMetadata.dealerNumber));
		return result;
	}

	private void appendExternalGsDealerCondition(
			HibernateQuery<BCcExternalGsDealerEO> aQuery,
			BCcgExternalGsDealerEOMetadata aExternalGsDealerMetadata,
			Boolean aIsADealer,
			Boolean aDealerExist) {

		if (aIsADealer != null) {
			aQuery.where(aExternalGsDealerMetadata.isADealer.eq(aIsADealer));
		}
		if (aDealerExist != null) {
			BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
			HibernateQuery<BCcDealerEO> subQuery = createDetachedQueryFrom(dealerMetadata);

			subQuery.where(dealerMetadata.dealerNumber.eq(aExternalGsDealerMetadata.dealerNumber));
			subQuery.select(dealerMetadata.dealerId);

			if (aDealerExist) {
				aQuery.where(subQuery.exists());
			}
			else {
				aQuery.where(subQuery.notExists());
			}
		}

	}

}
