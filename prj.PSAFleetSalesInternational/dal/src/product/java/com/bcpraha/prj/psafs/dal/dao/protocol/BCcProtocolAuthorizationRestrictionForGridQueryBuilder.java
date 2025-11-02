package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryPredicateUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCcgdProtocolAuthorizationRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.authorization.BCiProtocolAuthorizationRestrictionFlatCellValueOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolAuthorizationRestrictionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolAuthorizationRestrictionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: the protocol authorization car model for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 14.10.2021 20:39:00
 */
public class BCcProtocolAuthorizationRestrictionForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolAuthorizationRestrictionFlatCellValueOTO> {

	private final Collection<BCcDataId> protocolAuthorizationCarModelIdCollection;
	private final Collection<BCcDataId> promoCodeIdCollection;
	private final Collection<BCnProtocolAuthorizationRestrictionValueType> restrictionValueTypeCollection;

	private BCcgProtocolAuthorizationRestrictionEOMetadata metadata;

	/**
	 * @param aProtocolAuthorizationCarModelIdCollection the collection of the protocol authorization car model identifiers
	 * @param aPromoCodeIdCollection the collection of the promo code identifiers
	 * @param aRestrictionValueTypeCollection the collection of the restriction value types
	 */
	public BCcProtocolAuthorizationRestrictionForGridQueryBuilder(
			Collection<BCcDataId> aProtocolAuthorizationCarModelIdCollection,
			Collection<BCcDataId> aPromoCodeIdCollection,
			Collection<BCnProtocolAuthorizationRestrictionValueType> aRestrictionValueTypeCollection) {

		protocolAuthorizationCarModelIdCollection = aProtocolAuthorizationCarModelIdCollection;
		promoCodeIdCollection = aPromoCodeIdCollection;
		restrictionValueTypeCollection = aRestrictionValueTypeCollection;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("padqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolAuthorizationRestrictionEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolAuthorizationRestrictionFlatCellValueOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolAuthorizationRestrictionFlatCellValueOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (protocolAuthorizationCarModelIdCollection != null) {
			query.where(metadata.protocolAuthorizationCarModel.protocolAuthorizationCarModelId.in(protocolAuthorizationCarModelIdCollection, false));
		}

		if (promoCodeIdCollection != null) {
			query.where(metadata.promoCode.promoCodeId.in(promoCodeIdCollection, false));
		}

		if (restrictionValueTypeCollection != null) {
			query.where(BCsQueryPredicateUtils.createInPredicate(metadata.restrictionValueType, restrictionValueTypeCollection, false));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolAuthorizationRestrictionFlatCellValueOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolAuthorizationRestrictionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolAuthorizationRestrictionFlatCellValueOTO> getResultTypeClass() {
		return BCcgdProtocolAuthorizationRestrictionFlatCellValueOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_FLAT_CELL_VALUE_OTO.PROTOCOL_AUTHORIZATION_RESTRICTION_ID,
				metadata.protocolAuthorizationRestrictionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_FLAT_CELL_VALUE_OTO.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID,
				metadata.protocolAuthorizationCarModel.protocolAuthorizationCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_FLAT_CELL_VALUE_OTO.PROMO_CODE_ID,
				metadata.promoCode.promoCodeId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_FLAT_CELL_VALUE_OTO.RESTRICTION_VALUE_TYPE,
				metadata.restrictionValueType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_FLAT_CELL_VALUE_OTO.RESTRICTION_VALUE,
				metadata.restrictionValue);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_FLAT_CELL_VALUE_OTO.CONFLICT,
				metadata.isConflict);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_FLAT_CELL_VALUE_OTO.IMPORT_ERROR,
				metadata.isImportError);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_FLAT_CELL_VALUE_OTO.CHANGE_DATE,
				metadata.changeDate);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolAuthorizationRestrictionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolAuthorizationRestrictionFlatCellValueOTO> aQuery) {
		aQuery.orderBy(metadata.protocolAuthorizationRestrictionId.asc());
	}

}
