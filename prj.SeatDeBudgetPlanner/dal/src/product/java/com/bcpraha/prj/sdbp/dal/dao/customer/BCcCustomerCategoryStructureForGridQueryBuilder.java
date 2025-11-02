package com.bcpraha.prj.sdbp.dal.dao.customer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCcgdCustomerCategoryStructureItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.admin.customer.BCiCustomerCategoryStructureItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.customer.BCcgCustomerCategoryStructureForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerCategoryStructureForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Customer category structure for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 8/2/2023 1:16 PM
 */
public class BCcCustomerCategoryStructureForGridQueryBuilder extends BCcQueryBuilder<BCiCustomerCategoryStructureItemOTO> {

	private BCcgCustomerCategoryStructureForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcCustomerCategoryStructureForGridQueryBuilder}
	 */
	public BCcCustomerCategoryStructureForGridQueryBuilder() {
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("ccsfg", aQueryBuilderAlias);
		metadata = new BCcgCustomerCategoryStructureForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCustomerCategoryStructureItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCustomerCategoryStructureItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerCategoryStructureItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.customerCategoryStructureId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCustomerCategoryStructureItemOTO> getResultTypeClass() {
		return BCcgdCustomerCategoryStructureItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(11);

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_ID,
				metadata.customerCategoryStructureId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_CODE,
				metadata.customerCategoryStructureCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_NAME,
				metadata.customerCategoryStructureName);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CUSTOMER_STRUCTURE_VERSION,
				metadata.customerCategoryStructureVersion);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CUSTOMER_CATEGORY_STRUCTURE_STATE,
				metadata.customerCategoryStructureState);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.VALID_SINCE, metadata.validSince);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.VALID_UNTIL, metadata.validUntil);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CUSTOMER_CUSTOMER_CATEGORY_STRUCTURE_ITEM_OTO.CHANGED_AT, metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.customerCategoryStructureId;
	}
}
