package com.bcpraha.prj.sdsc.bl.facade.to.prize.report;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiProfitTaxationReportDataOTO}
 * </p>
 * <p>
 * Description: The profix taxation report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.11.2018 11:27
 */
public interface BCiProfitTaxationReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @return the name of the salesman
	 */
	String getSalesmanName();

	/**
	 * @return the dealer number
	 */
	String getDealerNumber();

	/**
	 * @return the dealer name
	 */
	String getDealerName();

	/**
	 * @return the list of the report items
	 */
	List<BCiProfitTaxationReportItemOTO> getReportItemList();

	/**
	 * @return the total price
	 */
	BigDecimal getTotalPrice();

	/**
	 * @return when the report was generated
	 */
	Date getReportGeneratedAt();

}
