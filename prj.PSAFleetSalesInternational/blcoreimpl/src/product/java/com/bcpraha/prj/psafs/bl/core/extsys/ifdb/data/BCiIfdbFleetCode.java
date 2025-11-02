package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbFleetCode}
 * </p>
 * <p>
 * Description: Ifdb fleet code
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2020 15:55
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbFleetCode {

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "AccountId", ord = 1, wordLengths = 30)
	String getCustomerCode();

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "FleetCodeUsage", ord = 2, wordLengths = 30)
	String getFleetCodeTypeCode();

	/**
	 * Gets fleet code.
	 *
	 * @return the fleet code
	 */
	@CSVColumnMapping(names = "FleetCode", ord = 3, wordLengths = 40)
	String getFleetCode();

	/**
	 * Gets active code.
	 *
	 * @return the active code
	 */
	@CSVColumnMapping(names = "Active", ord = 4, wordLengths = 1)
	String getActiveCode();

}
