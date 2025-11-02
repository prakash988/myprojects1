package com.bcpraha.prj.psafs.bl.facade.to.customer.selection;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerSelectionFilterStatisticOTO}
 * </p>
 * <p>
 * Description: The customer selection filter statistic OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 17. 8. 2014 23:19:21
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerSelectionFilterStatisticOTO extends BCiOutputDataObject {

	/**
	 * @return total number of all customers/customer persons
	 */
	Integer getTotalCount();
	
	/**
	 * @return number of already selected customers/customer persons in the customer selection
	 */
	Integer getAlreadySelectedCount();

	/**
	 * @return number of customers/customer persons which fulfill the current filter criteria
	 */
	Integer getFilteredCount();

	/**
	 * @return number of selected customers/customer persons if the current filter criteria is applied
	 */
	Integer getNewSelectedCount();
	
}
