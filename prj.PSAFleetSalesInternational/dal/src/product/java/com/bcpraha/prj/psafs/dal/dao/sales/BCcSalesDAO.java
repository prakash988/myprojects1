package com.bcpraha.prj.psafs.dal.dao.sales;

import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.sales.BCiSalesAnalysisItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcgSaleEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSalesDAO}
 * </p>
 * <p>
 * Description: sales DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/23/2021 12:26 PM
 */
@Repository
public class BCcSalesDAO extends BCcCommonDAO implements BCiSalesDAO {

	@Override
	public BCcSaleEO findSale(BCcDataId aMarketMandantId, String aOrderNumber, LockMode aLockMode) {

		BCcgSaleEOMetadata metadata = BCcgSaleEOMetadata.sale;
		HibernateQuery<BCcSaleEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		query.where(metadata.orderNumber.eq(aOrderNumber));

		if (aLockMode != null) {
			query.setLockMode(metadata, aLockMode);
		}

		BCcSaleEO saleEO = findUniqueByQuery(query, false);
		return saleEO;
	}

	@Override
	public BCcSaleEO getSale(BCcDataId aSaleId, LockMode aLockMode) {
		BCcSaleEO saleEO = resolveData(BCcSaleEO.class, aSaleId, aLockMode);
		return saleEO;
	}

	@Override
	public BCcSaleEO insertSale(BCcSaleEO aSaleEO) {
		BCcSaleEO saleEO = insertData(aSaleEO, true);
		return saleEO;
	}

	@Override
	public List<BCcDataId> getSaleIdList(Boolean aOrderDateIsNull, BCcDataId aMinimalSaleId, Integer aRecordCount) {
		BCcgSaleEOMetadata metadata = BCcgSaleEOMetadata.sale;
		HibernateQuery<BCcDataId> query = createDetachedQueryFrom(metadata);

		if (aOrderDateIsNull != null) {
			if (aOrderDateIsNull) {
				query.where(metadata.orderDate.isNull());
			}
			else {
				query.where(metadata.orderDate.isNotNull());
			}
		}

		if (aMinimalSaleId != null) {
			query.where(metadata.saleId.gt(aMinimalSaleId));
		}

		query.orderBy(metadata.saleId.asc());

		List<BCcDataId> recordList = findAll(query.select(metadata.saleId), null, aRecordCount);
		return recordList;
	}

	@Override
	public List<BCcSaleEO> getSaleList(
			BCcDataId aMarketMandantId,
			Boolean aOrderDateIsNull,
			Boolean aEffectiveDeliveryDateNull,
			BCcDateRange aOrderDateRange,
			BCcDateRange aEffectiveDeliveryDateRange,
			BCcDateRange aRegistrationDateRange,
			Set<BCcDataId> aProtocolIdSet,
			BCcDataId aMinimalSaleId,
			Integer aRecordCount) {

		BCcgSaleEOMetadata metadata = BCcgSaleEOMetadata.sale;
		HibernateQuery<BCcSaleEO> query = createDetachedQueryFrom(metadata);

		if (aMarketMandantId != null) {
			query.where(metadata.marketMandant.marketMandantId.eq(aMarketMandantId));
		}

		if (aOrderDateIsNull != null) {
			if (aOrderDateIsNull) {
				query.where(metadata.orderDate.isNull());
			}
			else {
				query.where(metadata.orderDate.isNotNull());
			}
		}
		if (aEffectiveDeliveryDateNull != null) {
			if (aEffectiveDeliveryDateNull) {
				query.where(metadata.effectiveDeliveryDate.isNull());
			}
			else {
				query.where(metadata.effectiveDeliveryDate.isNotNull());
			}
		}
		if (aOrderDateRange != null) {
			query.where(metadata.orderDate.between(aOrderDateRange));
		}
		if (aEffectiveDeliveryDateRange != null) {
			query.where(metadata.effectiveDeliveryDate.between(aEffectiveDeliveryDateRange));
		}
		if (aRegistrationDateRange != null) {
			query.where(metadata.registrationDate.between(aRegistrationDateRange));
		}
		if (aProtocolIdSet != null) {
			query.where(metadata.effectiveProtocol.protocolId.in(aProtocolIdSet, false));
		}
		if (aMinimalSaleId != null) {
			query.where(metadata.saleId.gt(aMinimalSaleId));
		}

		query.orderBy(metadata.saleId.asc());

		List<BCcSaleEO> recordList = findAll(query, null, aRecordCount);
		return recordList;
	}

	@Override
	public BCcSaleCarModelOptionEO insertSaleCarModelOption(BCcSaleCarModelOptionEO aSaleCarModelOptionEO) {

		BCcSaleCarModelOptionEO saleCarModelOptionEO = insertData(aSaleCarModelOptionEO, true);
		saleCarModelOptionEO.getSale().getSaleCarModelOptionCollection().add(saleCarModelOptionEO);

		return saleCarModelOptionEO;
	}

	@Override
	public void deleteSaleCarModelOption(BCcSaleCarModelOptionEO aSaleCarModelOptionEO) {
		aSaleCarModelOptionEO.getSale().getSaleCarModelOptionCollection().remove(aSaleCarModelOptionEO);

		deleteData(aSaleCarModelOptionEO);
	}

	@Override
	public List<BCiSalesAnalysisItemOTO> getSalesAnalysisItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcSalesAnalysisForGridQueryBuilder queryBuilder = createSalesAnalysisForGridQueryBuilder(aMarketMandantCondition);

		HibernateQuery<BCiSalesAnalysisItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiSalesAnalysisItemOTO> list = findAll(query, aDataFilter);

		return list;
	}

	@Override
	public Long getSalesAnalysisItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter) {

		BCcSalesAnalysisForGridQueryBuilder queryBuilder = createSalesAnalysisForGridQueryBuilder(aMarketMandantCondition);

		HibernateQuery<BCiSalesAnalysisItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);
		Long count = this.getCount(query);

		return count;
	}

	private BCcSalesAnalysisForGridQueryBuilder createSalesAnalysisForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		BCcSalesAnalysisForGridQueryBuilder queryBuilder = new BCcSalesAnalysisForGridQueryBuilder(aMarketMandantCondition);
		return queryBuilder;
	}

	@Override
	public List<BCcDataId> getSalesAnalysisIdList(BCiMarketMandantCondition aMarketMandantCondition, BCiDataFilterITO<?> aDataFilter) {

		BCcSalesAnalysisForGridQueryBuilder queryBuilder = createSalesAnalysisForGridQueryBuilder(aMarketMandantCondition);

		HibernateQuery<BCiSalesAnalysisItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		List<BCcDataId> list = findAll(query.select(queryBuilder.getIdentProjection()));

		return list;
	}
}
