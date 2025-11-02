package com.bcpraha.prj.sdsc.bl.core.prize;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.util.datamng.parser.excel.mapping.ExcelColumnMapping;
import com.bcpraha.common.util.datamng.parser.excel.mapping.ExcelContainer;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;

/**
 * <p>
 * Title: {@link BCiPrizeImportData}
 * </p>
 * <p>
 * Description: Prize import data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.06.2019 11:55
 */
@ExcelContainer
public interface BCiPrizeImportData {

	/**
	 * @return year
	 */
	@ExcelColumnMapping(names = "year")
	Integer getYear();

	/**
	 * @return pri
	 */
	@ExcelColumnMapping(names = "prize name")
	String getPrizeName();

	/**
	 * @return prize count
	 */
	@ExcelColumnMapping(names = "prize count")
	Integer getPrizeCount();

	/**
	 * @return prize price
	 */
	@ExcelColumnMapping(names = "price")
	BigDecimal getPrizePrice();

	/**
	 * @return is it possible to split the prize
	 */
	@ExcelColumnMapping(names = "split")
	Boolean getIsPrizeSplitPossible();

	/**
	 * @return prize available at
	 */
	@ExcelColumnMapping(names = "prize available at")
	Date getPrizeAvailableAt();

	/**
	 * @return refusal deadline type
	 */
	@ExcelColumnMapping(names = "refusal deadline type")
	BCnPrizeRefusalDeadlineType getRefusalDeadlineType();

	/**
	 * @return refusal decision period
	 */
	@ExcelColumnMapping(names = "prize refusal decision period")
	Integer getRefusalDecisionPeriod();

	/**
	 * @return refusal dead line
	 */
	@ExcelColumnMapping(names = "prize refusal deadline")
	Date getRefusalDeadline();

	/**
	 * @return winner portal user id
	 */
	@ExcelColumnMapping(names = "portal user id")
	Integer getPortalUserId();

	/**
	 * @return winner first name
	 */
	@ExcelColumnMapping(names = "first name")
	String getFirstName();

	/**
	 * @return winner last name
	 */
	@ExcelColumnMapping(names = "last name")
	String getLastName();

	/**
	 * @return winner prize count
	 */
	@ExcelColumnMapping(names = "prize count user")
	Integer getPrizeCountUser();

	/**
	 * @return winner prize accepted at
	 */
	@ExcelColumnMapping(names = "accepted at")
	Date getPrizeAcceptedAt();

}
