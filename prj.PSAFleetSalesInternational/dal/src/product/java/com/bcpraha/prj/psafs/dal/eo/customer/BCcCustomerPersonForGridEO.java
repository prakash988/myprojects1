package com.bcpraha.prj.psafs.dal.eo.customer;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerPersonForGridEO}
 * </p>
 * <p>
 * Description: Customer Person For Grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.05.2021 9:53
 */
@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerPersonForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_PERSON_ENTITY.CUSTOMER_PERSON_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.CUSTOMER_PERSON_ID_FIELD_NAME, unique = true)
	private BCcDataId customerPersonId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId customerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerEO customer;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.IS_MAIN_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isMain;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.IS_DRIVER_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private Boolean isDriver;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private Boolean active;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.SECRETARY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String secretaryName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.JOB_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String jobName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.SALUTATION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String salutationName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.FIRST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String firstName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.LAST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String lastName;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.STREET_FIELD_NAME, insertable = false, updatable = false)
	private String street;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.STREET_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String streetNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.BUSINESS_PHONE_FIELD_NAME, insertable = false, updatable = false)
	private String businessPhone;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.PRIVATE_PHONE_FIELD_NAME, insertable = false, updatable = false)
	private String privatePhone;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.MOBILE_FIELD_NAME, insertable = false, updatable = false)
	private String mobile;

	@Column(name = BCcgMetadata.V_CUSTOMER_PERSON_FOR_GRID_ENTITY.EMAIL_FIELD_NAME, insertable = false, updatable = false)
	private String email;

	/**
	 * Constructs {@link BCcCustomerPersonForGridEO}
	 */
	public BCcCustomerPersonForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerPersonId();
	}

	/**
	 * @return the customerPersonId
	 */
	public BCcDataId getCustomerPersonId() {
		return customerPersonId;
	}

	/**
	 * @return the customerSelectionId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @return main
	 */
	public Boolean getMain() {
		return isMain;
	}

	/**
	 * @return driver
	 */
	public Boolean getDriver() {
		return isDriver;
	}

	/**
	 * @return active
	 */
	public Boolean getActive() {
		return active;
	}

	/**
	 * @return secretary name
	 */
	public String getSecretaryName() {
		return secretaryName;
	}

	/**
	 * @return job name
	 */
	public String getJobName() {
		return jobName;
	}

	/**
	 * @return salutation name
	 */
	public String getSalutationName() {
		return salutationName;
	}

	/**
	 * @return first name
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @return last name
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @return street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @return street number
	 */
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * @return city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @return zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * @return business phone
	 */
	public String getBusinessPhone() {
		return businessPhone;
	}

	/**
	 * @return private phone
	 */
	public String getPrivatePhone() {
		return privatePhone;
	}

	/**
	 * @return mobile
	 */
	public String getMobile() {
		return mobile;
	}

	/**
	 * @return email
	 */
	public String getEmail() {
		return email;
	}
}
