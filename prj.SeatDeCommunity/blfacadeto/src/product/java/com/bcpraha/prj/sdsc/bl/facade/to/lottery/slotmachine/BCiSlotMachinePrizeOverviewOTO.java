package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeOverviewOTO}
 * </p>
 * <p>
 * Description: Prize carousel OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 2. 8. 2017 11:10:01
 * @version $Rev$
 */
@PlTO
public interface BCiSlotMachinePrizeOverviewOTO extends BCiOutputDataObject {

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
	 * @return prize list
	 */
	@Valid
	List<BCiSlotMachinePrizeImageOTO> getPrizeList();

	/**
	 * @return background image id
	 */
	BCcDataId getBackroundImageId();

}
