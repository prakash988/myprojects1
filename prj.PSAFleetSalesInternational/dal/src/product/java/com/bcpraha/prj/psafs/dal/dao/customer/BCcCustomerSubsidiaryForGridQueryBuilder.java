package com.bcpraha.prj.psafs.dal.dao.customer;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.customer.BCiCustomerProtocolCondition;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolLeaserCondition;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCcgdCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.customer.BCiCustomerSubsidiaryItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerRelationForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCustomerSubsidiaryForGridQueryBuilder}
 * </p>
 * <p>
 * Description: customer subsidiary for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/7/2022 12:53 AM
 */
public class BCcCustomerSubsidiaryForGridQueryBuilder extends BCcQueryBuilder<BCiCustomerSubsidiaryItemOTO> {

	private final BCcDataId masterCustomerId;
	private final BCiMarketCondition marketCondition;
	private final BCnCustomerCareType customerCareType;
	private final BCiCustomerProtocolCondition customerProtocolCondition;

	private BCcgCustomerRelationForGridEOMetadata metadata;

	/**
	 * @param aMasterCustomerId identifier of the master customer
	 * @param aMarketCondition market condition
	 * @param aCustomerCareType customer care type
	 * @param aCustomerProtocolCondition the customer protocol condition
	 */
	public BCcCustomerSubsidiaryForGridQueryBuilder(
			BCcDataId aMasterCustomerId,
			BCiMarketCondition aMarketCondition,
			BCnCustomerCareType aCustomerCareType,
			BCiCustomerProtocolCondition aCustomerProtocolCondition) {
		masterCustomerId = aMasterCustomerId;
		marketCondition = aMarketCondition;
		customerCareType = aCustomerCareType;
		customerProtocolCondition = aCustomerProtocolCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("crqb", aQueryBuilderAlias);
		metadata = new BCcgCustomerRelationForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiCustomerSubsidiaryItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiCustomerSubsidiaryItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketCondition(query, marketCondition, metadata.marketId);
		BCsCustomerDaoUtils.appendCustomerProtocolCondition(query, customerProtocolCondition, metadata.slaveCustomerId, "qb");

		if (masterCustomerId != null) {
			query.where(metadata.masterCustomerId.eq(masterCustomerId));
		}

		if (customerCareType != null) {
			query.where(metadata.customerCareType.eq(customerCareType));
		}

		query.where(metadata.customerRelationKind.eq(BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY));

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCustomerSubsidiaryItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.customerRelationId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCustomerSubsidiaryItemOTO> getResultTypeClass() {
		return BCcgdCustomerSubsidiaryItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(10);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_RELATION_ID, metadata.customerRelationId);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_ID, metadata.slaveCustomerId);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_CODE, metadata.customerCode);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, metadata.customerNationalIdent);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_LEGAL_NAME, metadata.customerLegalName);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CUSTOMER_RRDI_NUMBERS, metadata.customerRrdiNumbers);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.LEASER, metadata.isLeaser);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.CITY, metadata.city);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.ZIP, metadata.zip);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_SINCE, metadata.validSince);
		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.VALID_UNTIL, metadata.validUntil);

		fieldProjectionMap.put(BCcgTOMetadata.CUSTOMER_CUSTOMER_SUBSIDIARY_ITEM_OTO.STATE, metadata.state);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.customerRelationId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiCustomerSubsidiaryItemOTO> aQuery) {
		aQuery.orderBy(metadata.customerRelationId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(
			BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				metadata.customerRrdiNumbers,
				new BCcCustomerRrdiNumberFilterFieldBuilder(metadata.slaveCustomerId));

		return filterFieldBuilderMap;
	}


}
