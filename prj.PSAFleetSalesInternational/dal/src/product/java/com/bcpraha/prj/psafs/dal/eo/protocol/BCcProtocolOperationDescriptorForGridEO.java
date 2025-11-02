package com.bcpraha.prj.psafs.dal.eo.protocol;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolOperationTypeEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolOperationDescriptorForGridEO}
 * </p>
 * <p>
 * Description: Protocol descriptor For Grid EO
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
@Table(name = BCcgMetadata.V_PROTOCOL_OPERATION_DESCRIPTOR_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcProtocolOperationDescriptorForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_OPERATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_FIELD_NAME, unique = true)
	private BCcDataId protocolOperationDescriptorId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_MASS_OPERATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_OPERATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolMassOperationId;

	@Type(type = BCcProtocolOperationTypeEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_PROTOCOL_OPERATION_DESCRIPTOR_FOR_GRID_ENTITY.OPERATION_TYPE_FIELD_NAME, insertable = false, updatable = false)
	private BCnProtocolOperationType operationType;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_OPERATION_DESCRIPTOR_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId customerId;

	@Column(name = BCcgMetadata.V_PROTOCOL_OPERATION_DESCRIPTOR_FOR_GRID_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, insertable = false, updatable = false)
	private String customerNationalIdent;

	@Column(name = BCcgMetadata.V_PROTOCOL_OPERATION_DESCRIPTOR_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_ENTITY.PROTOCOL_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_PROTOCOL_OPERATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId protocolId;

	@Column(name = BCcgMetadata.V_PROTOCOL_OPERATION_DESCRIPTOR_FOR_GRID_ENTITY.PROTOCOL_CODE_FIELD_NAME, insertable = false, updatable = false)
	private String protocolCode;

	@Override
	protected Object getBusinessKey() {
		return getProtocolOperationDescriptorId();
	}

	/**
	 * @return the protocolOperationDescriptorId
	 */
	public BCcDataId getProtocolOperationDescriptorId() {
		return protocolOperationDescriptorId;
	}

	/**
	 * @return the protocolMassOperationId
	 */
	public BCcDataId getProtocolMassOperationId() {
		return protocolMassOperationId;
	}

	/**
	 * @return the operationType
	 */
	public BCnProtocolOperationType getOperationType() {
		return operationType;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the customerNationalIdent
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @return the protocolId
	 */
	public BCcDataId getProtocolId() {
		return protocolId;
	}

	/**
	 * @return the protocolCode
	 */
	public String getProtocolCode() {
		return protocolCode;
	}
}
