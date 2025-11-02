package com.bcpraha.prj.psafs.bl.common.to.admin.customerorigin;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;

/**
 * <p>
 * Title: {@link BCiCustomerOriginItemOTO}
 * </p>
 * <p>
 * Description: Customer origin item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.04.2021 10:50
 */
@PlTO(idProperty = "customerOriginId")
@BlTO
public interface BCiCustomerOriginItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customer origin id
	 */
	BCcDataId getCustomerOriginId();

	/**
	 * @return the market name
	 */
	String getMarketName();

	/**
	 * @return the customer origin code
	 */
	String getCustomerOriginCode();

	/**
	 * @return the customer origin name
	 */
	String getCustomerOriginName();

	/**
	 * @return the external customer origin code
	 */
	String getExternalCustomerOriginCode();

	/**
	 * @return active
	 */
	boolean isActive();

	/**
	 * @return the customer care type
	 */
	BCnCustomerCareType getCustomerCareType();

}