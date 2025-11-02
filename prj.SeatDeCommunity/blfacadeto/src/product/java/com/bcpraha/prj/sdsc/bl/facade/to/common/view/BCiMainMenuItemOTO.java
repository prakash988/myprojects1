package com.bcpraha.prj.sdsc.bl.facade.to.common.view;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnMainMenuType;

/**
 * <p>
 * Title: {@link BCiMainMenuItemOTO}
 * </p>
 * <p>
 * Description: Main menu type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.11.2018 14:32
 */
@PlTO
public interface BCiMainMenuItemOTO extends BCiOutputDataObject {

	/**
	 * @return menu label
	 */
	String getLabel();

	/**
	 * @return main menu type
	 */
	BCnMainMenuType getMainMenuType();

}
