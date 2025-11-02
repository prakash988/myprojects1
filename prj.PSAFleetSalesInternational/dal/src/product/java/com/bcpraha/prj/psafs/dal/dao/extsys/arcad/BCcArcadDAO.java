package com.bcpraha.prj.psafs.dal.dao.extsys.arcad;

import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcBeanTransformer;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.system.BCnDealerBusinessType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.extsys.arcad.BCcgdExternalArcadWebDacCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.arcad.BCcgdExternalArcadWebDacDealerItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.arcad.BCiExternalArcadWebDacCentralAccountItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.arcad.BCiExternalArcadWebDacDealerItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerRrdiNumberEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgExternalDealerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgExternalDealerLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadActorZoneEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadRegionEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadWebDacReferenceEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcArcadZoneEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadActorEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadActorZoneEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadRegionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadWebDacReferenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.arcad.BCcgArcadZoneEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgCentralAccountEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgExternalRegionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgExternalRegionLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgExternalSalesAreaEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgExternalSalesAreaLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgRegionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSalesAreaEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.Tuple;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.StringExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcArcadDAO}
 * </p>
 * <p>
 * Description: Arcad DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.10.2020 17:55
 */
@Repository
public class BCcArcadDAO extends BCcCommonDAO implements BCiArcadDAO {

	@Override
	public BCcArcadActorEO findArcadActor(BCcDataId aMarketMandantId, String aRrdiNumber) {
		BCcgArcadActorEOMetadata metadata = BCcgArcadActorEOMetadata.arcadActor;
		HibernateQuery<BCcArcadActorEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.rrdiNumber.eq(aRrdiNumber));

