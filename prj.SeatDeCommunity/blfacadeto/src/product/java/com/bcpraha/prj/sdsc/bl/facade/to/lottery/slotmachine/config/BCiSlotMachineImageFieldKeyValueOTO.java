package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineImageFieldKeyValueOTO}
 * </p>
 * <p>
 * Description: Image field descriptor
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.09.2017 13:41
 */
@PlTO
public interface BCiSlotMachineImageFieldKeyValueOTO  extends BCiKeyValueOTO<BCcDataId, String> {

	/**
	 * @return field description
	 */
	String getFieldDescription();

	/**
	 * @return slot machine field type
	 */
	@NotNull
	BCnSlotMachineImageFieldType getFieldType();

	/**
	 * @return image info
	 */
	String getImageInfo();

}
