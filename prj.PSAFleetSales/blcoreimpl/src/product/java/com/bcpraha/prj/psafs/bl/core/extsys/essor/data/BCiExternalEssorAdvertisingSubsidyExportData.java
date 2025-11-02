package com.bcpraha.prj.psafs.bl.core.extsys.essor.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractAdvertisingSubsidyType;

/**
 * <p>
 * Title: {@link BCiExternalEssorAdvertisingSubsidyExportData}
 * </p>
 * <p>
 * Description: essor advertising subsidy export data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.09.2019 15:57
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = false)
public interface BCiExternalEssorAdvertisingSubsidyExportData extends BCiExternalEssorCommonExportData {

	/**
	 * @return car bonus application number
	 */
	@CSVColumnMapping(names = "Antragsnummer", ord = 1)
	String getCarBonusApplicationNumber();

	/**
	 * @return dealer number
	 */
	@CSVColumnMapping(names = "Händlernummer", ord = 2)
	String getDealerNumber();

	/**
	 * @return business customer number
	 */
	@CSVColumnMapping(names = "BK-Nummer", ord = 3)
	String getBusinessCustomerNumber();

	/**
	 * @return customer name
	 */
	@CSVColumnMapping(names = "Name/Firma", ord = 4)
	String getCustomerName();

	/**
	 * @return customer contract type name
	 */
	@CSVColumnMapping(names = "Vereinbarungstyp", ord = 5)
	String getCustomerContractTypeName();

	/**
	 * @return the vin
	 */
	@CSVColumnMapping(names = "Fahrgestellnummer", ord = 6)
	String getVin();

	/**
	 * @return car model name
	 */
	@CSVColumnMapping(names = "Modellreihe", ord = 7)
	String getCarModelName();

	/**
	 * @return advertising subsidy percentage
	 */
	@CSVColumnMapping(names = "WKZ in %", ord = 8)
	BigDecimal getAdvertisingSubsidyPercentage();

	/**
	 * @return advertising subsidy
	 */
	@CSVColumnMapping(names = "VKP in EUR", ord = 9)
	BigDecimal getAdvertisingSubsidy();

	/**
	 * @return advertising subidy type - it is not part of csv
	 */
	BCnCustomerContractAdvertisingSubsidyType getAdvertisingSubsidyType();

	/**
	 * @return contract type status
	 */
	@CSVColumnMapping(names = "Nachbuchung", ord = 10)
	Boolean getAlreadyPaid();

	/**
	 * @return financing info
	 */
	@CSVColumnMapping(names = "Finanzierung/Leasing", ord = 11)
	String getFinancingInfo();

	/**
	 * @return the createDate
	 */
	@CSVColumnMapping(names = "Erfasst am", ord = 12, metadata = "dd.MM.yyyy")
	Date getCarBonusApplicationCreateAt();

	/**
	 * @return the createDate
	 */
	@CSVColumnMapping(names = "Erfasst durch", ord = 13)
	String getCarBonusApplicationCreateBy();

	/**
	 * @return sales contract date
	 */
	@CSVColumnMapping(names = "Kaufvertragsdatum", ord = 14, metadata = "dd.MM.yyyy")
	Date getSalesContractDate();

	/**
	 * @return the employeeCertificateNumber
	 */
	@CSVColumnMapping(names = "Berechtigungsschein-Nr.", ord = 15)
	String getEmployeeCertificateNumber();

}
