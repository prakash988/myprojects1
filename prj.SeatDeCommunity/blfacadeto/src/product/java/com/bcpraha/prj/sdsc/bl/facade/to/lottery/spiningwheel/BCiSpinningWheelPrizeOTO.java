package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize OTO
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
 * @date 10. 8. 2017 15:46:50
 */
@PlTO
public interface BCiSpinningWheelPrizeOTO extends BCiOutputDataObject {

	/**
	 * @return is prize selected
	 */
	boolean isSelected();

	/**
	 * Gets the identifier of the lottery prize
	 *
	 * @return the identifier of the lottery prize
	 */
	BCcDataId getLotteryPrizeId();

	/**
	 * Gets the lottery prize name
	 *
	 * @return the lottery prize name
	 */
	String getPrizeName();

	/**
	 * Gets the lottery prize code
	 *
	 * @return the lottery prize code
	 */
	String getPrizeDescription();

	/**
	 * @return prize image id
	 */
	BCcDataId getPrizeImageId();

	/**
	 * @return parameters required flag
	 */
	boolean isParametersRequired();

	/**
	 * @return prize selection permission level
	 */
	BCnPermissionLevel getPrizeSelectionPermissionLevel();

}
