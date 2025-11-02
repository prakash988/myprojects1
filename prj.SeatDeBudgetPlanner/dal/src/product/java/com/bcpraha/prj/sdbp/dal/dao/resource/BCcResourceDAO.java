package com.bcpraha.prj.sdbp.dal.dao.resource;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Repository;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCcgDataIdMetadata;
import com.bcpraha.common.hibernate.querydsl.query.BCcBeanTransformer;
import com.bcpraha.prj.sdbp.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.sdbp.bl.common.to.resource.BCcgdDocumentReferenceItemOTO;
import com.bcpraha.prj.sdbp.bl.common.to.resource.BCiDocumentReferenceItemOTO;
import com.bcpraha.prj.sdbp.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.sdbp.dal.eo.budget.baseline.BCcgBaselineBudgetEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.extsys.BCcgExternalSystemLogEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionDocumentEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.planning.monetary.BCcgPromoteActionSectionDocumentEOMetadata;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcgDocumentEOMetadata;
import com.querydsl.core.BooleanBuilder;
import com.querydsl.core.types.EntityPath;
import com.querydsl.core.types.Expression;
import com.querydsl.jpa.hibernate.HibernateQuery;

/**
 * <p>
 * Title: {@link BCcResourceDAO}
 * </p>
 * <p>
 * Description: Resource DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1569 $
 * @date 16.2.2016 21:35:45
 */
@Repository
public class BCcResourceDAO extends BCcCommonDAO implements BCiResourceDAO {

	private static final List<BCcDocumentReferenceHolder<?>> DOCUMENT_REFERENCE_HOLDER_LIST = List.of(
			new BCcDocumentReferenceHolder<>(
					BCcgPromoteActionDocumentEOMetadata.promoteActionDocument,
					e -> e.promoteActionDocumentId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.PROMOTE_ACTION_DOCUMENT_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgPromoteActionSectionDocumentEOMetadata.promoteActionSectionDocument,
					e -> e.promoteActionSectionDocumentId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.PROMOTE_ACTION_SECTION_DOCUMENT_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgBaselineBudgetEOMetadata.baselineBudget,
					e -> e.baselineBudgetId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.BASELINE_BUDGET_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgExternalSystemLogEOMetadata.externalSystemLog,
					e -> e.externalSystemLogId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.EXTERNAL_SYSTEM_LOG_ID));

	@Override
	public BCcDocumentEO getDocument(BCcDataId aDocumentId) {
		BCcDocumentEO documentEO = resolveData(BCcDocumentEO.class, aDocumentId, LockMode.NONE);
		return documentEO;
	}

	@Override
	public BCcDocumentEO insertDocument(BCcDocumentEO aDocumentEO) {
		BCcDocumentEO documentEO = insertData(aDocumentEO, true);
		return documentEO;
	}

	@Override
	public void deleteDocument(BCcDocumentEO aDocumentEO) {
		BCcResourceDataEO resourceDataEO = aDocumentEO.getResourceData();

		deleteData(aDocumentEO);
		deleteData(resourceDataEO);
	}

	@Override
	public List<BCcDocumentEO> getDocumentList(
			Date aCreateStartDate,
			Date aCreateEndDate,
			Boolean aIsTemporal,
			Boolean aUnusedDocuments,
			Integer aStartIndex,
			Integer aRecordCount) {

		BCcgDocumentEOMetadata documentMetadata = BCcgDocumentEOMetadata.document;
		HibernateQuery<BCcDocumentEO> query = createDetachedQueryFrom(documentMetadata);

		if (aCreateStartDate != null) {
			query.where(documentMetadata.createDate.goe(aCreateStartDate));
		}

		if (aCreateEndDate != null) {
			query.where(documentMetadata.createDate.loe(aCreateEndDate));
		}

		if (aIsTemporal != null) {
			query.where(documentMetadata.temporal.eq(aIsTemporal));
		}

		if (aUnusedDocuments != null) {

			List<HibernateQuery<BCcDataId>> expressionList = DOCUMENT_REFERENCE_HOLDER_LIST.stream()
					.map(e -> createDocumentSubQuery(documentMetadata, e))
					.collect(Collectors.toList());

			if (aUnusedDocuments) {
				expressionList.forEach(e -> query.where(e.notExists()));
			}
			else {
				BooleanBuilder booleanBuilder = new BooleanBuilder();
				expressionList.forEach(e -> booleanBuilder.or(e.exists()));

				query.where(booleanBuilder.getValue());
			}
		}

		List<BCcDocumentEO> documentList = findAll(query, aStartIndex, aRecordCount);
		return documentList;
	}

