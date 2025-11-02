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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerProtocolMassCreationMarketMandantEO}
 * </p>
 * <p>
 * Description: Customer protocol mass creation market mandant EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2024 10:21
 */
@Entity
@Table(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerProtocolMassCreationMarketMandantEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ID_NULLABLE, unique = true)
	private BCcDataId customerProtocolMassCreationMarketMandantId;

	@Nullable(BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.PROTOCOL_MASS_OPERATION_ID_NULLABLE)
	private BCcCustomerProtocolMassCreationEO customerProtocolMassCreation;

	@Nullable(BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.PROTOCOL_TYPE_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_ENTITY.PROTOCOL_TYPE_ID_NULLABLE)
	private BCcProtocolTypeEO protocolType;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PROTOCOL_MASS_CREATION_PROMO_CODE_EO.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerProtocolMassCreationPromoCodeEO> customerProtocolMassCreationPromoCodeCollection = new ArrayList<>();

	/**
	 * {@link BCcCustomerProtocolMassCreationMarketMandantEO}
	 */
	public BCcCustomerProtocolMassCreationMarketMandantEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerProtocolMassCreationMarketMandantId();
	}

	/**
	 * Gets customer protocol mass creation market mandant id.
	 *
	 * @return the customer protocol mass creation market mandant id
	 */
	public BCcDataId getCustomerProtocolMassCreationMarketMandantId() {
		return customerProtocolMassCreationMarketMandantId;
	}

	/**
	 * Gets customer protocol mass creation.
	 *
	 * @return the customer protocol mass creation
	 */
	public BCcCustomerProtocolMassCreationEO getCustomerProtocolMassCreation() {
		return customerProtocolMassCreation;
	}

	/**
	 * Sets customer protocol mass creation.
	 *
	 * @param aCustomerProtocolMassCreation the customer protocol mass creation
	 */
	public void setCustomerProtocolMassCreation(BCcCustomerProtocolMassCreationEO aCustomerProtocolMassCreation) {
		customerProtocolMassCreation = aCustomerProtocolMassCreation;
	}

	/**
	 * Gets market mandant.
	 *
	 * @return the market mandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * Sets market mandant.
	 *
	 * @param aMarketMandant the market mandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * Gets protocol type.
	 *
	 * @return the protocol type
	 */
	public BCcProtocolTypeEO getProtocolType() {
		return protocolType;
	}

	/**
	 * Sets protocol type.
	 *
	 * @param aProtocolType the protocol type
	 */
	public void setProtocolType(BCcProtocolTypeEO aProtocolType) {
		protocolType = aProtocolType;
	}

	/**
	 * Gets customer protocol mass creation promo code collection.
	 *
	 * @return the customer protocol mass creation promo code collection
	 */
	public Collection<BCcCustomerProtocolMassCreationPromoCodeEO> getCustomerProtocolMassCreationPromoCodeCollection() {
		return customerProtocolMassCreationPromoCodeCollection;
	}

}
