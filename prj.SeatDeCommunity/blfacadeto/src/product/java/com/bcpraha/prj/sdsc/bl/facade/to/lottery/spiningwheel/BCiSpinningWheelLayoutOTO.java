package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import java.util.List;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelTheme;

/**
 * <p>
 * Title: {@link BCiSpinningWheelLayoutOTO}
 * </p>
 * <p>
 * Description: Spinning wheel layout OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2024 11:56
 */
@PlTO
public interface BCiSpinningWheelLayoutOTO extends BCiOutputDataObject {

	/**
	 * @return spinnign wheel theme
	 */
	BCnSpinningWheelTheme getSpinningWheelTheme();

	/**
	 * @return top line
	 */
	String getTopLine();

	/**
	 * @return title
	 */
	String getTitle();

	/**
	 * @return subtitle
	 */
	String getSubtitle();

	/**
	 * @return description
	 */
	String getDescription();

	/**
	 * @return slice list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getSpinningWheelSliceList();

}
