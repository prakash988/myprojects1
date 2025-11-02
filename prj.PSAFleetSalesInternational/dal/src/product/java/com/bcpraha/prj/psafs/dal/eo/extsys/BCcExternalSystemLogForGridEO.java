package com.bcpraha.prj.psafs.dal.eo.extsys;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.extsys.BCcExternalSystemDataExportTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.extsys.BCcExternalSystemOperationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcExternalSystemLogForGridEO}</p>
 * <p>Description: Customer contract for grid EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 20:08:58
 * @version $Rev: 573 $
 *
 */

@Entity
@Table(name = BCcgMetadata.V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcExternalSystemLogForGridEO extends BCcCommonEO {

	@Id
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_EXTERNAL_SYSTEM_LOG_ENTITY.EXTERNAL_SYSTEM_LOG_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY.EXTERNAL_SYSTEM_LOG_ID_FIELD_NAME, unique = true)
	private BCcDataId externalSystemLogId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcExternalSystemEO externalSystem;
	
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_EXTERNAL_SYSTEM_ENTITY.EXTERNAL_SYSTEM_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY.EXTERNAL_SYSTEM_ID_FIELD_NAME)
	private BCcDataId externalSystemId;
	
	@Type(type = BCcExternalSystemOperationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY.OPERATION_TYPE_FIELD_NAME,  insertable = false, updatable = false)
	private BCnExternalSystemOperationType operationType;
	
	@Column(name = BCcgMetadata.V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY.PERFORMED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String performedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY.PERFORMED_AT_FIELD_NAME,  insertable = false, updatable = false)
	private Date performedAt;

	@Type(type = BCcExternalSystemDataExportTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY.DATA_EXPORT_TYPE_FIELD_NAME,  insertable = false, updatable = false)
	private BCnExternalSystemDataExportType dataExportType;
	
	@Column(name = BCcgMetadata.V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY.PROCESSED_RECORD_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer processedRecordCount;

	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DRE_DOCUMENT_ENTITY.DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_EXTERNAL_SYSTEM_LOG_FOR_GRID_ENTITY.DOCUMENT_ID_FIELD_NAME)
	private BCcDataId documentId;
	
	/**
	 * Constructs {@link BCcExternalSystemLogForGridEO}
	 */
	public BCcExternalSystemLogForGridEO() {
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
	 * @return the externalSystemId
	 */
	public BCcDataId getExternalSystemId() {
		return externalSystemId;
	}

	/**
	 * @return the operationType
	 */
	public BCnExternalSystemOperationType getOperationType() {
		return operationType;
	}

	/**
	 * @return the performedByUserName
	 */
	public String getPerformedByUserName() {
		return performedByUserName;
	}

	/**
	 * @return the performedAt
	 */
	public Date getPerformedAt() {
		return performedAt;
	}

	/**
	 * @return the dataExportType
	 */
	public BCnExternalSystemDataExportType getDataExportType() {
		return dataExportType;
	}

	/**
	 * @return the processedRecordCount
	 */
	public Integer getProcessedRecordCount() {
		return processedRecordCount;
	}

	/**
	 * @return the documentId
	 */
	public BCcDataId getDocumentId() {
		return documentId;
	}


}
