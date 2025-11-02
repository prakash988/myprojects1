package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionCarModelBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol Base Condition Car Model Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 27.03.2022 23:28
 */
@PlTO
public interface BCiProtocolBaseConditionCarModelBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolBaseConditionCarModelItemOTO> {

	/**
	 * @return car model definition type
	 */
	BCnCarModelDefinitionType getCarModelDefinitionType();

	/* Action securities */

	/**
	 * @return the permission level for tab modification operations
	 */
	BCnPermissionLevel getProtocolBaseConditionCarModelDataModificationPermissionLevel();

	/**
	 * @return the permission level for the car model adding
	 */
	BCnPermissionLevel getProtocolBaseConditionCarModelAddingPermissionLevel();

	/**
	 * @return the permission level for the protocol base condition car model list exporting
	 */
	BCnPermissionLevel getProtocolBaseConditionCarModelListExportPermissionLevel();

}
