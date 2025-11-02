package com.bcpraha.prj.psafs.cml.c1st;

import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stCustomerRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stCustomerUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stProtocolUpdateRequestITO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stProtocolUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiC1stUpdateRequestResultOTO;
import com.bcpraha.prj.psafs.bl.common.to.extsys.c1st.BCiExternalC1stCustomerDataOTO;

/**
 * <p>
 * Title: {@link BCiC1stCommunicationProvider}
 * </p>
 * <p>
 * Description: C1st customer data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.01.2021 16:13
 */
public interface BCiC1stCommunicationProvider {

	/**
	 * Gets customer data.
	 *
	 * @param aRequestITO request data
	 * @return customer data TO
	 */
	BCiC1stRequestResultOTO<BCiExternalC1stCustomerDataOTO> getCustomerData(BCiC1stCustomerRequestITO aRequestITO);

	/**
	 * Updates customer
	 *
	 * @param aC1stCustomerUpdateRequestTO c1st customer update request to
	 * @return request result
	 */
	BCiC1stUpdateRequestResultOTO updateCustomer(BCiC1stCustomerUpdateRequestITO aC1stCustomerUpdateRequestTO);

	/**
	 * Updates protocol
	 *
	 * @param aC1stProtocolUpdateRequestTO c1st protocol update request to
	 * @return request result
	 */
	BCiC1stProtocolUpdateRequestResultOTO updateProtocol(BCiC1stProtocolUpdateRequestITO aC1stProtocolUpdateRequestTO);
}
