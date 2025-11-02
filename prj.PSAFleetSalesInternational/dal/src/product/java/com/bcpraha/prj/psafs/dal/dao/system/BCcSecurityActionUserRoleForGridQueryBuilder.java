package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.system.BCcgdSecurityActionUserRoleFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.system.BCiSecurityActionUserRoleFlatItemOTO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgSecurityActionUserRoleEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcSecurityActionUserRoleForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Security action user role for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author hp
 * @date 25.04.2023 11:11
 */
public class BCcSecurityActionUserRoleForGridQueryBuilder extends BCcQueryBuilder<BCiSecurityActionUserRoleFlatItemOTO> {

	private final Collection<BCcDataId> securityActionIdCollection;
	private final Collection<BCcDataId> userRoleDefIdCollection;

	private BCcgSecurityActionUserRoleEOMetadata metadata;

	/**
	 * @param aSecurityActionIdCollection SecurityActionIdCollection
	 * @param aUserRoleDefIdCollection UserRoleDefIdCollection
	 */
	public BCcSecurityActionUserRoleForGridQueryBuilder(
			Collection<BCcDataId> aSecurityActionIdCollection,
			Collection<BCcDataId> aUserRoleDefIdCollection) {
		this.securityActionIdCollection = aSecurityActionIdCollection;
		this.userRoleDefIdCollection = aUserRoleDefIdCollection;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("securityactionuserrole", aQueryBuilderAlias);
		metadata = new BCcgSecurityActionUserRoleEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiSecurityActionUserRoleFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiSecurityActionUserRoleFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (this.securityActionIdCollection != null) {
			query.where(metadata.securityAction.securityActionId.in(securityActionIdCollection, false));
		}
		if (this.userRoleDefIdCollection != null) {
			query.where(metadata.userRoleDefinition.userRoleDefinitionId.in(userRoleDefIdCollection, false));
		}
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiSecurityActionUserRoleFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.securityActionUserRoleId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiSecurityActionUserRoleFlatItemOTO> getResultTypeClass() {
		return BCcgdSecurityActionUserRoleFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.SYSTEM_SECURITY_ACTION_USER_ROLE_FLAT_ITEM_OTO.SECURITY_ACTION_USER_ROLE_ID,
				metadata.securityActionUserRoleId);
		fieldProjectionMap.put(
				BCcgTOMetadata.SYSTEM_SECURITY_ACTION_USER_ROLE_FLAT_ITEM_OTO.SECURITY_ACTION_ID,
				metadata.securityAction.securityActionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.SYSTEM_SECURITY_ACTION_USER_ROLE_FLAT_ITEM_OTO.SECURITY_ACTION_USER_ROLE_DEFINITION_ID,
				metadata.userRoleDefinition.userRoleDefinitionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.SYSTEM_SECURITY_ACTION_USER_ROLE_FLAT_ITEM_OTO.IS_ENABLED,
				metadata.isEnabled);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.securityActionUserRoleId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiSecurityActionUserRoleFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.securityActionUserRoleId.asc());
	}
}

