package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * <p>
 * Title: {@link BCcC1stCustomer}
 * </p>
 * <p>
 * Description: c1st customer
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
public class BCcC1stCustomer implements BCiC1stCustomer {

	private String customerCode;
	private String customerLegalName;
	private String customerNationalIdent;
	private String peugeotRrdiNumber;
	private String citroenRrdiNumber;
	private String dsRrdiNumber;
	private String opelRrdiNumber;
	private String vauxhallRrdiNumber;
	private String customerType;
	private String customerCategoryName;
	private String masterCustomerLegalName;
	private Boolean isLeaser;
	private String marketName;
	private String street;
	private String streetNumber;
	private String customerAddress2;
	private String zip;
	private String city;
	private String phone;
	private String fax;
	private String customerBranchName;
	private String customerClassificationName;
	private String customerBusinessTypeName;
	private Date createdAt;
	private Integer peugeotProtocolRemainingDays;
	private Integer citroenProtocolRemainingDays;
	private Integer dsProtocolRemainingDays;
	private Integer opelProtocolRemainingDays;
	private Integer vauxhallProtocolRemainingDays;
	private String customerActivityCode;
	private Integer employeeCount;
	private BigDecimal nationalTurnover;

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
	public String getCustomerLegalName() {
		return customerLegalName;
	}

	/**
	 * @param aCustomerLegalName the customer name
	 */
	public void setCustomerLegalName(String aCustomerLegalName) {
		customerLegalName = aCustomerLegalName;
	}

	@Override
	public String getCustomerNationalIdent() {
		return customerNationalIdent;
	}

	/**
	 * @param aCustomerNationalIdent the customer national ident
	 */
	public void setCustomerNationalIdent(String aCustomerNationalIdent) {
		customerNationalIdent = aCustomerNationalIdent;
	}

	@Override
	public String getPeugeotRrdiNumber() {
		return peugeotRrdiNumber;
	}

	/**
	 * @param aPeugeotRrdiNumber Peugeot Rrdi number
	 */
	public void setPeugeotRrdiNumber(String aPeugeotRrdiNumber) {
		peugeotRrdiNumber = aPeugeotRrdiNumber;
	}

	@Override
	public String getCitroenRrdiNumber() {
		return citroenRrdiNumber;
	}

	/**
	 * @param aCitroenRrdiNumber Citroen Rrdi number
	 */
	public void setCitroenRrdiNumber(String aCitroenRrdiNumber) {
		citroenRrdiNumber = aCitroenRrdiNumber;
	}

	@Override
	public String getDsRrdiNumber() {
		return dsRrdiNumber;
	}

	/**
	 * @param aDsRrdiNumber DS Rrdi number
	 */
	public void setDsRrdiNumber(String aDsRrdiNumber) {
		dsRrdiNumber = aDsRrdiNumber;
	}

	public String getOpelRrdiNumber() {
		return opelRrdiNumber;
	}

	/**
	 * @param aOpelRrdiNumber Opel Rrdi number
	 */
	public void setOpelRrdiNumber(String aOpelRrdiNumber) {
		opelRrdiNumber = aOpelRrdiNumber;
	}

	@Override
	public String getVauxhallRrdiNumber() {
		return vauxhallRrdiNumber;
	}

	/**
	 * @param aVauxhallRrdiNumber Vauxhall Rrdi number
	 */
	public void setVauxhallRrdiNumber(String aVauxhallRrdiNumber) {
		vauxhallRrdiNumber = aVauxhallRrdiNumber;
	}

	@Override
	public String getCustomerType() {
		return customerType;
	}

	/**
	 * @param aCustomerType customer type
	 */
	public void setCustomerType(String aCustomerType) {
		customerType = aCustomerType;
	}

	@Override
	public String getCustomerCategoryName() {
		return customerCategoryName;
	}

	/**
	 * @param aCustomerCategoryName customer category
	 */
	public void setCustomerCategoryName(String aCustomerCategoryName) {
		customerCategoryName = aCustomerCategoryName;
	}

	@Override
	public String getMasterCustomerLegalName() {
		return masterCustomerLegalName;
	}

	/**
	 * @param aMasterCustomerLegalName master customer
	 */
	public void setMasterCustomerLegalName(String aMasterCustomerLegalName) {
		masterCustomerLegalName = aMasterCustomerLegalName;
	}

	@Override
	public Boolean getIsLeaser() {
		return isLeaser;
	}

	/**
	 * @param aIsLeaser the leaser
	 */
	public void setIsLeaser(Boolean aIsLeaser) {
		isLeaser = aIsLeaser;
	}

	@Override
	public String getMarketName() {
		return marketName;
	}