		BCcArcadActorEO externalArcadActor = findUniqueByQuery(query, false);
		return externalArcadActor;
	}

	@Override
	public BCcArcadActorEO getArcadActor(BCcDataId aArcadActorId, LockMode aLockMode) {
		BCcArcadActorEO arcadActorEO = resolveData(BCcArcadActorEO.class, aArcadActorId, aLockMode);
		return arcadActorEO;
	}

	@Override
	public BCcArcadActorEO insertArcadActor(BCcArcadActorEO aArcadActorEO) {
		BCcArcadActorEO externalArcadActorEO = insertData(aArcadActorEO, true);
		return externalArcadActorEO;
	}

	@Override
	public Map<BCcArcadActorEO, Boolean> getArcadActorCustomerRelationActivityMap(
			BCcDataId aMarketMandantId,
			List<String> aActorTypeList,
			Date aTerminationDateFrom,
			Date aTerminationDateTo,
			String aSearchPattern,
			Integer aRecordCount) {

		BCcgArcadActorEOMetadata arcadActorMetadata = BCcgArcadActorEOMetadata.arcadActor;
		BCcgCustomerRrdiNumberEOMetadata customerRrdiNumberMetadata = BCcgCustomerRrdiNumberEOMetadata.customerRrdiNumber;
		HibernateQuery<Tuple> query = createDetachedQueryFrom(arcadActorMetadata);

		if (aMarketMandantId != null) {
			query.where(arcadActorMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aActorTypeList != null) {
			query.where(arcadActorMetadata.refTypeActeur.in(aActorTypeList, false));
		}

		if (aTerminationDateFrom != null) {
			query.where(arcadActorMetadata.dateRes.after(aTerminationDateFrom));
		}

		if (aTerminationDateTo != null) {
			query.where(arcadActorMetadata.dateRes.before(aTerminationDateTo));
		}

		if (aSearchPattern != null) {
			Predicate searchPatternPredicate = new BooleanBuilder()
					.or(arcadActorMetadata.rrdiNumber.containsIgnoreCase(aSearchPattern))
					.or(arcadActorMetadata.codeFiscal.containsIgnoreCase(aSearchPattern))
					.or(arcadActorMetadata.codePostalPrinc.containsIgnoreCase(aSearchPattern))
					.or(arcadActorMetadata.villePrinc.containsIgnoreCase(aSearchPattern))
					.or(arcadActorMetadata.nomCommercial.containsIgnoreCase(aSearchPattern))
					.or(arcadActorMetadata.motDirecteur.containsIgnoreCase(aSearchPattern))
					.getValue();

			query.where(searchPatternPredicate);
		}

		BooleanBuilder joinPredicate = new BooleanBuilder()
				.and(customerRrdiNumberMetadata.rrdiNumber.eq(arcadActorMetadata.rrdiNumber))
				.and(customerRrdiNumberMetadata.marketMandant.eq(arcadActorMetadata.marketMandant))
				.and(customerRrdiNumberMetadata.active.eq(true));
		query.leftJoin(customerRrdiNumberMetadata).on(joinPredicate);

		BooleanExpression activeSelectExpression = customerRrdiNumberMetadata.isNotNull();
		query.select(Projections.tuple(arcadActorMetadata, activeSelectExpression));

		List<Tuple> tupleList = findAll(query, null, aRecordCount);

		Map<BCcArcadActorEO, Boolean> resultMap = new HashMap<>(tupleList.size());
		for (Tuple tuple : tupleList) {
			resultMap.put(tuple.get(arcadActorMetadata), tuple.get(activeSelectExpression));
		}

		return resultMap;
	}

	@Override
	public Map<BCcArcadActorEO, Boolean> getArcadActorCentralAccountRelationActivityMap(
			BCcDataId aMarketMandantId,
			Collection<String> aActorTypeCollection,
			String aSearchPattern,
			Integer aRecordCount) {

		BCcgArcadActorEOMetadata arcadActorMetadata = BCcgArcadActorEOMetadata.arcadActor;
		BCcgArcadWebDacReferenceEOMetadata arcadWebDacReferenceEOMetadata = BCcgArcadWebDacReferenceEOMetadata.arcadWebDacReference;
		BCcgCentralAccountEOMetadata centralAccountMetadata = BCcgCentralAccountEOMetadata.centralAccount;
		HibernateQuery<Tuple> query = createDetachedQueryFrom(arcadActorMetadata);

		if (aMarketMandantId != null) {
			query.where(arcadActorMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aActorTypeCollection != null) {
			query.where(arcadActorMetadata.refTypeActeur.in(aActorTypeCollection, false));
		}

		query.leftJoin(arcadWebDacReferenceEOMetadata)
				.on(arcadWebDacReferenceEOMetadata.rrdiNumber.eq(arcadActorMetadata.rrdiNumber)
						.and(arcadWebDacReferenceEOMetadata.marketMandant.eq(arcadActorMetadata.marketMandant)));

		if (aSearchPattern != null) {
			Predicate searchPatternPredicate = new BooleanBuilder()
					.or(arcadActorMetadata.rrdiNumber.containsIgnoreCase(aSearchPattern))
					.or(arcadActorMetadata.codePostalPrinc.containsIgnoreCase(aSearchPattern))
					.or(arcadActorMetadata.villePrinc.containsIgnoreCase(aSearchPattern))
					.or(arcadActorMetadata.nomCommercial.containsIgnoreCase(aSearchPattern))
					.or(arcadWebDacReferenceEOMetadata.webDacNumber.containsIgnoreCase(aSearchPattern))
					.getValue();

			query.where(searchPatternPredicate);
		}

		BooleanBuilder joinPredicate = new BooleanBuilder()
				.and(centralAccountMetadata.rrdiNumber.eq(arcadActorMetadata.rrdiNumber))
				.and(centralAccountMetadata.marketMandant.eq(arcadActorMetadata.marketMandant));
		query.leftJoin(centralAccountMetadata).on(joinPredicate);

		BooleanExpression activeSelectExpression = centralAccountMetadata.isNotNull();
		query.select(Projections.tuple(arcadActorMetadata, activeSelectExpression));

		List<Tuple> tupleList = findAll(query, null, aRecordCount);

		Map<BCcArcadActorEO, Boolean> resultMap = new HashMap<>(tupleList.size());
		for (Tuple tuple : tupleList) {
			resultMap.put(tuple.get(arcadActorMetadata), tuple.get(activeSelectExpression));
		}

		return resultMap;
	}

	@Override
	public List<BCcDataId> getArcadActorIdList(
			BCcDataId aMarketMandantId,
			Collection<String> aRefActorTypeCollection,
			boolean aOnlyNewOrUpdatedDealers,
			BCcDataId aLastArcadActorId,
			int aRecordCount) {

		BCcgArcadActorEOMetadata arcadActorMetadata = BCcgArcadActorEOMetadata.arcadActor;
		HibernateQuery<BCcArcadActorEO> query = createDetachedQueryFrom(arcadActorMetadata);

		if (aMarketMandantId != null) {
			query.where(arcadActorMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aRefActorTypeCollection != null) {
			query.where(arcadActorMetadata.refTypeActeur.in(aRefActorTypeCollection, false));
		}

		if (aOnlyNewOrUpdatedDealers) {
			BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;

			BCcgExternalDealerEOMetadata externalDealerMetadata = BCcgExternalDealerEOMetadata.externalDealer;
			BCcgExternalSystemEOMetadata externalSystemMetadata = BCcgExternalSystemEOMetadata.externalSystem;
			BCcgExternalSystemLogEOMetadata externalSystemLogMetadata = BCcgExternalSystemLogEOMetadata.externalSystemLog;
			BCcgExternalDealerLogEOMetadata externalDealerLogMetadata = BCcgExternalDealerLogEOMetadata.externalDealerLog;

			query.leftJoin(dealerMetadata)
					.on(arcadActorMetadata.marketMandant.eq(dealerMetadata.marketMandant)
							.and(arcadActorMetadata.rrdiNumber.eq(dealerMetadata.rrdiNumber)));
			query.leftJoin(dealerMetadata.externalDealerCollection, externalDealerMetadata);
			query.leftJoin(externalDealerMetadata.externalSystem, externalSystemMetadata)
					.on(createArcadCondition(externalSystemMetadata));
			query.leftJoin(externalDealerMetadata.lastExternalImportLog, externalDealerLogMetadata);
			query.leftJoin(externalDealerLogMetadata.externalSystemLog, externalSystemLogMetadata);

			query.where((externalDealerMetadata.lastExternalImportLog.isNull())
					.or(externalDealerMetadata.lastExternalImportLog.externalSystemLog.ne(arcadActorMetadata.lastExternalSystemLog)));
		}

		if (aLastArcadActorId != null) {
			query.where(arcadActorMetadata.arcadActorId.gt(aLastArcadActorId));
		}

		query.orderBy(arcadActorMetadata.arcadActorId.asc());

		List<BCcDataId> arcadActorIdList = findAll(query.select(arcadActorMetadata.arcadActorId), 0, aRecordCount);
		return arcadActorIdList;
	}

	@Override
	public BCcArcadZoneEO findArcadZone(
			BCcDataId aMarketMandantId,
			String aZoneCode,
			String aRegionCode,
			String aBusinessType,
			Date aCreatedAt) {

		BCcgArcadZoneEOMetadata metadata = BCcgArcadZoneEOMetadata.arcadZone;
		HibernateQuery<BCcArcadZoneEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.zoneCode.eq(aZoneCode));
		query.where(BCsQueryPredicateUtils.createPredicateOrIsNull(metadata.regionCode, aRegionCode, StringExpression::eq));
		query.where(metadata.businessType.eq(aBusinessType));
		query.where(metadata.createdAt.eq(aCreatedAt));

		BCcArcadZoneEO arcadZoneEO = findUniqueByQuery(query, false);
		return arcadZoneEO;
	}

	@Override
	public BCcArcadZoneEO getArcadZone(BCcDataId aArcadZoneId, LockMode aLockMode) {
		BCcArcadZoneEO arcadZoneEO = resolveData(BCcArcadZoneEO.class, aArcadZoneId, aLockMode);
		return arcadZoneEO;
	}

	@Override
	public BCcArcadZoneEO insertArcadZone(BCcArcadZoneEO aArcadZoneEO) {
		BCcArcadZoneEO arcadZoneEO = insertData(aArcadZoneEO, true);
		return arcadZoneEO;
	}

	@Override
	public List<BCcDataId> getArcadZoneIdList(
			BCcDataId aMarketMandantId,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Collection<String> aBusinessTypeCollection,
			boolean aOnlyNewOrUpdatedSalesAreas,
			BCcDataId aLastArcadZoneId,
			int aRecordCount) {

		BCcgArcadZoneEOMetadata arcadZoneMetadata = BCcgArcadZoneEOMetadata.arcadZone;
		HibernateQuery<BCcArcadZoneEO> query = createDetachedQueryFrom(arcadZoneMetadata);

		if (aMarketMandantId != null) {
			query.where(arcadZoneMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aValidUntilStartDate != null || aValidUntilEndDate != null) {
			query.where(arcadZoneMetadata.validUntil.between(aValidUntilStartDate, aValidUntilEndDate));
		}

		if (aBusinessTypeCollection != null) {
			query.where(arcadZoneMetadata.businessType.in(aBusinessTypeCollection, false));
		}

		if (aOnlyNewOrUpdatedSalesAreas) {

			BCcgSalesAreaEOMetadata salesAreaMetadata = BCcgSalesAreaEOMetadata.salesArea;
			BCcgExternalSalesAreaEOMetadata externalSalesAreaMetadata = BCcgExternalSalesAreaEOMetadata.externalSalesArea;
			BCcgExternalSystemEOMetadata externalSystemMetadata = BCcgExternalSystemEOMetadata.externalSystem;
			BCcgExternalSystemLogEOMetadata externalSystemLogMetadata = BCcgExternalSystemLogEOMetadata.externalSystemLog;
			BCcgExternalSalesAreaLogEOMetadata externalSalesAreaLogMetadata = BCcgExternalSalesAreaLogEOMetadata.externalSalesAreaLog;

			query.leftJoin(salesAreaMetadata)
					.on(arcadZoneMetadata.marketMandant.eq(salesAreaMetadata.marketMandant)
							.and(BCsCommonDaoUtils.createSalesAreaCodeExpression(arcadZoneMetadata).eq(salesAreaMetadata.salesAreaCode)));
			query.leftJoin(salesAreaMetadata.externalSalesAreaCollection, externalSalesAreaMetadata);
			query.leftJoin(externalSalesAreaMetadata.externalSystem, externalSystemMetadata)
					.on(createArcadCondition(externalSystemMetadata));
			query.leftJoin(externalSalesAreaMetadata.lastExternalImportLog, externalSalesAreaLogMetadata);
			query.leftJoin(externalSalesAreaLogMetadata.externalSystemLog, externalSystemLogMetadata);

			query.where((externalSalesAreaMetadata.lastExternalImportLog.isNull())
					.or(externalSalesAreaMetadata.lastExternalImportLog.externalSystemLog.ne(arcadZoneMetadata.lastExternalSystemLog)));
		}

		if (aLastArcadZoneId != null) {
			query.where(arcadZoneMetadata.arcadZoneId.gt(aLastArcadZoneId));
		}

		query.orderBy(arcadZoneMetadata.arcadZoneId.asc());

		List<BCcDataId> arcadZoneId = findAll(query.select(arcadZoneMetadata.arcadZoneId), 0, aRecordCount);
		return arcadZoneId;

	}

	@Override
	public BCcArcadWebDacReferenceEO findArcadWebDacReference(BCcDataId aMarketMandantId, String aRrdiNumber) {

		BCcgArcadWebDacReferenceEOMetadata metadata = BCcgArcadWebDacReferenceEOMetadata.arcadWebDacReference;
		HibernateQuery<BCcArcadWebDacReferenceEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.rrdiNumber.eq(aRrdiNumber));

		BCcArcadWebDacReferenceEO arcadWebDacReferenceEO = findUniqueByQuery(query, false);
		return arcadWebDacReferenceEO;
	}

	@Override
	public BCcArcadWebDacReferenceEO insertArcadWebDacReference(BCcArcadWebDacReferenceEO aArcadWebDacReferenceEO) {
		BCcArcadWebDacReferenceEO arcadWebDacReferenceEO = insertData(aArcadWebDacReferenceEO, true);
		return arcadWebDacReferenceEO;
	}

	@Override
	public List<BCiExternalArcadWebDacDealerItemOTO> getExternalArcadWebDacDealerItemList(
			BCcDataId aMarketMandantId,
			Boolean aIsWebDacDataConsistent,
			Boolean aDealerExist,
			BCcDataId aLastArcadWebDacReferenceId,
			int aRecordCount) {

		BCcgArcadWebDacReferenceEOMetadata metadata = BCcgArcadWebDacReferenceEOMetadata.arcadWebDacReference;
		HibernateQuery<BCcDataId> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
		query.leftJoin(dealerMetadata).on(metadata.marketMandant.eq(dealerMetadata.marketMandant).and(metadata.rrdiNumber.eq(dealerMetadata.rrdiNumber)));

		if (aIsWebDacDataConsistent != null) {
			if (aIsWebDacDataConsistent) {
				query.where(dealerMetadata.webDacNumber.eq(metadata.webDacNumber));
				query.where(dealerMetadata.webDacOic.eq(metadata.oic));
			}
			else {
				query.where(dealerMetadata.webDacNumber.isNull().or(dealerMetadata.webDacNumber.ne(metadata.webDacNumber))
						.or(dealerMetadata.webDacOic.isNull()).or(dealerMetadata.webDacOic.ne(metadata.oic)));
			}
		}
		if (aDealerExist != null) {
			if (aDealerExist) {
				query.where(dealerMetadata.isNotNull());
			}
			else {
				query.where(dealerMetadata.isNull());
			}
		}

		if (aLastArcadWebDacReferenceId != null) {
			query.where(metadata.arcadWebDacReferenceId.gt(aLastArcadWebDacReferenceId));
		}

		query.orderBy(metadata.arcadWebDacReferenceId.asc());

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_ARCAD_EXTERNAL_ARCAD_WEB_DAC_DEALER_ITEM_OTO.ARCAD_WEB_DAC_REFERENCE_ID,
				metadata.arcadWebDacReferenceId);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_ARCAD_EXTERNAL_ARCAD_WEB_DAC_DEALER_ITEM_OTO.DEALER_ID, dealerMetadata.dealerId);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_ARCAD_EXTERNAL_ARCAD_WEB_DAC_DEALER_ITEM_OTO.WEB_DAC_NUMBER, metadata.webDacNumber);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_ARCAD_EXTERNAL_ARCAD_WEB_DAC_DEALER_ITEM_OTO.OIC, metadata.oic);

		List<BCiExternalArcadWebDacDealerItemOTO> list = findAll(query.select(new BCcBeanTransformer<>(
						BCcgdExternalArcadWebDacDealerItemOTO.class,
						fieldProjectionMap)),
				null, aRecordCount);

		return list;
	}

	@Override
	public List<BCiExternalArcadWebDacCentralAccountItemOTO> getExternalArcadWebDacCentralAccountItemList(
			BCcDataId aMarketMandantId,
			Boolean aIsWebDacDataConsistent,
			Boolean aCentralAccountExists,
			BCcDataId aLastWebDacReferenceId,
			int aRecordCount) {
		BCcgArcadWebDacReferenceEOMetadata metadata = BCcgArcadWebDacReferenceEOMetadata.arcadWebDacReference;
		HibernateQuery<BCcDataId> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		BCcgCentralAccountEOMetadata centralAccountMetadata = BCcgCentralAccountEOMetadata.centralAccount;
		query.leftJoin(centralAccountMetadata).on(metadata.marketMandant.eq(centralAccountMetadata.marketMandant).and(metadata.rrdiNumber.eq(centralAccountMetadata.rrdiNumber)));

		if (aIsWebDacDataConsistent != null) {
			if (aIsWebDacDataConsistent) {
				query.where(centralAccountMetadata.webdacNumber.eq(metadata.webDacNumber));
			}
			else {
				query.where(centralAccountMetadata.webdacNumber.isNull().or(centralAccountMetadata.webdacNumber.ne(metadata.webDacNumber)));
			}
		}
		if (aCentralAccountExists != null) {
			if (aCentralAccountExists) {
				query.where(centralAccountMetadata.isNotNull());
			}
			else {
				query.where(centralAccountMetadata.isNull());
			}
		}

		if (aLastWebDacReferenceId != null) {
			query.where(metadata.arcadWebDacReferenceId.gt(aLastWebDacReferenceId));
		}

		query.orderBy(metadata.arcadWebDacReferenceId.asc());

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.EXTSYS_ARCAD_EXTERNAL_ARCAD_WEB_DAC_CENTRAL_ACCOUNT_ITEM_OTO.ARCAD_WEB_DAC_REFERENCE_ID,
				metadata.arcadWebDacReferenceId);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_ARCAD_EXTERNAL_ARCAD_WEB_DAC_CENTRAL_ACCOUNT_ITEM_OTO.CENTRAL_ACCOUNT_ID, centralAccountMetadata.centralAccountId);
		fieldProjectionMap.put(BCcgTOMetadata.EXTSYS_ARCAD_EXTERNAL_ARCAD_WEB_DAC_CENTRAL_ACCOUNT_ITEM_OTO.WEB_DAC_NUMBER, metadata.webDacNumber);

		List<BCiExternalArcadWebDacCentralAccountItemOTO> list = findAll(query.select(new BCcBeanTransformer<>(
						BCcgdExternalArcadWebDacCentralAccountItemOTO.class,
						fieldProjectionMap)),
				null, aRecordCount);

		return list;
	}

	@Override
	public BCcArcadRegionEO findArcadRegion(BCcDataId aMarketMandantId, String aRegionCode, String aBusinessType, Date aCreatedAt) {
		BCcgArcadRegionEOMetadata metadata = BCcgArcadRegionEOMetadata.arcadRegion;
		HibernateQuery<BCcArcadRegionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.regionCode.eq(aRegionCode));
		query.where(metadata.businessType.eq(aBusinessType));
		query.where(metadata.createdAt.eq(aCreatedAt));

		BCcArcadRegionEO arcadRegionEO = findUniqueByQuery(query, false);
		return arcadRegionEO;
	}

	@Override
	public BCcArcadRegionEO getArcadRegion(BCcDataId aArcadRegionId, LockMode aLockMode) {
		BCcArcadRegionEO arcadRegionEO = resolveData(BCcArcadRegionEO.class, aArcadRegionId, aLockMode);
		return arcadRegionEO;
	}

	@Override
	public BCcArcadRegionEO insertArcadRegion(BCcArcadRegionEO aArcadRegionEO) {
		BCcArcadRegionEO arcadRegionEO = insertData(aArcadRegionEO, true);
		return arcadRegionEO;
	}

	@Override
	public List<BCcDataId> getArcadRegionIdList(
			BCcDataId aMarketMandantId,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			Collection<String> aBusinessTypeCollection,
			boolean aOnlyNewOrUpdatedRegions,
			BCcDataId aLastArcadRegionId,
			int aRecordCount) {

		BCcgArcadRegionEOMetadata arcadRegionMetadata = BCcgArcadRegionEOMetadata.arcadRegion;
		HibernateQuery<BCcArcadRegionEO> query = createDetachedQueryFrom(arcadRegionMetadata);

		if (aMarketMandantId != null) {
			query.where(arcadRegionMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aValidUntilStartDate != null || aValidUntilEndDate != null) {
			query.where(arcadRegionMetadata.validUntil.between(aValidUntilStartDate, aValidUntilEndDate));
		}

		if (aBusinessTypeCollection != null) {
			query.where(arcadRegionMetadata.businessType.in(aBusinessTypeCollection, false));
		}

		if (aOnlyNewOrUpdatedRegions) {

			BCcgRegionEOMetadata regionMetadata = BCcgRegionEOMetadata.region;
			BCcgExternalRegionEOMetadata externalRegionMetadata = BCcgExternalRegionEOMetadata.externalRegion;
			BCcgExternalSystemEOMetadata externalSystemMetadata = BCcgExternalSystemEOMetadata.externalSystem;
			BCcgExternalSystemLogEOMetadata externalSystemLogMetadata = BCcgExternalSystemLogEOMetadata.externalSystemLog;
			BCcgExternalRegionLogEOMetadata externalRegionLogMetadata = BCcgExternalRegionLogEOMetadata.externalRegionLog;

			query.leftJoin(regionMetadata)
					.on(arcadRegionMetadata.marketMandant.eq(regionMetadata.marketMandant).and(arcadRegionMetadata.regionCode.eq(
							regionMetadata.regionCode)));
			query.leftJoin(regionMetadata.externalRegionCollection, externalRegionMetadata);
			query.leftJoin(externalRegionMetadata.externalSystem, externalSystemMetadata)
					.on(createArcadCondition(externalSystemMetadata));
			query.leftJoin(externalRegionMetadata.lastExternalImportLog, externalRegionLogMetadata);
			query.leftJoin(externalRegionLogMetadata.externalSystemLog, externalSystemLogMetadata);

			query.where((externalRegionMetadata.lastExternalImportLog.isNull())
					.or(externalRegionMetadata.lastExternalImportLog.externalSystemLog.ne(arcadRegionMetadata.lastExternalSystemLog)));
		}

		if (aLastArcadRegionId != null) {
			query.where(arcadRegionMetadata.arcadRegionId.gt(aLastArcadRegionId));
		}

		query.orderBy(arcadRegionMetadata.arcadRegionId.asc());

		List<BCcDataId> arcadRegionIdList = findAll(query.select(arcadRegionMetadata.arcadRegionId), 0, aRecordCount);

		return arcadRegionIdList;
	}

	@Override
	public BCcArcadActorZoneEO getArcadActorZone(BCcDataId aArcadActorZoneId, LockMode aLockMode) {
		BCcArcadActorZoneEO arcadActorZoneEO = resolveData(BCcArcadActorZoneEO.class, aArcadActorZoneId, aLockMode);
		return arcadActorZoneEO;
	}

	@Override
	public BCcArcadActorZoneEO findArcadActorZone(
			BCcDataId aMarketMandantId,
			String aRrdiNumber,
			String aZoneCode,
			String aRegionCode,
			String aNatureCode,
			Date aCreatedAt) {
		BCcgArcadActorZoneEOMetadata metadata = BCcgArcadActorZoneEOMetadata.arcadActorZone;
		HibernateQuery<BCcArcadActorZoneEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.rrdiNumber.eq(aRrdiNumber));
		query.where(metadata.zoneCode.eq(aZoneCode));
		query.where(BCsQueryPredicateUtils.createPredicateOrIsNull(metadata.regionCode, aRegionCode, StringExpression::eq));
		query.where(metadata.natureCode.eq(aNatureCode));
		query.where(metadata.createdAt.eq(aCreatedAt));

		BCcArcadActorZoneEO arcadActorZoneEO = findUniqueByQuery(query, false);
		return arcadActorZoneEO;
	}

	@Override
	public BCcArcadActorZoneEO insertArcadActorZone(BCcArcadActorZoneEO aArcadActorZoneEO) {
		BCcArcadActorZoneEO externalArcadActorZoneEO = insertData(aArcadActorZoneEO, true);
		return externalArcadActorZoneEO;
	}

	@Override
	public List<BCcDataId> getArcadActorZoneIdList(
			BCcDataId aMarketMandantId,
			Collection<String> aCodeNatureCollection,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate,
			boolean aOnlyUpdatedDealerAssignments,
			BCcDataId aLastArcadActorZoneId,
			int aRecordCount) {

		BCcgArcadActorZoneEOMetadata arcadActorZoneMetadata = BCcgArcadActorZoneEOMetadata.arcadActorZone;
		HibernateQuery<BCcArcadActorZoneEO> query = createDetachedQueryFrom(arcadActorZoneMetadata);

		if (aMarketMandantId != null) {
			query.where(arcadActorZoneMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aCodeNatureCollection != null) {
			query.where(arcadActorZoneMetadata.natureCode.in(aCodeNatureCollection, false));
		}

		if (aValidUntilStartDate != null || aValidUntilEndDate != null) {
			query.where(arcadActorZoneMetadata.validUntil.between(aValidUntilStartDate, aValidUntilEndDate));
		}

		if (aOnlyUpdatedDealerAssignments) {
			/* dealer conditions */
			BCcgDealerEOMetadata dealerMetadata = BCcgDealerEOMetadata.dealer;
			query.innerJoin(dealerMetadata).on(arcadActorZoneMetadata.marketMandant.eq(dealerMetadata.marketMandant)
					.and(arcadActorZoneMetadata.rrdiNumber.eq(dealerMetadata.rrdiNumber)));

			BCcgExternalDealerEOMetadata externalDealerMetadata = BCcgExternalDealerEOMetadata.externalDealer;
			BCcgArcadActorEOMetadata arcadActorMetadata = BCcgArcadActorEOMetadata.arcadActor;
			BCcgExternalSystemEOMetadata dealerExternalSystemMetadata = new BCcgExternalSystemEOMetadata("des");

			query.innerJoin(dealerMetadata.externalDealerCollection, externalDealerMetadata);
			query.innerJoin(
							externalDealerMetadata.externalSystem,
							dealerExternalSystemMetadata)
					.on(createArcadCondition(dealerExternalSystemMetadata));

			query.innerJoin(arcadActorMetadata).on(arcadActorZoneMetadata.marketMandant.eq(arcadActorMetadata.marketMandant).and(
					arcadActorZoneMetadata.rrdiNumber.eq(arcadActorMetadata.rrdiNumber)));

			query.where(arcadActorMetadata.lastExternalSystemLog.eq(externalDealerMetadata.lastExternalImportLog.externalSystemLog));

			/* zone condition - only updated zones */

			HibernateQuery<BCcDataId> dealerSalesAreaSubQuery = createDealerSalesAreaSubQuery(dealerMetadata, arcadActorZoneMetadata);
			query.where(dealerSalesAreaSubQuery.notExists());
		}

		if (aLastArcadActorZoneId != null) {
			query.where(arcadActorZoneMetadata.arcadActorZoneId.gt(aLastArcadActorZoneId));
		}

		query.orderBy(arcadActorZoneMetadata.arcadActorZoneId.asc());

		List<BCcDataId> arcadActorZoneIdList = findAll(query.select(arcadActorZoneMetadata.arcadActorZoneId), 0, aRecordCount);
		return arcadActorZoneIdList;
	}

	private HibernateQuery<BCcDataId> createDealerSalesAreaSubQuery(
			BCcgDealerEOMetadata aDealerMetadata,
			BCcgArcadActorZoneEOMetadata aArcadActorZoneMetadata) {

		BCcgDealerSalesAreaEOMetadata dealerSalesAreaMetadata = BCcgDealerSalesAreaEOMetadata.dealerSalesArea;
		HibernateQuery<BCcDataId> subQuery = createDetachedQueryFrom(dealerSalesAreaMetadata).select(dealerSalesAreaMetadata.dealerSalesAreaId);

		BCcgSalesAreaEOMetadata salesAreaMetadata = BCcgSalesAreaEOMetadata.salesArea;
		subQuery.join(dealerSalesAreaMetadata.salesArea, salesAreaMetadata);

		subQuery.where(aDealerMetadata.eq(dealerSalesAreaMetadata.dealer));
		subQuery.where(BCsCommonDaoUtils.createSalesAreaCodeExpression(aArcadActorZoneMetadata).eq(salesAreaMetadata.salesAreaCode));
		subQuery.where(aArcadActorZoneMetadata.natureCode.eq(new CaseBuilder().when(salesAreaMetadata.businessType.eq(BCnDealerBusinessType.NEW_CARS))
				.then(BCnDealerBusinessType.NEW_CARS.getExternalArcadCode()).otherwise(BCnDealerBusinessType.COMMERCIAL_CARS.getExternalArcadCode())));

		subQuery.where(aArcadActorZoneMetadata.validUntil.eq(dealerSalesAreaMetadata.validUntil));

		return subQuery;
	}

	@Override
	public Long getArcadActorZoneCount(
			BCcDataId aMarketMandantId,
			String aRrdiNumber,
			String aCodeNature,
			Date aValidUntilStartDate,
			Date aValidUntilEndDate) {

		BCcgArcadActorZoneEOMetadata arcadActorZoneMetadata = BCcgArcadActorZoneEOMetadata.arcadActorZone;
		HibernateQuery<BCcArcadActorZoneEO> query = createDetachedQueryFrom(arcadActorZoneMetadata);

		if (aMarketMandantId != null) {
			query.where(arcadActorZoneMetadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aRrdiNumber != null) {
			query.where(arcadActorZoneMetadata.rrdiNumber.eq(aRrdiNumber));
		}

		if (aCodeNature != null) {
			query.where(arcadActorZoneMetadata.natureCode.eq(aCodeNature));
		}

		if (aValidUntilStartDate != null || aValidUntilEndDate != null) {
			query.where(arcadActorZoneMetadata.validUntil.between(aValidUntilStartDate, aValidUntilEndDate));
		}

		Long count = getCount(query);
		return count;
	}

	@Override
	public List<String> getActorTypeList(BCcDataId aMarketMandantId, Collection<String> aExcludedActorTypeCollection) {

		BCcgArcadActorEOMetadata metadata = BCcgArcadActorEOMetadata.arcadActor;
		HibernateQuery<BCcArcadActorEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aExcludedActorTypeCollection != null) {
			query.where(metadata.refTypeActeur.notIn(aExcludedActorTypeCollection));
		}

		List<String> actorTypeList = findAll(query.select(metadata.refTypeActeur).distinct());
		return actorTypeList;
	}

	private BooleanExpression createArcadCondition(BCcgExternalSystemEOMetadata aExternalSystemMetadata) {
		return aExternalSystemMetadata.externalSystemCode.eq(BCnExternalSystemType.ARCAD.getItemCode());
	}
}
