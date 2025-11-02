package com.bcpraha.prj.psafs.bl.core.extsys.essor.data;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiExternalEssorCommonExportData}
 * </p>
 * <p>
 * Description: Essor common export data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.09.2019 22:33
 */
public interface BCiExternalEssorCommonExportData {

	/**
	 * @return car bonus application number
	 */
	String getCarBonusApplicationNumber();

	/**
	 * @param aCarBonusApplicationNumber aCarBonusApplicationNumber
	 */
	void setCarBonusApplicationNumber(String aCarBonusApplicationNumber);

	/**
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * @param aDealerNumber aDealerNumber
	 */
	void setDealerNumber(String aDealerNumber);

	/**
	 * @return business customer number
	 */
	String getBusinessCustomerNumber();

	/**
	 * @param aBusinessCustomerNumber aBusinessCustomerNumber
	 */
	void setBusinessCustomerNumber(String aBusinessCustomerNumber);

	/**
	 * @return customer name
	 */
	String getCustomerName();

	/**
	 * @param aCustomerName aCustomerName
	 */
	void setCustomerName(String aCustomerName);

	/**
	 * @return customer contract type name
	 */
	String getCustomerContractTypeName();

	/**
	 * @param aCustomerContractTypeName aCustomerContractTypeName
	 */
	void setCustomerContractTypeName(String aCustomerContractTypeName);

	/**
	 * @return the vin
	 */
	String getVin();

	/**
	 * @param aVin aVin
	 */
	void setVin(String aVin);

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @param aCarModelName aCarModelName
	 */
	void setCarModelName(String aCarModelName);

	/**
	 * @return financing info
	 */
	String getFinancingInfo();

	/**
	 * @param aFinancingInfo aFinancingInfo
	 */
	void setFinancingInfo(String aFinancingInfo);

	/**
	 * @return the createDate
	 */
	Date getCarBonusApplicationCreateAt();

	/**
	 * @param aCarBonusApplicationCreateAt aCarBonusApplicationCreateAt
	 */
	void setCarBonusApplicationCreateAt(Date aCarBonusApplicationCreateAt);

	/**
	 * @return the createDate
	 */
	String getCarBonusApplicationCreateBy();

	/**
	 * @param aCarBonusApplicationCreateBy aCarBonusApplicationCreateBy
	 */
	void setCarBonusApplicationCreateBy(String aCarBonusApplicationCreateBy);

	/**
	 * @return sales contract date
	 */
	Date getSalesContractDate();

	/**
	 * @param aSalesContractDate aSalesContractDate
	 */
	void setSalesContractDate(Date aSalesContractDate);

	/**
	 * @return the employeeCertificateNumber
	 */
	String getEmployeeCertificateNumber();

	/**
	 * @param aEmployeeCertificateNumber aEmployeeCertificateNumber
	 */
	void setEmployeeCertificateNumber(String aEmployeeCertificateNumber);

}
