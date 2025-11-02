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
 * Title: {@link BCcCustomerProtocolMassCreationPromoCodeEO}
 * </p>
 * <p>
 * Description: Customer protocol mass creation promo code
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2024 10:29
 */
@Entity
@Table(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerProtocolMassCreationPromoCodeEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ID_NULLABLE, unique = true)
	private BCcDataId customerProtocolMassCreationPromoCodeId;

	@Nullable(BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ID_NULLABLE)
	private BCcCustomerProtocolMassCreationMarketMandantEO customerProtocolMassCreationMarketMandant;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.PROMO_CODE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_ENTITY.PROMO_CODE_ID_NULLABLE)
	private BCcPromoCodeEO promoCode;

	/**
	 * {@link BCcCustomerProtocolMassCreationPromoCodeEO}
	 */
	public BCcCustomerProtocolMassCreationPromoCodeEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerProtocolMassCreationPromoCodeId();
	}

	/**
	 * Gets customer protocol mass creation promo code id.
	 *
	 * @return the customer protocol mass creation promo code id
	 */
	public BCcDataId getCustomerProtocolMassCreationPromoCodeId() {
		return customerProtocolMassCreationPromoCodeId;
	}

	/**
	 * Gets customer protocol mass creation market mandant.
	 *
	 * @return the customer protocol mass creation market mandant
	 */
	public BCcCustomerProtocolMassCreationMarketMandantEO getCustomerProtocolMassCreationMarketMandant() {
		return customerProtocolMassCreationMarketMandant;
	}

	/**
	 * Sets customer protocol mass creation market mandant.
	 *
	 * @param aCustomerProtocolMassCreationMarketMandant the customer protocol mass creation market mandant
	 */
	public void setCustomerProtocolMassCreationMarketMandant(BCcCustomerProtocolMassCreationMarketMandantEO aCustomerProtocolMassCreationMarketMandant) {
		customerProtocolMassCreationMarketMandant = aCustomerProtocolMassCreationMarketMandant;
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
}
