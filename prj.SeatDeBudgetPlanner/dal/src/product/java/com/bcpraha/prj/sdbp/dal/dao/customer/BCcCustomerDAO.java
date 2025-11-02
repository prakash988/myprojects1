package com.bcpraha.prj.sdbp.dal.dao.customer;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.apache.commons.collections4.CollectionUtils;
import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnSortType;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigSortITO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.common.spring.orm.hibernate.BCsQueryDslDaoUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.sdbp.bl.common.BCsCommonConsts;
import com.bcpraha.prj.sdbp.bl.common.customer.BCnCustomerCategoryStructureState;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCcgdEffectiveCustomerCategoryStructureTransactionalItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiCustomerCategoryStructureItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiEffectiveCustomerCategoryStructureTransactionalItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcTransactionalQueryMerger;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategory2ndLevelEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryKpiEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryLeafEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureCompatibilityEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemContextEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerCategoryStructureItemTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcCustomerClusterEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcEffectiveCustomerCategoryStructureTransactionEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcProcessingTypeEO;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategory2ndLevelEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryKpiEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryLeafEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryStructureCompatibilityEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryStructureEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryStructureItemContextEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryStructureItemEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryStructureItemTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerClusterEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgEffectiveCustomerCategoryStructureEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgEffectiveCustomerCategoryStructureTransactionEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgProcessingTypeEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcgSystemConfigurationEOMetadata;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerDAO}
 * </p>
 * <p>
 * Description: Customer DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/8/2019 3:13 PM
 */
@Repository
public class BCcCustomerDAO extends BCcCommonDAO implements BCiCustomerDAO {

	@Override
	public BCcCustomerCategoryEO getCustomerCategory(BCcDataId aCustomerCategoryId, LockMode aLockMode) {
		return resolveData(BCcCustomerCategoryEO.class, aCustomerCategoryId, aLockMode);
	}

	@Override
	public BCcCustomerCategoryEO findCustomerCategory(String aCustomerCategoryCode) {
		BCcgCustomerCategoryEOMetadata metadata = BCcgCustomerCategoryEOMetadata.customerCategory;
		return findUniqueByPredicates(metadata, false, metadata.customerCategoryCode.eq(aCustomerCategoryCode));
	}

	@Override
	public BCcCustomerCategoryEO insertCustomerCategory(BCcCustomerCategoryEO aCustomerCategoryEO) {
		BCcCustomerCategoryEO customerCategoryEO = insertData(aCustomerCategoryEO, true);
		return customerCategoryEO;
	}

	@Override
	public List<BCcCustomerCategoryEO> getCustomerCategoryList(
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Collection<BCcDataId> aExcludedCustomerCategoryIdCollection,
			Boolean aIsChannel) {

		BCcgCustomerCategoryEOMetadata metadata = BCcgCustomerCategoryEOMetadata.customerCategory;
		HibernateQuery<BCcCustomerCategoryEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerCategoryIdCollection != null) {
			query.where(metadata.customerCategoryId.in(aCustomerCategoryIdCollection, false));
		}

		if (CollectionUtils.isNotEmpty(aExcludedCustomerCategoryIdCollection)) {
			query.where(metadata.customerCategoryId.notIn(aExcludedCustomerCategoryIdCollection));
		}

		if (aIsChannel != null) {
			query.where(metadata.isChannel.eq(aIsChannel));
		}

		List<BCcCustomerCategoryEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCcDataId> getCustomerCategoryIdList() {
		BCcgCustomerCategoryEOMetadata metadata = BCcgCustomerCategoryEOMetadata.customerCategory;
		HibernateQuery<BCcDataId> query = createDetachedQueryFrom(metadata);

		List<BCcDataId> result = findAll(query.select(metadata.customerCategoryId));
		return result;
	}

