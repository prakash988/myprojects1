package com.bcpraha.prj.psafs.dal.dao.system;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.kamdistrict.BCcgdKamDistrictItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.kamdistrict.BCiKamDistrictItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgKamDistrictForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcKamDistrictForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Kam district for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 11/12/2020 10:23
 */
public class BCcKamDistrictForGridQueryBuilder extends BCcQueryBuilder<BCiKamDistrictItemOTO> {

	private BCcgKamDistrictForGridEOMetadata metadata;
	private final BCiMarketCondition marketCondition;

	/**
	 * Constructs {@link BCcKamDistrictForGridQueryBuilder}.
	 *
	 * @param aMarketCondition market condition
	 */
	public BCcKamDistrictForGridQueryBuilder(BCiMarketCondition aMarketCondition) {
		marketCondition = aMarketCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("kdfgqb", aQueryBuilderAlias);
		metadata = new BCcgKamDistrictForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiKamDistrictItemOTO> createQuery(BCcDataId aBCcDataId) {
		HibernateQuery<BCiKamDistrictItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		BCsCommonDaoUtils.appendMarketCondition(query, marketCondition, metadata.marketId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiKamDistrictItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.kamDistrictId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiKamDistrictItemOTO> getResultTypeClass() {
		return BCcgdKamDistrictItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(6);

		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.KAM_DISTRICT_ID, metadata.kamDistrictId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.MARKET_NAME, metadata.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.RESPONSIBLE_USER_NAME, metadata.responsibleUserName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.KAM_DISTRICT_NAME, metadata.kamDistrictName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.INCLUDED_ZIP_RULES, metadata.includedZipRules);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_KAMDISTRICT_KAM_DISTRICT_ITEM_OTO.EXCLUDED_ZIP_RULES, metadata.excludedZipRules);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.kamDistrictId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiKamDistrictItemOTO> aQuery) {
		aQuery.orderBy(metadata.kamDistrictId.asc());
	}
}
