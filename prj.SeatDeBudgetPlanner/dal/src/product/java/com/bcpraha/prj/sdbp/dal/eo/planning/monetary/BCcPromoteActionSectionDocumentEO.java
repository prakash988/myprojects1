package com.bcpraha.prj.sdbp.dal.eo.planning.monetary;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSectionDocumentTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.sdbp.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcPromoteActionSectionDocumentEO}
 * </p>
 * <p>
 * Description: Promote action section document
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.02.2020 11:25
 */
@Entity
@Table(name = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcPromoteActionSectionDocumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.PA_SECTION_DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.PA_SECTION_DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.PA_SECTION_DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId promoteActionSectionDocumentId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.PROMOTE_ACTION_SECTION_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.PROMOTE_ACTION_SECTION_ID_NULLABLE)
	private BCcPromoteActionSectionEO promoteActionSection;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.DOCUMENT_TYPE_NULLABLE)
	@Type(type = BCcPromoteActionSectionDocumentTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.DOCUMENT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.DOCUMENT_TYPE_NULLABLE, length = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.DOCUMENT_TYPE_LENGTH)
	private BCnPromoteActionSectionDocumentType documentType;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPA_PA_SECTION_DOCUMENT_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	/**
	 * Constructs {@link BCcPromoteActionSectionDocumentEO}
	 */
	public BCcPromoteActionSectionDocumentEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getPromoteActionSectionDocumentId();
	}

	/**
	 * @return the promoteActionSectionDocumentId
	 */
	public BCcDataId getPromoteActionSectionDocumentId() {
		return promoteActionSectionDocumentId;
	}

	/**
	 * @return the promoteActionSection
	 */
	public BCcPromoteActionSectionEO getPromoteActionSection() {
		return promoteActionSection;
	}

	/**
	 * @param aPromoteActionSection the promoteActionSection
	 */
	public void setPromoteActionSection(BCcPromoteActionSectionEO aPromoteActionSection) {
		promoteActionSection = aPromoteActionSection;
	}

	/**
	 * @return the document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}

	/**
	 * @param aDocument the document
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}

	/**
	 * @return the documentType
	 */
	public BCnPromoteActionSectionDocumentType getDocumentType() {
		return documentType;
	}

	/**
	 * @param aDocumentType the documentType
	 */
	public void setDocumentType(BCnPromoteActionSectionDocumentType aDocumentType) {
		documentType = aDocumentType;
	}

	/**
	 * @return the changedBy
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * @param aChangedBy the changedBy
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @param aChangedAt the changedAt
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

}
