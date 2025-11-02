package com.bcpraha.prj.psafs.dal.eo.protocol;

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
 * Title: {@link BCcProtocolSolicitationDocumentEO}
 * </p>
 * <p>
 * Description: Protocol solicitation document
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.03.2023 16:25
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolSolicitationDocumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.PROTOCOL_SOLICITATION_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.PROTOCOL_SOLICITATION_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.PROTOCOL_SOLICITATION_DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId protocolSolicitationDocumentId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.PROTOCOL_SOLICITATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.PROTOCOL_SOLICITATION_ID_NULLABLE)
	private BCcProtocolSolicitationEO protocolSolicitation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_SOLICITATION_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	/**
	 * {@link BCcProtocolSolicitationDocumentEO}
	 */
	public BCcProtocolSolicitationDocumentEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolSolicitationDocumentId();
	}

	/**
	 * Gets protocol solicitation document id.
	 *
	 * @return the protocol solicitation document id
	 */
	public BCcDataId getProtocolSolicitationDocumentId() {
		return protocolSolicitationDocumentId;
	}

	/**
	 * Gets protocol solicitation.
	 *
	 * @return the protocol solicitation
	 */
	public BCcProtocolSolicitationEO getProtocolSolicitation() {
		return protocolSolicitation;
	}

	/**
	 * Sets protocol solicitation.
	 *
	 * @param aProtocolSolicitation the protocol solicitation
	 */
	public void setProtocolSolicitation(BCcProtocolSolicitationEO aProtocolSolicitation) {
		protocolSolicitation = aProtocolSolicitation;
	}

	/**
	 * Gets document.
	 *
	 * @return the document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}

	/**
	 * Sets document.
	 *
	 * @param aDocument the document
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}
}
