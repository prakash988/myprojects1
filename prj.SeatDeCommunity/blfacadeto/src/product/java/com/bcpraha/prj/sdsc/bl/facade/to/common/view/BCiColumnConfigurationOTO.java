package com.bcpraha.prj.sdsc.bl.facade.to.common.view;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiColumnConfigurationOTO}
 * </p>
 * <p>
 * Description: Column configuration OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 15.11.2018 16:03
 */
@PlTO
public interface BCiColumnConfigurationOTO extends BCiOutputDataObject {

	/**
	 * @return colspan
	 */
	Integer getColSpan();

	/**
	 * @return is flex
	 */
	boolean isFlex();

	/**
	 * @return widget configuration list
	 */
	List<BCiWidgetConfigurationOTO> getWidgetConfigurationList();

}
