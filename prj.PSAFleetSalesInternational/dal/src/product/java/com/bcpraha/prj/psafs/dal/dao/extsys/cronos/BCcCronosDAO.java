package com.bcpraha.prj.psafs.dal.dao.extsys.cronos;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosAf1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCf1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCf2xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCf5xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosCr1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosDp1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosDt1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosEcdcEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosEn1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosLa1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosLo1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosTi1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcCronosVe1xEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcExternalCronosSaleEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosAf1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosCf1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosCf2xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosCf5xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosCr1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosDp1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosDt1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosEcdcEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosEn1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosLa1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosLo1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosTi1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgCronosVe1xEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.cronos.BCcgExternalCronosSaleEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcgSaleEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.group.GroupBy;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCronosDAO}
 * </p>
 * <p>
 * Description: CRONOS DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2021 10:51
 */
@Repository
public class BCcCronosDAO extends BCcCommonDAO implements BCiCronosDAO {

	@Override
	public BCcCronosAf1xEO findCronosAf1x(BCcDataId aMarketMandantId, String aNumAff) {
		BCcgCronosAf1xEOMetadata metadata = BCcgCronosAf1xEOMetadata.cronosAf1x;

		HibernateQuery<BCcCronosAf1xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.numAff.eq(aNumAff));

