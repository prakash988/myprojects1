package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import java.util.List;

/**
 * <p>
 * Title: {@link BCiContactFrequencyReportDataOTO}
 * </p>
 * <p>
 * Description: Contact frequency report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date Jun 26, 2014 1:26:21 PM
 * @version $Rev$
 */
public interface BCiContactFrequencyReportDataOTO extends BCiCommonContactReportDataOTO {

	/**
	 * @return contact target type name
	 */
	String getContactTargetTypeName();

	/**
	 * @return year of choice
	 */
	Integer getYear();

	/**
	 * @return data items
	 */
	List<BCiContactFrequencyReportItemOTO> getReportItemList();
}
