package com.bcpraha.prj.sdsc.bl.facade.to.admin;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.admin.BCnAdministrationConsoleAction;

/**
 * <p>
 * Title: {@link BCiAdministrationConsoleActionItemOTO}
 * </p>
 * <p>
 * Description: Administration console action item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 14:13
 */
@PlTO
public interface BCiAdministrationConsoleActionItemOTO extends BCiOutputDataObject {

	/**
	 * @return administration console action
	 */
	@NotNull
	BCnAdministrationConsoleAction getAdministrationConsoleAction();

	/**
	 * @return <code>true</code> if the administration console action item is selected
	 */
	boolean isSelected();


	/* Action securities */

	/**
	 * @return permission level for performing administration console action
	 */
	BCnPermissionLevel getAdministrationConsoleActionPerformPermissionLevel();
}
