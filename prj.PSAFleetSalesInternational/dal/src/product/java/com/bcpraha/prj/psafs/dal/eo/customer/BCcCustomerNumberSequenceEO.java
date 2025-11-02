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
 * Title: {@link BCcCustomerNumberSequenceEO}
 * </p>
 * <p>
 * Description: Customer number sequence EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 231 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerNumberSequenceEO extends BCcCommonPersistentEO implements BCiMarketDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.CUSTOMER_NUMBER_SEQUENCE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.CUSTOMER_NUMBER_SEQUENCE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.CUSTOMER_NUMBER_SEQUENCE_ID_NULLABLE, unique = true)
	private BCcDataId customerNumberSequenceId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.NEXT_CUSTOMER_NUMBER_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.NEXT_CUSTOMER_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_NUMBER_SEQUENCE_ENTITY.NEXT_CUSTOMER_NUMBER_NULLABLE)
	private Integer nextCustomerNumber;

	/**
	 * Constructs {@link BCcCustomerNumberSequenceEO}
	 */
	public BCcCustomerNumberSequenceEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerNumberSequenceId();
	}

	/**
	 * @return the customerNumberSequenceId
	 */
	public BCcDataId getCustomerNumberSequenceId() {
		return customerNumberSequenceId;
	}

	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	/**
	 * @return the nextCustomerNumber
	 */
	public Integer getNextCustomerNumber() {
		return nextCustomerNumber;
	}

	/**
	 * @param aNextCustomerNumber the nextBusinessCustomerNumber to set
	 */
	public void setNextCustomerNumber(Integer aNextCustomerNumber) {
		nextCustomerNumber = aNextCustomerNumber;
	}

}
