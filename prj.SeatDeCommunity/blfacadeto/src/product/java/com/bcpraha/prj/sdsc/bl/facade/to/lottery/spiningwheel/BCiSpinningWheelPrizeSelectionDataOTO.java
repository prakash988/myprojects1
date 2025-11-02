package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeSelectionDataOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize selection data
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
 * @date 10. 8. 2017 15:24:01
 */
@PlTO
public interface BCiSpinningWheelPrizeSelectionDataOTO extends BCiOutputDataObject {

	/**
	 * Gets the title for winners
	 *
	 * @return the title for the selection dialog
	 * 		<code>false</code>
	 */
	String getPrizeCategoryWinnerTitle();

	/**
	 * Gets the title for winners
	 *
	 * @return the title for the selection dialog
	 * 		<code>false</code>
	 */
	String getPrizeCategoryWinnerDescription();

	/**
	 * @return prize list
	 */
	List<BCiSpinningWheelPrizeOTO> getPrizeList();

}
