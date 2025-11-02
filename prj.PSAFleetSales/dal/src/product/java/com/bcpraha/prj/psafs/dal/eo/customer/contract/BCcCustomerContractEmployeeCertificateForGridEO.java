package com.bcpraha.prj.psafs.dal.eo.customer.contract;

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
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractEmployeeCertificateForGridEO}
 * </p>
 * <p>
 * Description: Customer contract employee certificate for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 3.12.2015 16:03:58
 * @version $Rev: 573 $
 */

@Entity
@Table(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcCustomerContractEmployeeCertificateForGridEO extends BCcCommonEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CONTRACT_EMPLOYEE_CERTIFICATE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.CONTRACT_EMPLOYEE_CERTIFICATE_ID_FIELD_NAME, unique = true)
	private BCcDataId customerContractEmployeeCertificateId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.CONTRACT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerContractEO customerContract;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_ENTITY.CONTRACT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.CONTRACT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcDataId customerContractId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcCustomerEO customer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CUSTOMER_ENTITY.CUSTOMER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.CUSTOMER_ID_FIELD_NAME)
	private BCcDataId customerId;

	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.CERTIFICATE_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String certificateNumber;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.VALID_UNTIL_FIELD_NAME, insertable = false, updatable = false)
	private Date validUntil;

	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.EMPLOYEE_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String employeeName;

	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.STREET_FIELD_NAME, insertable = false, updatable = false)
	private String street;

	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.STREET_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String streetNumber;

	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.CITY_FIELD_NAME, insertable = false, updatable = false)
	private String city;

	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String zip;

	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.GENERATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String generatedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.GENERATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date generatedAt;

	@Column(name = BCcgMetadata.V_CONTRACT_EMPLOYEE_CERTIFICATE_FOR_GRID_ENTITY.IS_USED_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isUsed;

	/**
	 * Constructs {@link BCcCustomerContractEmployeeCertificateForGridEO}
	 */
	public BCcCustomerContractEmployeeCertificateForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCustomerContractEmployeeCertificateId();
	}

	/**
	 * @return the customerContractEmployeeCertificateId
	 */
	public BCcDataId getCustomerContractEmployeeCertificateId() {
		return customerContractEmployeeCertificateId;
	}

	/**
	 * @return the customerContract
	 */
	public BCcCustomerContractEO getCustomerContract() {
		return customerContract;
	}

	/**
	 * @return the customerContractId
	 */
	public BCcDataId getCustomerContractId() {
		return customerContractId;
	}

	/**
	 * @return the customer
	 */
	public BCcCustomerEO getCustomer() {
		return customer;
	}

	/**
	 * @return the customerId
	 */
	public BCcDataId getCustomerId() {
		return customerId;
	}

	/**
	 * @return the certificateNumber
	 */
	public String getCertificateNumber() {
		return certificateNumber;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @return the employeeName
	 */
	public String getEmployeeName() {
		return employeeName;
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
	 * @return the generatedByUserName
	 */
	public String getGeneratedByUserName() {
		return generatedByUserName;
	}

	/**
	 * @return the generatedAt
	 */
	public Date getGeneratedAt() {
		return generatedAt;
	}

	/**
	 * @return the isUsed
	 */
	public Boolean getIsUsed() {
		return isUsed;
	}

}
