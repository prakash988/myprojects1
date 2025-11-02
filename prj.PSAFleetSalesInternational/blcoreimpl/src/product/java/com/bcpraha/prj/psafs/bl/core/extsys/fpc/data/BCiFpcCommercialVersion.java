package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalLanguageDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;

/**
 * <p>
 * Title: {@link BCiFpcCommercialVersion}
 * </p>
 * <p>
 * Description: Commercial car model version
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2023 15:44
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiFpcCommercialVersion extends BCiCommonFpcData, BCiExternalMarketMandantDependantData, BCiExternalLanguageDependantData {

	/**
	 * Gets language code.
	 *
	 * @return the language code
	 */
	@CSVColumnMapping(names = "LanguageCode", ord = 3)
	String getLanguageCode();

	/**
	 * @return mandant code
	 */
	@CSVColumnMapping(names = "VehicleBrandCode", ord = 4)
	String getMandantCode();

	/**
	 * Gets commercial car model code.
	 *
	 * @return the commercial car model code
	 */
	@CSVColumnMapping(names = "CommercialModelsCode", ord = 5)
	String getCommercialModelCode();

	/**
	 * Gets commercial car model version code.
	 *
	 * @return the commercial car model version code
	 */
	@CSVColumnMapping(names = "CommercialVersionCode", ord = 6)
	String getCommercialVersionCode();

	/**
	 * Gets commercial car model version name.
	 *
	 * @return the commercial car model version name
	 */
	@CSVColumnMapping(names = "CommercialVersionDescription", ord = 7)
	String getCommercialVersionDescription();

}
