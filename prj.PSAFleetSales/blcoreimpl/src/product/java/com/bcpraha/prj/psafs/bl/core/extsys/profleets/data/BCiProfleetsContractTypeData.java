package com.bcpraha.prj.psafs.bl.core.extsys.profleets.data;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiProfleetsContractTypeData}
 * </p>
 * <p>
 * Description: Profleets contract type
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
public interface BCiProfleetsContractTypeData {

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
	 * @return contract type id
	 */
	@CSVColumnMapping(names = "ContractTypeId", ord = 4, wordLengths = 30)
	BCcDataId getContractTypeId();

	/**
	 * @return code contract type id
	 */
	@CSVColumnMapping(names = "CodeContractTypeId", ord = 5, wordLengths = 30)
	String getCodeContractTypeId();

	/**
	 * @return contract type name
	 */
	@CSVColumnMapping(names = "ContractTypeName", ord = 6, wordLengths = 100)
	String getContractTypeName();

	/**
	 * @return contract type status
	 */
	@CSVColumnMapping(names = "ContractTypeStatus", ord = 7, wordLengths = 1)
	Boolean getContractTypeStatus();

	/**
	 * @return filler
	 */
	@CSVColumnMapping(names = "Filler", ord = 8, wordLengths = 831)
	String getFiller();

}
