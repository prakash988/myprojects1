package com.bcpraha.prj.psafs.bl.core.extsys.isis;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvParser;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalMarketMandantDependantData;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalSimpleDataImportProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.data.BCnExternalIsisDataType;

/**
 * <p>
 * Title: {@link BCiExternalIsisCommonImportProvider}
 * </p>
 * <p>
 * Description: External ISIS common import provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/30/2022 2:14 PM
 */
public interface BCiExternalIsisCommonImportProvider<T extends BCiExternalMarketMandantDependantData>
		extends BCiExternalSimpleDataImportProvider<T, BCiExternalIsisImportResultContext, BCiExternalIsisImportResult>{

	/**
	 * Creates csv parser
	 *
	 * @return csv parser
	 */
	BCiCsvParser<T, ?> createCsvParser();

	/**
	 * @return data type
	 */
	BCnExternalIsisDataType getDataType();
}
