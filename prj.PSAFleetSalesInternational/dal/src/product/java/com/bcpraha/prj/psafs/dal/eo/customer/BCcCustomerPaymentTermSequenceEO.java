package com.bcpraha.prj.psafs.dal.eo.customer;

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
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPaymentTermSequenceEO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.04.2023 10:30
 */
@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerPaymentTermSequenceEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.CUSTOMER_PAYMENT_TERM_SEQUENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.CUSTOMER_PAYMENT_TERM_SEQUENCE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.CUSTOMER_PAYMENT_TERM_SEQUENCE_ID_NULLABLE, unique = true)
	private BCcDataId customerPaymentTermSequenceId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.YEAR_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.YEAR_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.YEAR_NULLABLE)
	private Integer year;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.NEXT_CUSTOMER_PAYMENT_TERM_APPROVAL_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.NEXT_CUSTOMER_PAYMENT_TERM_APPROVAL_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PAYMENT_TERM_SEQUENCE_ENTITY.NEXT_CUSTOMER_PAYMENT_TERM_APPROVAL_NUMBER_NULLABLE)
	private Integer nextCustomerPaymentTermApprovalNumber;

	/**
	 * {@link BCcCustomerPaymentTermSequenceEO}
	 */
	public BCcCustomerPaymentTermSequenceEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerPaymentTermSequenceId();
	}

	/**
	 * Gets customer payment term sequence id.
	 *
	 * @return the customer payment term sequence id
	 */
	public BCcDataId getCustomerPaymentTermSequenceId() {
		return customerPaymentTermSequenceId;
	}

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * Sets market.
	 *
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * Gets year.
	 *
	 * @return the year
	 */
	public Integer getYear() {
		return year;
	}

	/**
	 * Sets year.
	 *
	 * @param aYear the year
	 */
	public void setYear(Integer aYear) {
		year = aYear;
	}

	/**
	 * Gets next customer payment term approval number.
	 *
	 * @return the next customer payment term approval number
	 */
	public Integer getNextCustomerPaymentTermApprovalNumber() {
		return nextCustomerPaymentTermApprovalNumber;
	}

	/**
	 * Sets next customer payment term approval number.
	 *
	 * @param aNextCustomerPaymentTermApprovalNumber the next customer payment term approval number
	 */
	public void setNextCustomerPaymentTermApprovalNumber(Integer aNextCustomerPaymentTermApprovalNumber) {
		nextCustomerPaymentTermApprovalNumber = aNextCustomerPaymentTermApprovalNumber;
	}
}
