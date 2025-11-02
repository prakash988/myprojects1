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
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPersonResponsiblePersonEO}
 * </p>
 * <p>
 * Description: Customer person responsible person EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 9.9.2015 13:10:58
 * @version $Rev: 147 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerPersonResponsiblePersonEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.CUSTOMER_PERSON_RESPONSIBLE_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.CUSTOMER_PERSON_RESPONSIBLE_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.CUSTOMER_PERSON_RESPONSIBLE_PERSON_ID_NULLABLE, unique = true)
	private BCcDataId customerPersonResponsiblePersonId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.CUSTOMER_PERSON_ID_NULLABLE)
	private BCcCustomerPersonEO customerPerson;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.USER_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CUSTOMER_PERSON_RESPONSIBLE_PERSON_ENTITY.USER_ID_NULLABLE)
	private BCcUserEO user;

	
	/**
	 * Constructs {@link BCcCustomerPersonResponsiblePersonEO}
	 */
	public BCcCustomerPersonResponsiblePersonEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerPersonResponsiblePersonId();
	}

	/**
	 * @return the customerPersonResponsiblePersonId
	 */
	public BCcDataId getCustomerPersonResponsiblePersonId() {
		return customerPersonResponsiblePersonId;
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
	 * @return the user
	 */
	public BCcUserEO getUser() {
		return user;
	}

	/**
	 * @return the user identifier
	 */
	public BCcDataId getUserId() {
		if (user == null) {
			return null;
		}
		else {
			return user.getUserId();
		}
	}
	
	/**
	 * @param aUser the user to set
	 */
	public void setUser(BCcUserEO aUser) {
		user = aUser;
	}

}
