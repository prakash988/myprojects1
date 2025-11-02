package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationExecutionState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolValidityChangeType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationDataConsistencyStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationExecutionStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolValidityChangeTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolModificationDescriptorEO}
 * </p>
 * <p>
 * Description: Protocol modification descriptor EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.04.2024 15:15
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolModificationDescriptorEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE, unique = true)
	private BCcDataId protocolModificationDescriptorId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	private BCcProtocolMassOperationEO protocolMassOperation;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_ID_NULLABLE)
	private BCcProtocolEO protocol;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.ADDED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.ADDED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.ADDED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.ADDED_BY_NULLABLE)
	private BCcUserEO addedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.ADDED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.ADDED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.ADDED_AT_NULLABLE)
	private Date addedAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.EXECUTION_STATE_NULLABLE)
	@Type(type = BCcProtocolOperationExecutionStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.EXECUTION_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.EXECUTION_STATE_NULLABLE)
	private BCnProtocolOperationExecutionState executionState;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.EXECUTION_RESULT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.EXECUTION_RESULT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.EXECUTION_RESULT_NULLABLE)
	private String executionResult;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_VALIDITY_CHANGE_TYPE_NULLABLE)
	@Type(type = BCcProtocolValidityChangeTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_VALIDITY_CHANGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_VALIDITY_CHANGE_TYPE_NULLABLE)
	private BCnProtocolValidityChangeType protocolValidityChangeType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.IS_CAR_MODEL_OVERLAPPING_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.IS_CAR_MODEL_OVERLAPPING_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.IS_CAR_MODEL_OVERLAPPING_NULLABLE)
	private boolean isCarModelOverlapping;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.DATA_CONSISTENCY_STATE_NULLABLE)
	@Type(type = BCcProtocolOperationDataConsistencyStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.DATA_CONSISTENCY_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.DATA_CONSISTENCY_STATE_NULLABLE)
	private BCnProtocolOperationDataConsistencyState dataConsistencyState;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_CHANGE_DATE_NULLABLE)
	private Date protocolChangeDate;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_DEFINITION_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_DEFINITION_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.PROTOCOL_MASS_OPERATION_DEFINITION_CHANGE_DATE_NULLABLE)
	private Date protocolMassOperationDefinitionChangeDate;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.IS_REJECTED_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.IS_REJECTED_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.IS_REJECTED_NULLABLE)
	private boolean isRejected;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.REJECTION_COMMENT_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.REJECTION_COMMENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MODIFICATION_DESCRIPTOR_ENTITY.REJECTION_COMMENT_NULLABLE)
	private String rejectionComment;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_EO.PROTOCOL_MODIFICATION_DESCRIPTOR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolOperationDescriptorMessageEO> protocolOperationDescriptorMessageCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_EO.PROTOCOL_MODIFICATION_DESCRIPTOR, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolModificationDescriptorCarModelEO> protocolModificationDescriptorCarModelCollection = new ArrayList<>();

	/**
	 * {@link BCcProtocolModificationDescriptorEO}
	 */
	public BCcProtocolModificationDescriptorEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolModificationDescriptorId();
	}

	/**
	 * Gets protocol modification descriptor id.
	 *
	 * @return the protocol modification descriptor id
	 */
	public BCcDataId getProtocolModificationDescriptorId() {
		return protocolModificationDescriptorId;
	}

	/**
	 * @return the protocolMassOperation
	 */
	public BCcProtocolMassOperationEO getProtocolMassOperation() {
		return protocolMassOperation;
	}

	/**
	 * @param aProtocolMassOperation the protocolMassOperation
	 */
	public void setProtocolMassOperation(BCcProtocolMassOperationEO aProtocolMassOperation) {
		protocolMassOperation = aProtocolMassOperation;
	}

	/**
	 * @return the protocol
	 */
	public BCcProtocolEO getProtocol() {
		return protocol;
	}

	/**
	 * @param aProtocol the protocol
	 */
	public void setProtocol(BCcProtocolEO aProtocol) {
		protocol = aProtocol;
	}

	/**
	 * @return the addedBy
	 */
	public BCcUserEO getAddedBy() {
		return addedBy;
	}

	/**
	 * @param aAddedBy the addedBy
	 */
	public void setAddedBy(BCcUserEO aAddedBy) {
		addedBy = aAddedBy;
	}

	/**
	 * @return the addedAt
	 */
	public Date getAddedAt() {
		return addedAt;
	}

	/**
	 * @param aAddedAt the addedAt
	 */
	public void setAddedAt(Date aAddedAt) {
		addedAt = aAddedAt;
	}

	/**
	 * @return the executionState
	 */
	public BCnProtocolOperationExecutionState getExecutionState() {
		return executionState;
	}

	/**
	 * @param aExecutionState the executionState
	 */
	public void setExecutionState(BCnProtocolOperationExecutionState aExecutionState) {
		executionState = aExecutionState;
	}

	/**
	 * @return the executionResult
	 */
	public String getExecutionResult() {
		return executionResult;
	}

	/**
	 * @param aExecutionResult the executionResult
	 */
	public void setExecutionResult(String aExecutionResult) {
		executionResult = aExecutionResult;
	}

	/**
	 * @return the protocolValidityChangeType
	 */
	public BCnProtocolValidityChangeType getProtocolValidityChangeType() {
		return protocolValidityChangeType;
	}

	/**
	 * @param aProtocolValidityChangeType the protocolValidityChangeType
	 */
	public void setProtocolValidityChangeType(BCnProtocolValidityChangeType aProtocolValidityChangeType) {
		protocolValidityChangeType = aProtocolValidityChangeType;
	}

	/**
	 * @return the carModelOverlapping
	 */
	public boolean isCarModelOverlapping() {
		return isCarModelOverlapping;
	}

	/**
	 * @param aCarModelOverlapping the carModelOverlapping
	 */
	public void setCarModelOverlapping(boolean aCarModelOverlapping) {
		isCarModelOverlapping = aCarModelOverlapping;
	}

	/**
	 * @return the dataConsistencyState
	 */
	public BCnProtocolOperationDataConsistencyState getDataConsistencyState() {
		return dataConsistencyState;
	}

	/**
	 * @param aDataConsistencyState the dataConsistencyState
	 */
	public void setDataConsistencyState(BCnProtocolOperationDataConsistencyState aDataConsistencyState) {
		dataConsistencyState = aDataConsistencyState;
	}

	/**
	 * @return the protocolChangeDate
	 */
	public Date getProtocolChangeDate() {
		return protocolChangeDate;
	}

	/**
	 * @param aProtocolChangeDate the protocolChangeDate
	 */
	public void setProtocolChangeDate(Date aProtocolChangeDate) {
		protocolChangeDate = aProtocolChangeDate;
	}

	/**
	 * @return the protocolMassOperationDefinitionChangeDate
	 */
	public Date getProtocolMassOperationDefinitionChangeDate() {
		return protocolMassOperationDefinitionChangeDate;
	}

	/**
	 * @param aProtocolMassOperationDefinitionChangeDate the protocolMassOperationDefinitionChangeDate
	 */
	public void setProtocolMassOperationDefinitionChangeDate(Date aProtocolMassOperationDefinitionChangeDate) {
		protocolMassOperationDefinitionChangeDate = aProtocolMassOperationDefinitionChangeDate;
	}

	/**
	 * @return the rejected
	 */
	public boolean isRejected() {
		return isRejected;
	}

	/**
	 * @param aRejected the rejected
	 */
	public void setRejected(boolean aRejected) {
		isRejected = aRejected;
	}

	/**
	 * @return the rejectionComment
	 */
	public String getRejectionComment() {
		return rejectionComment;
	}

	/**
	 * @param aRejectionComment the rejectionComment
	 */
	public void setRejectionComment(String aRejectionComment) {
		rejectionComment = aRejectionComment;
	}

	/**
	 * @return the protocolOperationDescriptorMessageCollection
	 */
	public Collection<BCcProtocolOperationDescriptorMessageEO> getProtocolOperationDescriptorMessageCollection() {
		return protocolOperationDescriptorMessageCollection;
	}

	/**
	 * @return the protocolModificationDescriptorCarModelCollection
	 */
	public Collection<BCcProtocolModificationDescriptorCarModelEO> getProtocolModificationDescriptorCarModelCollection() {
		return protocolModificationDescriptorCarModelCollection;
	}
}