		BCcCronosAf1xEO cronosAf1xEO = findUniqueByQuery(query, false);
		return cronosAf1xEO;
	}

	@Override
	public BCcCronosAf1xEO insertCronosAf1x(BCcCronosAf1xEO aCronosAf1xEO) {
		BCcCronosAf1xEO cronosAf1xEO = insertData(aCronosAf1xEO, true);
		return cronosAf1xEO;
	}

	@Override
	public BCcCronosCf1xEO findCronosCf1x(BCcDataId aMarketMandantId, String aCcf) {
		BCcgCronosCf1xEOMetadata metadata = BCcgCronosCf1xEOMetadata.cronosCf1x;

		HibernateQuery<BCcCronosCf1xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.ccf.eq(aCcf));

		BCcCronosCf1xEO cronosCf1xEO = findUniqueByQuery(query, false);
		return cronosCf1xEO;
	}

	@Override
	public BCcCronosCf1xEO insertCronosCf1x(BCcCronosCf1xEO aCronosCf1xEO) {
		BCcCronosCf1xEO cronosCf1xEO = insertData(aCronosCf1xEO, true);
		return cronosCf1xEO;
	}

	@Override
	public BCcCronosCf2xEO findCronosCf2x(BCcDataId aMarketMandantId, String aCcf, String aType) {
		BCcgCronosCf2xEOMetadata metadata = BCcgCronosCf2xEOMetadata.cronosCf2x;

		HibernateQuery<BCcCronosCf2xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.ccf.eq(aCcf));
		query.where(metadata.type.eq(aType));

		BCcCronosCf2xEO cronosCf2xEO = findUniqueByQuery(query, false);
		return cronosCf2xEO;
	}

	@Override
	public BCcCronosCf2xEO insertCronosCf2x(BCcCronosCf2xEO aCronosCf2xEO) {
		BCcCronosCf2xEO cronosCf2xEO = insertData(aCronosCf2xEO, true);
		return cronosCf2xEO;
	}

	@Override
	public BCcCronosCf5xEO findCronosCf5x(BCcDataId aMarketMandantId, String aCcf, String aLcdvCode) {
		BCcgCronosCf5xEOMetadata metadata = BCcgCronosCf5xEOMetadata.cronosCf5x;

		HibernateQuery<BCcCronosCf5xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.ccf.eq(aCcf));
		query.where(metadata.lcdvCode.eq(aLcdvCode));

		BCcCronosCf5xEO cronosCf5xEO = findUniqueByQuery(query, false);
		return cronosCf5xEO;
	}

	@Override
	public List<BCcCronosCf5xEO> getCronosCf5xList(BCcDataId aMarketMandantId, String aOrderNumber, Boolean aIsDeleted) {

		BCcgCronosCf5xEOMetadata metadata = BCcgCronosCf5xEOMetadata.cronosCf5x;
		HibernateQuery<BCcCronosCf5xEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aOrderNumber != null) {
			query.where(metadata.ccf.eq(aOrderNumber));
		}

		if (aIsDeleted != null) {
			query.where(metadata.isDeleted.eq(aIsDeleted));
		}

		List<BCcCronosCf5xEO> resultList = findAll(query);
		return resultList;
	}

	@Override
	public BCcCronosCf5xEO insertCronosCf5x(BCcCronosCf5xEO aCronosCf5xEO) {
		BCcCronosCf5xEO cronosCf5xEO = insertData(aCronosCf5xEO, true);
		return cronosCf5xEO;
	}

	@Override
	public BCcCronosCr1xEO findCronosCr1x(BCcDataId aMarketMandantId, String aNumCar) {
		BCcgCronosCr1xEOMetadata metadata = BCcgCronosCr1xEOMetadata.cronosCr1x;

		HibernateQuery<BCcCronosCr1xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.numcar.eq(aNumCar));

		BCcCronosCr1xEO cronosCr1xEO = findUniqueByQuery(query, false);
		return cronosCr1xEO;
	}

	@Override
	public BCcCronosCr1xEO insertCronosCr1x(BCcCronosCr1xEO aCronosCr1xEO) {
		BCcCronosCr1xEO cronosCr1xEO = insertData(aCronosCr1xEO, true);
		return cronosCr1xEO;
	}

	@Override
	public BCcCronosDp1xEO findCronosDp1x(BCcDataId aMarketMandantId, String aDpId) {
		BCcgCronosDp1xEOMetadata metadata = BCcgCronosDp1xEOMetadata.cronosDp1x;

		HibernateQuery<BCcCronosDp1xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.dpId.eq(aDpId));

		BCcCronosDp1xEO cronosDp1xEO = findUniqueByQuery(query, false);
		return cronosDp1xEO;
	}

	@Override
	public BCcCronosDp1xEO insertCronosDp1x(BCcCronosDp1xEO aCronosDp1xEO) {
		BCcCronosDp1xEO cronosDp1xEO = insertData(aCronosDp1xEO, true);
		return cronosDp1xEO;
	}

	@Override
	public BCcCronosDt1xEO findCronosDt1x(BCcDataId aMarketMandantId, String aDtId) {
		BCcgCronosDt1xEOMetadata metadata = BCcgCronosDt1xEOMetadata.cronosDt1x;

		HibernateQuery<BCcCronosDt1xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.dtId.eq(aDtId));

		BCcCronosDt1xEO cronosDt1xEO = findUniqueByQuery(query, false);
		return cronosDt1xEO;
	}

	@Override
	public BCcCronosDt1xEO insertCronosDt1x(BCcCronosDt1xEO aCronosDt1xEO) {
		BCcCronosDt1xEO cronosDt1xEO = insertData(aCronosDt1xEO, true);
		return cronosDt1xEO;
	}

	@Override
	public BCcCronosEn1xEO findCronosEn1x(BCcDataId aMarketMandantId, String aCodeEnti) {
		BCcgCronosEn1xEOMetadata metadata = BCcgCronosEn1xEOMetadata.cronosEn1x;

		HibernateQuery<BCcCronosEn1xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.codeEnti.eq(aCodeEnti));

		BCcCronosEn1xEO cronosEn1xEO = findUniqueByQuery(query, false);
		return cronosEn1xEO;
	}

	@Override
	public BCcCronosEn1xEO insertCronosEn1x(BCcCronosEn1xEO aCronosEn1xEO) {
		BCcCronosEn1xEO cronosEn1xEO = insertData(aCronosEn1xEO, true);
		return cronosEn1xEO;
	}

	@Override
	public BCcCronosLa1xEO findCronosLa1x(BCcDataId aMarketMandantId, String aNumAff, String aNumLigAff) {
		BCcgCronosLa1xEOMetadata metadata = BCcgCronosLa1xEOMetadata.cronosLa1x;

		HibernateQuery<BCcCronosLa1xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.numAff.eq(aNumAff));
		query.where(metadata.numLigAff.eq(aNumLigAff));

		BCcCronosLa1xEO cronosLa1xEO = findUniqueByQuery(query, false);
		return cronosLa1xEO;
	}

	@Override
	public BCcCronosLa1xEO insertCronosLa1x(BCcCronosLa1xEO aCronosLa1xEO) {
		BCcCronosLa1xEO cronosLa1xEO = insertData(aCronosLa1xEO, true);
		return cronosLa1xEO;
	}

	@Override
	public BCcCronosLo1xEO findCronosLo1x(BCcDataId aMarketMandantId, String aNumAff, String aNumLotAff) {
		BCcgCronosLo1xEOMetadata metadata = BCcgCronosLo1xEOMetadata.cronosLo1x;

		HibernateQuery<BCcCronosLo1xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.numAff.eq(aNumAff));
		query.where(metadata.numLotAff.eq(aNumLotAff));

		BCcCronosLo1xEO cronosLo1xEO = findUniqueByQuery(query, false);
		return cronosLo1xEO;
	}

	@Override
	public BCcCronosLo1xEO insertCronosLo1x(BCcCronosLo1xEO aCronosLo1xEO) {
		BCcCronosLo1xEO cronosLo1xEO = insertData(aCronosLo1xEO, true);
		return cronosLo1xEO;
	}

	@Override
	public BCcCronosTi1xEO findCronosTi1x(BCcDataId aMarketMandantId, String aId, String aOption) {
		BCcgCronosTi1xEOMetadata metadata = BCcgCronosTi1xEOMetadata.cronosTi1x;

		HibernateQuery<BCcCronosTi1xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.id.eq(aId));
		if (aOption == null) {
			query.where(metadata.option.isNull());
		}
		else {
			query.where(metadata.option.eq(aOption));
		}

		BCcCronosTi1xEO cronosTi1xEO = findUniqueByQuery(query, false);
		return cronosTi1xEO;
	}

	@Override
	public BCcCronosTi1xEO insertCronosTi1x(BCcCronosTi1xEO aCronosTi1xEO) {
		BCcCronosTi1xEO cronosTi1xEO = insertData(aCronosTi1xEO, true);
		return cronosTi1xEO;
	}

	@Override
	public BCcCronosVe1xEO findCronosVe1x(BCcDataId aMarketMandantId, String aCar) {
		BCcgCronosVe1xEOMetadata metadata = BCcgCronosVe1xEOMetadata.cronosVe1x;

		HibernateQuery<BCcCronosVe1xEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.car.eq(aCar));

		BCcCronosVe1xEO cronosVe1xEO = findUniqueByQuery(query, false);
		return cronosVe1xEO;
	}

	@Override
	public BCcCronosVe1xEO insertCronosVe1x(BCcCronosVe1xEO aCronosVe1xEO) {
		BCcCronosVe1xEO cronosVe1xEO = insertData(aCronosVe1xEO, true);
		return cronosVe1xEO;
	}

	@Override
	public BCcCronosEcdcEO findCronosEcdc(BCcDataId aMarketMandantId, String aCoNumber) {
		BCcgCronosEcdcEOMetadata metadata = BCcgCronosEcdcEOMetadata.cronosEcdc;

		HibernateQuery<BCcCronosEcdcEO> query = createDetachedQueryFrom(metadata);
		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.coNumber.eq(aCoNumber));

		BCcCronosEcdcEO cronosEcdcEO = findUniqueByQuery(query, false);
		return cronosEcdcEO;
	}

	@Override
	public BCcCronosEcdcEO insertCronosEcdc(BCcCronosEcdcEO aCronosEcdcEO) {
		BCcCronosEcdcEO cronosEcdcEO = insertData(aCronosEcdcEO, true);
		return cronosEcdcEO;
	}

	@Override
	public BCcExternalCronosSaleEO getExternalCronosSale(BCcDataId aCronosCf1xId) {
		BCcExternalCronosSaleEO externalCronosSaleEO = resolveData(BCcExternalCronosSaleEO.class, aCronosCf1xId, LockMode.NONE);
		return externalCronosSaleEO;
	}

	@Override
	public BCcExternalCronosSaleEO findExternalCronosSale(BCcDataId aMarketMandantId, String aOrderNumber) {
		BCcgExternalCronosSaleEOMetadata metadata = BCcgExternalCronosSaleEOMetadata.externalCronosSale;
		BCcExternalCronosSaleEO saleEO = findUniqueByPredicates(
				metadata,
				false,
				metadata.marketMandantId.eq(aMarketMandantId),
				metadata.orderNumber.eq(aOrderNumber));

		return saleEO;
	}

	@Override
	public List<BCcExternalCronosSaleEO> getExternalCronosSaleList(
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingSales,
			BCcDateRange aSalesCreateDate,
			BCcDateRange aSalesDate,
			Boolean aIsVin,
			BCcDataId aLastCronosCf1xId,
			Integer aRecordCount) {

		BCcgExternalCronosSaleEOMetadata metadata = BCcgExternalCronosSaleEOMetadata.externalCronosSale;

		HibernateQuery<BCcExternalCronosSaleEO> query = createExternalCronosSaleQuery(
				metadata,
				aMarketMandantId,
				aExternalSystemLogIdCollection,
				aIncludeNotExistingSales,
				aLastCronosCf1xId,
				true);

		if (aSalesCreateDate != null) {
			query.where(metadata.salesCreateDate.between(aSalesCreateDate));
		}

		if (aSalesDate != null) {
			query.where(metadata.salesDate.between(aSalesDate));
		}

		if (aIsVin != null) {
			if (aIsVin) {
				query.where(metadata.vin.isNotNull());
			}
			else {
				query.where(metadata.vin.isNull());
			}
		}

		List<BCcExternalCronosSaleEO> result = findAll(query, null, aRecordCount);
		return result;
	}

	@Override
	public Map<BCcDataId, Integer> getMarketMandantExternalCronosSaleCountMap(
			Collection<BCcDataId> aExternalSystemLogIdCollection, Boolean aIncludeNotExistingSales) {

		BCcgExternalCronosSaleEOMetadata metadata = BCcgExternalCronosSaleEOMetadata.externalCronosSale;
		HibernateQuery<BCcExternalCronosSaleEO> query = createExternalCronosSaleQuery(
				metadata,
				null,
				aExternalSystemLogIdCollection,
				aIncludeNotExistingSales,
				null,
				false);

		query.groupBy(metadata.marketMandantId);
		Map<BCcDataId, Integer> map = findTransformedByQuery(
				query.select(metadata.cronosCf1xId),
				GroupBy.groupBy(metadata.marketMandantId).as(metadata.cronosCf1xId.count().intValue()));

		return map;
	}

	@Override
	public List<BCcDataId> getExternalCronosSaleIdList(
			BCcDataId aExternalSystemLogId,
			Boolean aIncludeNotExistingSales,
			BCcDataId aLastCronosCf1xId,
			Integer aRecordCount) {

		BCcgExternalCronosSaleEOMetadata metadata = BCcgExternalCronosSaleEOMetadata.externalCronosSale;

		HibernateQuery<BCcExternalCronosSaleEO> query = createExternalCronosSaleQuery(
				metadata,
				null,
				aExternalSystemLogId != null ? Collections.singleton(aExternalSystemLogId) : null,
				aIncludeNotExistingSales,
				aLastCronosCf1xId,
				true);

		List<BCcDataId> result = findAll(query.select(metadata.cronosCf1xId), null, aRecordCount);
		return result;
	}

	private HibernateQuery<BCcExternalCronosSaleEO> createExternalCronosSaleQuery(
			BCcgExternalCronosSaleEOMetadata aMetadata,
			BCcDataId aMarketMandantId, Collection<BCcDataId> aExternalSystemLogIdCollection,
			Boolean aIncludeNotExistingSales,
			BCcDataId aLastCronosCf1xId,
			boolean aApplyOrderBy) {

		HibernateQuery<BCcExternalCronosSaleEO> query = createDetachedQueryFrom(aMetadata);

		if (aMarketMandantId != null) {
			query.where(aMetadata.marketMandantId.eq(aMarketMandantId));
		}

		if (aExternalSystemLogIdCollection != null) {
			BooleanBuilder booleanBuilder = new BooleanBuilder();
			booleanBuilder.or(aMetadata.cf1xLastExternalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(aMetadata.af1xLastExternalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(aMetadata.ecdcLastExternalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(aMetadata.ve1xLastExternalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(aMetadata.cr1xLastExternalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(aMetadata.la1xLastExternalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(aMetadata.dt1xLastExternalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(aMetadata.lo1xLastExternalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(aMetadata.contactCf2xLastExternalSystemLogId.in(aExternalSystemLogIdCollection, false));
			booleanBuilder.or(aMetadata.rContactCf2xLastExternalSystemLogId.in(aExternalSystemLogIdCollection, false));

			BCcgCronosTi1xEOMetadata cronosTi1xEOMetadata = BCcgCronosTi1xEOMetadata.cronosTi1x;
			HibernateQuery<BCcDataId> ti1xSubQuery = createDetachedQueryFrom(cronosTi1xEOMetadata);

			ti1xSubQuery.where(aMetadata.ti1xId.eq(cronosTi1xEOMetadata.id));
			ti1xSubQuery.where(aMetadata.marketMandantId.eq(cronosTi1xEOMetadata.marketMandant.marketMandantId));
			ti1xSubQuery.where(cronosTi1xEOMetadata.lastExternalSystemLog.externalSystemLogId.in(aExternalSystemLogIdCollection, false));

			booleanBuilder.or(ti1xSubQuery.select(cronosTi1xEOMetadata.cronosTi1xId).exists());
			if (Boolean.TRUE.equals(aIncludeNotExistingSales)) {
				BCcgSaleEOMetadata saleMetadata = BCcgSaleEOMetadata.sale;
				HibernateQuery<BCcDataId> saleSubQuery = createDetachedQueryFrom(saleMetadata);

				saleSubQuery.where(saleMetadata.orderNumber.eq(aMetadata.orderNumber));
				saleSubQuery.where(saleMetadata.marketMandant.marketMandantId.eq(aMetadata.marketMandantId));

				booleanBuilder.or(saleSubQuery.notExists());
			}

			query.where(booleanBuilder.getValue());
		}
		else if (Boolean.FALSE.equals(aIncludeNotExistingSales)) {
			throw new IllegalArgumentException("The parameter does not make sense withou log id!");
		}

		if (aLastCronosCf1xId != null) {
			query.where(aMetadata.cronosCf1xId.gt(aLastCronosCf1xId));
		}
		if (aApplyOrderBy) {
			query.orderBy(aMetadata.cronosCf1xId.asc());
		}

		return query;
	}

	@Override
	public List<BCcExternalCronosSaleEO> getExternalCronosSaleList(BCcDataId aMarketMandantId, Set<String> aOrderNumberSet) {

		BCcgExternalCronosSaleEOMetadata metadata = BCcgExternalCronosSaleEOMetadata.externalCronosSale;
		HibernateQuery<BCcExternalCronosSaleEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandantId.eq(aMarketMandantId));
		}

		if (aOrderNumberSet != null) {
			query.where(metadata.orderNumber.in(aOrderNumberSet, false));
		}

		List<BCcExternalCronosSaleEO> result = findAll(query);
		return result;
	}

}
