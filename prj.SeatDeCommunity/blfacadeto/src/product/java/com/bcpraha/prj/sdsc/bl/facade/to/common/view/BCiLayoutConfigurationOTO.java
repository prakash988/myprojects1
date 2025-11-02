package com.bcpraha.prj.sdsc.bl.facade.to.common.view;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.view.BCnLayoutType;

/**
 * <p>
 * Title: {@link BCiLayoutConfigurationOTO}
 * </p>
 * <p>
 * Description: Layout configuration OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.11.2018 15:59
 */
@PlTO
public interface BCiLayoutConfigurationOTO extends BCiOutputDataObject {

	/**
	 * @return layout type
	 */
	BCnLayoutType getLayoutType();

	/**
	 * @return column configuration list
	 */
	List<BCiColumnConfigurationOTO> getColumnConfigurationList();

}
