package com.bcpraha.prj.psafs.dal.eo.customer;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolLeaserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerLeaserEO}
 * </p>
 * <p>
 * Description: Customer leaser EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 269 $
 * @date 8.10.2020 17:29:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerLeaserEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.CUSTOMER_LEASER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.CUSTOMER_LEASER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.CUSTOMER_LEASER_ID_NULLABLE, unique = true)
	private BCcDataId customerLeaserId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.LEASER_CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.LEASER_CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO leaserCustomer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.VALID_SINCE_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.VALID_SINCE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.VALID_SINCE_NULLABLE)
	private Date validSince;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.IS_DELETED_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.IS_DELETED_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_LEASER_ENTITY.IS_DELETED_NULLABLE)
	private boolean isDeleted;

	@OneToMany(mappedBy = BCcgEntityMetadata.PROTOCOL_LEASER_EO.CUSTOMER_LEASER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcProtocolLeaserEO> protocolLeaserCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_CUSTOMER_LEASER_EO.CUSTOMER_LEASER, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalCustomerLeaserEO> externalCustomerLeaserCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCustomerLeaserEO}
	 */
	public BCcCustomerLeaserEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerLeaserId();
	}

	/**
	 * @return the protocolLeaserId
	 */
	public BCcDataId getCustomerLeaserId() {
		return customerLeaserId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the leaserCustomer
	 */
	public BCcCustomerEO getLeaserCustomer() {
		return leaserCustomer;
	}

	/**
	 * @param aLeaserCustomer the leaserCustomer
	 */
	public void setLeaserCustomer(BCcCustomerEO aLeaserCustomer) {
		leaserCustomer = aLeaserCustomer;
	}

	/**
	 * @return the marketMandant
	 */
	public BCcMarketMandantEO getMarketMandant() {
		return marketMandant;
	}

	/**
	 * @param aMarketMandant the marketMandant
	 */
	public void setMarketMandant(BCcMarketMandantEO aMarketMandant) {
		marketMandant = aMarketMandant;
	}

	/**
	 * @return the validSince
	 */
	public Date getValidSince() {
		return validSince;
	}

	/**
	 * @param aValidSince the validSince
	 */
	public void setValidSince(Date aValidSince) {
		validSince = aValidSince;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the deleted
	 */
	public boolean isDeleted() {
		return isDeleted;
	}

	/**
	 * @param aDeleted the deleted
	 */
	public void setDeleted(boolean aDeleted) {
		isDeleted = aDeleted;
	}

	/**
	 * @return the protocolLeaserCollection
	 */
	public Collection<BCcProtocolLeaserEO> getProtocolLeaserCollection() {
		return protocolLeaserCollection;
	}

	/**
	 * @return the externalCustomerLeaserCollection
	 */
	public Collection<BCcExternalCustomerLeaserEO> getExternalCustomerLeaserCollection() {
		return externalCustomerLeaserCollection;
	}
}
