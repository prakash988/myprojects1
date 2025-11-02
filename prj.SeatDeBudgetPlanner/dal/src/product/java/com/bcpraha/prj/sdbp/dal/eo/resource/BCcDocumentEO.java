package com.bcpraha.prj.sdbp.dal.eo.resource;

import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdbp.bl.common.resource.BCnVirusScanResultType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdbp.dal.common.resource.BCcVirusScanResultTypeEnumUserType;
import com.bcpraha.prj.sdbp.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdbp.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDocumentEO}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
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
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DRE_DOCUMENT_ENTITY.SEQUENCE_NAME)
})
public class BCcDocumentEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DRE_DOCUMENT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_NULLABLE, unique = true)
	private BCcDataId documentId;

	@ManyToOne(fetch = FetchType.EAGER, cascade = {
			CascadeType.ALL
	}, optional = BCcgMetadata.DRE_DOCUMENT_ENTITY.RESOURCE_DATA_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.RESOURCE_DATA_ID_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.RESOURCE_DATA_ID_NULLABLE)
	private BCcResourceDataEO resourceData;

	@Nullable(BCcgMetadata.DRE_DOCUMENT_ENTITY.NAME_NULLABLE)
	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.NAME_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.NAME_NULLABLE, length = BCcgMetadata.DRE_DOCUMENT_ENTITY.NAME_LENGTH)
	private String documentName;

	@Nullable(BCcgMetadata.DRE_DOCUMENT_ENTITY.DESCRIPTION_NULLABLE)
	@Basic(fetch = FetchType.LAZY)
	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.DESCRIPTION_NULLABLE, length = BCcgMetadata.DRE_DOCUMENT_ENTITY.DESCRIPTION_LENGTH)
	private String documentComment;

	@Nullable(BCcgMetadata.DRE_DOCUMENT_ENTITY.FILE_NAME_NULLABLE)
	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.FILE_NAME_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.FILE_NAME_NULLABLE, length = BCcgMetadata.DRE_DOCUMENT_ENTITY.FILE_NAME_LENGTH)
	private String fileName;

	@Nullable(BCcgMetadata.DRE_DOCUMENT_ENTITY.TEMPORAL_NULLABLE)
	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.TEMPORAL_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.TEMPORAL_NULLABLE)
	private boolean temporal;

	@Nullable(BCcgMetadata.DRE_DOCUMENT_ENTITY.IS_SCANNED_NULLABLE)
	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.IS_SCANNED_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.IS_SCANNED_NULLABLE)
	private boolean isScanned;

	@Nullable(BCcgMetadata.DRE_DOCUMENT_ENTITY.VIRUS_SCAN_VERSION_NULLABLE)
	@Size(max = BCcgMetadata.DRE_DOCUMENT_ENTITY.VIRUS_SCAN_VERSION_LENGTH)
	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.VIRUS_SCAN_VERSION_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.VIRUS_SCAN_VERSION_NULLABLE, length = BCcgMetadata.DRE_DOCUMENT_ENTITY.VIRUS_SCAN_VERSION_LENGTH)
	private String virusScanVersion;

	@Nullable(BCcgMetadata.DRE_DOCUMENT_ENTITY.VIRUS_SCAN_RESULT_NULLABLE)
	@Type(type = BCcVirusScanResultTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DRE_DOCUMENT_ENTITY.VIRUS_SCAN_RESULT_FIELD_NAME, nullable = BCcgMetadata.DRE_DOCUMENT_ENTITY.VIRUS_SCAN_RESULT_NULLABLE)
	private BCnVirusScanResultType virusScanResult;

	/**
	 * Constructs {@link BCcDocumentEO}
	 */
	public BCcDocumentEO() {
	}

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
	 * @return the scanned
	 */
	public boolean isScanned() {
		return isScanned;
	}

	/**
	 * @param aScanned the scanned
	 */
	public void setScanned(boolean aScanned) {
		isScanned = aScanned;
	}

	/**
	 * @return the virusScanVersion
	 */
	public String getVirusScanVersion() {
		return virusScanVersion;
	}

	/**
	 * @param aVirusScanVersion the virusScanVersion
	 */
	public void setVirusScanVersion(String aVirusScanVersion) {
		virusScanVersion = aVirusScanVersion;
	}

	/**
	 * @return the virusScanResult
	 */
	public BCnVirusScanResultType getVirusScanResult() {
		return virusScanResult;
	}

	/**
	 * @param aVirusScanResult the virusScanResult
	 */
	public void setVirusScanResult(BCnVirusScanResultType aVirusScanResult) {
		virusScanResult = aVirusScanResult;
	}

	/**
	 * Serial version UID for serialization interoperability.
	 */
	public static final long serialVersionUID = 1L;

}
