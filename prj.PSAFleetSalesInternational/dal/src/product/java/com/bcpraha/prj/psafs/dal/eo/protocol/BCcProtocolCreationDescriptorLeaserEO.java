package com.bcpraha.prj.psafs.dal.eo.protocol;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCreationDescriptorLeaserEO}
 * </p>
 * <p>
 * Description: Protocol creation descriptor leaser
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
@Table(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolCreationDescriptorLeaserEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_LEASER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_LEASER_ID_NULLABLE, unique = true)
	private BCcDataId protocolCreationDescriptorLeaserId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	private BCcProtocolCreationDescriptorEO protocolCreationDescriptor;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.CUSTOMER_NATIONAL_IDENT_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.CUSTOMER_NATIONAL_IDENT_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_LEASER_ENTITY.CUSTOMER_NATIONAL_IDENT_LENGTH)
	private String customerNationalIdent;

	/**
	 * {@link BCcProtocolCreationDescriptorLeaserEO}
	 */
	public BCcProtocolCreationDescriptorLeaserEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCreationDescriptorLeaserId();
	}

	/**
	 * Gets protocol creation descriptor leaser id.
	 *
	 * @return the protocol creation descriptor leaser id
	 */
	public BCcDataId getProtocolCreationDescriptorLeaserId() {
		return protocolCreationDescriptorLeaserId;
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
	 * Gets customer.
	 *
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * Sets customer.
	 *
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * Sets customer national ident.
	 *
	 * @param aCustomerNationalIdent the customer national ident
	 */
	public void setCustomerNationalIdent(String aCustomerNationalIdent) {
		customerNationalIdent = aCustomerNationalIdent;
	}
}
