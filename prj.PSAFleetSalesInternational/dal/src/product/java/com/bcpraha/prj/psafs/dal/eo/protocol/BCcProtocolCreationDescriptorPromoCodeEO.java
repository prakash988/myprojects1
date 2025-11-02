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
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcProtocolCreationDescriptorPromoCodeEO}
 * </p>
 * <p>
 * Description: Protocol creation descriptor promo code EO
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
@Table(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.SEQUENCE_NAME)
})
public class BCcProtocolCreationDescriptorPromoCodeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ID_NULLABLE, unique = true)
	private BCcDataId protocolCreationDescriptorPromoCodeId;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROTOCOL_CREATION_DESCRIPTOR_ID_NULLABLE)
	private BCcProtocolCreationDescriptorEO protocolCreationDescriptor;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCode;

	@Nullable(BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROMO_CODE_NULLABLE)
	@Size(max = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROMO_CODE_LENGTH)
	@Column(name = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROMO_CODE_FIELD_NAME, nullable = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROMO_CODE_NULLABLE, length = BCcgMetadata.DPR_PROTOCOL_CREATION_DESCRIPTOR_PROMO_CODE_ENTITY.PROMO_CODE_LENGTH)
	private String promoCodeValue;

	/**
	 * {@link BCcProtocolCreationDescriptorPromoCodeEO}
	 */
	public BCcProtocolCreationDescriptorPromoCodeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getProtocolCreationDescriptorPromoCodeId();
	}

	/**
	 * Gets protocol creation descriptor promo code id.
	 *
	 * @return the protocol creation descriptor promo code id
	 */
	public BCcDataId getProtocolCreationDescriptorPromoCodeId() {
		return protocolCreationDescriptorPromoCodeId;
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
	 * Gets promo code.
	 *
	 * @return the promo code
	 */
	public BCcPromoCodeEO getPromoCode() {
		return promoCode;
	}

	/**
	 * Sets promo code.
	 *
	 * @param aPromoCode the promo code
	 */
	public void setPromoCode(BCcPromoCodeEO aPromoCode) {
		promoCode = aPromoCode;
	}

	/**
	 * Gets promo code value.
	 *
	 * @return the promo code value
	 */
	public String getPromoCodeValue() {
		return promoCodeValue;
	}

	/**
	 * Sets promo code value.
	 *
	 * @param aPromoCodeValue the promo code value
	 */
	public void setPromoCodeValue(String aPromoCodeValue) {
		promoCodeValue = aPromoCodeValue;
	}
}
