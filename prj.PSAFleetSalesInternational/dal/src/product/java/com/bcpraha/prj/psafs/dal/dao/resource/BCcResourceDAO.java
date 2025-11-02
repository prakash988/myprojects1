package com.bcpraha.prj.psafs.dal.dao.resource;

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
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCcgdDocumentReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCcgdResourceKeyReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCiDocumentReferenceItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.resource.BCiResourceKeyReferenceItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCcCommonDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.eo.contact.BCcgContactDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcgCustomerReportDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcgDealerDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcgExternalSystemLogEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.finance.BCcgFinancialApprovalRequestMessageDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProfitabilityStudyEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolBaseConditionHistoryEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolMassOperationEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcgProtocolSolicitationDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcLocalizedValueEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceBundleEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceDataEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceKeyEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcgDocumentEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcgLocalizedValueEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcgResourceBundleEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcgResourceKeyEOMetadata;
import com.bcpraha.prj.psafs.dal.eo.system.BCcgPaymentTermLeadTimeTypeEOMetadata;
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
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.07.2020 15:58
 */
@SuppressWarnings("checkstyle:FinalClass")
@Repository
public class BCcResourceDAO extends BCcCommonDAO implements BCiResourceDAO {

	private static final List<BCcDocumentReferenceHolder<?>> DOCUMENT_REFERENCE_HOLDER_LIST = List.of(
			new BCcDocumentReferenceHolder<>(
					BCcgContactDocumentEOMetadata.contactDocument,
					e -> e.contactDocumentId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.CONTACT_DOCUMENT_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgCustomerDocumentEOMetadata.customerDocument,
					e -> e.customerDocumentId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.CUSTOMER_DOCUMENT_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgCustomerEOMetadata.customer,
					e -> e.customerId,
					e -> e.externalSlaveCustomerDocument,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.CUSTOMER_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgCustomerReportDocumentEOMetadata.customerReportDocument,
					e -> e.customerReportDocumentId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.CUSTOMER_REPORT_DOCUMENT_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgDealerDocumentEOMetadata.dealerDocument,
					e -> e.dealerDocumentId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.DEALER_DOCUMENT_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgExternalSystemLogEOMetadata.externalSystemLog,
					e -> e.externalSystemLogId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.EXTERNAL_SYSTEM_LOG_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgFinancialApprovalDocumentEOMetadata.financialApprovalDocument,
					e -> e.financialApprovalDocumentId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.FINANCIAL_APPROVAL_DOCUMENT_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgFinancialApprovalRequestMessageDocumentEOMetadata.financialApprovalRequestMessageDocument,
					e -> e.financialApprovalRequestMessageDocumentId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgProtocolBaseConditionEOMetadata.protocolBaseCondition,
					e -> e.protocolBaseConditionId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.PROTOCOL_BASE_CONDITION_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgProtocolBaseConditionHistoryEOMetadata.protocolBaseConditionHistory,
					e -> e.protocolBaseConditionHistoryId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.PROTOCOL_BASE_CONDITION_HISTORY_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgProfitabilityStudyEOMetadata.profitabilityStudy,
					e -> e.profitabilityStudyId,
					e -> e.dealSheetDocument,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.PROFITABILITY_STUDY_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgProtocolSolicitationDocumentEOMetadata.protocolSolicitationDocument,
					e -> e.protocolSolicitationDocumentId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.PROTOCOL_SOLICITATION_DOCUMENT_ID),
			new BCcDocumentReferenceHolder<>(
					BCcgProtocolMassOperationEOMetadata.protocolMassOperation,
					e -> e.protocolMassOperationId,
					e -> e.document,
					BCcgTOMetadata.RESOURCE_DOCUMENT_REFERENCE_ITEM_OTO.PROTOCOL_MASS_OPERATION_ID));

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

