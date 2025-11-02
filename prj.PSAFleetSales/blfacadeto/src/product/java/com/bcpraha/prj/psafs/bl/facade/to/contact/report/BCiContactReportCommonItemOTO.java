package com.bcpraha.prj.psafs.bl.facade.to.contact.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;


/**
 * <p>Title: {@link BCiContactReportCommonItemOTO}</p>
 * <p>Description: Common item OTO for the contact report</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 28.5.2013 13:32:45
 * @version $Rev: 472 $
 *
 */
public interface BCiContactReportCommonItemOTO extends BCiOutputDataObject {

	/**
	 * @return the name of the item
	 */
	String getItemName();
	
	/**
	 * @return <code>true</code> if the item is selected or not 
	 */
	boolean isSelected();
	
}
