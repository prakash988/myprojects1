package com.bcpraha.prj.psafs.bl.core.extsys.reclid.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiReclidProtocolLeaser}
 * </p>
 * <p>
 * Description: Reclid leaser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.10.2020 11:42
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiReclidProtocolLeaser {

	/**
	 * Gets protocol code.
	 *
	 * @return the protocol code
	 */
	@CSVColumnMapping(names = "OpportunityId", ord = 1, wordLengths = 100)
	String getProtocolCode();

	/**
	 * Gets customer code.
	 *
	 * @return the customer code
	 */
	@CSVColumnMapping(names = "LeaserId", ord = 2, wordLengths = 100)
	String getCustomerCode();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "ValidStartDate", ord = 3, wordLengths = 100, metadata = "dd/MM/yyyy")
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "ValidEndDate", ord = 4, wordLengths = 100, metadata = "dd/MM/yyyy")
	Date getValidUntil();

}
