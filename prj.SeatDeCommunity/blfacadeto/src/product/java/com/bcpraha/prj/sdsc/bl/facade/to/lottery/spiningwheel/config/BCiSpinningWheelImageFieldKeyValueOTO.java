package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelImageFieldKeyValueOTO}
 * </p>
 * <p>
 * Description: Image field descriptor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 16:24
 */
@PlTO
public interface BCiSpinningWheelImageFieldKeyValueOTO extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return field description
	 */
	String getFieldDescription();

	/**
	 * @return spinning wheel field type
	 */
	@NotNull
	BCnSpinningWheelImageFieldType getFieldType();

	/**
	 * @return image info
	 */
	String getImageInfo();
}
