package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;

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
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcMessageTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.common.common.BCcResourceKeyUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolOperationDescriptorMessageEO}
 * </p>
 * <p>
 * Description: Protocol operation descriptor message
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.06.2023 11:46
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolOperationDescriptorMessageEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ID_NULLABLE, unique = true)
	private BCcDataId protocolOperationDescriptorMessageId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	private BCcProtocolCreationDescriptorEO protocolCreationDescriptor;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.PROTOCOL_MODIFICATION_DESCRIPTOR_ID_NULLABLE)
	private BCcProtocolModificationDescriptorEO protocolModificationDescriptor;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.MESSAGE_TYPE_NULLABLE)
	@Type(type = BCcMessageTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.MESSAGE_TYPE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.MESSAGE_TYPE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.MESSAGE_TYPE_LENGTH)
	private BCnMessageType messageType;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.MESSAGE_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.MESSAGE_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.MESSAGE_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.MESSAGE_CODE_NULLABLE)
	private String messageCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.RESOURCE_KEY_NULLABLE)
	@Type(type = BCcResourceKeyUserType.PATH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.RESOURCE_KEY_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.RESOURCE_KEY_NULLABLE)
	private BCiResourceKey resourceKey;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.DEFAULT_MESSAGE_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.DEFAULT_MESSAGE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.DEFAULT_MESSAGE_NULLABLE)
	private String defaultMessage;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.SORT_ORDER_NULLABLE)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE_PARAMETER_EO.PROTOCOL_OPERATION_DESCRIPTOR_MESSAGE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolOperationDescriptorMessageParameterEO> protocolOperationDescriptorMessageParameterCollection = new ArrayList<>();


	/**
	 * {@link BCcProtocolOperationDescriptorMessageEO}
	 */
	public BCcProtocolOperationDescriptorMessageEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolOperationDescriptorMessageId();
	}

	/**
	 * Gets protocol operation descriptor message id.
	 *
	 * @return the protocol operation descriptor message id
	 */
	public BCcDataId getProtocolOperationDescriptorMessageId() {
		return protocolOperationDescriptorMessageId;
	}

	/**
	 * Gets protocol creation descriptor.
	 *
	 * @return the protocol creation descriptor
	 */
	public BCcProtocolCreationDescriptorEO getProtocolCreationDescriptor() {
		return protocolCreationDescriptor;
	}

	/**
	 * Sets protocol creation descriptor.
	 *
	 * @param aProtocolCreationDescriptor the protocol creation descriptor
	 */
	public void setProtocolCreationDescriptor(BCcProtocolCreationDescriptorEO aProtocolCreationDescriptor) {
		protocolCreationDescriptor = aProtocolCreationDescriptor;
	}

	/**
	 * @return the protocolModificationDescriptor
	 */
	public BCcProtocolModificationDescriptorEO getProtocolModificationDescriptor() {
		return protocolModificationDescriptor;
	}

	/**
	 * @param aProtocolModificationDescriptor the protocolModificationDescriptor
	 */
	public void setProtocolModificationDescriptor(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptor) {
		protocolModificationDescriptor = aProtocolModificationDescriptor;
	}

	/**
	 * Gets message type.
	 *
	 * @return the message type
	 */
	public BCnMessageType getMessageType() {
		return messageType;
	}

	/**
	 * Sets message type.
	 *
	 * @param aMessageType the message type
	 */
	public void setMessageType(BCnMessageType aMessageType) {
		messageType = aMessageType;
	}

	/**
	 * Gets message code.
	 *
	 * @return the message code
	 */
	public String getMessageCode() {
		return messageCode;
	}

	/**
	 * Sets message code.
	 *
	 * @param aMessageCode the message code
	 */
	public void setMessageCode(String aMessageCode) {
		messageCode = aMessageCode;
	}

	/**
	 * Gets resource key.
	 *
	 * @return the resource key
	 */
	public BCiResourceKey getResourceKey() {
		return resourceKey;
	}

	/**
	 * Sets resource key.
	 *
	 * @param aResourceKey the resource key
	 */
	public void setResourceKey(BCiResourceKey aResourceKey) {
		resourceKey = aResourceKey;
	}

	/**
	 * Gets default message.
	 *
	 * @return the default message
	 */
	public String getDefaultMessage() {
		return defaultMessage;
	}

	/**
	 * Sets default message.
	 *
	 * @param aDefaultMessage the default message
	 */
	public void setDefaultMessage(String aDefaultMessage) {
		defaultMessage = aDefaultMessage;
	}

	@Override
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * Sets sort order.
	 *
	 * @param aSortOrder the sort order
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the protocolOperationDescriptorMessageParameterCollection
	 */
	public Collection<BCcProtocolOperationDescriptorMessageParameterEO> getProtocolOperationDescriptorMessageParameterCollection() {
		return protocolOperationDescriptorMessageParameterCollection;
	}
}
