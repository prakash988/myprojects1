package com.bcpraha.prj.psafs.dal.eo.finance;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcFinancialApprovalRequestMessageDocumentEO}
 * </p>
 * <p>
 * Description: financial approval request message document
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 23.05.2022 14:53
 */
@Entity
@Table(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcFinancialApprovalRequestMessageDocumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId financialApprovalRequestMessageDocumentId;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.FINANCIAL_APPROVAL_REQUEST_MESSAGE_ID_NULLABLE)
	private BCcFinancialApprovalRequestMessageEO financialApprovalRequestMessage;

	@Nullable(BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DFA_FINANCIAL_APPROVAL_REQUEST_MESSAGE_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	/**
	 * Constructs {@link BCcFinancialApprovalRequestMessageDocumentEO}
	 */
	public BCcFinancialApprovalRequestMessageDocumentEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getFinancialApprovalRequestMessageDocumentId();
	}

	/**
	 * @return financial approval request message document id
	 */
	public BCcDataId getFinancialApprovalRequestMessageDocumentId() {
		return financialApprovalRequestMessageDocumentId;
	}

	/**
	 * @return financial approval request message
	 */
	public BCcFinancialApprovalRequestMessageEO getFinancialApprovalRequestMessage() {
		return financialApprovalRequestMessage;
	}

	/**
	 * @param aFinancialApprovalRequestMessage financial approval request message
	 */
	public void setFinancialApprovalRequestMessage(BCcFinancialApprovalRequestMessageEO aFinancialApprovalRequestMessage) {
		financialApprovalRequestMessage = aFinancialApprovalRequestMessage;
	}

	/**
	 * @return document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}

	/**
	 * @param aDocument document
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}
}
