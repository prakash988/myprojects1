package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineLeverOTO}
 * </p>
 * <p>
 * Description: Slot machine lever OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 7. 8. 2017 9:53:08
 */
@PlTO
public interface BCiSlotMachineLeverOTO extends BCiComponentSkinOTO {

	/**
	 * @return animated background image id
	 */
	BCcDataId getAnimatedBackgroundImageId();

}
