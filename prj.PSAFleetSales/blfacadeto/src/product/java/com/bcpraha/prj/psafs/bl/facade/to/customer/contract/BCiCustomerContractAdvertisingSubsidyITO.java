package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerContractAdvertisingSubsidyITO}
 * </p>
 * <p>
 * Description: The customer contract advertising subsidy ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 13. 10. 2015 9:39:07
 * @version $Rev$
 */
@PlTO
public interface BCiCustomerContractAdvertisingSubsidyITO extends BCiCustomerContractAdvertisingSubsidyTO, BCiInputDataObject {

	/**
	 * @return the identifier of the customer contract advertising subsidy step (can be
	 *         <code>null</code> in case of new records)
	 */
	BCcDataId getCustomerContractAdvertisingSubsidyId();

}
