package com.bcpraha.prj.sdsc.bl.facade.to.admin;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiAdministrationConsoleOTO}
 * </p>
 * <p>
 * Description: Administration console OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.05.2017 14:11
 */
@PlTO
public interface BCiAdministrationConsoleOTO extends BCiOutputDataObject {

	/**
	 * @return server info
	 */
	@NotNull
	String getServerInfo();

	/**
	 * @return action list
	 */
	@Valid
	List<BCiAdministrationConsoleActionItemOTO> getActionList();


	/* Action securities */

	/**
	 * @return permission level for administration console actions perform
	 */
	BCnPermissionLevel getAdministrationConsoleActionsPerformPermissionLevel();

}
