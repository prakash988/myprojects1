package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiComponentSkinOTO}
 * </p>
 * <p>
 * Description: Component skin OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 2. 8. 2017 10:18:11
 * @version $Rev$
 */
@PlTO
public interface BCiComponentSkinOTO extends BCiOutputDataObject {

	/**
	 * @return top x position
	 */
	Integer getX();

	/**
	 * @return left y position
	 */
	Integer getY();

	/**
	 * @return background image id
	 */
	BCcDataId getBackgroundImageId();

	/**
	 * @return background color code
	 */
	String getBackgroundColor();

}
