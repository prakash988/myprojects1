package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiPromoteActionConditionOTO}
 * </p>
 * <p>
 * Description: Promote action attribute OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 26.07.2019 13:44
 */
@PlTO
public interface BCiPromoteActionConditionOTO extends BCiOutputDataObject {

	/**
	 * @return is condition active
	 */
	boolean isConditionActive();

	/**
	 * @return is condition mandatory
	 */
	boolean isMandatory();

	/**
	 * @return condition item list
	 */
	@Valid
	@NotNull
	List<BCiKeyValueOTO<BCcDataId, String>> getConditionItemList();

	/**
	 * @return condition modification permission level
	 */
	BCnPermissionLevel getConditionModificationPermissionLevel();

}
