package com.bcpraha.prj.psafs.pl.to.customer;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiCustomerContractStateOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiMoreCustomerContractConditionsDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.customer.contract.BCiNewCustomerContractITO;

/**
 * <p>Title: {@link BCiWrappedNewCustomerContractITO}</p>
 * <p>Description: ITO which wraps  the original new customer contract ITO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author jiri.pergl
 * @date 12. 8. 2014 15:38:10
 * @version $Rev$
 *
 */

@PlTO
public interface BCiWrappedNewCustomerContractITO extends BCiNewCustomerContractITO {
	
	/**
	 * @return the additional data for the case when there are more customer contract conditions available; otherwise returns <code>null</code>
	 */
	BCiMoreCustomerContractConditionsDataOTO getMoreCustomerContractConditionsData();
	
	/**
	 * @return customer contract state
	 */
	BCiCustomerContractStateOTO getRecommendedCustomerContractState();
	
	/**
	 * @return preferred responsible user roles
	 */
	BCnUserRole getPreferredResponsibleUserRole();
	
}
