package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassOperationStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassOperationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationForGridEO}
 * </p>
 * <p>
 * Description: Protocol mass operation For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 15.06.2023 10:32
 */
@Entity
@Table(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolMassOperationForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolMassOperationId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MARKET_ENTITY.MARKET_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.MARKET_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId marketId;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.MARKET_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String marketName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_BASE_CONDITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolBaseConditionId;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.PROTOCOL_BASE_CONDITION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String protocolBaseConditionName;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.OPERATION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String operationName;

	@Type(type = BCcProtocolMassOperationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.OPERATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolMassOperationType operationType;

	@Type(type = BCcProtocolMassOperationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.OPERATION_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolMassOperationState operationState;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.OPERATION_STATE_CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String operationStateChangedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.OPERATION_STATE_CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date operationStateChangedAt;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.DOCUMENT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.DOCUMENT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId documentId;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.PROTOCOL_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer protocolCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.PROTOCOL_WITH_ERRORS_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer protocolWithErrorsCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.PROTOCOL_WITH_WARNINGS_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer protocolWithWarningsCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.PROTOCOL_WITH_EXECUTION_ERROR_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer protocolWithExecutionErrorCount;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createdByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String changedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date changedAt;

	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.EXECUTED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String executedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_MASS_OPERATION_FOR_GRID_ENTITY.EXECUTED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date executedAt;

	@Override
	protected Object getBusinessKey() {
		return getProtocolMassOperationId();
	}

	/**
	 * @return the protocolMassOperationId
	 */
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	/**
	 * @return the marketId
	 */
	public BCcDataId getMarketId() {
		return marketId;
	}

	/**
	 * @return the marketName
	 */
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @return the protocolBaseConditionId
	 */
	public BCcDataId getProtocolBaseConditionId() {
		return protocolBaseConditionId;
	}

	/**
	 * @return the protocolBaseConditionName
	 */
	public String getProtocolBaseConditionName() {
		return protocolBaseConditionName;
	}

	/**
	 * @return the operationName
	 */
	public String getOperationName() {
		return operationName;
	}

	/**
	 * @return the operationType
	 */
	public BCnProtocolMassOperationType getOperationType() {
		return operationType;
	}

	/**
	 * @return the operationState
	 */
	public BCnProtocolMassOperationState getOperationState() {
		return operationState;
	}

	/**
	 * @return the operationStateChangedByUserName
	 */
	public String getOperationStateChangedByUserName() {
		return operationStateChangedByUserName;
	}

	/**
	 * @return the operationStateChangedAt
	 */
	public Date getOperationStateChangedAt() {
		return operationStateChangedAt;
	}

	/**
	 * @return the documentId
	 */
	public BCcDataId getDocumentId() {
		return documentId;
	}

	/**
	 * @return the protocolCount
	 */
	public Integer getProtocolCount() {
		return protocolCount;
	}

	/**
	 * @return the protocolWithErrorsCount
	 */
	public Integer getProtocolWithErrorsCount() {
		return protocolWithErrorsCount;
	}

	/**
	 * @return the protocolWithWarningsCount
	 */
	public Integer getProtocolWithWarningsCount() {
		return protocolWithWarningsCount;
	}

	/**
	 * @return the protocolWithExecutionErrorCount
	 */
	public Integer getProtocolWithExecutionErrorCount() {
		return protocolWithExecutionErrorCount;
	}

	/**
	 * @return the createdByUserName
	 */
	public String getCreatedByUserName() {
		return createdByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the changedByUserName
	 */
	public String getChangedByUserName() {
		return changedByUserName;
	}

	/**
	 * @return the changedAt
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * @return the executedByUserName
	 */
	public String getExecutedByUserName() {
		return executedByUserName;
	}

	/**
	 * @return the executedAt
	 */
	public Date getExecutedAt() {
		return executedAt;
	}
}
