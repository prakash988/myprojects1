package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import java.util.Date;
import java.util.List;

/**
 * <p>
 * Title: {@link BCiCustomerContactReportDataOTO}
 * </p>
 * <p>
 * Description: Root composite object of items to be rendered in the contact report.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 5.5.2013 13:34:43
 * @version $Rev: 472 $
 */
public interface BCiCustomerContactReportDataOTO extends BCiCommonContactReportDataOTO {

	/**
	 * @return date from
	 */
	Date getDateFrom();

	/**
	 * @return date to
	 */
	Date getDateTo();

	/**
	 * @return total number of data items
	 */
	Integer getTotal();

	/**
	 * @return data items
	 */
	List<BCiCustomerContactReportItemOTO> getReportItemList();
}
