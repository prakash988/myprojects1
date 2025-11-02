package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiProfleetsCustomerData}
 * </p>
 * <p>
 * Description: Profleets customer
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 16.05.2018 10:58
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiProfleetsCustomerData {

	/**
	 * @return country code
	 */
	@CSVColumnMapping(names = "Country", ord = 1, wordLengths = 2)
	String getCountryCode();

	/**
	 * @return brand code
	 */
	@CSVColumnMapping(names = "Brand", ord = 2, wordLengths = 2)
	String getBrandCode();

	/**
	 * @return movement code
	 */
	@CSVColumnMapping(names = "Movement", ord = 3, wordLengths = 4)
	String getMovementCode();

	/**
	 * @return customer id
	 */
	@CSVColumnMapping(names = "CustomerId", ord = 4, wordLengths = 30)
	BCcDataId getCustomerId();

	/**
	 * @return customer legal name
	 */
	@CSVColumnMapping(names = "CustomerNameLegal", ord = 5, wordLengths = 100)
	String getCustomerName();

	/**
	 * @return national identifier id
	 */
	@CSVColumnMapping(names = "NationalIdentifierId", ord = 6, wordLengths = 20)
	String getNationalId();

	/**
	 * @return account type
	 */
	@CSVColumnMapping(names = "AccountType", ord = 7, wordLengths = 1)
	BCnCustomerAccountType getAccountType();

	/**
	 * @return parent account id
	 */
	@CSVColumnMapping(names = "ParentAccountId", ord = 8, wordLengths = 30)
	BCcDataId getParentAccountId();

	/**
	 * @return user id
	 */
	@CSVColumnMapping(names = "UserID", ord = 9, wordLengths = 30)
	BCcDataId getUserId();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "Filler", ord = 10, wordLengths = 781)
	String getFiller();

}
