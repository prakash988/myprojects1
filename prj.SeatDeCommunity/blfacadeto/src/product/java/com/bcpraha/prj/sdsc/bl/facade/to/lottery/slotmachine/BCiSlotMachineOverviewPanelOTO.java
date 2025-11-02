package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachineOverviewPanelOTO}
 * </p>
 * <p>
 * Description: Slot machine overview OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 9. 8. 2017 9:17:24
 * @version $Rev$
 */
@PlTO
public interface BCiSlotMachineOverviewPanelOTO extends BCiOutputDataObject {

	/**
	 * @return title
	 */
	String getTitle();

	/**
	 * @return get prizes border background color
	 */
	BCcDataId getBackgroundImageId();

	/**
	 * @return overview puzzle image id
	 */
	BCcDataId getOverviewPuzzleImageId1();

	/**
	 * @return overview puzzle image id
	 */
	BCcDataId getOverviewPuzzleImageId2();

	/**
	 * @return overview puzzle image id
	 */
	BCcDataId getOverviewPuzzleImageId3();

	/**
	 * @return overview puzzle image id
	 */
	BCcDataId getOverviewPuzzleImageId4();

	/**
	 * @return overview puzzle image id
	 */
	BCcDataId getOverviewPuzzleImageId5();

	/**
	 * @return overview puzzle image id
	 */
	BCcDataId getOverviewPuzzleImageId6();

}
