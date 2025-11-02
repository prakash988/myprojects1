package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCcgdProtocolBaseConditionOptionItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.condition.BCiProtocolBaseConditionOptionItemOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionOptionForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolBaseConditionOptionForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol base condition option for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 05.09.2022 10:50
 */
public class BCcProtocolBaseConditionOptionForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolBaseConditionOptionItemOTO> {

	private final BCcDataId protocolBaseConditionId;
	private BCcgProtocolBaseConditionOptionForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcProtocolBaseConditionOptionForGridQueryBuilder}
	 *
	 * @param aProtocolBaseConditionId identifier of the protocol base condition
	 */
	public BCcProtocolBaseConditionOptionForGridQueryBuilder(BCcDataId aProtocolBaseConditionId) {
		protocolBaseConditionId = aProtocolBaseConditionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pcofgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolBaseConditionOptionForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolBaseConditionOptionItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolBaseConditionOptionItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (protocolBaseConditionId != null) {
			query.where(metadata.protocolBaseConditionId.eq(protocolBaseConditionId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolBaseConditionOptionItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolBaseConditionOptionId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolBaseConditionOptionItemOTO> getResultTypeClass() {
		return BCcgdProtocolBaseConditionOptionItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(8);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.PROTOCOL_BASE_CONDITION_OPTION_ID,
				metadata.protocolBaseConditionOptionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.PROTOCOL_BASE_CONDITION_ID,
				metadata.protocolBaseConditionId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.CAR_MODEL_OPTION_CODE,
				metadata.carModelOptionCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.CAR_MODEL_OPTION_NAME,
				metadata.carModelOptionName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.CAR_MODEL_OPTION_TYPE,
				metadata.carModelOptionType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.CAR_MODEL_OPTION_CATEGORY_NAME,
				metadata.carModelOptionCategoryName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.DISCOUNT,
				metadata.discount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_CONDITION_PROTOCOL_BASE_CONDITION_OPTION_ITEM_OTO.SELECTED,
				new CaseBuilder()
						.when(metadata.discount.isNull())
						.then(false)
						.otherwise(true));

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolBaseConditionOptionId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolBaseConditionOptionItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolBaseConditionOptionId.asc());
	}

}