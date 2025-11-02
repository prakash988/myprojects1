package com.bcpraha.prj.psafs.bl.facade.to.customer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiDataObject;

/**
 * <p>
 * Title: {@link BCiExternalCustomerInfoTO}
 * </p>
 * <p>
 * Description: Information about the customer from the external system
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 20. 3. 2014 7:55:32
 * @version $Rev$
 */
public interface BCiExternalCustomerInfoTO extends BCiDataObject {

	/**
	 * @return the identifier of the external system
	 */
	BCcDataId getExternalSystemId();

	/**
	 * @return the identification of the customer in the external system
	 */
	String getExternalCustomerIdent();

}
