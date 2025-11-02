package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiProfleetsUserData}
 * </p>
 * <p>
 * Description: Profleets user
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 17.05.2018 14:58
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiProfleetsUserData {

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
	 * @return user id
	 */
	@CSVColumnMapping(names = "UserId", ord = 4, wordLengths = 30)
	BCcDataId getUserId();

	/**
	 * @return last name
	 */
	@CSVColumnMapping(names = "LastName", ord = 5, wordLengths = 50)
	String getLastName();

	/**
	 * @return first name
	 */
	@CSVColumnMapping(names = "FirstName", ord = 6, wordLengths = 50)
	String getFirstName();

	/**
	 * @return RPI user id
	 */
	@CSVColumnMapping(names = "RPIUserID", ord = 7, wordLengths = 10)
	String getRpiUserIdentifier();

	/**
	 * @return manager user id
	 */
	@CSVColumnMapping(names = "ManagerUserID", ord = 8, wordLengths = 30)
	BCcDataId getManagerUserId();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "Filler", ord = 9, wordLengths = 822)
	String getFiller();

}