	private HibernateQuery<BCcDataId> createDocumentSubQuery(
			BCcgDocumentEOMetadata aDocumentMetadata,
			BCcDocumentReferenceHolder<?> aDocumentReferenceHolder) {

		HibernateQuery<BCcDataId> query = createDetachedQuery()
				.from(aDocumentReferenceHolder.getDocumentRelatedEntity())
				.select(aDocumentReferenceHolder.getEntityIdMetadata());
		query.where(aDocumentReferenceHolder.getDocumentMetadata().documentId.eq(aDocumentMetadata.documentId));

		return query;
	}

	@Override
	public List<BCiDocumentReferenceItemOTO> getDocumentReferenceItemList(BCcDataId aDocumentId) {

		BCcgDocumentEOMetadata documentMetadata = BCcgDocumentEOMetadata.document;
		HibernateQuery<BCiDocumentReferenceItemOTO> query = createDetachedQueryFrom(documentMetadata);
		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();

		DOCUMENT_REFERENCE_HOLDER_LIST.forEach(e -> appendDocumentReferenceProjection(query, documentMetadata, e, fieldProjectionMap));

		query.where(documentMetadata.documentId.eq(aDocumentId));

		List<BCiDocumentReferenceItemOTO> list = findAll(query.select(new BCcBeanTransformer<>(
				BCcgdDocumentReferenceItemOTO.class,
				fieldProjectionMap)));

		return list;
	}

	private void appendDocumentReferenceProjection(
			HibernateQuery<?> aQuery,
			BCcgDocumentEOMetadata aDocumentMetadata,
			BCcDocumentReferenceHolder<?> aDocumentReferenceHolder,
			Map<String, Expression<?>> aFieldProjectionMap) {

		aQuery.leftJoin((EntityPath<?>) aDocumentReferenceHolder.getDocumentRelatedEntity())
				.on(aDocumentReferenceHolder.getDocumentMetadata().eq(aDocumentMetadata));

		aFieldProjectionMap.put(aDocumentReferenceHolder.getItemOTOFieldName(), aDocumentReferenceHolder.getEntityIdMetadata());

	}

	private static final class BCcDocumentReferenceHolder<T extends EntityPath<?>> {

		private final T documentRelatedEntity;
		private final Function<T, BCcgDataIdMetadata> entityIdResolver;
		private final Function<T, BCcgDocumentEOMetadata> documentReferenceResolver;
		private final String itemOTOFieldName;

		private BCcDocumentReferenceHolder(
				T aDocumentRelatedEntity,
				Function<T, BCcgDataIdMetadata> aEntityIdResolver,
				Function<T, BCcgDocumentEOMetadata> aDocumentReferenceResolver, String aItemOTOFieldName) {
			documentRelatedEntity = aDocumentRelatedEntity;
			entityIdResolver = aEntityIdResolver;
			documentReferenceResolver = aDocumentReferenceResolver;
			itemOTOFieldName = aItemOTOFieldName;
		}

		public T getDocumentRelatedEntity() {
			return documentRelatedEntity;
		}

		public BCcgDataIdMetadata getEntityIdMetadata() {
			return entityIdResolver.apply(documentRelatedEntity);
		}

		public BCcgDocumentEOMetadata getDocumentMetadata() {
			return documentReferenceResolver.apply(documentRelatedEntity);
		}

		public String getItemOTOFieldName() {
			return itemOTOFieldName;
		}
	}
}
