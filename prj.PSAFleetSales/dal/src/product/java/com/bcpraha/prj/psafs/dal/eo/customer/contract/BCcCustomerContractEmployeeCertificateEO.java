package com.bcpraha.prj.psafs.dal.eo.customer.contract;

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
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCustomerContractEmployeeCertificateEO}
 * </p>
 * <p>
 * Description: Customer contract employee certificate EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 26.11.2015 12:54:58
 * @version $Rev: 231 $
 */

@Entity
@Table(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.SEQUENCE_NAME)
})
public class BCcCustomerContractEmployeeCertificateEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CONTRACT_EMPLOYEE_CERTIFICATE_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CONTRACT_EMPLOYEE_CERTIFICATE_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CONTRACT_EMPLOYEE_CERTIFICATE_ID_NULLABLE, unique = true)
	private BCcDataId customerContractEmployeeCertificateId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CONTRACT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CONTRACT_ID_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CONTRACT_ID_NULLABLE)
	private BCcCustomerContractEO customerContract;

	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CERTIFICATE_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CERTIFICATE_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CERTIFICATE_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CERTIFICATE_NUMBER_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CERTIFICATE_NUMBER_LENGTH)
	private String certificateNumber;

	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.VALID_UNTIL_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.VALID_UNTIL_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.VALID_UNTIL_NULLABLE)
	private Date validUntil;
	
	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.FIRST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.FIRST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.FIRST_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.FIRST_NAME_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.FIRST_NAME_LENGTH)
	private String firstName;

	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.LAST_NAME_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.LAST_NAME_LENGTH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.LAST_NAME_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.LAST_NAME_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.LAST_NAME_LENGTH)
	private String lastName;

	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_LENGTH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_LENGTH)
	private String street;

	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_NUMBER_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_NUMBER_LENGTH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_NUMBER_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.STREET_NUMBER_LENGTH)
	private String streetNumber;

	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CITY_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CITY_LENGTH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CITY_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CITY_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.CITY_LENGTH)
	private String city;

	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.ZIP_NULLABLE)
	@Size(max = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.ZIP_LENGTH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.ZIP_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.ZIP_NULLABLE, length = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.ZIP_LENGTH)
	private String zip;
	
	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.GENERATED_BY_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.GENERATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.GENERATED_BY_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.GENERATED_BY_NULLABLE)
	private BCcUserEO generatedBy;

	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.GENERATED_BY_NULLABLE)
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.GENERATED_AT_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.GENERATED_AT_NULLABLE)
	private Date generatedAt;

	@Nullable(BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.IS_USED_NULLABLE)
	@Column(name = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.IS_USED_FIELD_NAME, nullable = BCcgMetadata.DCU_CONTRACT_EMPLOYEE_CERTIFICATE_ENTITY.IS_USED_NULLABLE)
	private boolean isUsed;
	
	/**
	 * Constructs {@link BCcCustomerContractEmployeeCertificateEO}
	 */
	public BCcCustomerContractEmployeeCertificateEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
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
	 * @param aCustomerContract the customerContract to set
	 */
	public void setCustomerContract(BCcCustomerContractEO aCustomerContract) {
		customerContract = aCustomerContract;
	}

	/**
	 * @return the certificateNumber
	 */
	public String getCertificateNumber() {
		return certificateNumber;
	}

	/**
	 * @param aCertificateNumber the certificateNumber to set
	 */
	public void setCertificateNumber(String aCertificateNumber) {
		certificateNumber = aCertificateNumber;
	}

	/**
	 * @return the validUntil
	 */
	public Date getValidUntil() {
		return validUntil;
	}

	/**
	 * @param aValidUntil the validUntil to set
	 */
	public void setValidUntil(Date aValidUntil) {
		validUntil = aValidUntil;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param aFirstName the firstName to set
	 */
	public void setFirstName(String aFirstName) {
		firstName = aFirstName;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param aLastName the lastName to set
	 */
	public void setLastName(String aLastName) {
		lastName = aLastName;
	}

	/**
	 * @return the street
	 */
	public String getStreet() {
		return street;
	}

	/**
	 * @param aStreet the street to set
	 */
	public void setStreet(String aStreet) {
		street = aStreet;
	}

	/**
	 * @return the streetNumber
	 */
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * @param aStreetNumber the streetNumber to set
	 */
	public void setStreetNumber(String aStreetNumber) {
		streetNumber = aStreetNumber;
	}

	/**
	 * @return the city
	 */
	public String getCity() {
		return city;
	}

	/**
	 * @param aCity the city to set
	 */
	public void setCity(String aCity) {
		city = aCity;
	}

	/**
	 * @return the zip
	 */
	public String getZip() {
		return zip;
	}

	/**
	 * @param aZip the zip to set
	 */
	public void setZip(String aZip) {
		zip = aZip;
	}

	/**
	 * @return the generatedBy
	 */
	public BCcUserEO getGeneratedBy() {
		return generatedBy;
	}

	/**
	 * @param aGeneratedBy the generatedBy to set
	 */
	public void setGeneratedBy(BCcUserEO aGeneratedBy) {
		generatedBy = aGeneratedBy;
	}

	/**
	 * @return the generatedAt
	 */
	public Date getGeneratedAt() {
		return generatedAt;
	}

	/**
	 * @param aGeneratedAt the generatedAt to set
	 */
	public void setGeneratedAt(Date aGeneratedAt) {
		generatedAt = aGeneratedAt;
	}

	/**
	 * @return the isUsed
	 */
	public boolean isUsed() {
		return isUsed;
	}

	/**
	 * @param aIsUsed the isUsed to set
	 */
	public void setUsed(boolean aIsUsed) {
		isUsed = aIsUsed;
	}

}
