package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiAnfrageBezugCsvItem}
 * </p>
 * <p>
 * Description:  Bezug item to be parsed from input CSV file
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 21-09-2023 14:17
 */
@CSVContainer(delimiter = ';')
public interface BCiAnfrageBezugCsvItem {

	/**
	 * @return surname of the customer
	 */
	@CSVColumnMapping(names = "VIN")
	String getFgn();
}
