package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.util.filter.BCcSingleRightValue;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.builder.BCiFilterFieldBuilder;
import com.bcpraha.prj.psafs.bl.common.system.BCiSecurityActionFieldDefinition;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.system.BCcgdSecurityActionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiSecurityActionItemOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSecurityActionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSecurityActionUserRoleEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserRoleDefinitionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.Predicate;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSecurityActionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Security Action For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 24.04.2023 16:09
 */
public class BCcSecurityActionForGridQueryBuilder extends BCcQueryBuilder<BCiSecurityActionItemOTO> {

	private final BCcDataId applicationVersionId;
	private final Map<String, Expression<?>> securityActionFieldProjectionMap;

	private BCcgSecurityActionEOMetadata metadata;

	/**
	 * @param aApplicationVersionId application versionId
	 * @param aSecurityActionFieldDefinitionList SecurityActionFieldDefinitionList
	 */
	public BCcSecurityActionForGridQueryBuilder(
			BCcDataId aApplicationVersionId,
			List<BCiSecurityActionFieldDefinition> aSecurityActionFieldDefinitionList) {

		this.applicationVersionId = aApplicationVersionId;
		Map<String, Expression<?>> securityActionFieldMap = new HashMap<>();

		if (aSecurityActionFieldDefinitionList != null) {

			securityActionFieldMap = aSecurityActionFieldDefinitionList.stream()
					.collect(Collectors.toMap(
							BCiSecurityActionFieldDefinition::getFieldIndent,
							fieldDefinition -> Expressions.asString(fieldDefinition.getFieldIndent())
					));
		}
		this.securityActionFieldProjectionMap = securityActionFieldMap;
	}

	/**
	 * @return BCcgSecurityActionEOMetadata
	 */
	public BCcgSecurityActionEOMetadata getMetadata() {
		return metadata;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("securityaction", aQueryBuilderAlias);
		metadata = new BCcgSecurityActionEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiSecurityActionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSecurityActionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (applicationVersionId != null) {
			query.where(metadata.applicationVersion.applicationVersionId.eq(applicationVersionId));
		}
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSecurityActionItemOTO> aQuery, BCcDataId aSecurityActionId) {
		aQuery.where(metadata.securityActionId.eq(aSecurityActionId));
	}

	@Override
	protected Class<? extends BCiSecurityActionItemOTO> getResultTypeClass() {
		return BCcgdSecurityActionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.SYSTEM_SECURITY_ACTION_ITEM_OTO.SECURITY_ACTION_ID,
				metadata.securityActionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.SYSTEM_SECURITY_ACTION_ITEM_OTO.SECURITY_ACTION_NAME,
				metadata.securityActionName);

		fieldProjectionMap.putAll(securityActionFieldProjectionMap);

		return fieldProjectionMap;
	}

	@Override
	protected Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> createCustomFilterBuilderMap(BCcDataId aTransactionId) {

		Map<Expression<?>, BCiFilterFieldBuilder<Predicate, ? extends Expression<?>, ?>> filterFieldBuilderMap = new HashMap<>();

		for (Map.Entry<String, Expression<?>> pairEntry : securityActionFieldProjectionMap.entrySet()) {
			filterFieldBuilderMap.put(
					pairEntry.getValue(),
					new BCcSecurityActionFilterFieldBuilder(metadata, pairEntry.getKey()));
		}
		return filterFieldBuilderMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.securityActionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSecurityActionItemOTO> aQuery) {
		aQuery.orderBy(metadata.securityActionId.asc());
	}

	private static final class BCcSecurityActionFilterFieldBuilder implements BCiFilterFieldBuilder<Predicate, Expression<?>, Boolean> {

		private final BCcgSecurityActionEOMetadata securityActionMetadata;
		private final String userRoleCode;

		/**
		 * @param aSecurityActionMetadata entity metadata
		 * @param aUserRoleCode Code for the User Role
		 */
		private BCcSecurityActionFilterFieldBuilder(
				BCcgSecurityActionEOMetadata aSecurityActionMetadata, String aUserRoleCode) {
			securityActionMetadata = aSecurityActionMetadata;
			this.userRoleCode = aUserRoleCode;
		}

		@Override
		public Predicate buildFieldCondition(
				Expression<?> aField,
				BCnComparisonOperator aComparisonOperator,
				BCcSingleRightValue<Boolean> aRightValue,
				boolean aIsNegation,
				boolean aIsCaseInsensitive) {

			BCcgSecurityActionEOMetadata securityActionMetadata2 = BCcgSecurityActionEOMetadata.securityAction;
			BCcgUserRoleDefinitionEOMetadata userRoleDefinitionMetadata = BCcgUserRoleDefinitionEOMetadata.userRoleDefinition;
			BCcgSecurityActionUserRoleEOMetadata securityActionUserRoleMetadata = BCcgSecurityActionUserRoleEOMetadata.securityActionUserRole;

			HibernateQuery<BCcDataId> query = BCsQueryDslFactory.createDetachedQueryFrom(securityActionUserRoleMetadata);

			query.select(securityActionUserRoleMetadata.securityAction.securityActionId);

			query.leftJoin(securityActionUserRoleMetadata.securityAction, securityActionMetadata2);
			query.leftJoin(securityActionUserRoleMetadata.userRoleDefinition, userRoleDefinitionMetadata);

			query.where(userRoleDefinitionMetadata.userRoleCode.eq(userRoleCode));
			query.where(securityActionMetadata2.securityActionId.eq(securityActionMetadata.securityActionId));

			if (BCnComparisonOperator.EQUALS.equals(aComparisonOperator)) {
				query.where(securityActionUserRoleMetadata.isEnabled.eq(aRightValue.getValue()));
			}
			else if (BCnComparisonOperator.IS_NULL.equals(aComparisonOperator)) {
				query.where(securityActionUserRoleMetadata.userRoleDefinition.isNull());
			}
			else {
				throw new IllegalArgumentException("The operator [" + aComparisonOperator + "] is not supported!");
			}

			Predicate result;
			if (aIsNegation) {
				result = query.notExists();
			}
			else {
				result = query.exists();
			}

			return result;
		}
	}
}
