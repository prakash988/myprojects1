package com.bcpraha.prj.sdsc.dal.dao.system;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCcgdUserAccountGroupFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.admin.BCiUserAccountGroupFlatItemOTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdsc.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcgUserAccountGroupForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcUserAccountGroupForGridQueryBuilder}
 * </p>
 * <p>
 * Description: User account group for grid criteria builder.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 12/3/2019 11:28 AM
 */
public class BCcUserAccountGroupForGridQueryBuilder extends BCcCommonQueryBuilder<BCiUserAccountGroupFlatItemOTO> {

	private BCcgUserAccountGroupForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcUserAccountGroupForGridQueryBuilder}}
	 */
	public BCcUserAccountGroupForGridQueryBuilder() {
		super();
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("uagfg", aQueryBuilderAlias);
		metadata = new BCcgUserAccountGroupForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiUserAccountGroupFlatItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiUserAccountGroupFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);
		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiUserAccountGroupFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.userAccountGroupId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiUserAccountGroupFlatItemOTO> getResultTypeClass() {
		return BCcgdUserAccountGroupFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(6);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ACCOUNT_GROUP_FLAT_ITEM_OTO.USER_ACCOUNT_GROUP_ID, metadata.userAccountGroupId);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_USER_ACCOUNT_GROUP_FLAT_ITEM_OTO.USER_ACCOUNT_GROUP_NUMBER, metadata.userAccountGroupNumber);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ACCOUNT_GROUP_FLAT_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUser);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ACCOUNT_GROUP_FLAT_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ACCOUNT_GROUP_FLAT_ITEM_OTO.SLAVE_USER_NAME, metadata.slaveUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_USER_ACCOUNT_GROUP_FLAT_ITEM_OTO.MASTER_USER_NAME, metadata.masterUserName);

		return fieldProjectionMap;

	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.userAccountGroupId;
	}

	@Override
	protected void appendOrder(
			HibernateQuery<BCiUserAccountGroupFlatItemOTO> aQuery,
			BCiDataFilterITO<?> aDataFilter,
			Map<String, Expression<?>> aAliasFieldMap,
			boolean aProjectionAppended) {

		aQuery.orderBy(metadata.parentUserAccountGroupId.desc());
		super.appendOrder(aQuery, aDataFilter, aAliasFieldMap, aProjectionAppended);
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiUserAccountGroupFlatItemOTO> aQuery) {
		aQuery.orderBy(metadata.userAccountGroupId.asc());
	}

}
