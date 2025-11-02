package com.bcpraha.prj.psafs.dal.dao.dealer;

import java.util.HashMap;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.querydsl.query.BCcQueryBuilder;
import com.bcpraha.common.hibernate.querydsl.query.BCsQueryDslFactory;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCcgdDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.dealer.BCiDealerDocumentItemOTO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcgDocumentEOMetadata;
import com.querydsl.core.types.Expression;
import com.querydsl.core.types.dsl.ComparableExpression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcDealerDocumentQueryBuilder}
 * </p>
 * <p>
 * Description: Dealer document query builder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/13/2020 1:36 PM
 */
public class BCcDealerDocumentQueryBuilder extends BCcQueryBuilder<BCiDealerDocumentItemOTO> {

	private final BCcDataId dealerId;

	private BCcgDealerDocumentEOMetadata metadata;
	private BCcgDocumentEOMetadata documentMetadata;

	/**
	 * @param aDealerId identifier of the dealer
	 */
	public BCcDealerDocumentQueryBuilder(BCcDataId aDealerId) {
		dealerId = aDealerId;
	}

	@Override
	protected void initBuilder(String aQueryBuilderAlias) {
		super.initBuilder(aQueryBuilderAlias);

		String entityAlias = resolveEntityAlias("ddqb", aQueryBuilderAlias);
		metadata = new BCcgDealerDocumentEOMetadata(entityAlias);

		String documentAlias = resolveEntityAlias("d", entityAlias);
		documentMetadata = new BCcgDocumentEOMetadata(documentAlias);
	}

	@Override
	protected HibernateQuery<BCiDealerDocumentItemOTO> createQuery(BCcDataId aTransactionId) {
		HibernateQuery<BCiDealerDocumentItemOTO> query = BCsQueryDslFactory.createDetachedQueryFrom(metadata);

		query.where(metadata.dealer.dealerId.in(dealerId));
		query.leftJoin(metadata.document, documentMetadata);

		return query;
	}

	@Override
	protected void addSingleItemPredicate(HibernateQuery<BCiDealerDocumentItemOTO> aQuery, BCcDataId aItemId) {
		aQuery.where(metadata.dealerDocumentId.eq(aItemId));
	}

	@Override
	protected Class<? extends BCiDealerDocumentItemOTO> getResultTypeClass() {
		return BCcgdDealerDocumentItemOTO.class;
	}

	@Override
	protected Map<String, Expression<?>> getFieldProjectionMap() {

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>(5);

		fieldProjectionMap.put(BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DATA_DOCUMENT_ID, metadata.dealerDocumentId);
		fieldProjectionMap.put(BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.KEYWORD, metadata.keyword);
		fieldProjectionMap.put(BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DESCRIPTION, metadata.description);
		fieldProjectionMap.put(BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DOCUMENT_ID, documentMetadata.documentId);
		fieldProjectionMap.put(BCcgTOMetadata.RESOURCE_DATA_DOCUMENT_ITEM_OTO.DOCUMENT_NAME, documentMetadata.documentName);

		return fieldProjectionMap;
	}

	@Override
	protected ComparableExpression<BCcDataId> getIdentProjection() {
		return metadata.dealerDocumentId;
	}

	@Override
	protected void addDefaultOrder(HibernateQuery<BCiDealerDocumentItemOTO> aQuery) {
		aQuery.orderBy(metadata.keyword.asc())
				.orderBy(metadata.description.asc())
				.orderBy(metadata.dealerDocumentId.asc());
	}
}
