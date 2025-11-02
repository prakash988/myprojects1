package com.bcpraha.prj.sdsc.bl.common.to.lottery.slotmachine.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeCategoryItemOTO}
 * </p>
 * <p>
 * Description: Lottery prize category item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:43
 */
@PlTO(idProperty = "slotMachinePrizeCategoryId")
@BlTO
public interface BCiSlotMachinePrizeCategoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return slot machine prize category id
	 */
	BCcDataId getSlotMachinePrizeCategoryId();

	/**
	 * @return prize category name
	 */
	String getPrizeCategoryName();

	/**
	 * @return description
	 */
	String getPrizeCategoryDescription();

	/**
	 * @return extra draw
	 */
	boolean isExtraDraw();

	/**
	 * @return prize total count
	 */
	Integer getPrizeTotalCount();

}
