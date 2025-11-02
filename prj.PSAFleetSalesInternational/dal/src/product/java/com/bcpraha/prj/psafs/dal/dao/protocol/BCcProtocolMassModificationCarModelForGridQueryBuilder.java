package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCcgdProtocolMassModificationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolMassModificationCarModelFlatItemOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassModificationCarModelForGridEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassModificationCarModelTransactionEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.CaseBuilder;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.core.types.dsl.Expressions;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol Mass Modification Car Model Rule For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.05.2024 13:18
 */
public class BCcProtocolMassModificationCarModelForGridQueryBuilder
		extends BCcQueryBuilder<BCiProtocolMassModificationCarModelFlatItemOTO> {

	private final BCcDataId protocolMassOperationId;

	private BCcgProtocolMassModificationCarModelForGridEOMetadata metadata;
	private BCcgProtocolMassModificationCarModelTransactionEOMetadata transactionMetadata;

	/**
	 * Constructs {@link BCcProtocolMassModificationCarModelForGridQueryBuilder}
	 *
	 * @param aProtocolMassOperationId protocol mass operation id
	 */
	public BCcProtocolMassModificationCarModelForGridQueryBuilder(BCcDataId aProtocolMassOperationId) {
		protocolMassOperationId = aProtocolMassOperationId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pmmcmfg", aQueryBuilderAlias);
		metadata = new BCcgProtocolMassModificationCarModelForGridEOMetadata(entityAlias);
		transactionMetadata = null;
	}

	@Override
	protected HibernateQuery<BCiProtocolMassModificationCarModelFlatItemOTO> createQuery(BCcDataId aTransactionId) {

		HibernateQuery<BCiProtocolMassModificationCarModelFlatItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (protocolMassOperationId != null) {
			query.where(metadata.protocolMassOperationId.eq(protocolMassOperationId));
		}

		if (aTransactionId != null) {
			transactionMetadata = new BCcgProtocolMassModificationCarModelTransactionEOMetadata("pmmcmt");
			query.leftJoin(transactionMetadata).on(
					Expressions.allOf(
							metadata.protocolMassModificationCarModelId.eq(transactionMetadata.protocolMassModificationCarModel.protocolMassModificationCarModelId),
							transactionMetadata.transaction.transactionId.eq(aTransactionId)));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolMassModificationCarModelFlatItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolMassModificationCarModelId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolMassModificationCarModelFlatItemOTO> getResultTypeClass() {
		return BCcgdProtocolMassModificationCarModelFlatItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_MASS_MODIFICATION_CAR_MODEL_ID,
				metadata.protocolMassModificationCarModelId);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.PROTOCOL_BASE_CONDITION_CAR_MODEL_ID,
				metadata.protocolBaseConditionCarModelId);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_CODE,
				metadata.carModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				metadata.carModelName);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_UPDATE_RULE,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.carModelUpdateRule, metadata.carModelUpdateRule));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_CAR_MODEL_UPDATE_RULE,
				metadata.carModelUpdateRule);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_CAR_MODEL_UPDATE_RULE,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.carModelUpdateRule, metadata.carModelUpdateRule));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_UPDATE_RULE_CHANGE_DATE,
				metadata.changeDate);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_BASIS_TYPE,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.discountBasisType, metadata.discountBasisType));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DISCOUNT_BASIS_TYPE,
				metadata.discountBasisType);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DISCOUNT_BASIS_TYPE,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.discountBasisType, metadata.discountBasisType));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_BASIS_TYPE_CHANGE_DATE,
				metadata.changeDate);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.discount, metadata.discount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.ORIGINAL_DISCOUNT,
				metadata.discount);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.MODIFIED_DISCOUNT,
				createValueExpression(aTransactionalMetadata -> aTransactionalMetadata.discount, metadata.discount));
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.DISCOUNT_CHANGE_DATE,
				metadata.changeDate);

		return fieldProjectionMap;
	}

	private <T> Expression<T> createValueExpression(
			Function<BCcgProtocolMassModificationCarModelTransactionEOMetadata, Expression<T>> aTransactionValueExpressionResolver,
			Expression<T> aExpression) {

		if (transactionMetadata == null) {
			return aExpression;
		}

		Expression<T> transactionValueExpression = aTransactionValueExpressionResolver.apply(transactionMetadata);
		return new CaseBuilder()
				.when(transactionMetadata.isNotNull())
				.then(transactionValueExpression)
				.otherwise(aExpression);
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.protocolMassModificationCarModelId;
	}
}