	@Override
	public List<BCcDataId> getCustomerCategory2ndLevelIdList(
			BCcDataId aCustomerCategoryStructureId,
			Collection<BCcDataId> aCustomerCategoryIdCollection) {

		BCcgCustomerCategory2ndLevelEOMetadata metadata = BCcgCustomerCategory2ndLevelEOMetadata.customerCategory2ndLevel;
		HibernateQuery<BCcCustomerCategory2ndLevelEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerCategoryStructureId != null) {
			query.where(metadata.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		}
		if (aCustomerCategoryIdCollection != null) {
			query.where(metadata.customerCategoryId.in(aCustomerCategoryIdCollection, false));
		}

		List<BCcDataId> customerCategoryIdList = findAll(query.select(metadata.customerCategoryId).distinct());
		return customerCategoryIdList;
	}

	@Override
	public List<String> getCustomerCategoryNameList() {

		BCcgEffectiveCustomerCategoryStructureEOMetadata metadata = BCcgEffectiveCustomerCategoryStructureEOMetadata.effectiveCustomerCategoryStructure;
		HibernateQuery<String> query = createDetachedQueryFrom(metadata);
		query.select(metadata.customerCategoryName);

		query.distinct();
		query.orderBy(metadata.customerCategoryName.asc());

		List<String> customerCategoryList = findAll(query);
		return customerCategoryList;
	}

	@Override
	public List<BCcCustomerCategoryLeafEO> getCustomerCategoryLeafList(BCcDataId aCustomerCategoryStructureId) {
		BCcgCustomerCategoryLeafEOMetadata metadata = BCcgCustomerCategoryLeafEOMetadata.customerCategoryLeaf;
		HibernateQuery<BCcCustomerCategoryLeafEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerCategoryStructureId != null) {
			query.where(metadata.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		}

		List<BCcCustomerCategoryLeafEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCcDataId> getCustomerCategoryLeafIdList(
			BCcDataId aCustomerCategoryStructureId,
			Collection<BCcDataId> aCustomerCategoryIdCollection) {

		BCcgCustomerCategoryLeafEOMetadata metadata = BCcgCustomerCategoryLeafEOMetadata.customerCategoryLeaf;
		HibernateQuery<BCcCustomerCategoryLeafEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerCategoryStructureId != null) {
			query.where(metadata.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		}
		if (aCustomerCategoryIdCollection != null) {
			query.where(metadata.customerCategoryId.in(aCustomerCategoryIdCollection, false));
		}

		List<BCcDataId> customerCategoryIdList = findAll(query.select(metadata.customerCategoryId).distinct());
		return customerCategoryIdList;
	}

	@Override
	public List<String> getCustomerCategoryLeafCodeList(Boolean aActiveCustomerCategoryStructure) {
		BCcgCustomerCategoryLeafEOMetadata metadata = BCcgCustomerCategoryLeafEOMetadata.customerCategoryLeaf;

		HibernateQuery<String> query = createDetachedQueryFrom(metadata);
		query.select(metadata.customerCategoryCode);

		if (aActiveCustomerCategoryStructure != null) {
			BCcgCustomerCategoryStructureEOMetadata customerCategoryStructureMetadata = BCcgCustomerCategoryStructureEOMetadata.customerCategoryStructure;
			query.join(customerCategoryStructureMetadata).on(metadata.customerCategoryStructureId.eq(customerCategoryStructureMetadata.customerCategoryStructureId));
			query.where(customerCategoryStructureMetadata.active.eq(aActiveCustomerCategoryStructure));
		}

		query.distinct();
		query.orderBy(metadata.customerCategoryCode.asc());

		List<String> customerCategoryList = findAll(query);
		return customerCategoryList;
	}

	@Override
	public String generateCustomerCategoryChannelCode() {

		BCcgSystemConfigurationEOMetadata metadata = BCcgSystemConfigurationEOMetadata.systemConfiguration;
		HibernateQuery<BCcSystemConfigurationEO> query = createDetachedQueryFrom(metadata);

		BCcSystemConfigurationEO systemConfigurationEO = findUniqueByQuery(query, true);

		String customerCategoryChannelCode = String.format(
				BCsCommonConsts.CUSTOMER_CATEGORY_CHANEL_CODE_PREFIX + "%06d",
				systemConfigurationEO.getNextCustomerCategoryChannelNumber());
		systemConfigurationEO.setNextCustomerCategoryChannelNumber(systemConfigurationEO.getNextCustomerCategoryChannelNumber() + 1);

		return customerCategoryChannelCode;
	}

	@Override
	public BCcCustomerCategoryKpiEO getCustomerCategoryKpi(BCcDataId aCustomerCategoryKpiId, LockMode aLockMode) {
		BCcCustomerCategoryKpiEO customerCategoryKpiEO = resolveData(BCcCustomerCategoryKpiEO.class, aCustomerCategoryKpiId, aLockMode);
		return customerCategoryKpiEO;
	}

	@Override
	public List<BCcCustomerCategoryKpiEO> getCustomerCategoryKpiList() {
		BCcgCustomerCategoryKpiEOMetadata metadata = BCcgCustomerCategoryKpiEOMetadata.customerCategoryKpi;
		HibernateQuery<BCcCustomerCategoryKpiEO> query = createDetachedQueryFrom(metadata);

		List<BCcCustomerCategoryKpiEO> itemList = findAll(query);
		return itemList;
	}

	@Override
	public BCcCustomerCategoryStructureEO getCustomerCategoryStructure(
			BCcDataId aCustomerCategoryStructureId, LockMode aLockMode) {
		return resolveData(BCcCustomerCategoryStructureEO.class, aCustomerCategoryStructureId, aLockMode);
	}

	@Override
	public BCcCustomerCategoryStructureEO insertCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO) {
		return insertData(aCustomerCategoryStructureEO, true);
	}

