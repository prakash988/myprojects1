package com.bcpraha.prj.psafs.bl.facade.to.protocol.discount;

import javax.validation.Valid;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelItemOTO;

/**
 * <p>
 * Title: {@link BCiProtocolCarModelBrowseViewOTO}
 * </p>
 * <p>
 * Description: Protocol car model browse view OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 960 $
 * @date 21.10.2020 21:25:34
 */
@PlTO
public interface BCiProtocolCarModelBrowseViewOTO extends BCiBaseDataListOTO<BCiProtocolCarModelItemOTO> {

	/**
	 * @return the information data for the current protocol car model modification, NOT NULL for running transaction
	 */
	@Valid
	BCiProtocolCarModelModificationInfoOTO getProtocolCarModelModificationInfo();

	/**
	 * @return the type of the car model selection, used within the action "add car model"
	 */
	BCnProtocolCarModelSelectionType getCarModelSelectionType();

	/**
	 * @return car model definition type
	 */
	BCnCarModelDefinitionType getCarModelDefinitionType();

	/* Action securities */

	/**
	 * @return the permission level for the protocol car model list exporting
	 */
	BCnPermissionLevel getProtocolCarModelListExportPermissionLevel();

	/**
	 * @return the permission level for the car model adding
	 */
	BCnPermissionLevel getCarModelAddingPermissionLevel();

	/**
	 * @return the permission level for the car model list adding
	 */
	BCnPermissionLevel getCarModelListAddingPermissionLevel();

	/**
	 * @return the permission level for the car model creation
	 */
	BCnPermissionLevel getCarModelCreationPermissionLevel();

}
