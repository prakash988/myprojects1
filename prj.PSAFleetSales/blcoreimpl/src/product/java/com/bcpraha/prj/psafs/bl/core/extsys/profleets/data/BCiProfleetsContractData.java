package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiProfleetsContractData}
 * </p>
 * <p>
 * Description: Profleets contract
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.05.2018 10:58
 */
@CSVContainer(autoCaptureHeader = true, fixedWordLength = true)
public interface BCiProfleetsContractData {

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
	 * @return contract id
	 */
	@CSVColumnMapping(names = "ContractId", ord = 4, wordLengths = 30)
	BCcDataId getContractId();

	/**
	 * @return contract id
	 */
	@CSVColumnMapping(names = "CustomerId", ord = 5, wordLengths = 30)
	BCcDataId getCustomerId();

	/**
	 * @return contract type id
	 */
	@CSVColumnMapping(names = "Type", ord = 6, wordLengths = 30)
	BCcDataId getContractTypeId();

	/**
	 * @return valid start date
	 */
	@CSVColumnMapping(names = "ValidStartDate", ord = 7, wordLengths = 8, metadata = "dd/MM/yy")
	Date getValidStartDate();

	/**
	 * @return valid start date
	 */
	@CSVColumnMapping(names = "ValidEndDate", ord = 8, wordLengths = 8, metadata = "dd/MM/yy")
	Date getValidEndDate();

	/**
	 * @return user id
	 */
	@CSVColumnMapping(names = "UserId", ord = 9, wordLengths = 30)
	BCcDataId getUserId();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "Filler", ord = 10, wordLengths = 856)
	String getFiller();

}
