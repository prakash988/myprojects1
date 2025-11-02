package com.bcpraha.prj.psafs.dal.eo.customer;

import java.util.Date;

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
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.system.BCcUserRoleEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerUserForGridEO}
 * </p>
 * <p>
 * Description: Customer user for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 4.12.2015 15:30:58
 * @version $Rev: 1521 $
 */

@Entity
@Table(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerUserForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_USER_ENTITY.CUSTOMER_USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.CUSTOMER_USER_ID_FIELD_NAME, unique = true)
	private BCcDataId customerUserId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.USER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId userId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId customerId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerEO customer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_MANDANT_ENTITY.MANDANT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId mandantId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.BUSINESS_CUSTOMER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String businessCustomerNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.CUSTOMER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String customerName;
	
	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.SALUTATION_FIELD_NAME, insertable = false, updatable = false)
	private String salutation;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.FIRST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String firstName;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.LAST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String lastName;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.JOB_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String jobName;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.STREET_FIELD_NAME, insertable = false, updatable = false)
	private String street;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.STREET_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String streetNumber;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.BUSINESS_PHONE_FIELD_NAME, insertable = false, updatable = false)
	private String businessPhone;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.FAX_FIELD_NAME, insertable = false, updatable = false)
	private String fax;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.EMAIL_FIELD_NAME, insertable = false, updatable = false)
	private String email;

	@Type(type = BCcUserRoleEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.USER_ROLE_CODE_FIELD_NAME, insertable = false, updatable = false)
	private BCnUserRole userRole;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String createByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date createdAt;

	@Column(name = BCcgMetadata.V_CUSTOMER_USER_FOR_GRID_ENTITY.ACTIVE_FIELD_NAME, insertable = false, updatable = false)
	private boolean active;

	/**
	 * Constructs {@link BCcCustomerUserForGridEO}
	 */
	public BCcCustomerUserForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getCustomerUserId();
	}

	/**
	 * @return the customerUserId
	 */
	public BCcDataId getCustomerUserId() {
		return customerUserId;
	}

	/**
	 * @return the userId
	 */
	public BCcDataId getUserId() {
		return userId;
	}

	/**
	 * @return the customerId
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
	 * @return the mandantId
	 */
	@Override
	public BCcDataId getMandantId() {
		return mandantId;
	}

	/**
	 * @return the mandant
	 */
	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	/**
	 * @return the businessCustomerNumber
	 */
	public String getBusinessCustomerNumber() {
		return businessCustomerNumber;
	}

	/**
	 * @return the customerName
	 */
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @return the salutation
	 */
	public String getSalutation() {
		return salutation;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @return the jobName
	 */
	public String getJobName() {
		return jobName;
	}

	/**
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @return the streetNumber
	 */
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * @return the businessPhone
	 */
	public String getBusinessPhone() {
		return businessPhone;
	}

	/**
	 * @return the fax
	 */
	public String getFax() {
		return fax;
	}

	/**
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * @return the userRole
	 */
	public BCnUserRole getUserRole() {
		return userRole;
	}

	/**
	 * @return the createByUserName
	 */
	public String getCreateByUserName() {
		return createByUserName;
	}

	/**
	 * @return the createdAt
	 */
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @return the active
	 */
	public boolean isActive() {
		return active;
	}

}
