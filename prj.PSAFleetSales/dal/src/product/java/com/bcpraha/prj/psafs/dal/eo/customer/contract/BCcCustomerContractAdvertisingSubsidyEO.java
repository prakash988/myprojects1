package com.bcpraha.prj.psafs.dal.eo.customer.contract;

import java.math.BigDecimal;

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
 * Title: {@link BCcCustomerContractAdvertisingSubsidyEO}
 * </p>
 * <p>
 * Description: Customer contract advertising subsidy EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 12.10.2015 13:17:58
 * @version $Rev: 231 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractAdvertisingSubsidyEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_ADVERTISING_SUBSIDY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_ADVERTISING_SUBSIDY_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_ADVERTISING_SUBSIDY_ID_NULLABLE, unique = true)
	private BCcDataId customerContractAdvertisingSubsidyId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.CONTRACT_ID_NULLABLE)
	private BCcCustomerContractEO customerContract;

	@Nullable(BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.APPLICATION_FROM_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.APPLICATION_FROM_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.APPLICATION_FROM_NULLABLE)
	private Integer applicationFrom;

	@Nullable(BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.APPLICATION_TO_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.APPLICATION_TO_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.APPLICATION_TO_NULLABLE)
	private Integer applicationTo;

	@Nullable(BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.ADVERTISING_SUBSIDY_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_ADVERTISING_SUBSIDY_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	private BigDecimal advertisingSubsidy;

	/**
	 * Constructs {@link BCcCustomerContractAdvertisingSubsidyEO}
	 */
	public BCcCustomerContractAdvertisingSubsidyEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerContractAdvertisingSubsidyId();
	}

	/**
	 * @return the customerContractAdvertisingSubsidyId
	 */
	public BCcDataId getCustomerContractAdvertisingSubsidyId() {
		return customerContractAdvertisingSubsidyId;
	}

	/**
	 * @return the customerContract
	 */
	public BCcCustomerContractEO getCustomerContract() {
		return customerContract;
	}

	/**
	 * @param aCustomerContract the customerContract to set
	 */
	public void setCustomerContract(BCcCustomerContractEO aCustomerContract) {
		customerContract = aCustomerContract;
	}

	/**
	 * @return the applicationFrom
	 */
	public Integer getApplicationFrom() {
		return applicationFrom;
	}

	/**
	 * @param aApplicationFrom the applicationFrom to set
	 */
	public void setApplicationFrom(Integer aApplicationFrom) {
		applicationFrom = aApplicationFrom;
	}

	/**
	 * @return the applicationTo
	 */
	public Integer getApplicationTo() {
		return applicationTo;
	}

	/**
	 * @param aApplicationTo the applicationTo to set
	 */
	public void setApplicationTo(Integer aApplicationTo) {
		applicationTo = aApplicationTo;
	}

	/**
	 * @return the advertisingSubsidy
	 */
	public BigDecimal getAdvertisingSubsidy() {
		return advertisingSubsidy;
	}

	/**
	 * @param aAdvertisingSubsidy the advertisingSubsidy to set
	 */
	public void setAdvertisingSubsidy(BigDecimal aAdvertisingSubsidy) {
		advertisingSubsidy = aAdvertisingSubsidy;
	}

}
