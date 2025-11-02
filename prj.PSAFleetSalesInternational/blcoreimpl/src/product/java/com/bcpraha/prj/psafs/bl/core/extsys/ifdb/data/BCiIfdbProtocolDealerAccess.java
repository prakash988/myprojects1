package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbProtocolDealerAccess}
 * </p>
 * <p>
 * Description: Ifdb protocol dealer access
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.11.2020 17:26
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbProtocolDealerAccess {

	/**
	 * Gets protocol code.
	 *
	 * @return the protocol code
	 */
	@CSVColumnMapping(names = "OpportunityId", ord = 1, wordLengths = 30)
	String getProtocolCode();

	/**
	 * Gets rrdi number.
	 *
	 * @return the rrdi number
	 */
	@CSVColumnMapping(names = "RRDI7", ord = 2, wordLengths = 7)
	String getRrdiNumber();

	/**
	 * Gets legacy dealer code.
	 *
	 * @return the legacy dealer code
	 */
	@CSVColumnMapping(names = "FRR/BRS Codes", ord = 3, wordLengths = 7)
	String getFrrBrsNumber();

	/**
	 * Gets mandant code.
	 *
	 * @return the mandant code
	 */
	@CSVColumnMapping(names = "Brand", ord = 4, wordLengths = 2)
	String getMandantCode();

	/**
	 * Gets country code.
	 *
	 * @return the country code
	 */
	@CSVColumnMapping(names = "Country", ord = 5, wordLengths = 30)
	String getCountryCode();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "ValidStartDate", ord = 6, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "ValidEndDate", ord = 7, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getValidUntil();

	/**
	 * Gets comment.
	 *
	 * @return the comment
	 */
	@CSVColumnMapping(names = "How", ord = 8, wordLengths = 4000)
	String getComment();
}
