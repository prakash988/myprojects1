package com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVColumnMapping;
import com.bcpraha.common.util.datamng.parser.csv.mapping.CSVContainer;

/**
 * <p>
 * Title: {@link BCiIfdbProtocolCarModel}
 * </p>
 * <p>
 * Description: Ifdb protocol car model
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.11.2020 12:29
 */
@CSVContainer(autoCaptureHeader = true)
public interface BCiIfdbProtocolCarModel {

	/**
	 * Gets protocol car model code.
	 *
	 * @return the protocol car model code
	 */
	@CSVColumnMapping(names = "DiscountId", ord = 1, wordLengths = 30)
	String getProtocolCarModelCode();

	/**
	 * Gets protocol code.
	 *
	 * @return the protocol code
	 */
	@CSVColumnMapping(names = "OpportunityId", ord = 2, wordLengths = 30)
	String getProtocolCode();

	/**
	 * Gets car model type code.
	 *
	 * @return the car model type code
	 */
	@CSVColumnMapping(names = "ProductCategory", ord = 3, wordLengths = 30)
	String getCarModelTypeCode();

	/**
	 * Gets car model code.
	 *
	 * @return the car model code
	 */
	@CSVColumnMapping(names = "ProductId", ord = 4, wordLengths = 30)
	String getCarModelCode();

	/**
	 * Gets lcdv code.
	 *
	 * @return the lcdv code
	 */
	@CSVColumnMapping(names = "LCDVCode", ord = 5, wordLengths = 40)
	String getCarModelVersionCode();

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
	 * Gets currency code.
	 *
	 * @return the currency code
	 */
	@CSVColumnMapping(names = "Currency", ord = 8, wordLengths = 3)
	String getCurrencyCode();

	/**
	 * Gets discount type code.
	 *
	 * @return the discount type code
	 */
	@CSVColumnMapping(names = "DiscountType", ord = 9, wordLengths = 30)
	String getDiscountTypeCode();

	/**
	 * Gets discount.
	 *
	 * @return the discount
	 */
	@CSVColumnMapping(names = "Discount%", ord = 10, wordLengths = 10, metadata = "#0.##")
	BigDecimal getDiscount();

	/**
	 * Gets discount amount.
	 *
	 * @return the discount amount
	 */
	@CSVColumnMapping(names = "DiscountAmount", ord = 11, wordLengths = 10, metadata = "#0.##")
	BigDecimal getDiscountAmount();

	/**
	 * Gets discount comment.
	 *
	 * @return the discount comment
	 */
	@CSVColumnMapping(names = "DiscountDetail", ord = 12, wordLengths = 255)
	String getDiscountComment();

	/**
	 * @return dealer rest margin
	 */
	@CSVColumnMapping(names = "DealerRestmargin%", ord = 13, wordLengths = 3, metadata = "#0.##")
	BigDecimal getDealerRestMargin();

	/**
	 * @return dealer rest margin amount
	 */
	@CSVColumnMapping(names = "DealerRestmarginAmount", ord = 14, wordLengths = 10, metadata = "#0.##")
	BigDecimal getDealerRestMarginAmount();
}
