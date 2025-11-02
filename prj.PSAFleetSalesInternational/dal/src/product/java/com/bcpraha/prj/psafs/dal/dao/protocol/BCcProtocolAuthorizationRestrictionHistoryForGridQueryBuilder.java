package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCcgdProtocolAuthorizationRestrictionHistoryItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionHistoryItemOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationRestrictionHistoryForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationRestrictionHistoryForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol authorization discount history for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/15/2021 6:26 AM
 */
public class BCcProtocolAuthorizationRestrictionHistoryForGridQueryBuilder extends
		BCcQueryBuilder<BCiProtocolAuthorizationRestrictionHistoryItemOTO> {

	private BCcgProtocolAuthorizationRestrictionHistoryForGridEOMetadata metadata;

	private final BCcDataId protocolAuthorizationRestrictionId;

	/**
	 * @param aProtocolAuthorizationRestrictionId Identifier of the authorization restriction protocol
	 */
	public BCcProtocolAuthorizationRestrictionHistoryForGridQueryBuilder(BCcDataId aProtocolAuthorizationRestrictionId) {
		protocolAuthorizationRestrictionId = aProtocolAuthorizationRestrictionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		String entityAlias = resolveEntityAlias("padhfg", aQueryBuilderAlias);
		metadata = new BCcgProtocolAuthorizationRestrictionHistoryForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolAuthorizationRestrictionHistoryItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolAuthorizationRestrictionHistoryItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (protocolAuthorizationRestrictionId != null) {
			query.where(metadata.protocolAuthorizationRestrictionId.eq(protocolAuthorizationRestrictionId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolAuthorizationRestrictionHistoryItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolAuthorizationRestrictionHistoryId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolAuthorizationRestrictionHistoryItemOTO> getResultTypeClass() {
		return BCcgdProtocolAuthorizationRestrictionHistoryItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(15);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ID,
				metadata.protocolAuthorizationRestrictionHistoryId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.RESTRICTION_VALUE,
				metadata.restrictionValue);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.RESTRICTION_VALUE_TYPE,
				metadata.restrictionValueType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.CHANGED_BY_USER_NAME,
				metadata.changedByUserName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.CHANGED_AT,
				metadata.changedAt);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolAuthorizationRestrictionHistoryId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolAuthorizationRestrictionHistoryItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolAuthorizationRestrictionHistoryId.asc());
	}

}
