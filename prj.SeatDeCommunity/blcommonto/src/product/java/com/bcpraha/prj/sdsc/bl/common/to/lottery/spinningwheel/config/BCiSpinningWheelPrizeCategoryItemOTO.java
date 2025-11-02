package com.bcpraha.prj.sdsc.bl.common.to.lottery.spinningwheel.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeCategoryItemOTO}
 * </p>
 * <p>
 * Description: Lottery prize category item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 10:13
 */
@PlTO(idProperty = "spinningWheelPrizeCategoryId")
@BlTO
public interface BCiSpinningWheelPrizeCategoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return spinning wheel prize category id
	 */
	BCcDataId getSpinningWheelPrizeCategoryId();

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
