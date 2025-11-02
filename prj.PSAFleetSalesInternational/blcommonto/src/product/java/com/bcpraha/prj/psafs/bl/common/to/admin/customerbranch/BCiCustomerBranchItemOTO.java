package com.bcpraha.prj.psafs.bl.common.to.admin.customerbranch;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerBranchItemOTO}
 * </p>
 * <p>
 * Description: Customer branch item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.03.2021 13:06
 */
@PlTO(idProperty = "customerBranchId")
@BlTO
public interface BCiCustomerBranchItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customer branch id
	 */
	BCcDataId getCustomerBranchId();

	/**
	 * @return the market name
	 */
	String getMarketName();

	/**
	 * @return the customer branch code
	 */
	String getCustomerBranchCode();

	/**
	 * @return the customer branch name
	 */
	String getCustomerBranchName();

	/**
	 * @return the external customer branch code
	 */
	String getExternalCustomerBranchCode();

	/**
	 * @return active
	 */
	boolean isActive();
}
