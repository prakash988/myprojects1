package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiCustomerContractTypeOTO}</p>
 * <p>Description: Customer contract type OTO</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author roman.kunovsky
 * @date 10. 1. 2014 15:12:18
 * @version $Rev$
 *
 */
@PlTO (idProperty = "id")
public interface BCiCustomerContractTypeOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return the usage type of the contract
	 */
	String getContractUsageType();
	
}
