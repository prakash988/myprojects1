package com.bcpraha.prj.psafs.bl.core.extsys.c1st.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiC1stCustomer}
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
@CSVContainer(autoCaptureHeader = true)
public interface BCiC1stCustomer {

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "AccountID", ord = 1)
	String getCustomerCode();

	/**
	 * Gets customer name.
	 *
	 * @return the customer name
	 */
	@CSVColumnMapping(names = "Legal_name", ord = 2)
	String getCustomerLegalName();

	/**
	 * Gets customer national ident.
	 *
	 * @return the customer national ident
	 */
	@CSVColumnMapping(names = "National_ID", ord = 3)
	String getCustomerNationalIdent();

	/**
	 * Gets Peugeot Rrdi number.
	 *
	 * @return Peugeot Rrdi number
	 */
	@CSVColumnMapping(names = "AP_ARCAD", ord = 4)
	String getPeugeotRrdiNumber();

	/**
	 * Gets Citroen Rrdi number.
	 *
	 * @return Citroen Rrdi number
	 */
	@CSVColumnMapping(names = "AC_ARCAD", ord = 5)
	String getCitroenRrdiNumber();

	/**
	 * Gets DS Rrdi number.
	 *
	 * @return DS Rrdi number
	 */
	@CSVColumnMapping(names = "DS_ARCAD", ord = 6)
	String getDsRrdiNumber();

	/**
	 * Gets Opel Rrdi number.
	 *
	 * @return Opel Rrdi number
	 */
	@CSVColumnMapping(names = "OV_ARCAD", ord = 7)
	String getOpelRrdiNumber();

	/**
	 * Gets Vauxhall Rrdi number.
	 *
	 * @return Vauxhall Rrdi number
	 */
	@CSVColumnMapping(names = "VX_ARCAD", ord = 8)
	String getVauxhallRrdiNumber();

	/**
	 * Gets customer type.
	 *
	 * @return customer type
	 */
	@CSVColumnMapping(names = "Client_type", ord = 9)
	String getCustomerType();

	/**
	 * Gets customer category.
	 *
	 * @return customer category
	 */
	@CSVColumnMapping(names = "Client_perimeter", ord = 10)
	String getCustomerCategoryName();

	/**
	 * Gets master customer.
	 *
	 * @return the master customer
	 */
	@CSVColumnMapping(names = "ParentAccount", ord = 11)
	String getMasterCustomerLegalName();

	/**
	 * Gets is leaser.
	 *
	 * @return is leaser
	 */
	@CSVColumnMapping(names = "Leaser", ord = 12)
	Boolean getIsLeaser();

	/**
	 * Gets market name.
	 *
	 * @return the market name
	 */
	@CSVColumnMapping(names = "Country", ord = 13)
	String getMarketName();

	/**
	 * Gets street.
	 *
	 * @return the street
	 */
	@CSVColumnMapping(names = "street", ord = 14)
	String getStreet();

	/**
	 * Gets street number.
	 *
	 * @return the street number
	 */
	@CSVColumnMapping(names = "street_number", ord = 15)
	String getStreetNumber();

	/**
	 * Gets customer address 2.
	 *
	 * @return the customer address 2
	 */
	@CSVColumnMapping(names = "Adress2", ord = 16)
	String getCustomerAddress2();

	/**
	 * Gets zip.
	 *
	 * @return the zip
	 */
	@CSVColumnMapping(names = "zip", ord = 17)
	String getZip();

	/**
	 * Gets city.
	 *
	 * @return the city
	 */
	@CSVColumnMapping(names = "city", ord = 18)
	String getCity();

	/**
	 * Gets phone.
	 *
	 * @return the phone
	 */
	@CSVColumnMapping(names = "phone", ord = 19)
	String getPhone();

	/**
	 * Gets fax.
	 *
	 * @return the fax
	 */
	@CSVColumnMapping(names = "fax", ord = 20)
	String getFax();

	/**
	 * Gets customer branch name.
	 *
	 * @return the customer branch name
	 */
	@CSVColumnMapping(names = "Industrial sector", ord = 21)
	String getCustomerBranchName();

	/**
	 * Gets customer classification name.
	 *
	 * @return the customer classification name
	 */
	@CSVColumnMapping(names = "Priority", ord = 22)
	String getCustomerClassificationName();

	/**
	 * Gets customer business type name.
	 *
	 * @return the customer business type name
	 */
	@CSVColumnMapping(names = "Account type", ord = 23)
	String getCustomerBusinessTypeName();

	/**
	 * Gets created at.
	 *
	 * @return the created at
	 */
	@CSVColumnMapping(names = "Create date", ord = 24, metadata = "dd.MM.yyyy")
	Date getCreatedAt();

	/**
	 * Gets Peugeot protocol remaining days.
	 *
	 * @return the Peugeot protocol remaining days
	 */
	@CSVColumnMapping(names = "Validity AP", ord = 25)
	Integer getPeugeotProtocolRemainingDays();

	/**
	 * Gets Citroen protocol remaining days.
	 *
	 * @return the Citroen protocol remaining days
	 */
	@CSVColumnMapping(names = "Validity AC", ord = 26)
	Integer getCitroenProtocolRemainingDays();

	/**
	 * Gets DS protocol remaining days.
	 *
	 * @return the DS protocol remaining days
	 */
	@CSVColumnMapping(names = "Validity DS", ord = 27)
	Integer getDsProtocolRemainingDays();

	/**
	 * Gets Opel protocol remaining days.
	 *
	 * @return the Opel protocol remaining days
	 */
	@CSVColumnMapping(names = "Validity OP", ord = 28)
	Integer getOpelProtocolRemainingDays();

	/**
	 * Gets Vauxhall protocol remaining days.
	 *
	 * @return the Vauxhall protocol remaining days
	 */
	@CSVColumnMapping(names = "Validity VX", ord = 29)
	Integer getVauxhallProtocolRemainingDays();

	/**
	 * Gets activity code.
	 *
	 * @return the activity code
	 */
	@CSVColumnMapping(names = "Activity code", ord = 30)
	String getCustomerActivityCode();

	/**
	 * Gets employee count.
	 *
	 * @return the employee count
	 */
	@CSVColumnMapping(names = "Nb of employees", ord = 31)
	Integer getEmployeeCount();

	/**
	 * Gets national turnover.
	 *
	 * @return the national turnover
	 */
	@CSVColumnMapping(names = "Turnover", ord = 32)
	BigDecimal getNationalTurnover();
}
