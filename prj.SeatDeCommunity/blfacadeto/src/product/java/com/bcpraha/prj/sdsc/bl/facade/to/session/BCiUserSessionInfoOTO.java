package com.bcpraha.prj.sdsc.bl.facade.to.session;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.system.BCnApplicationModule;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserRole;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiCompetitionMenuItemOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemMessageOTO;
import com.bcpraha.prj.sdsc.bl.facade.to.system.BCiSystemNotificationOTO;

/**
 * <p>
 * Title: {@link BCiUserSessionInfoOTO}
 * </p>
 * <p>
 * Description: User session info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 1237 $
 * @date 4.2.2013 18:53:34
 */
@PlTO
public interface BCiUserSessionInfoOTO extends BCiOutputDataObject {

	/**
	 * Gets identifier of the user
	 *
	 * @return identifier of the user
	 */
	BCcDataId getUserId();

	/**
	 * Gets identifier of the dealer
	 *
	 * @return identifier of the dealer
	 */
	BCcDataId getDealerId();

	/**
	 * Gets user display name (userName+userRole)
	 *
	 * @return user display name
	 */
	String getDisplayName();

	/**
	 * Gets user role
	 *
	 * @return user role
	 */
	BCnUserRole getUserRole();

	/**
	 * @return the department
	 */
	BCnDepartment getDepartment();

	/**
	 * @return user image id (memberImageId)
	 */
	BCcDataId getMemberImageId();
	/* HPTASK simon.kohout 13.11.2018 9:55 all users are members? all have image?  */

	/**
	 * @return user name
	 */
	String getMemberName();

	/**
	 * Gets the system message if it has to be shown to the user; otherwise <code>null</code>
	 *
	 * @return system message
	 */
	BCiSystemMessageOTO getSystemMessage();

	/**
	 * @return system notification list
	 */
	List<BCiSystemNotificationOTO> getSystemNotificationList();

	/**
	 * @return competition menu list
	 */
	List<BCiCompetitionMenuItemOTO> getCompetitionMenuList();

	/**
	 * @return maintenance info
	 */
	@Valid
	BCiMaintenanceInfoOTO getMaintenanceInfo();

	/**
	 * Gets application module
	 *
	 * @return application module
	 */
	BCnApplicationModule getApplicationModule();


	/* Action securities */

	/**
	 * Gets permission levels
	 *
	 * @return permission levels for the actions accessible from the main menu
	 */
	BCiUserActionPermissionsOTO getUserActionPermissions();

}