	/**
	 * @param aMarketName the market name
	 */
	public void setMarketName(String aMarketName) {
		marketName = aMarketName;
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
	public String getCustomerAddress2() {
		return customerAddress2;
	}

	/**
	 * @param aCustomerAddress2 the customer address 2
	 */
	public void setCustomerAddress2(String aCustomerAddress2) {
		customerAddress2 = aCustomerAddress2;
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
	public String getPhone() {
		return phone;
	}

	/**
	 * @param aPhone the phone
	 */
	public void setPhone(String aPhone) {
		phone = aPhone;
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
	public String getCustomerBranchName() {
		return customerBranchName;
	}

	/**
	 * @param aCustomerBranchName the customer branch name
	 */
	public void setCustomerBranchName(String aCustomerBranchName) {
		customerBranchName = aCustomerBranchName;
	}

	@Override
	public String getCustomerClassificationName() {
		return customerClassificationName;
	}

	/**
	 * @param aCustomerClassificationName the customer classification name
	 */
	public void setCustomerClassificationName(String aCustomerClassificationName) {
		customerClassificationName = aCustomerClassificationName;
	}

	@Override
	public String getCustomerBusinessTypeName() {
		return customerBusinessTypeName;
	}

	/**
	 * @param aCustomerBusinessTypeName the customer business type name
	 */
	public void setCustomerBusinessTypeName(String aCustomerBusinessTypeName) {
		customerBusinessTypeName = aCustomerBusinessTypeName;
	}

	@Override
	public Date getCreatedAt() {
		return createdAt;
	}

	/**
	 * @param aCreatedAt the created at
	 */
	public void setCreatedAt(Date aCreatedAt) {
		createdAt = aCreatedAt;
	}

	@Override
	public Integer getPeugeotProtocolRemainingDays() {
		return peugeotProtocolRemainingDays;
	}

	/**
	 * @param aPeugeotProtocolRemainingDays the Peugeot protocol remaining days
	 */
	public void setPeugeotProtocolRemainingDays(Integer aPeugeotProtocolRemainingDays) {
		peugeotProtocolRemainingDays = aPeugeotProtocolRemainingDays;
	}

	@Override
	public Integer getCitroenProtocolRemainingDays() {
		return citroenProtocolRemainingDays;
	}

	/**
	 * @param aCitroenProtocolRemainingDays the Citroen protocol remaining days
	 */
	public void setCitroenProtocolRemainingDays(Integer aCitroenProtocolRemainingDays) {
		citroenProtocolRemainingDays = aCitroenProtocolRemainingDays;
	}

	@Override
	public Integer getDsProtocolRemainingDays() {
		return dsProtocolRemainingDays;
	}

	/**
	 * @param aDsProtocolRemainingDays the DS protocol remaining days
	 */
	public void setDsProtocolRemainingDays(Integer aDsProtocolRemainingDays) {
		dsProtocolRemainingDays = aDsProtocolRemainingDays;
	}

	@Override
	public Integer getOpelProtocolRemainingDays() {
		return opelProtocolRemainingDays;
	}

	/**
	 * @param aOpelProtocolRemainingDays the Opel protocol remaining days
	 */
	public void setOpelProtocolRemainingDays(Integer aOpelProtocolRemainingDays) {
		opelProtocolRemainingDays = aOpelProtocolRemainingDays;
	}

	public Integer getVauxhallProtocolRemainingDays() {
		return vauxhallProtocolRemainingDays;
	}

	/**
	 * @param aVauxhallProtocolRemainingDays the Vauxhall protocol remaining days
	 */
	public void setVauxhallProtocolRemainingDays(Integer aVauxhallProtocolRemainingDays) {
		vauxhallProtocolRemainingDays = aVauxhallProtocolRemainingDays;
	}

	@Override
	public String getCustomerActivityCode() {
		return customerActivityCode;
	}

	/**
	 * @param aCustomerActivityCode the activity code
	 */
	public void setCustomerActivityCode(String aCustomerActivityCode) {
		customerActivityCode = aCustomerActivityCode;
	}

	@Override
	public Integer getEmployeeCount() {
		return employeeCount;
	}

	/**
	 * @param aEmployeeCount the employee count
	 */
	public void setEmployeeCount(Integer aEmployeeCount) {
		employeeCount = aEmployeeCount;
	}

	@Override
	public BigDecimal getNationalTurnover() {
		return nationalTurnover;
	}

	/**
	 * @param aNationalTurnover the turnover
	 */
	public void setNationalTurnover(BigDecimal aNationalTurnover) {
		nationalTurnover = aNationalTurnover;
	}
}
