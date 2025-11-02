package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiUserItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcUserForGridQueryBuilder}
 * </p>
 * <p>
 * Description: user for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/2/2020 1:16 PM
 */
public class BCcUserForGridQueryBuilder extends BCcQueryBuilder<BCiUserItemOTO> {

	private BCcgUserForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcUserForGridQueryBuilder}
	 */
	public BCcUserForGridQueryBuilder() {
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("ufgqb", aQueryBuilderAlias);
		metadata = new BCcgUserForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiUserItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiUserItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		query.where(metadata.visible.isTrue());

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiUserItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.userId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiUserItemOTO> getResultTypeClass() {
		return BCcgdUserItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(6);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ITEM_OTO.ACTIVE, metadata.active);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ITEM_OTO.USER_ID, metadata.userId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LOGIN_NAME, metadata.username);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ITEM_OTO.EXTERNAL_USER_IDENT, metadata.externalUserIdent);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ITEM_OTO.FIRST_NAME, metadata.firstName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ITEM_OTO.LAST_NAME, metadata.lastName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ITEM_OTO.EMAIL, metadata.email);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ITEM_OTO.USER_ROLES, metadata.userRoles);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ITEM_OTO.CONFIDENTIAL_DATA_ACCESSIBLE, metadata.isConfidentialDataAccessible);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.userId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiUserItemOTO> aQuery) {
		aQuery.orderBy(metadata.userId.asc());
	}

	/**
	 * @return metadata for the queried EO
	 */
	public BCcgUserForGridEOMetadata getMetadata() {
		return metadata;
	}

}
