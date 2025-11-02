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
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPersonInterestEO}
 * </p>
 * <p>
 * Description: Customer person interest EO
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
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerPersonInterestEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.CUSTOMER_PERSON_INTEREST_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.CUSTOMER_PERSON_INTEREST_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.CUSTOMER_PERSON_INTEREST_ID_NULLABLE, unique = true)
	private BCcDataId customerPersonInterestId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	private BCcCustomerPersonEO customerPerson;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_INTEREST_ENTITY.CUSTOMER_INTEREST_ID_NULLABLE)
	private BCcCustomerInterestEO customerInterest;

	
	/**
	 * Constructs {@link BCcCustomerPersonInterestEO}
	 */
	public BCcCustomerPersonInterestEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerPersonInterestId();
	}

	/**
	 * @return the customerPersonInterestId
	 */
	public BCcDataId getCustomerPersonInterestId() {
		return customerPersonInterestId;
	}

	
	/**
	 * @return the customerPerson
	 */
	public BCcCustomerPersonEO getCustomerPerson() {
		return customerPerson;
	}
	
	/**
	 * @param aCustomerPerson the customerPerson to set
	 */
	public void setCustomerPerson(BCcCustomerPersonEO aCustomerPerson) {
		customerPerson = aCustomerPerson;
	}

	
	/**
	 * @return the customerInterest
	 */
	public BCcCustomerInterestEO getCustomerInterest() {
		return customerInterest;
	}

	/**
	 * @return the identifier of the customer interest
	 */
	public BCcDataId getCustomerInterestId() {
		if (customerInterest == null) {
			return null;
		}
		else {
			return customerInterest.getCustomerInterestId();
		}
	}
	
	/**
	 * @param aCustomerInterest the customerInterest to set
	 */
	public void setCustomerInterest(BCcCustomerInterestEO aCustomerInterest) {
		customerInterest = aCustomerInterest;
	}


}
