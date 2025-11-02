package com.bcpraha.prj.sdbp.dal.dao.planning.monetary;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCcgdPromoteActionDocumentItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action.BCiPromoteActionDocumentItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonQueryBuilder;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionDocumentForGridEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcPromoteActionDocumentForGridQueryBuilder}
 * </p>
 * <p>
 * Description: promote action document for grid query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/2/2019 10:06 AM
 */
public class BCcPromoteActionDocumentForGridQueryBuilder extends BCcCommonQueryBuilder<BCiPromoteActionDocumentItemOTO> {

	private final BCcDataId promoteActionId;
	private BCcgPromoteActionDocumentForGridEOMetadata metadata;

	/**
	 * Constructs {@link BCcPromoteActionDocumentForGridQueryBuilder}
	 *
	 * @param aPromoteActionId identifier of the promote action
	 */
	public BCcPromoteActionDocumentForGridQueryBuilder(BCcDataId aPromoteActionId) {
		super();
		promoteActionId = aPromoteActionId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);
		String entityAlias = resolveEntityAlias("padfg", aQueryBuilderAlias);
		metadata = new BCcgPromoteActionDocumentForGridEOMetadata(entityAlias);
	}

	@Override
	protected HibernateQuery<BCiPromoteActionDocumentItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiPromoteActionDocumentItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		if (promoteActionId != null) {
			query.where(metadata.promoteActionId.eq(promoteActionId));
		}

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiPromoteActionDocumentItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.promoteActionDocumentId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiPromoteActionDocumentItemOTO> getResultTypeClass() {
		return BCcgdPromoteActionDocumentItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(7);

		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.DATA_DOCUMENT_ID,
				metadata.promoteActionDocumentId
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.DOCUMENT_ID,
				metadata.documentId
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.DOCUMENT_NAME,
				metadata.documentName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.DESCRIPTION,
				metadata.description
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.VERSION_NUMBER,
				metadata.versionNumber
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.CREATED_BY_USER_NAME,
				metadata.createdByUserName
		);
		fieldProjectionMap.put(
				BCcgTOMetadata.PLANNING_MONETARY_ACTION_PROMOTE_ACTION_DOCUMENT_ITEM_OTO.CREATED_AT,
				metadata.createdAt
		);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdProjection() {
		return metadata.promoteActionDocumentId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiPromoteActionDocumentItemOTO> aQuery) {
		aQuery
				.orderBy(metadata.createdAt.asc())
				.orderBy(metadata.promoteActionDocumentId.asc());
	}
}
