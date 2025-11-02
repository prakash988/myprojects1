package com.bcpraha.prj.psafs.bl.core.extsys.essor.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;

/**
 * <p>
 * Title: {@link BCcExternalEssorAdvertisingSubsidyExportData}
 * </p>
 * <p>
 * Description: External essor special bonus export data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.09.2019 10:33
 */
public class BCcExternalEssorAdvertisingSubsidyExportData implements BCiExternalEssorAdvertisingSubsidyExportData {

	private String carBonusApplicationNumber;
	private String dealerNumber;
	private String businessCustomerNumber;
	private String customerName;
	private String customerContractTypeName;
	private String vin;
	private String carModelName;
	private BigDecimal advertisingSubsidyPercentage;
	private BigDecimal advertisingSubsidy;
	private BCnCustomerContractAdvertisingSubsidyType advertisingSubsidyType;
	private Boolean alreadyPaid;
	private String financingInfo;
	private Date carBonusApplicationCreateAt;
	private String carBonusApplicationCreateBy;
	private Date salesContractDate;
	private String employeeCertificateNumber;

	/**
	 * @return the carBonusApplicationNumber
	 */
	@Override
	public String getCarBonusApplicationNumber() {
		return carBonusApplicationNumber;
	}

	/**
	 * @param aCarBonusApplicationNumber the carBonusApplicationNumber
	 */
	@Override
	public void setCarBonusApplicationNumber(String aCarBonusApplicationNumber) {
		carBonusApplicationNumber = aCarBonusApplicationNumber;
	}

	/**
	 * @return the dealerNumber
	 */
	@Override
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @param aDealerNumber the dealerNumber
	 */
	@Override
	public void setDealerNumber(String aDealerNumber) {
		dealerNumber = aDealerNumber;
	}

	/**
	 * @return the businessCustomerNumber
	 */
	@Override
	public String getBusinessCustomerNumber() {
		return businessCustomerNumber;
	}

	/**
	 * @param aBusinessCustomerNumber the businessCustomerNumber
	 */
	@Override
	public void setBusinessCustomerNumber(String aBusinessCustomerNumber) {
		businessCustomerNumber = aBusinessCustomerNumber;
	}

	/**
	 * @return the customerName
	 */
	@Override
	public String getCustomerName() {
		return customerName;
	}

	/**
	 * @param aCustomerName the customerName
	 */
	@Override
	public void setCustomerName(String aCustomerName) {
		customerName = aCustomerName;
	}

	/**
	 * @return the customerContractTypeName
	 */
	@Override
	public String getCustomerContractTypeName() {
		return customerContractTypeName;
	}

	/**
	 * @param aCustomerContractTypeName the customerContractTypeName
	 */
	@Override
	public void setCustomerContractTypeName(String aCustomerContractTypeName) {
		customerContractTypeName = aCustomerContractTypeName;
	}

	/**
	 * @return the vin
	 */
	@Override
	public String getVin() {
		return vin;
	}

	/**
	 * @param aVin the vin
	 */
	@Override
	public void setVin(String aVin) {
		vin = aVin;
	}

	/**
	 * @return the carModelName
	 */
	@Override
	public String getCarModelName() {
		return carModelName;
	}

	/**
	 * @param aCarModelName the carModelName
	 */
	@Override
	public void setCarModelName(String aCarModelName) {
		carModelName = aCarModelName;
	}

	/**
	 * @return the advertisingSubsidyPercentage
	 */
	@Override
	public BigDecimal getAdvertisingSubsidyPercentage() {
		return advertisingSubsidyPercentage;
	}

	/**
	 * @param aAdvertisingSubsidyPercentage the advertisingSubsidyPercentage
	 */
	public void setAdvertisingSubsidyPercentage(BigDecimal aAdvertisingSubsidyPercentage) {
		advertisingSubsidyPercentage = aAdvertisingSubsidyPercentage;
	}

	/**
	 * @return the advertisingSubsidy
	 */
	@Override
	public BigDecimal getAdvertisingSubsidy() {
		return advertisingSubsidy;
	}

	/**
	 * @param aAdvertisingSubsidy the advertisingSubsidy
	 */
	public void setAdvertisingSubsidy(BigDecimal aAdvertisingSubsidy) {
		advertisingSubsidy = aAdvertisingSubsidy;
	}

	/**
	 * @return the advertisingSubsidyType
	 */
	@Override
	public BCnCustomerContractAdvertisingSubsidyType getAdvertisingSubsidyType() {
		return advertisingSubsidyType;
	}

	/**
	 * @param aAdvertisingSubsidyType the advertisingSubsidyType
	 */
	public void setAdvertisingSubsidyType(BCnCustomerContractAdvertisingSubsidyType aAdvertisingSubsidyType) {
		advertisingSubsidyType = aAdvertisingSubsidyType;
	}

	/**
	 * @return the alreadyPaid
	 */
	@Override
	public Boolean getAlreadyPaid() {
		return alreadyPaid;
	}

	/**
	 * @param aAlreadyPaid the alreadyPaid
	 */

	public void setAlreadyPaid(Boolean aAlreadyPaid) {
		alreadyPaid = aAlreadyPaid;
	}

	/**
	 * @return the financingInfo
	 */
	@Override
	public String getFinancingInfo() {
		return financingInfo;
	}

	/**
	 * @param aFinancingInfo the financingInfo
	 */
	@Override
	public void setFinancingInfo(String aFinancingInfo) {
		financingInfo = aFinancingInfo;
	}

	/**
	 * @return the carBonusApplicationCreateAt
	 */
	@Override
	public Date getCarBonusApplicationCreateAt() {
		return carBonusApplicationCreateAt;
	}

	/**
	 * @param aCarBonusApplicationCreateAt the carBonusApplicationCreateAt
	 */
	@Override
	public void setCarBonusApplicationCreateAt(Date aCarBonusApplicationCreateAt) {
		carBonusApplicationCreateAt = aCarBonusApplicationCreateAt;
	}

	/**
	 * @return the carBonusApplicationCreateBy
	 */
	@Override
	public String getCarBonusApplicationCreateBy() {
		return carBonusApplicationCreateBy;
	}

	/**
	 * @param aCarBonusApplicationCreateBy the carBonusApplicationCreateBy
	 */
	@Override
	public void setCarBonusApplicationCreateBy(String aCarBonusApplicationCreateBy) {
		carBonusApplicationCreateBy = aCarBonusApplicationCreateBy;
	}

	/**
	 * @return the salesContractDate
	 */
	@Override
	public Date getSalesContractDate() {
		return salesContractDate;
	}

	/**
	 * @param aSalesContractDate the salesContractDate
	 */
	@Override
	public void setSalesContractDate(Date aSalesContractDate) {
		salesContractDate = aSalesContractDate;
	}

	/**
	 * @return the employeeCertificateNumber
	 */
	@Override
	public String getEmployeeCertificateNumber() {
		return employeeCertificateNumber;
	}

	/**
	 * @param aEmployeeCertificateNumber the employeeCertificateNumber
	 */
	@Override
	public void setEmployeeCertificateNumber(String aEmployeeCertificateNumber) {
		employeeCertificateNumber = aEmployeeCertificateNumber;
	}
}
