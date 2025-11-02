package com.bcpraha.prj.psafs.bl.common.to.admin.finance.user;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserRole;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalUserItemOTO}
 * </p>
 * <p>
 * Description: Financial approval user item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 23.08.2022 20:54:31
 */

@PlTO(idProperty = "userRoleId")
@BlTO
public interface BCiFinancialApprovalUserItemOTO extends BCiOutputDataObject {

	/**
	 * @return the userRoleId
	 */
	BCcDataId getUserRoleId();

	/**
	 * @return the marketName
	 */
	String getMarketName();

	/**
	 * @return the userId
	 */
	BCcDataId getUserId();

	/**
	 * @return the active
	 */
	Boolean getActive();

	/**
	 * @return the username
	 */
	String getUsername();

	/**
	 * @return the firstName
	 */
	String getFirstName();

	/**
	 * @return the lastName
	 */
	String getLastName();

	/**
	 * @return the userRole
	 */
	BCnUserRole getUserRole();

	/**
	 * @return the mandantNames
	 */
	String getMandantNames();

	/**
	 * @return the email
	 */
	String getEmail();

	/**
	 * @return the phone
	 */
	String getPhone();

	/**
	 * @return is confidential data accessible
	 */
	boolean isConfidentialDataAccessible();

}
