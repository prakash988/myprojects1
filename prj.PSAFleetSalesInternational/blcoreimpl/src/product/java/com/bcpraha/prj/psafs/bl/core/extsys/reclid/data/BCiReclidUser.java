package com.bcpraha.prj.psafs.bl.core.extsys.reclid.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiReclidUser}
 * </p>
 * <p>
 * Description: Reclid user
 *
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2020 11:41
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiReclidUser {

	/**
	 * Gets user code.
	 *
	 * @return the user code
	 */
	@CSVColumnMapping(names = "UserID", ord = 1, wordLengths = 30)
	String getUserCode();

	/**
	 * Gets mandant.
	 *
	 * @return the mandant
	 */
	@CSVColumnMapping(names = "UserBrand", ord = 2, wordLengths = 30)
	String getMandantCode();

	/**
	 * Gets market code.
	 *
	 * @return the market code
	 */
	@CSVColumnMapping(names = "UserCountry", ord = 3, wordLengths = 30)
	String getMarketCode();

	/**
	 * Gets last name.
	 *
	 * @return the last name
	 */
	@CSVColumnMapping(names = "LastName", ord = 4, wordLengths = 50)
	String getLastName();

	/**
	 * Gets first name.
	 *
	 * @return the first name
	 */
	@CSVColumnMapping(names = "FirstName", ord = 5, wordLengths = 50)
	String getFirstName();

	/**
	 * Gets user ident.
	 *
	 * @return the user ident
	 */
	@CSVColumnMapping(names = "RPIUserID", ord = 6, wordLengths = 50)
	String getUserIdent();

	/**
	 * Gets manager user id.
	 *
	 * @return the manager user id
	 */
	@CSVColumnMapping(names = "ManagerUserID", ord = 7, wordLengths = 30)
	String getManagerUserId();

}
