package com.bcpraha.prj.psafs.dal.eo.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerProtocolMassCreationEO}
 * </p>
 * <p>
 * Description: Customer protocol mass creation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.09.2024 10:39
 */
@Entity
@Table(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.ENTITY_NAME)
@PrimaryKeyJoinColumn(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.PROTOCOL_MASS_OPERATION_ID_FIELD_NAME)
public class BCcCustomerProtocolMassCreationEO extends BCcProtocolMassOperationEO {

	@Nullable(BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DPR_CUSTOMER_PROTOCOL_MASS_CREATION_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@OneToMany(mappedBy = BCcgEntityMetadata.CUSTOMER_PROTOCOL_MASS_CREATION_MARKET_MANDANT_EO.CUSTOMER_PROTOCOL_MASS_CREATION, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCustomerProtocolMassCreationMarketMandantEO> customerProtocolMassCreationMarketMandantCollection = new ArrayList<>();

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
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * Sets valid since.
	 *
	 * @param aValidSince the valid since
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * Sets valid until.
	 *
	 * @param aValidUntil the valid until
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return customer protocol mass creation market mandant collection
	 */
	public Collection<BCcCustomerProtocolMassCreationMarketMandantEO> getCustomerProtocolMassCreationMarketMandantCollection() {
		return customerProtocolMassCreationMarketMandantCollection;
	}
}
