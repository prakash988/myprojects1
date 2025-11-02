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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerDealerAccessEO}
 * </p>
 * <p>
 * Description: Customer dealer access EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev: 269 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerDealerAccessEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.CUSTOMER_DEALER_ACCESS_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.CUSTOMER_DEALER_ACCESS_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.CUSTOMER_DEALER_ACCESS_ID_NULLABLE, unique = true)
	private BCcDataId customerDealerAccessId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.CUSTOMER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.CUSTOMER_ID_NULLABLE)
	private BCcCustomerEO customer;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_DEALER_ACCESS_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;
	
	
	/**
	 * Constructs {@link BCcCustomerDealerAccessEO}
	 */
	public BCcCustomerDealerAccessEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerDealerAccessId();
	}

	/**
	 * @return the customerDealerAccessId
	 */
	public BCcDataId getCustomerDealerAccessId() {
		return customerDealerAccessId;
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
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}

	/**
	 * @param aDealer the dealer to set
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}



}
