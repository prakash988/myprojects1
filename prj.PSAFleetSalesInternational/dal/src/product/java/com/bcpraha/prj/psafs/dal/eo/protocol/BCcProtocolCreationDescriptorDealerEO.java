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
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCreationDescriptorDealerEO}
 * </p>
 * <p>
 * Description: Protocol creation description dealer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.06.2023 10:33
 */
@Entity
@Table(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolCreationDescriptorDealerEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_DEALER_ID_NULLABLE, unique = true)
	private BCcDataId protocolCreationDescriptorDealerId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	private BCcProtocolCreationDescriptorEO protocolCreationDescriptor;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.DEALER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.DEALER_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.DEALER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.DEALER_NUMBER_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_DEALER_ENTITY.DEALER_NUMBER_LENGTH)
	private String dealerNumber;

	/**
	 * {@link BCcProtocolCreationDescriptorDealerEO}
	 */
	public BCcProtocolCreationDescriptorDealerEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCreationDescriptorDealerId();
	}

	/**
	 * Gets protocol creation descriptor dealer id.
	 *
	 * @return the protocol creation descriptor dealer id
	 */
	public BCcDataId getProtocolCreationDescriptorDealerId() {
		return protocolCreationDescriptorDealerId;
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
	 * Gets dealer.
	 *
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * Sets dealer.
	 *
	 * @param aDealer the dealer
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}

	/**
	 * Gets dealer number.
	 *
	 * @return the dealer number
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * Sets dealer number.
	 *
	 * @param aDealerNumber the dealer number
	 */
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}
}
