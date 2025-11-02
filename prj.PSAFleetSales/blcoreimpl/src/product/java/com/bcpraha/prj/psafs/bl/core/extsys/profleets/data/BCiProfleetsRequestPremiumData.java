package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiProfleetsRequestPremiumData}
 * </p>
 * <p>
 * Description: Profleets premium
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @date 17.05.2018 15:12
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiProfleetsRequestPremiumData {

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
	 * @return command number
	 */
	@CSVColumnMapping(names = "CommandNumber", ord = 4, wordLengths = 8)
	String getCommandNumber();

	/**
	 * @return national id
	 */
	@CSVColumnMapping(names = "NationalIdentifierId", ord = 5, wordLengths = 20)
	String getNationalIdentifier();

	/**
	 * @return frr or brs code
	 */
	@CSVColumnMapping(names = "FrrBrsCode", ord = 6, wordLengths = 7)
	String getCode();

	/**
	 * @return declared discount
	 */
	@CSVColumnMapping(names = "DeclaredDiscount", ord = 7, wordLengths = 5, metadata = "#0.##")
	BigDecimal getDeclaredDiscount();

	/**
	 * @return user id
	 */
	@CSVColumnMapping(names = "UserId", ord = 8, wordLengths = 30)
	BCcDataId getUserId();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "Filler", ord = 9, wordLengths = 922)
	String getFiller();

}
