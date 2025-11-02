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
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassOperationStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolMassOperationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserSessionEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolMassOperationEO}
 * </p>
 * <p>
 * Description: Protocol mass operation EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.06.2023 10:32
 */
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolMassOperationEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE, unique = true)
	private BCcDataId protocolMassOperationId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.MARKET_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_BASE_CONDITION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_BASE_CONDITION_ID_NULLABLE)
	private BCcProtocolBaseConditionEO protocolBaseCondition;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_NAME_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_NAME_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_NAME_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_NAME_LENGTH)
	private String operationName;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_TYPE_NULLABLE)
	@Type(type = BCcProtocolMassOperationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_TYPE_NULLABLE)
	private BCnProtocolMassOperationType operationType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_NULLABLE)
	@Type(type = BCcProtocolMassOperationStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_NULLABLE)
	private BCnProtocolMassOperationState operationState;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_CHANGED_BY_NULLABLE)
	private BCcUserEO operationStateChangedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.OPERATION_STATE_CHANGED_AT_NULLABLE)
	private Date operationStateChangedAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.DOCUMENT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.DOCUMENT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.DOCUMENT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.DOCUMENT_ID_NULLABLE)
	private BCcDocumentEO document;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CHANGED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CHANGED_BY_NULLABLE)
	private BCcUserEO changedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CHANGED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.CHANGED_AT_NULLABLE)
	private Date changedAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.SCHEDULED_BY_USER_SESSION_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.SCHEDULED_BY_USER_SESSION_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.SCHEDULED_BY_USER_SESSION_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.SCHEDULED_BY_USER_SESSION_NULLABLE)
	private BCcUserSessionEO scheduledBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.SCHEDULED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.SCHEDULED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.SCHEDULED_AT_NULLABLE)
	private Date scheduledAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.EXECUTED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.EXECUTED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.EXECUTED_BY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.EXECUTED_BY_NULLABLE)
	private BCcUserEO executedBy;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.EXECUTED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.EXECUTED_AT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.EXECUTED_AT_NULLABLE)
	private Date executedAt;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.DEFINITION_CHANGE_DATE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.DEFINITION_CHANGE_DATE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.DEFINITION_CHANGE_DATE_NULLABLE)
	private Date definitionChangeDate;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_MASS_OPERATION_MARKET_MANDANT_EO.PROTOCOL_MASS_OPERATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolMassOperationMarketMandantEO> protocolMassOperationMarketMandantCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_CREATION_DESCRIPTOR_EO.PROTOCOL_MASS_OPERATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolCreationDescriptorEO> protocolCreationDescriptorCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_MODIFICATION_DESCRIPTOR_EO.PROTOCOL_MASS_OPERATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolModificationDescriptorEO> protocolModificationDescriptorCollection = new ArrayList<>();

	/**
	 * {@link BCcProtocolMassOperationEO}
	 */
	public BCcProtocolMassOperationEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolMassOperationId();
	}

	/**
	 * Gets protocol mass operation id.
	 *
	 * @return the protocol mass operation id
	 */
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	/**
	 * @return the market
	 */
	@Override
	public BCcMarketEO getMarket() {
		if (market != null) {
			return market;
		}
		else if (protocolBaseCondition != null) {
			return protocolBaseCondition.getMarket();
		}
		else {
			return null;
		}
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * Gets protocol base condition.
	 *
	 * @return the protocol base condition
	 */
	public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
		return protocolBaseCondition;
	}

	/**
	 * Sets protocol base condition.
	 *
	 * @param aProtocolBaseCondition the protocol base condition
	 */
	public void setProtocolBaseCondition(BCcProtocolBaseConditionEO aProtocolBaseCondition) {
		protocolBaseCondition = aProtocolBaseCondition;
	}

	/**
	 * @return the operationName
	 */
	public String getOperationName() {
		return operationName;
	}

	/**
	 * @param aOperationName the operationName
	 */
	public void setOperationName(String aOperationName) {
		operationName = aOperationName;
	}

	/**
	 * Gets operation type.
	 *
	 * @return the operation type
	 */
	public BCnProtocolMassOperationType getOperationType() {
		return operationType;
	}

	/**
	 * Sets operation type.
	 *
	 * @param aOperationType the operation type
	 */
	public void setOperationType(BCnProtocolMassOperationType aOperationType) {
		operationType = aOperationType;
	}

	/**
	 * Gets operation state.
	 *
	 * @return the operation state
	 */
	public BCnProtocolMassOperationState getOperationState() {
		return operationState;
	}

	/**
	 * Sets operation state.
	 *
	 * @param aOperationState the operation state
	 */
	public void setOperationState(BCnProtocolMassOperationState aOperationState) {
		operationState = aOperationState;
	}

	/**
	 * Gets operation changed by.
	 *
	 * @return the operation changed by
	 */
	public BCcUserEO getOperationStateChangedBy() {
		return operationStateChangedBy;
	}

	/**
	 * Sets operation changed by.
	 *
	 * @param aOperationStateChangedBy the operation changed by
	 */
	public void setOperationStateChangedBy(BCcUserEO aOperationStateChangedBy) {
		operationStateChangedBy = aOperationStateChangedBy;
	}

	/**
	 * Gets operation changed at.
	 *
	 * @return the operation changed at
	 */
	public Date getOperationStateChangedAt() {
		return operationStateChangedAt;
	}

	/**
	 * Sets operation changed at.
	 *
	 * @param aOperationStateChangedAt the operation changed at
	 */
	public void setOperationStateChangedAt(Date aOperationStateChangedAt) {
		operationStateChangedAt = aOperationStateChangedAt;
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

	/**
	 * Gets created by.
	 *
	 * @return the created by
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * Sets created by.
	 *
	 * @param aCreatedBy the created by
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * Sets created at.
	 *
	 * @param aCreatedAt the created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * Gets changed by.
	 *
	 * @return the changed by
	 */
	public BCcUserEO getChangedBy() {
		return changedBy;
	}

	/**
	 * Sets changed by.
	 *
	 * @param aChangedBy the changed by
	 */
	public void setChangedBy(BCcUserEO aChangedBy) {
		changedBy = aChangedBy;
	}

	/**
	 * Gets changed at.
	 *
	 * @return the changed at
	 */
	public Date getChangedAt() {
		return changedAt;
	}

	/**
	 * Sets changed at.
	 *
	 * @param aChangedAt the changed at
	 */
	public void setChangedAt(Date aChangedAt) {
		changedAt = aChangedAt;
	}

	/**
	 * @return the scheduledBy
	 */
	public BCcUserSessionEO getScheduledBy() {
		return scheduledBy;
	}

	/**
	 * @param aScheduledBy the scheduledBy
	 */
	public void setScheduledBy(BCcUserSessionEO aScheduledBy) {
		scheduledBy = aScheduledBy;
	}

	/**
	 * @return the scheduledAt
	 */
	public Date getScheduledAt() {
		return scheduledAt;
	}

	/**
	 * @param aScheduledAt the scheduledAt
	 */
	public void setScheduledAt(Date aScheduledAt) {
		scheduledAt = aScheduledAt;
	}

	/**
	 * @return the executedBy
	 */
	public BCcUserEO getExecutedBy() {
		return executedBy;
	}

	/**
	 * @param aExecutedBy the executedBy
	 */
	public void setExecutedBy(BCcUserEO aExecutedBy) {
		executedBy = aExecutedBy;
	}

	/**
	 * @return the executedAt
	 */
	public Date getExecutedAt() {
		return executedAt;
	}

	/**
	 * @param aExecutedAt the executedAt
	 */
	public void setExecutedAt(Date aExecutedAt) {
		executedAt = aExecutedAt;
	}

	/**
	 * @return the definitionChangeDate
	 */
	public Date getDefinitionChangeDate() {
		return definitionChangeDate;
	}

	/**
	 * @param aDefinitionChangeDate the definitionChangeDate
	 */
	public void setDefinitionChangeDate(Date aDefinitionChangeDate) {
		definitionChangeDate = aDefinitionChangeDate;
	}

	/**
	 * @return the protocolMassOperationMarketMandantCollection
	 */
	public Collection<BCcProtocolMassOperationMarketMandantEO> getProtocolMassOperationMarketMandantCollection() {
		return protocolMassOperationMarketMandantCollection;
	}

	/**
	 * Gets protocol creation descriptor list.
	 *
	 * @return the protocol creation descriptor list
	 */
	public Collection<BCcProtocolCreationDescriptorEO> getProtocolCreationDescriptorCollection() {
		return protocolCreationDescriptorCollection;
	}

	/**
	 * @return the protocolModificationDescriptorCollection
	 */
	public Collection<BCcProtocolModificationDescriptorEO> getProtocolModificationDescriptorCollection() {
		return protocolModificationDescriptorCollection;
	}

}
