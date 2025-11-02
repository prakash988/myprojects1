package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbProtocolCarModelOption}
 * </p>
 * <p>
 * Description: IFDB Protocol Car Model Option
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 15.12.2021 1:48
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbProtocolCarModelOption {

	/**
	 * Gets protocol car model code.
	 *
	 * @return the protocol car model code
	 */
	@CSVColumnMapping(names = "DiscountId", ord = 1, wordLengths = 30)
	String getProtocolCarModelCode();

	/**
	 * Gets protocol car model option code.
	 *
	 * @return the protocol car model option code
	 */
	@CSVColumnMapping(names = "DiscountOnOptionId", ord = 2, wordLengths = 30)
	String getProtocolCarModelOptionCode(); /* LPTASK Hynek Noll 15.12.2021 1:56 rename? (after changing impl) */

	/**
	 * Gets car model option code.
	 *
	 * @return the car model option code
	 */
	@CSVColumnMapping(names = "OptionCode", ord = 3, wordLengths = 10)
	String getCarModelOptionCode();

	/**
	 * Gets valid since.
	 *
	 * @return the valid since
	 */
	@CSVColumnMapping(names = "ValidStartDate", ord = 4, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getValidSince();

	/**
	 * Gets valid until.
	 *
	 * @return the valid until
	 */
	@CSVColumnMapping(names = "ValidEndDate", ord = 5, wordLengths = 8, metadata = "dd/MM/yyyy")
	Date getValidUntil();

	/**
	 * Gets discount.
	 *
	 * @return the discount
	 */
	@CSVColumnMapping(names = "Discount%", ord = 6, wordLengths = 10, metadata = "#0.##")
	BigDecimal getDiscount();

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	@CSVColumnMapping(names = "DiscountAmount", ord = 7, wordLengths = 10, metadata = "#0.##")
	BigDecimal getDiscountAmount();
}
