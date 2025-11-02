package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerRrdiNumberEO}
 * </p>
 * <p>
 * Description: Customer RRDI number EO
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
 * @date 10.9.2020 14:35:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerRrdiNumberEO extends BCcCommonPersistentEO implements BCiMarketMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_RRDI_NUMBER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_RRDI_NUMBER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_RRDI_NUMBER_ID_NULLABLE, unique = true)
	private BCcDataId customerRrdiNumberId;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.MARKET_MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.MARKET_MANDANT_ID_NULLABLE)
	private BCcMarketMandantEO marketMandant;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.RRDI_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.RRDI_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.RRDI_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.RRDI_NUMBER_NULLABLE, length = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.RRDI_NUMBER_LENGTH)
	private String rrdiNumber;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.ACTIVE_NULLABLE)
	private boolean active;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CREATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CREATED_BY_NULLABLE)
	private BCcUserEO createdBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CREATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.CREATED_AT_NULLABLE)
	private Date createdAt;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.DEACTIVATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.DEACTIVATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.DEACTIVATED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.DEACTIVATED_BY_NULLABLE)
	private BCcUserEO deactivatedBy;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.DEACTIVATED_AT_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.DEACTIVATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_RRDI_NUMBER_ENTITY.DEACTIVATED_AT_NULLABLE)
	private Date deactivatedAt;

	/**
	 * Constructs {@link BCcCustomerRrdiNumberEO}
	 */
	public BCcCustomerRrdiNumberEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerRrdiNumberId();
	}

	/**
	 * @return the customerSalesAreaId
	 */
	public BCcDataId getCustomerRrdiNumberId() {
		return customerRrdiNumberId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @param aCustomer the customer to set
	 */
	public void setCustomer(BCcCustomerEO aCustomer) {
		customer = aCustomer;
	}

	/**
	 * @return the marketMandant
	 */
	@Override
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
	 * @return the rrdiNumber
	 */
	public String getRrdiNumber() {
		return rrdiNumber;
	}

	/**
	 * @param aRrdiNumber the rrdiNumber
	 */
	public void setRrdiNumber(String aRrdiNumber) {
		rrdiNumber = aRrdiNumber;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param aActive the active
	 */
	public void setActive(boolean aActive) {
		active = aActive;
	}

	/**
	 * @return the createdBy
	 */
	public BCcUserEO getCreatedBy() {
		return createdBy;
	}

	/**
	 * @param aCreatedBy the createdBy
	 */
	public void setCreatedBy(BCcUserEO aCreatedBy) {
		createdBy = aCreatedBy;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the createdAt
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	/**
	 * @return the deactivatedBy
	 */
	public BCcUserEO getDeactivatedBy() {
		return deactivatedBy;
	}

	/**
	 * @param aDeactivatedBy the deactivatedBy
	 */
	public void setDeactivatedBy(BCcUserEO aDeactivatedBy) {
		deactivatedBy = aDeactivatedBy;
	}

	/**
	 * @return the deactivatedAt
	 */
	public Date getDeactivatedAt() {
		return deactivatedAt;
	}

	/**
	 * @param aDeactivatedAt the deactivatedAt
	 */
	public void setDeactivatedAt(Date aDeactivatedAt) {
		deactivatedAt = aDeactivatedAt;
	}
}
