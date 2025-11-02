package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.benefit.BCcgdBenefitItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.benefit.BCiBenefitItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgBenefitForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcBenefitForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Benefit For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.05.2021 14:02
 */
public class BCcBenefitForGridQueryBuilder extends BCcQueryBuilder<BCiBenefitItemOTO> {

	private BCcgBenefitForGridEOMetadata metadata;
	private final BCiMarketCondition marketCondition;

	/**
	 * Constructs {@link BCcBenefitForGridQueryBuilder}.
	 *
	 * @param aMarketCondition market condition
	 */
	public BCcBenefitForGridQueryBuilder(BCiMarketCondition aMarketCondition) {
		marketCondition = aMarketCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("bfgqb", aQueryBuilderAlias);
		metadata = new BCcgBenefitForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiBenefitItemOTO> createQuery(BCcDataId aDataId) {
		HibernateQuery<BCiBenefitItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketCondition(query, marketCondition, metadata.marketId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiBenefitItemOTO> aQuery, BCcDataId aBenefitId) {
		aQuery.where(metadata.benefitId.eq(aBenefitId));
	}

	@Override
	protected Class<? extends BCiBenefitItemOTO> getResultTypeClass() {
		return BCcgdBenefitItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(9);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.BENEFIT_ID, metadata.benefitId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.BENEFIT_CODE, metadata.benefitCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.BENEFIT_NAME, metadata.benefitName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.DEFAULT_DESCRIPTION, metadata.defaultDescription);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.CREATED_AT, metadata.createdAt);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.CREATED_BY_USER_NAME, metadata.createdByUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.CHANGED_AT, metadata.changedAt);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_BENEFIT_BENEFIT_ITEM_OTO.CHANGED_BY_USER_NAME, metadata.changedByUserName);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.benefitId;
	}

}
