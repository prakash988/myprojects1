package com.bcpraha.prj.hdsm.dal.eo.extsys;

import java.util.Date;

import com.bcpraha.prj.hdsm.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.hdsm.dal.eo.benutzer.BCcBenutzerEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;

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
 * @version $Rev: 100 $
 * @date 27.2.2013 19:29:58
 */

//@Entity
//@Table(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.ENTITY_NAME)
public class BCcExternalSystemLogEO extends BCcCommonPersistentEO {

//	@Id
//	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.SEQUENCE_NAME)
//	@Type(type = BCcCommonDataIdBenutzerType.PATH, parameters = @Parameter(name = BCcCommonDataIdBenutzerType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
//	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_NULLABLE, unique = true)
	private Long externalSystemLogId;

//	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
//	@JoinColumn(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_ID_NULLABLE)
	private BCcExternalSystemEO externalSystem;

//	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.OPERATION_TYPE_NULLABLE)
//	@Type(type = BCcExternalSystemOperationTypeEnumUserType.PATH)
//	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.OPERATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.OPERATION_TYPE_NULLABLE, length = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.OPERATION_TYPE_LENGTH)
	private BCnExternalSystemOperationType operationType;

//	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_BY_NULLABLE)
//	@JoinColumn(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_BY_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_AT_NULLABLE)
	private BCcBenutzerEO performedBy;

//	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_AT_NULLABLE)
//	@Type(type = BCcDateTimeUserType.PATH)
//	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_AT_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PERFORMED_AT_NULLABLE)
	private Date performedAt;

//	@Nullable(BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PROCESSED_RECORD_COUNT_NULLABLE)
//	@Column(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PROCESSED_RECORD_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.PROCESSED_RECORD_COUNT_NULLABLE)
	private Integer processedRecordCount;

//	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.DOCUMENT_ID_NULLABLE)
//	@JoinColumn(name = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.DOCUMENT_ID_NULLABLE)
//	private BCcDocumentEO document;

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
	public Long getExternalSystemLogId() {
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
	public BCcBenutzerEO getPerformedBy() {
		return performedBy;
	}

	/**
	 * @param aPerformedBy the performedBy to set
	 */
	public void setPerformedBy(BCcBenutzerEO aPerformedBy) {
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

//	/**
//	 * @return the document
//	 */
//	public BCcDocumentEO getDocument() {
//		return document;
//	}
//
//	/**
//	 * @param aDocument the document to set
//	 */
//	public void setDocument(BCcDocumentEO aDocument) {
//		document = aDocument;
//	}

}
