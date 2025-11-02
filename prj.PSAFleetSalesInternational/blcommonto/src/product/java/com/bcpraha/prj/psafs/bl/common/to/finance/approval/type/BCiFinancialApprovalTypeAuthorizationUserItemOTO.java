package com.bcpraha.prj.psafs.bl.common.to.finance.approval.type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAuthorizationUserItemOTO}
 * </p>
 * <p>
 * Description: Financial approval type authorization user item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.12.2023 12:14
 */
@BlTO
@PlTO(idProperty = "userRoleId")
public interface BCiFinancialApprovalTypeAuthorizationUserItemOTO extends BCiOutputDataObject {

	/**
	 * @return user role id
	 */
	BCcDataId getUserRoleId();

	/**
	 * @return user id
	 */
	BCcDataId getUserId();

	/**
	 * @return the marketName
	 */
	String getMarketName();

	/**
	 * Gets first name
	 *
	 * @return user's first name
	 */
	String getFirstName();

	/**
	 * Gets last name
	 *
	 * @return user's last name
	 */
	String getLastName();

	/**
	 * @return is confidential data access allowed
	 */
	boolean isConfidentialDataAccessible();

}
