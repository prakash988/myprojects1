package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiChangedUserITO}
 * </p>
 * <p>
 * Description: User detail ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @version $Rev: 526 $
 * @date 10.6.2013 15:36:12
 */

@PlTO
public interface BCiChangedUserITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	BCcDataId getUserId();

	/**
	 * Gets login name of the user
	 *
	 * @return login name of the user
	 */
	String getLoginName();

	/**
	 * Gets first name of the user
	 *
	 * @return first name of the user
	 */
	String getFirstName();

	/**
	 * Gets last name of the user
	 *
	 * @return first name of the user
	 */
	String getLastName();

	/**
	 * Gets email of the user
	 *
	 * @return email of the user
	 */
	String getEmail();

	/**
	 * Gets phone of the user
	 *
	 * @return phone of the user
	 */
	String getPhone();

	/**
	 * Gets the activity flag
	 *
	 * @return the activity flag
	 */
	Boolean isActive();

	/**
	 * Gets list of user roles
	 *
	 * @return list of user roles
	 */
	@Valid
	List<BCiUserRoleITO> getUserRoleList();

	/**
	 * Gets list of user sales areas
	 *
	 * @return list of user sales areas
	 */
	@Valid
	List<BCiUserSalesAreaITO> getUserSalesAreaList();

}
