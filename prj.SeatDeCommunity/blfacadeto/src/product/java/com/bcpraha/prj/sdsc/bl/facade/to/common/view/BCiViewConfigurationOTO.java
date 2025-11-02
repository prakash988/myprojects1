package com.bcpraha.prj.sdsc.bl.facade.to.common.view;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;

/**
 * <p>
 * Title: {@link BCiViewConfigurationOTO}
 * </p>
 * <p>
 * Description: View configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.11.2018 15:57
 */
@PlTO
public interface BCiViewConfigurationOTO extends BCiOutputDataObject {

	/**
	 * @return gets view type
	 */
	BCnViewType getViewType();

	/**
	 * @return layout configuration list
	 */
	List<BCiLayoutConfigurationOTO> getLayoutConfigurationList();

}
