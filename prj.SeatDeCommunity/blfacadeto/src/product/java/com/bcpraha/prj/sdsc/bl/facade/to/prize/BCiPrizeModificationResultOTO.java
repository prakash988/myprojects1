package com.bcpraha.prj.sdsc.bl.facade.to.prize;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;

/**
 * <p>
 * Title: {@link BCiPrizeModificationResultOTO}
 * </p>
 * <p>
 * Description: Prize modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.05.2019 15:38
 */
@PlTO
public interface BCiPrizeModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return prize record position
	 */
	BCiRecordPositionInResultSetOTO getPrizeRecordPosition();

}
