package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPromoteActionDataOTO}
 * </p>
 * <p>
 * Description: Promote action data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.02.2020 11:58
 */
@PlTO
public interface BCiPromoteActionDataOTO extends BCiOutputDataObject {

	/**
	 * @return promote action base data
	 */
	@Valid
	@NotNull
	BCiPromoteActionBaseDataOTO getPromoteActionBaseData();

	/**
	 * @return promote action version base data
	 */
	@Valid
	@NotNull
	BCiPromoteActionVersionBaseDataOTO getPromoteActionVersionBaseData();

	/* Action permission */

	/**
	 * Indicates whether "promote action" can be copied or not
	 *
	 * @return permission level for the "promote action" copying
	 */
	BCnPermissionLevel getPromoteActionCopyingPermissionLevel();

	/**
	 * Indicates whether "promote action version" can be copied or not
	 *
	 * @return permission level for the "promote action version" copying
	 */
	BCnPermissionLevel getPromoteActionVersionCreationPermissionLevel();

	/**
	 * Indicates whether "promote action version" can be copied or not
	 *
	 * @return permission level for the "promote action version" copying
	 */
	BCnPermissionLevel getPromoteActionVersionCopyingPermissionLevel();

	/**
	 * Indicates whether "promote action version" can be modified or not
	 *
	 * @return permission level for the "promote action version" modification
	 */
	BCnPermissionLevel getPromoteActionVersionModificationPermissionLevel();

}
