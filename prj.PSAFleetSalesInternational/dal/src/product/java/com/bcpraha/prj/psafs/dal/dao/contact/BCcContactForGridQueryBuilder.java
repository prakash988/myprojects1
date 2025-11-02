package com.bcpraha.prj.psafs.dal.dao.contact;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.contact.BCnContactTrafficLight;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCcgdContactItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.contact.BCiContactItemOTO;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcContactForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Contact for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/15/2020 2:33 PM
 */
public class BCcContactForGridQueryBuilder extends BCcQueryBuilder<BCiContactItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final List<BCcDataId> dealerIdList;
	private final BCcDataId dealerId;
	private final BCcDataId customerId;
	private final Boolean isConfidential;

	private BCcgContactForGridEOMetadata metadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 * @param aDealerIdList Array of available dealers or <code>null</code>
	 * @param aDealerId Identifier of the dealer
	 * @param aCustomerId Identifier of the customer
	 * @param aIsConfidential Filter for the "isConfidential" field
	 */
	public BCcContactForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			List<BCcDataId> aDealerIdList,
			BCcDataId aDealerId,
			BCcDataId aCustomerId,
			Boolean aIsConfidential) {

		marketMandantCondition = aMarketMandantCondition;
		dealerIdList = aDealerIdList;
		dealerId = aDealerId;
		customerId = aCustomerId;
		isConfidential = aIsConfidential;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("cfgqb", aQueryBuilderAlias);
		metadata = new BCcgContactForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiContactItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiContactItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsContactDaoUtils.appendContactConditions(
				query,
				marketMandantCondition,
				dealerIdList,
				dealerId,
				customerId,
				isConfidential,
				metadata);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiContactItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.contactId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiContactItemOTO> getResultTypeClass() {
		return BCcgdContactItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(22);

		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_ID, metadata.contactId);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.MANDANT, metadata.mandant);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.DEALER_ID, metadata.dealerId);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CUSTOMER_ID, metadata.customerId);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_TYPE, metadata.contactTargetType);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_TITLE, metadata.contactTargetTitle);

		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_NUMBER, metadata.contactTargetNumber);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_NAME, metadata.contactTargetName);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_ZIP, metadata.contactTargetZip);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TARGET_CITY, metadata.contactTargetCity);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CUSTOMER_CLASSIFICATION_NAME, metadata.customerClassificationName);

		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.TRAFFIC_LIGHT, metadata.trafficLight);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_TYPE, metadata.contactType);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_STATE, metadata.contactState);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CATEGORY_NAME, metadata.contactCategoryName);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_START_DATE, metadata.contactStartDate);

		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.RESPONSIBLE_USER_NAME, metadata.responsibleUserName);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CREATED_BY_USER_NAME, metadata.contactCreatedByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_CREATED_AT, metadata.contactCreatedAt);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.CONTACT_PARTICIPANTS, metadata.contactParticipants);
		fieldProjectionMap.put(BCcgTOMetadata.CONTACT_CONTACT_ITEM_OTO.IS_CONFIDENTIAL, metadata.isConfidential);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.contactId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiContactItemOTO> aQuery) {
		aQuery.orderBy(metadata.contactId.asc());
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {
		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		filterFieldBuilderMap.put(
				metadata.trafficLight,
				new BCcContactTrafficLightFilterFieldBuilder(metadata));

		return filterFieldBuilderMap;
	}

	private static final class BCcContactTrafficLightFilterFieldBuilder
			implements BCiFilterFieldBuilder<Predicate, Expression<?>, BCnContactTrafficLight> {

		private final BCcgContactForGridEOMetadata contactForGridEntityMetadata;

		/**
		 * @param aContactForGridEntityMetadata entity metadata
		 */
		BCcContactTrafficLightFilterFieldBuilder(BCcgContactForGridEOMetadata aContactForGridEntityMetadata) {
			contactForGridEntityMetadata = aContactForGridEntityMetadata;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<BCnContactTrafficLight> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			Predicate result = null;
			if (BCnContactTrafficLight.PLANNED.equals(aRightValue.getValue())) {
				if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
					result = contactForGridEntityMetadata.trafficLight.eq(BCnContactTrafficLight.CLOSED).not();
				}
				else {
					throw new IllegalArgumentException("Operator is not supported! [" + aComparisonOperator + "]");
				}

				if (aIsNegation) {
					result = result.not();
				}
			}
			return result;

		}
	}
}
