package com.bcpraha.prj.psafs.bl.core.extsys.fpc.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.BCnExternalFpcDataType;

/**
 * <p>
 * Title: {@link BCiCommonFpcData}
 * </p>
 * <p>
 * Description: Common FPC data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.01.2023 15:14
 */
public interface BCiCommonFpcData {

	/**
	 * @return data type
	 */
	@CSVColumnMapping(names = "TypeRecordCode", ord = 1)
	BCnExternalFpcDataType getDataType();

	/**
	 * @return market code
	 */
	@CSVColumnMapping(names = "MarketCode", ord = 2)
	String getMarketCode();

}
