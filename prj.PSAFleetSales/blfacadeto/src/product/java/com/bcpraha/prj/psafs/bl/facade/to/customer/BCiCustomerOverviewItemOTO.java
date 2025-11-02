package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerGridViewType;

/**
 * <p>
 * Title: {@link BCiCustomerOverviewItemOTO}
 * </p>
 * <p>
 * Description: Customer overview item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 7.2.2013 13:50:25
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * Gets number of customers
	 * 
	 * @return number of customers
	 */
	Integer getCustomerCount();

	/**
	 * Gets type of the grid view
	 * 
	 * @return type of the grid view
	 */
	BCnCustomerGridViewType getCustomerGridViewType();

	/* Action permissions */

	/**
	 * Indicates whether customer overview item can be view
	 * 
	 * @return permission level for the customer overview item
	 */
	BCnPermissionLevel getViewCustomerOverviewItemPermissionLevel();

}
