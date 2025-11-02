package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCcC1stCustomerPerson}
 * </p>
 * <p>
 * Description: c1st customer person
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.10.2022 15:57
 */
public class BCcC1stCustomerPerson implements BCiC1stCustomerPerson{
	private String customerCode;
	private String salutationName;
	private String firstName;
	private String lastName;
	private String jobName;
	private String mobile;
	private String email;
	private String businessPhone;
	private String fax;
	private String street;
	private String streetNumber;
	private String city;
	private String zip;
	private String countryName;
	private Boolean isMain;
	private Date changeDate;
	private String secretaryCustomerPersonBusinessPhone;

	@Override
	public String getCustomerCode() {
		return customerCode;
	}

	/**
	 * @param aCustomerCode the customer code
	 */
	public void setCustomerCode(String aCustomerCode) {
		customerCode = aCustomerCode;
	}

	@Override
	public String getSalutationName() {
		return salutationName;
	}

	/**
	 * @param aSalutationName the salutation name
	 */
	public void setSalutationName(String aSalutationName) {
		salutationName = aSalutationName;
	}

	@Override
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @param aFirstName the first name
	 */
	public void setFirstName(String aFirstName) {
		firstName = aFirstName;
	}

	@Override
	public String getLastName() {
		return lastName;
	}

	/**
	 * @param aLastName the last name
	 */
	public void setLastName(String aLastName) {
		lastName = aLastName;
	}

	@Override
	public String getJobName() {
		return jobName;
	}

	/**
	 * @param aJobName the position
	 */
	public void setJobName(String aJobName) {
		jobName = aJobName;
	}

	@Override
	public String getMobile() {
		return mobile;
	}

	/**
	 * @param aMobile the mobile
	 */
	public void setMobile(String aMobile) {
		mobile = aMobile;
	}

	@Override
	public String getEmail() {
		return email;
	}

	/**
	 * @param aEmail the email
	 */
	public void setEmail(String aEmail) {
		email = aEmail;
	}

	@Override
	public String getBusinessPhone() {
		return businessPhone;
	}

	/**
	 * @param aBusinessPhone the business phone
	 */
	public void setBusinessPhone(String aBusinessPhone) {
		businessPhone = aBusinessPhone;
	}

	@Override
	public String getFax() {
		return fax;
	}

	/**
	 * @param aFax the fax
	 */
	public void setFax(String aFax) {
		fax = aFax;
	}

	@Override
	public String getStreet() {
		return street;
	}

	/**
	 * @param aStreet the street
	 */
	public void setStreet(String aStreet) {
		street = aStreet;
	}

	@Override
	public String getStreetNumber() {
		return streetNumber;
	}

	/**
	 * @param aStreetNumber the street number
	 */
	public void setStreetNumber(String aStreetNumber) {
		streetNumber = aStreetNumber;
	}

	@Override
	public String getCity() {
		return city;
	}

	/**
	 * @param aCity the city
	 */
	public void setCity(String aCity) {
		city = aCity;
	}

	@Override
	public String getZip() {
		return zip;
	}

	/**
	 * @param aZip the zip
	 */
	public void setZip(String aZip) {
		zip = aZip;
	}

	@Override
	public String getCountryName() {
		return countryName;
	}

	/**
	 * @param aCountryName the country name
	 */
	public void setCountryName(String aCountryName) {
		countryName = aCountryName;
	}

	@Override
	public Boolean getIsMain() {
		return isMain;
	}

	/**
	 * @param aIsMain the is main
	 */
	public void setIsMain(Boolean aIsMain) {
		isMain = aIsMain;
	}

	@Override
	public Date getChangeDate() {
		return changeDate;
	}

	/**
	 * @param aChangeDate the changed date
	 */
	public void setChangeDate(Date aChangeDate) {
		changeDate = aChangeDate;
	}

	@Override
	public String getSecretaryCustomerPersonBusinessPhone() {
		return secretaryCustomerPersonBusinessPhone;
	}

	/**
	 * @param aSecretaryCustomerPersonBusinessPhone the assistant phone
	 */
	public void setSecretaryCustomerPersonBusinessPhone(String aSecretaryCustomerPersonBusinessPhone) {
		secretaryCustomerPersonBusinessPhone = aSecretaryCustomerPersonBusinessPhone;
	}
}
