package com.bcpraha.prj.psafs.bl.facade.to.admin;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;

/**
 * <p>
 * Title: {@link BCiCommonCarModelAttributeOTO}
 * </p>
 * <p>
 * Description: Common car model attribute OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.07.2018 10:44
 */
public interface BCiCommonCarModelAttributeOTO<T> extends BCiOutputDataObject {

	/**
	 * @return car model attribute type
	 */
	@NotNull
	BCnCarModelAttributeType getCarModelAttributeType();

	/**
	 * @return car model attribute assignment type
	 */
	@NotNull
	BCnCarModelAttributeAssignmentType getCarModelAttributeAssignmentType();

	/**
	 * @return car model attribute value list
	 */
	List<T> getValueList();

	/**
	 * @return attribute modifcation permission level
	 */
	BCnPermissionLevel getCarModelAttributeModificationPermissionLevel();
}