	@Override
	public void deleteCustomerCategoryStructure(BCcCustomerCategoryStructureEO aCustomerCategoryStructureEO) {

		BCsQueryDslDaoUtils.deleteReferents(
				Collections.singletonList(BCcgCustomerCategoryStructureItemEOMetadata.customerCategoryStructureItem),
				Collections.singletonList(BCcgCustomerCategoryStructureItemEOMetadata.customerCategoryStructureItem.customerCategoryStructure.customerCategoryStructureId),
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
				getQueryDslTemplate(),
				getHibernateTemplate()
		);

		BCsQueryDslDaoUtils.deleteReferents(
				Collections.singletonList(BCcgCustomerCategoryStructureCompatibilityEOMetadata.customerCategoryStructureCompatibility),
				Collections.singletonList(BCcgCustomerCategoryStructureCompatibilityEOMetadata.customerCategoryStructureCompatibility.customerCategoryStructure.customerCategoryStructureId),
				aCustomerCategoryStructureEO.getCustomerCategoryStructureId(),
				getQueryDslTemplate(),
				getHibernateTemplate()
		);

		deleteData(aCustomerCategoryStructureEO);
	}

	@Override
	public List<BCcCustomerCategoryStructureEO> getCustomerCategoryStructureList(
			Collection<BCcDataId> aCustomerCategoryStructureIdCollection,
			Collection<BCnCustomerCategoryStructureState> aCustomerCategoryStructureStateCollection) {
		BCcgCustomerCategoryStructureEOMetadata metadata = BCcgCustomerCategoryStructureEOMetadata.customerCategoryStructure;
		HibernateQuery<BCcCustomerCategoryStructureEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerCategoryStructureIdCollection != null) {
			query.where(metadata.customerCategoryStructureId.in(aCustomerCategoryStructureIdCollection, false));
		}
		if (aCustomerCategoryStructureStateCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(
					metadata.customerCategoryStructureState,
					aCustomerCategoryStructureStateCollection,
					false));
		}

		List<BCcCustomerCategoryStructureEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcCustomerCategoryStructureEO getActiveCustomerCategoryStructure() {

		BCcgCustomerCategoryStructureEOMetadata metadata = BCcgCustomerCategoryStructureEOMetadata.customerCategoryStructure;

		HibernateQuery<BCcCustomerCategoryStructureEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.active.eq(true));

		BCcCustomerCategoryStructureEO result = findUniqueByQuery(query, true);
		return result;
	}

	@Override
	public List<BCiCustomerCategoryStructureItemOTO> getCustomerCategoryStructureItemList(BCiDataFilterITO<?> aDataFilter) {
		BCcCustomerCategoryStructureForGridQueryBuilder queryBuilder = createCustomerCategoryStructureForGridQueryBuilder();
		HibernateQuery<BCiCustomerCategoryStructureItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, true, true);

		List<BCiCustomerCategoryStructureItemOTO> itemList = findAll(query, aDataFilter);

		return itemList;
	}

	@Override
	public Long getCustomerCategoryStructureItemCount(BCiDataFilterITO<?> aDataFilter) {
		BCcCustomerCategoryStructureForGridQueryBuilder queryBuilder = createCustomerCategoryStructureForGridQueryBuilder();
		HibernateQuery<BCiCustomerCategoryStructureItemOTO> query = queryBuilder.buildQuery(null, aDataFilter, false, false);

		Long count = getCount(query);

		return count;
	}

	private BCcCustomerCategoryStructureForGridQueryBuilder createCustomerCategoryStructureForGridQueryBuilder() {
		return new BCcCustomerCategoryStructureForGridQueryBuilder();
	}

	@Override
	public BCcCustomerCategoryStructureItemEO findCustomerCategoryStructureItem(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId) {

		BCcgCustomerCategoryStructureItemEOMetadata metadata = BCcgCustomerCategoryStructureItemEOMetadata.customerCategoryStructureItem;
		HibernateQuery<BCcCustomerCategoryStructureItemEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerCategoryStructureId != null) {
			query.where(metadata.customerCategoryStructure.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		}

		if (aCustomerCategoryId != null) {
			query.where(metadata.customerCategory.customerCategoryId.eq(aCustomerCategoryId));
		}

		BCcCustomerCategoryStructureItemEO customerCategoryStructureItemEO = findUniqueByQuery(query, false);
		return customerCategoryStructureItemEO;

	}

	@Override
	public BCcCustomerCategoryStructureItemEO insertCustomerCategoryStructureItem(BCcCustomerCategoryStructureItemEO aCustomerCategoryStructureItemEO) {
		aCustomerCategoryStructureItemEO.getCustomerCategoryStructure().getCustomerCategoryStructureItemCollection().add(
				aCustomerCategoryStructureItemEO);
		return insertData(aCustomerCategoryStructureItemEO, true);
	}

	@Override
	public void deleteCustomerCategoryStructureItem(BCcCustomerCategoryStructureItemEO aCustomerCategoryStructureItemEO) {

		BCcCustomerCategoryStructureEO customerCategoryStructure = aCustomerCategoryStructureItemEO.getCustomerCategoryStructure();
		customerCategoryStructure.getCustomerCategoryStructureItemCollection().remove(aCustomerCategoryStructureItemEO);

		BCsQueryDslDaoUtils.deleteReferents(
				Collections.singletonList(BCcgCustomerCategoryStructureItemTransactionEOMetadata.customerCategoryStructureItemTransaction),
				Collections.singletonList(BCcgCustomerCategoryStructureItemTransactionEOMetadata.customerCategoryStructureItemTransaction.customerCategoryStructureItem.customerCategoryStructureItemId),
				aCustomerCategoryStructureItemEO.getCustomerCategoryStructureItemId(),
				getQueryDslTemplate(),
				getHibernateTemplate()
		);

		deleteData(aCustomerCategoryStructureItemEO);
	}

	@Override
	public List<BCcCustomerCategoryStructureItemEO> getCustomerCategoryStructureItemList(
			BCcDataId aCustomerCategoryStructureId,
			List<BCcDataId> aCustomerCategoryIdList,
			Boolean aAscendingOrder) {

		BCcgCustomerCategoryStructureItemEOMetadata metadata = BCcgCustomerCategoryStructureItemEOMetadata.customerCategoryStructureItem;
		HibernateQuery<BCcCustomerCategoryStructureItemEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerCategoryStructureId != null) {
			query.where(metadata.customerCategoryStructure.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		}

		if (aCustomerCategoryIdList != null) {
			query.where(metadata.customerCategory.customerCategoryId.in(aCustomerCategoryIdList));
		}

		if (aAscendingOrder != null) {
			query.orderBy(aAscendingOrder ? metadata.sortOrder.asc() : metadata.sortOrder.desc());
		}

		List<BCcCustomerCategoryStructureItemEO> result = findAll(query);
		return result;

	}

	@Override
	public BCcCustomerCategoryStructureItemTransactionEO findCustomerCategoryStructureItemTransactionEO(
			BCcDataId aTransactionId,
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aCustomerCategoryId) {

		BCcgCustomerCategoryStructureItemTransactionEOMetadata metadata = BCcgCustomerCategoryStructureItemTransactionEOMetadata.customerCategoryStructureItemTransaction;
		HibernateQuery<BCcCustomerCategoryStructureItemTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.transaction.transactionId.eq(aTransactionId));

		BCcgCustomerCategoryStructureItemEOMetadata customerCategoryStructureItemMetadata = BCcgCustomerCategoryStructureItemEOMetadata.customerCategoryStructureItem;
		query.leftJoin(metadata.customerCategoryStructureItem, customerCategoryStructureItemMetadata);

		BCcgCustomerCategoryStructureEOMetadata customerCategoryStructureMetadata1 = new BCcgCustomerCategoryStructureEOMetadata("ccs1");
		query.leftJoin(metadata.customerCategoryStructure, customerCategoryStructureMetadata1);

		BCcgCustomerCategoryStructureEOMetadata customerCategoryStructureMetadata2 = new BCcgCustomerCategoryStructureEOMetadata("ccs2");
		query.leftJoin(customerCategoryStructureItemMetadata.customerCategoryStructure, customerCategoryStructureMetadata2);

		if (aCustomerCategoryStructureId != null) {
			query.where(customerCategoryStructureMetadata1.customerCategoryStructureId.eq(aCustomerCategoryStructureId)
					.or(customerCategoryStructureMetadata2.customerCategoryStructureId.eq(aCustomerCategoryStructureId)));
		}
		else {
			query.where(customerCategoryStructureMetadata1.customerCategoryStructureId.isNull()
					.and(customerCategoryStructureMetadata2.customerCategoryStructureId.isNull()));
		}

		BCcgCustomerCategoryEOMetadata customerCategoryMetadata1 = new BCcgCustomerCategoryEOMetadata("cc1");
		query.leftJoin(metadata.customerCategory, customerCategoryMetadata1);

		BCcgCustomerCategoryEOMetadata customerCategoryMetadata2 = new BCcgCustomerCategoryEOMetadata("cc2");
		query.leftJoin(customerCategoryStructureItemMetadata.customerCategory, customerCategoryMetadata2);

		query.where(customerCategoryMetadata1.customerCategoryId.eq(aCustomerCategoryId)
				.or(customerCategoryMetadata2.customerCategoryId.eq(aCustomerCategoryId)));

		BCcCustomerCategoryStructureItemTransactionEO customerCategoryStructureItemTransactionEO = findUniqueByQuery(query, false);
		return customerCategoryStructureItemTransactionEO;
	}

	@Override
	public BCcCustomerCategoryStructureItemTransactionEO insertCustomerCategoryStructureItemTransaction(
			BCcCustomerCategoryStructureItemTransactionEO aTransactionEO) {
		BCcCustomerCategoryStructureItemTransactionEO insertedEO = insertData(aTransactionEO, true);
		return insertedEO;
	}

	@Override
	public List<BCcCustomerCategoryStructureItemTransactionEO> getCustomerCategoryStructureItemTransactionList(
			BCcDataId aTransactionId,
			Boolean aIsDeleted) {

		BCcgCustomerCategoryStructureItemTransactionEOMetadata metadata = BCcgCustomerCategoryStructureItemTransactionEOMetadata.customerCategoryStructureItemTransaction;
		HibernateQuery<BCcCustomerCategoryStructureItemTransactionEO> query = createDetachedQueryFrom(metadata);

		if (aTransactionId != null) {
			query.where(metadata.transaction.transactionId.eq(aTransactionId));
		}

		if (aIsDeleted != null) {
			query.where(metadata.isDeleted.eq(aIsDeleted));
		}

		List<BCcCustomerCategoryStructureItemTransactionEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcCustomerCategoryStructureItemContextEO insertCustomerCategoryStructureItemContext(BCcCustomerCategoryStructureItemContextEO aCustomerCategoryStructureItemContextEO) {
		return insertData(aCustomerCategoryStructureItemContextEO, true);
	}

	@Override
	public List<BCcCustomerCategoryStructureItemContextEO> getCustomerCategoryStructureItemContextList(
			BCcDataId aCustomerCategoryStructureId,
			BCnDataSourceType aDataSourceType) {

		BCcgCustomerCategoryStructureItemContextEOMetadata metadata = BCcgCustomerCategoryStructureItemContextEOMetadata.customerCategoryStructureItemContext;
		HibernateQuery<BCcCustomerCategoryStructureItemContextEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerCategoryStructureId != null) {
			BCcgCustomerCategoryStructureItemEOMetadata customerCategoryStructureItemMetadata = BCcgCustomerCategoryStructureItemEOMetadata.customerCategoryStructureItem;
			query.join(metadata.customerCategoryStructureItem, customerCategoryStructureItemMetadata);

			query.where(customerCategoryStructureItemMetadata.customerCategoryStructure.customerCategoryStructureId.eq(
					aCustomerCategoryStructureId));
		}

		if (aDataSourceType != null) {
			query.where(metadata.dataSourceType.eq(aDataSourceType));
		}

		List<BCcCustomerCategoryStructureItemContextEO> result = findAll(query);
		return result;
	}

	@Override
	public BCcEffectiveCustomerCategoryStructureEO findEffectiveCustomerCategoryStructure(
			BCcDataId aCustomerCategoryStructureId,
			String aCustomerCategoryCode) {

		BCcgEffectiveCustomerCategoryStructureEOMetadata metadata = BCcgEffectiveCustomerCategoryStructureEOMetadata.effectiveCustomerCategoryStructure;
		HibernateQuery<BCcEffectiveCustomerCategoryStructureEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		query.where(metadata.customerCategoryCode.eq(aCustomerCategoryCode));

		BCcEffectiveCustomerCategoryStructureEO effectiveCustomerCategoryStructureEO = findUniqueByQuery(query, false);
		return effectiveCustomerCategoryStructureEO;
	}

	@Override
	public List<BCcEffectiveCustomerCategoryStructureEO> getEffectiveCustomerCategoryStructureList(
			BCcDataId aCustomerCategoryStructureId,
			Collection<BCcDataId> aCustomerCategoryIdCollection,
			Boolean aAscendingOrder) {

		BCcgEffectiveCustomerCategoryStructureEOMetadata metadata = BCcgEffectiveCustomerCategoryStructureEOMetadata.effectiveCustomerCategoryStructure;
		HibernateQuery<BCcEffectiveCustomerCategoryStructureEO> query = createDetachedQueryFrom(metadata);

		if (aCustomerCategoryStructureId != null) {
			query.where(metadata.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		}

		if (aCustomerCategoryIdCollection != null) {
			query.where(metadata.customerCategoryId.in(aCustomerCategoryIdCollection, false));
		}

		if (aAscendingOrder != null) {
			query.orderBy(aAscendingOrder ? metadata.sortOrder.asc() : metadata.sortOrder.desc());
		}

		List<BCcEffectiveCustomerCategoryStructureEO> result = findAll(query);
		return result;
	}

	@Override
	public List<BCcDataId> getEffectiveCustomerCategoryStructureIdList(BCcDataId aCustomerCategoryStructureId) {

		if (aCustomerCategoryStructureId == null) {
			throw new IllegalArgumentException("aCustomerCategoryStructureId can not be null.");
		}

		BCcgEffectiveCustomerCategoryStructureEOMetadata metadata = BCcgEffectiveCustomerCategoryStructureEOMetadata.effectiveCustomerCategoryStructure;
		HibernateQuery<BCcDataId> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customerCategoryStructureId.eq(aCustomerCategoryStructureId));

		List<BCcDataId> result = findAll(query.select(metadata.customerCategoryId));
		return result;
	}

	@Override
	public BCcEffectiveCustomerCategoryStructureEO getEffectiveCustomerCategoryStructure(
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId) {

		BCcgEffectiveCustomerCategoryStructureEOMetadata metadata = BCcgEffectiveCustomerCategoryStructureEOMetadata.effectiveCustomerCategoryStructure;
		HibernateQuery<BCcEffectiveCustomerCategoryStructureEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customerCategoryId.eq(aCustomerCategoryId));
		query.where(metadata.customerCategoryStructureId.eq(aCustomerCategoryStructureId));

		BCcEffectiveCustomerCategoryStructureEO result = findUniqueByQuery(query, true);
		return result;
	}

	@Override
	public BCcEffectiveCustomerCategoryStructureTransactionEO findEffectiveCustomerCategoryStructureTransaction(
			BCcDataId aTransactionId,
			BCcDataId aCustomerCategoryId,
			BCcDataId aCustomerCategoryStructureId) {

		BCcgEffectiveCustomerCategoryStructureTransactionEOMetadata metadata = BCcgEffectiveCustomerCategoryStructureTransactionEOMetadata.effectiveCustomerCategoryStructureTransaction;
		HibernateQuery<BCcEffectiveCustomerCategoryStructureTransactionEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.transactionId.eq(aTransactionId));
		query.where(metadata.customerCategoryId.eq(aCustomerCategoryId));

		if (aCustomerCategoryStructureId != null) {
			query.where(metadata.customerCategoryStructureId.eq(aCustomerCategoryStructureId));
		}

		BCcEffectiveCustomerCategoryStructureTransactionEO result = findUniqueByQuery(query, false);
		return result;
	}

	@Override
	public List<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> getEffectiveCustomerCategoryStructureTransactionItemList(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionalId,
			Boolean aIsCustomerCategoryChannel,
			BCcDataId aParentCustomerCategoryId,
			boolean aParentCustomerCategoryFilterEnabled,
			Boolean aAscendingOrder) {

		BCcTransactionalQueryMerger<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO, BCcEffectiveCustomerCategoryStructureTransactionalItemQueryBuilder> queryMerger = createEffectiveCustomerCategoryStructureTransactionalItemQueryMerger(
				aCustomerCategoryStructureId, aIsCustomerCategoryChannel, aParentCustomerCategoryId, aParentCustomerCategoryFilterEnabled);

		BCigdDataFilterITO<?> filter = BCsFilterUtils.createFilter();
		if (aAscendingOrder != null) {
			BCcgdGridConfigSortITO sortITO = new BCcgdGridConfigSortITO();
			sortITO.setName(BCcgTOMetadata.ADMIN_CUSTOMER_EFFECTIVE_CUSTOMER_CATEGORY_STRUCTURE_TRANSACTIONAL_ITEM_OTO.SORT_ORDER);
			sortITO.setType(aAscendingOrder ? BCnSortType.ASC : BCnSortType.DESC);
			filter.setSort(List.of(sortITO));
		}
		filter.setRecordCount(null);

		List<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO> list = queryMerger.executeListQuery(
				aTransactionalId,
				this::findAll,
				filter);
		return list;
	}

	@Override
	public BCiEffectiveCustomerCategoryStructureTransactionalItemOTO findEffectiveCustomerCategoryStructureTransactionItem(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionalId,
			BCcDataId aCustomerCategoryId) {

		BCcTransactionalQueryMerger<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO, BCcEffectiveCustomerCategoryStructureTransactionalItemQueryBuilder> queryMerger = createEffectiveCustomerCategoryStructureTransactionalItemQueryMerger(
				aCustomerCategoryStructureId, null, null, false);
		BCiEffectiveCustomerCategoryStructureTransactionalItemOTO itemOTO = queryMerger.executeItemQuery(
				null,
				aCustomerCategoryId,
				aTransactionalId,
				aQuery -> findUniqueByQuery(aQuery, false),
				false);

		return itemOTO;
	}

	@Override
	public BCiEffectiveCustomerCategoryStructureTransactionalItemOTO getEffectiveCustomerCategoryStructureTransactionItem(
			BCcDataId aCustomerCategoryStructureId,
			BCcDataId aTransactionalId,
			BCcDataId aCustomerCategoryId) {

		BCcTransactionalQueryMerger<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO, BCcEffectiveCustomerCategoryStructureTransactionalItemQueryBuilder> queryMerger = createEffectiveCustomerCategoryStructureTransactionalItemQueryMerger(
				aCustomerCategoryStructureId, null, null, false);
		BCiEffectiveCustomerCategoryStructureTransactionalItemOTO itemOTO = queryMerger.executeItemQuery(
				null,
				aCustomerCategoryId,
				aTransactionalId,
				aQuery -> findUniqueByQuery(aQuery, false),
				true);

		return itemOTO;
	}

	private BCcTransactionalQueryMerger<BCiEffectiveCustomerCategoryStructureTransactionalItemOTO, BCcEffectiveCustomerCategoryStructureTransactionalItemQueryBuilder> createEffectiveCustomerCategoryStructureTransactionalItemQueryMerger(
			BCcDataId aCustomerCategoryStructureId,
			Boolean aIsCustomerCategoryChannel,
			BCcDataId aParentCustomerCategoryId,
			boolean aParentCustomerCategoryFilterEnabled) {

		return new BCcTransactionalQueryMerger<>(
				(aBaseEntityId, aTransactionalEntityId, aQueryBuilderMode) -> {
					if (aBaseEntityId != null) {
						throw new IllegalArgumentException(
								"Base entity id must be null. - Customer category id is used to identify both types of records");
					}
					return new BCcEffectiveCustomerCategoryStructureTransactionalItemQueryBuilder(
							aCustomerCategoryStructureId,
							aTransactionalEntityId,
							aIsCustomerCategoryChannel,
							aParentCustomerCategoryId,
							aParentCustomerCategoryFilterEnabled,
							aQueryBuilderMode);
				},
				BCcEffectiveCustomerCategoryStructureTransactionalItemQueryBuilder.getDefaultSort(),
				BCcgdEffectiveCustomerCategoryStructureTransactionalItemOTO.class);
	}

	@Override
	public BCcCustomerCategoryStructureCompatibilityEO insertCustomerCategoryStructureCompatibility(
			BCcCustomerCategoryStructureCompatibilityEO aCustomerCategoryStructureCompatibilityEO) {

		BCcCustomerCategoryStructureCompatibilityEO customerCategoryStructureCompatibilityEO = insertData(
				aCustomerCategoryStructureCompatibilityEO,
				true);
		aCustomerCategoryStructureCompatibilityEO.getCustomerCategoryStructure().getCustomerCategoryStructureCompatibilityCollection().add(
				customerCategoryStructureCompatibilityEO);

		return customerCategoryStructureCompatibilityEO;
	}

	@Override
	public List<BCcProcessingTypeEO> getProcessingTypeList() {

		BCcgProcessingTypeEOMetadata metadata = BCcgProcessingTypeEOMetadata.processingType;
		HibernateQuery<BCcProcessingTypeEO> query = createDetachedQueryFrom(metadata);

		List<BCcProcessingTypeEO> processingTypeEOList = findAll(query);
		return processingTypeEOList;
	}

	@Override
	public BCcCustomerClusterEO getCustomerCluster(BCcDataId aCustomerClusterId, LockMode aLockMode) {
		BCcgCustomerClusterEOMetadata metadata = BCcgCustomerClusterEOMetadata.customerCluster;
		HibernateQuery<BCcCustomerClusterEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.customerClusterId.eq(aCustomerClusterId));

		BCcCustomerClusterEO customerCategoryKpi = findUniqueByQuery(query, false);
		return customerCategoryKpi;
	}

}
