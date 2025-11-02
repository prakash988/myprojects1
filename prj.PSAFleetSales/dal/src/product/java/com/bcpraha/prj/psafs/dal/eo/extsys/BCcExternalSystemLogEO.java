package com.bcpraha.prj.psafs.dal.eo.extsys;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.extsys.BCcExternalSystemDataExportTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.extsys.BCcExternalSystemOperationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalSystemLogEO}
 * </p>
 * <p>
 * Description: External system EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 27.2.2013 19:29:58
 * @version $Rev: 100 $
 */

@Entity
@Table(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.SEQUENCE_NAME)
})
public class BCcExternalSystemLogEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE, unique = true)
	private BCcDataId externalSystemLogId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.OPERATION_TYPE_NULLABLE)
	@Type(type = BCcExternalSystemOperationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.OPERATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.OPERATION_TYPE_NULLABLE, length = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.OPERATION_TYPE_LENGTH)
	private BCnExternalSystemOperationType operationType;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_AT_NULLABLE)
	private BCcUserEO performedBy;

	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_AT_NULLABLE)
	private Date performedAt;

	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.DATA_EXPORT_TYPE_NULLABLE)
	@Type(type = BCcExternalSystemDataExportTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.DATA_EXPORT_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.DATA_EXPORT_TYPE_NULLABLE, length = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.DATA_EXPORT_TYPE_LENGTH)
	private BCnExternalSystemDataExportType dataExportType;
	
	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PROCESSED_RECORD_COUNT_NULLABLE)
	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PROCESSED_RECORD_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PROCESSED_RECORD_COUNT_NULLABLE)
	private Integer processedRecordCount;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;
	
	/**
	 * Constructs {@link BCcExternalSystemLogEO}
	 */
	public BCcExternalSystemLogEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getExternalSystemLogId();
	}

	/**
	 * @return the externalSystemLogId
	 */
	public BCcDataId getExternalSystemLogId() {
		return externalSystemLogId;
	}

	/**
	 * @return the externalSystem
	 */
	public BCcExternalSystemEO getExternalSystem() {
		return externalSystem;
	}

	/**
	 * @param aExternalSystem the externalSystem to set
	 */
	public void setExternalSystem(BCcExternalSystemEO aExternalSystem) {
		externalSystem = aExternalSystem;
	}

	/**
	 * @return the operationType
	 */
	public BCnExternalSystemOperationType getOperationType() {
		return operationType;
	}

	/**
	 * @param aOperationType the operationType to set
	 */
	public void setOperationType(BCnExternalSystemOperationType aOperationType) {
		operationType = aOperationType;
	}

	/**
	 * @return the performedBy
	 */
	public BCcUserEO getPerformedBy() {
		return performedBy;
	}

	/**
	 * @param aPerformedBy the performedBy to set
	 */
	public void setPerformedBy(BCcUserEO aPerformedBy) {
		performedBy = aPerformedBy;
	}

	/**
	 * @return the performedAt
	 */
	public Date getPerformedAt() {
		return performedAt;
	}

	/**
	 * @param aPerformedAt the performedAt to set
	 */
	public void setPerformedAt(Date aPerformedAt) {
		performedAt = aPerformedAt;
	}

	/**
	 * @return the dataExportType
	 */
	public BCnExternalSystemDataExportType getDataExportType() {
		return dataExportType;
	}

	/**
	 * @param aDataExportType the dataExportType to set
	 */
	public void setDataExportType(BCnExternalSystemDataExportType aDataExportType) {
		dataExportType = aDataExportType;
	}

	/**
	 * @return the processedRecordCount
	 */
	public Integer getProcessedRecordCount() {
		return processedRecordCount;
	}

	/**
	 * @param aProcessedRecordCount the processedRecordCount to set
	 */
	public void setProcessedRecordCount(Integer aProcessedRecordCount) {
		processedRecordCount = aProcessedRecordCount;
	}

	/**
	 * @return the document
	 */
	public BCcDocumentEO getDocument() {
		return document;
	}

	/**
	 * @param aDocument the document to set
	 */
	public void setDocument(BCcDocumentEO aDocument) {
		document = aDocument;
	}


}
