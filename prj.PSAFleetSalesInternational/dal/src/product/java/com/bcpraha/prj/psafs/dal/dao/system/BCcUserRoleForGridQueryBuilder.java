package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.Collection;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.finance.BCcFinancialApprovalTypeAuthorizationUserForGridQueryBuilder;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgUserRoleForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcUserRoleForGridQueryBuilder}
 * </p>
 * <p>
 * Description: User role for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 27.12.2023 14:41
 */
public abstract class BCcUserRoleForGridQueryBuilder<T> extends BCcQueryBuilder<T> {

	private final BCiMarketMandantCondition marketMandantCondition;
	private final Collection<BCnUserRole> userRoleCollection;

	private BCcgUserRoleForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcFinancialApprovalTypeAuthorizationUserForGridQueryBuilder}.
	 *
	 * @param aMarketMandantCondition market mandant condition
	 * @param aUserRoleCollection the user role collection
	 */
	public BCcUserRoleForGridQueryBuilder(
			BCiMarketMandantCondition aMarketMandantCondition,
			Collection<BCnUserRole> aUserRoleCollection) {

		marketMandantCondition = aMarketMandantCondition;
		userRoleCollection = aUserRoleCollection;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("urqb", aQueryBuilderAlias);
		metadata = new BCcgUserRoleForGridEOMetadata(entityAlias);
	}

	protected abstract void addConditions(HibernateQuery<T> aQuery, BCcgUserRoleForGridEOMetadata aMetadata);

	@Override
	protected HibernateQuery<T> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<T> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketCondition(
				query,
				marketMandantCondition,
				metadata.marketId);

		if (userRoleCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.userRole, userRoleCollection, false));
		}

		addConditions(query, metadata);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(
			HibernateQuery<T> aQuery,
			BCcDataId aItemId) {
		aQuery.where(metadata.userRoleId.eq(aItemId));
	}

	protected abstract Map<String, Expression<?>> getFieldProjectionMap(BCcgUserRoleForGridEOMetadata aMetadata);

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = getFieldProjectionMap(metadata);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.userRoleId;
	}
}
