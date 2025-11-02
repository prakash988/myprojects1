package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.grid.BCnCustomerContractGridViewType;

/**
 * <p>
 * Title: {@link BCiCustomerContractOverviewItemOTO}
 * </p>
 * <p>
 * Description: Customer contract overview item OTO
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
 * @version $Rev: 345 $
 */
@PlTO
public interface BCiCustomerContractOverviewItemOTO extends BCiOutputDataObject {

	/**
	 * Gets number of customer contracts
	 * 
	 * @return number of customer contracts
	 */
	Integer getCustomerContractCount();

	/**
	 * Gets type of the grid view
	 * 
	 * @return type of the grid view
	 */
	BCnCustomerContractGridViewType getCustomerContractGridViewType();

	/* Action permissions */

	/**
	 * Indicates whether customer contract overview item can be view
	 * 
	 * @return permission level for the customer contract overview item
	 */
	BCnPermissionLevel getViewCustomerContractOverviewItemPermissionLevel();

}
