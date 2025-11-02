package com.bcpraha.prj.psafs.bl.core.extsys.carpool;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;

/**
 * <p>
 * Title: {@link BCiExternalSpecificCarPoolProvider}
 * </p>
 * <p>
 * Description: External specific car pool provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.09.2023 15:06
 */
public interface BCiExternalSpecificCarPoolProvider {

	/**
	 * @return the external code of the connected service
	 */
	String getExternalServiceCode();

	/**
	 * @return the external name of the connected service
	 */
	String getExternalServiceName();

	/**
	 * @param aExternalSystemId external system id
	 * @param aCustomerEO customer
	 * @return car pool data
	 */
	BCiExternalCarPoolResult resolveCarPoolData(BCcDataId aExternalSystemId, BCcCustomerEO aCustomerEO);

	interface BCiExternalCarPoolResult {

		/**
		 * @return success
		 */
		boolean isSuccess();

		/* HPTASK simon.kohout 04.10.2023 11:27 add error code - communication/customer not found etc. */

		/**
		 * @return exception
		 */
		Throwable getException();

		/**
		 * @return car pool data
		 */
		List<BCiExternalCarPoolData> getCarPoolDataList();

	}

}
