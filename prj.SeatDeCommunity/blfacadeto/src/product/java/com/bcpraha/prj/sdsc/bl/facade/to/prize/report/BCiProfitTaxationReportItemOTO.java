package com.bcpraha.prj.sdsc.bl.facade.to.prize.report;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProfitTaxationReportItemOTO}
 * </p>
 * <p>
 * Description: Prize taxation report
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.11.2018 12:21
 */
public interface BCiProfitTaxationReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the name of the prize
	 */
	String getPrizeName();

	/**
	 * @return the price
	 */
	BigDecimal getPrice();

	/**
	 * @return the number of prizes
	 */
	Integer getCount();

	/**
	 * @return the total prize
	 */
	BigDecimal getTotalPrize();

	/**
	 * @return the prize available at
	 */
	Date getPrizeAvailableAt();

}
