package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCcgdProtocolModificationDescriptorCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolModificationDescriptorCarModelItemOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolModificationDescriptorCarModelForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolModificationDescriptorCarModelForGridQueryBuilder}
 * </p>
 * <p>
 * Description: Protocol Modification Descriptor Car Model For Grid Query Builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 24.06.2024 9:58
 */
public class BCcProtocolModificationDescriptorCarModelForGridQueryBuilder
		extends BCcQueryBuilder<BCiProtocolModificationDescriptorCarModelItemOTO> {

	private final BCcDataId protocolModificationDescriptorId;
	private BCcgProtocolModificationDescriptorCarModelForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcProtocolModificationDescriptorCarModelForGridQueryBuilder}
	 *
	 * @param aProtocolModificationDescriptorId protocol modification descriptor id
	 */
	public BCcProtocolModificationDescriptorCarModelForGridQueryBuilder(BCcDataId aProtocolModificationDescriptorId) {
		protocolModificationDescriptorId = aProtocolModificationDescriptorId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("pmdcmfg", aQueryBuilderAlias);
		metadata = new BCcgProtocolModificationDescriptorCarModelForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolModificationDescriptorCarModelItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolModificationDescriptorCarModelItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (protocolModificationDescriptorId != null) {
			query.where(metadata.protocolModificationDescriptorId.eq(protocolModificationDescriptorId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolModificationDescriptorCarModelItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolModificationDescriptorId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolModificationDescriptorCarModelItemOTO> getResultTypeClass() {
		return BCcgdProtocolModificationDescriptorCarModelItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(6);

		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ID,
				metadata.protocolModificationDescriptorCarModelId);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.ORIGINAL_CAR_MODEL_CODE,
				metadata.originalCarModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.ORIGINAL_CAR_MODEL_NAME,
				metadata.originalCarModelName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.REPLACING_CAR_MODEL_CODE,
				metadata.replacingCarModelCode);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.REPLACING_CAR_MODEL_NAME,
				metadata.replacingCarModelName);
		fieldProjectionMap.put(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.CAR_MODEL_UPDATE_RULE,
				metadata.carModelUpdateRule);
		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<?> getIdentProjection() {
		return metadata.protocolModificationDescriptorId;
	}
}