	@Override
	public BCcResourceBundleEO getDynamicDataResourceBundle() {
		BCcgResourceBundleEOMetadata metadata = BCcgResourceBundleEOMetadata.resourceBundle;
		HibernateQuery<BCcResourceBundleEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.resourceBundleCode.eq(BCsCommonDaoConsts.DYNAMIC_DATA_RESOURCE_BUNDLE_CODE));

		BCcResourceBundleEO resourceBundleEO = findUniqueByQuery(query, true);
		return resourceBundleEO;
	}

	@Override
	public BCcResourceKeyEO getResourceKey(BCcDataId aResourceKeyId, LockMode aLockMode) {
		BCcResourceKeyEO resourceKeyEO = resolveData(BCcResourceKeyEO.class, aResourceKeyId, aLockMode);
		return resourceKeyEO;
	}

	@Override
	public BCcResourceKeyEO insertResourceKey(BCcResourceKeyEO aResourceKeyEO) {
		BCcResourceKeyEO resourceKeyEO = insertData(aResourceKeyEO, true);
		resourceKeyEO.getResourceBundle().getResourceKeyCollection().add(resourceKeyEO);
		return resourceKeyEO;
	}

	@Override
	public List<BCiResourceKeyReferenceItemOTO> getResourceKeyReferenceItemList(BCcDataId aResourceKeyId) {

		BCcgResourceKeyEOMetadata metadata = BCcgResourceKeyEOMetadata.resourceKey;
		HibernateQuery<Object> query = createDetachedQueryFrom(metadata);

		BCcgPaymentTermLeadTimeTypeEOMetadata paymentTermLeadTimeTypeMetadata = BCcgPaymentTermLeadTimeTypeEOMetadata.paymentTermLeadTimeType;
		query.leftJoin(paymentTermLeadTimeTypeMetadata).on(paymentTermLeadTimeTypeMetadata.resourceKey.eq(metadata));

		Map<String, Expression<?>> fieldProjectionMap = new HashMap<>();
		fieldProjectionMap.put(
				BCcgTOMetadata.RESOURCE_RESOURCE_KEY_REFERENCE_ITEM_OTO.RESOURCE_KEY_ID,
				metadata.resourceKeyId);
		fieldProjectionMap.put(
				BCcgTOMetadata.RESOURCE_RESOURCE_KEY_REFERENCE_ITEM_OTO.PAYMENT_TERM_LEAD_TIME_TYPE_ID,
				paymentTermLeadTimeTypeMetadata.paymentTermLeadTimeTypeId);

		query.where(metadata.resourceKeyId.eq(aResourceKeyId));

		List<BCiResourceKeyReferenceItemOTO> list = findAll(query.select(new BCcBeanTransformer<>(
				BCcgdResourceKeyReferenceItemOTO.class,
				fieldProjectionMap)));

		return list;
	}

	@Override
	public BCcLocalizedValueEO findLocalizedValue(BCcDataId aResourceKeyId, BCcDataId aLocaleId) {
		BCcgLocalizedValueEOMetadata metadata = BCcgLocalizedValueEOMetadata.localizedValue;
		HibernateQuery<BCcLocalizedValueEO> query = createDetachedQueryFrom(metadata);

		query.where(metadata.resourceKey.resourceKeyId.eq(aResourceKeyId));
		query.where(metadata.locale.localeId.eq(aLocaleId));

		BCcLocalizedValueEO localizedValueEO = findUniqueByQuery(query, false);
		return localizedValueEO;
	}

	@Override
	public BCcLocalizedValueEO insertLocalizedValue(BCcLocalizedValueEO aLocalizedValueEO) {
		BCcLocalizedValueEO localizedValueEO = insertData(aLocalizedValueEO, true);
		localizedValueEO.getResourceKey().getLocalizedValueCollection().add(localizedValueEO);
		return localizedValueEO;
	}

	@Override
	public void deleteLocalizedValue(BCcLocalizedValueEO aLocalizedValueEO) {
		aLocalizedValueEO.getResourceKey().getLocalizedValueCollection().remove(aLocalizedValueEO);
		deleteData(aLocalizedValueEO);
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
