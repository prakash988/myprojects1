package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiButtonSkinOTO}
 * </p>
 * <p>
 * Description: Button skin OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 2. 8. 2017 10:39:51
 * @version $Rev$
 */
@PlTO
public interface BCiButtonSkinOTO extends BCiComponentSkinOTO {

	/**
	 * @return disabled background image id
	 */
	BCcDataId getDisabledBackgroundImageId();

	/**
	 * @return pressed background image id
	 */
	BCcDataId getPressedBackgroundImageId();

}
