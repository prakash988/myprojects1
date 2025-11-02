package com.bcpraha.prj.psafs.bl.facade.to.admin;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;

/**
 * <p>
 * Title: {@link BCiCarModelVersionListDetailOTO}
 * </p>
 * <p>
 * Description: Car model default version assignment detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 19.04.2022 9:59
 */
@PlTO
public interface BCiCarModelVersionListDetailOTO extends BCiOutputDataObject {

	/**
	 * @return car model id
	 */
	@NotNull
	BCcDataId getCarModelId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car model definition type
	 */
	BCnCarModelDefinitionType getCarModelDefinitionType();

	/**
	 * @return car line
	 */
	String getCarLineName();

	/**
	 * @return current default lcdv code
	 */
	String getCurrentDefaultCarModelVersionCode();

	/**
	 * @return current car model version name
	 */
	String getCurrentCarModelVersionName();

	/**
	 * @return default car model version selection permission level
	 */
	BCnPermissionLevel getDefaultCarModelVersionSelectionPermissionLevel();

	/**
	 * @return default car model version deselection permission level
	 */
	BCnPermissionLevel getDefaultCarModelVersionDeselectionPermissionLevel();

	/**
	 * @return default car model version modification permission level
	 */
	@Deprecated
	BCnPermissionLevel getDefaultCarModelVersionModificationPermissionLevel();

}
