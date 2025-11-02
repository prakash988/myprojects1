package com.bcpraha.prj.psafs.dal.dao.protocol;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCcgdProtocolOperationDescriptorItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation.BCiProtocolOperationDescriptorItemOTO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolOperationDescriptorForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcProtocolOperationDescriptorForGridQueryBuilder}
 * </p>
 * <p>
 * Description: protocol operation descriptor for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.06.2023 10:32
 */
public class BCcProtocolOperationDescriptorForGridQueryBuilder extends BCcQueryBuilder<BCiProtocolOperationDescriptorItemOTO> {

	private final BCcDataId protocolMassOperationId;
	private BCcgProtocolOperationDescriptorForGridEOMetadata metadata;

	/**
	 * @param aProtocolMassOperationId protocol mass operation id
	 */
	public BCcProtocolOperationDescriptorForGridQueryBuilder(BCcDataId aProtocolMassOperationId) {
		protocolMassOperationId = aProtocolMassOperationId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("podfgqb", aQueryBuilderAlias);
		metadata = new BCcgProtocolOperationDescriptorForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiProtocolOperationDescriptorItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiProtocolOperationDescriptorItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (protocolMassOperationId != null) {
			query.where(metadata.protocolMassOperationId.eq(protocolMassOperationId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiProtocolOperationDescriptorItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.protocolOperationDescriptorId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiProtocolOperationDescriptorItemOTO> getResultTypeClass() {
		return BCcgdProtocolOperationDescriptorItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(11);

		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_OPERATION_DESCRIPTOR_ID, metadata.protocolMassOperationId);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_MASS_OPERATION_ID, metadata.protocolMassOperationId);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.OPERATION_TYPE, metadata.operationType);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_ID, metadata.customerId);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NATIONAL_IDENT, metadata.customerNationalIdent);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NAME, metadata.customerName);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_ID, metadata.protocolId);
		fieldProjectionMap.put(BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.PROTOCOL_CODE, metadata.protocolCode);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.protocolOperationDescriptorId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiProtocolOperationDescriptorItemOTO> aQuery) {
		aQuery.orderBy(metadata.protocolOperationDescriptorId.asc());
	}
}
