package com.bcpraha.prj.sdsc.pl.view;

import com.bcpraha.prj.sdsc.bl.common.view.BCnViewType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiViewConfigurationOTO;

/**
 * <p>
 * Title: {@link BCiViewConfigurationManager}
 * </p>
 * <p>
 * Description: View configuration manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.11.2018 13:52
 */
public interface BCiViewConfigurationManager {

	/**
	 * Loads view configuration
	 *
	 * @param aViewType view type
	 * @return loaded view configuration
	 */
	BCiViewConfigurationOTO loadViewConfiguration(BCnViewType aViewType);

	//BCiViewConfigurationOTO loadViewConfiguration(BCnPlatformType aPlatformType, BCnViewType aViewType);

}
