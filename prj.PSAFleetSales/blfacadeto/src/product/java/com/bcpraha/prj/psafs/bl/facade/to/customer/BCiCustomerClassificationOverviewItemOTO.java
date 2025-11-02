package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;


/**
 * <p>Title: {@link BCiCustomerClassificationOverviewItemOTO}</p>
 * <p>Description: Customer overview item OTO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 7.2.2013 13:50:25
 * @version $Rev$
 *
 */
@PlTO
public interface BCiCustomerClassificationOverviewItemOTO extends BCiCustomerOverviewItemOTO {

	/**
	 * @return the identifier of the customer classification
	 */
	BCcDataId getCustomerClassificationId();

	/**
	 * @return the name of the customer classification
	 */
	String getCustomerClassificationName();
	
}
