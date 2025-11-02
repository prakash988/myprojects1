package com.bcpraha.prj.psafs.dal.eo.resource;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDocumentEO}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2010 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @version $Revision:1.0$
 */

@Entity
@Table(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DRE_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcDocumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DRE_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId documentId;

	@ManyToOne(fetch = FetchType.EAGER, cascade = {
		CascadeType.ALL
	}, optional = BCcgMetadata.DRE_DOCUMENT_ENTITY.RESOURCE_DATA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.RESOURCE_DATA_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.RESOURCE_DATA_ID_NULLABLE)
	private BCcResourceDataEO resourceData;

	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.NAME_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.NAME_NULLABLE, length = BCcgMetadata.DRE_DOCUMENT_ENTITY.NAME_LENGTH)
	private String documentName;

	@Basic(fetch = FetchType.LAZY)
	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.COMMENT_NULLABLE)
	@Lob
	private String documentComment;

	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.FILENAME_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.FILENAME_NULLABLE, length = BCcgMetadata.DRE_DOCUMENT_ENTITY.FILENAME_LENGTH)
	private String fileName;

	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.TEMPORAL_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.TEMPORAL_NULLABLE)
	private boolean temporal;

	/**
	 * Constructs {@link BCcDocumentEO}
	 */
	public BCcDocumentEO() {}

	@Override
	protected Object getBusinessKey() {
		return getDocumentId();
	}

	/**
	 * @return the documentId
	 */
	public BCcDataId getDocumentId() {
		return documentId;
	}

	/**
	 * @return the resourceData
	 */
	public BCcResourceDataEO getResourceData() {
		return resourceData;
	}

	/**
	 * @param aResourceData the resourceData to set
	 */
	public void setResourceData(BCcResourceDataEO aResourceData) {
		resourceData = aResourceData;
	}

	/**
	 * @return the documentName
	 */
	public String getDocumentName() {
		return documentName;
	}

	/**
	 * @param aDocumentName the documentName to set
	 */
	public void setDocumentName(String aDocumentName) {
		documentName = aDocumentName;
	}

	/**
	 * @return the documentComment
	 */
	public String getDocumentComment() {
		return documentComment;
	}

	/**
	 * @param aDocumentComment the documentComment to set
	 */
	public void setDocumentComment(String aDocumentComment) {
		documentComment = aDocumentComment;
	}

	/**
	 * @return the fileName
	 */
	public String getFileName() {
		return fileName;
	}

	/**
	 * @param aFileName the fileName to set
	 */
	public void setFileName(String aFileName) {
		fileName = aFileName;
	}

	/**
	 * @return the temporal
	 */
	public boolean isTemporal() {
		return temporal;
	}

	/**
	 * @param aTemporal the temporal to set
	 */
	public void setTemporal(boolean aTemporal) {
		temporal = aTemporal;
	}


	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
