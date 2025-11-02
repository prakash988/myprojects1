package com.bcpraha.prj.psafs.bl.facade.to.extsys;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiC1stRequestDataTO}
 * </p>
 * <p>
 * Description: C1st request ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.01.2021 17:09
 */
public interface BCiC1stRequestDataTO extends BCiOutputDataObject, BCiInputDataObject {

	/**
	 * Gets request type.
	 *
	 * @return the request type
	 */
	@NotNull
	BCnC1stRequestType getRequestType();

	/**
	 * @return market id
	 */
	BCcDataId getMarketId();

	/**
	 * @return mandant id
	 */
	BCcDataId getMandantId();

	/**
	 * Gets the external customer identification.
	 *
	 * @return the external customer identification
	 */
	String getExternalCustomerIdent();

	/**
	 * Gets customer type code
	 *
	 * @return the customer code
	 */
	String getCustomerTypeCode();

	/**
	 * @return protocol code
	 */
	String getProtocolCode();

	/**
	 * @return opportunity code
	 */
	String getOpportunityCode();

	/**
	 * @return opportunity name
	 */
	String getOpportunityName();

	/**
	 * Gets dealer number
	 *
	 * @return dealer number
	 */
	String getDealerNumber();

	/**
	 * Gets dealer webdac oic
	 *
	 * @return dealer webdac oic
	 */
	String getWebdacOic();

	/**
	 * @return boolean
	 */
	boolean isLogoutNeeded();

}
