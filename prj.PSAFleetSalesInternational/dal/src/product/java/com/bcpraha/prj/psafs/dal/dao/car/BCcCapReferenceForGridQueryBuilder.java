package com.bcpraha.prj.psafs.dal.dao.car;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCcgdCapReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCapReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCapReferenceEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcgExternalCarModelVersionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgMarketMandantEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcCapReferenceForGridQueryBuilder}
 * </p>
 * <p>
 * Description: CAP reference for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2022 12:53
 */
public class BCcCapReferenceForGridQueryBuilder extends BCcQueryBuilder<BCiCapReferenceItemOTO> {

	private final BCiMarketMandantCondition marketMandantCondition;

	private BCcgExternalCarModelVersionEOMetadata externalCarModelVersionMetadata;
	private BCcgExternalCapReferenceEOMetadata externalCapReferenceMetadata;
	private BCcgMarketMandantEOMetadata marketMandantMetadata;

	/**
	 * @param aMarketMandantCondition market mandant condition
	 */
	public BCcCapReferenceForGridQueryBuilder(BCiMarketMandantCondition aMarketMandantCondition) {
		marketMandantCondition = aMarketMandantCondition;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		externalCarModelVersionMetadata = new BCcgExternalCarModelVersionEOMetadata(resolveEntityAlias("ecmv", aQueryBuilderAlias));
		externalCapReferenceMetadata = new BCcgExternalCapReferenceEOMetadata(resolveEntityAlias("ecr", aQueryBuilderAlias));
		marketMandantMetadata = new BCcgMarketMandantEOMetadata(resolveEntityAlias("crqmm", aQueryBuilderAlias));
	}

	@Override
	protected HibernateQuery<BCiCapReferenceItemOTO> createQuery(BCcDataId aTransactionId) {

		HibernateQuery<BCiCapReferenceItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(externalCarModelVersionMetadata);
		query.innerJoin(externalCarModelVersionMetadata.externalCapReference, externalCapReferenceMetadata);
		query.innerJoin(externalCarModelVersionMetadata.marketMandant, marketMandantMetadata);
		BCsCommonDaoUtils.appendMarketMandantCondition(
				query,
				marketMandantCondition,
				marketMandantMetadata.market.marketId,
				marketMandantMetadata.mandant.mandantId,
				marketMandantMetadata.marketMandantId);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiCapReferenceItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(externalCarModelVersionMetadata.externalCarModelVersionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiCapReferenceItemOTO> getResultTypeClass() {
		return BCcgdCapReferenceItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(11);

		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.EXTERNAL_CAR_MODEL_VERSION_ID,
				externalCarModelVersionMetadata.externalCarModelVersionId);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.MARKET_NAME, marketMandantMetadata.market.marketName);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.MANDANT, marketMandantMetadata.mandant.mandant);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAR_MODEL_VERSION_CODE,
				externalCarModelVersionMetadata.carModelVersionCode);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.STATE, externalCarModelVersionMetadata.state);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAP_IDENT, externalCapReferenceMetadata.capIdent);
		fieldProjectionMap.put(BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAP_CODE, externalCapReferenceMetadata.capCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAP_REFERENCE_EFFECTIVE_DATE,
				externalCarModelVersionMetadata.externalCapReferenceEffectiveDate);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.CAP_MODEL_DESCRIPTION,
				externalCapReferenceMetadata.capModelDescription);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.DERIVATIVE_DESCRIPTION,
				externalCapReferenceMetadata.derivativeDescription);
		fieldProjectionMap.put(
				BCcgTOMetadata.ADMIN_CAP_REFERENCE_ITEM_OTO.LATEST_CAR_MODEL_YEAR,
				externalCapReferenceMetadata.latestCarModelYear);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return externalCarModelVersionMetadata.externalCarModelVersionId;
	}
}
