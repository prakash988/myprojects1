package com.bcpraha.prj.psafs.bl.facade.to.car;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiRetailCarPeriodStatisticOTO}
 * </p>
 * <p>
 * Description: Statistics measured for the certain period.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.kunovsky
 * @date 26.2.2014 22:26:29
 * @version $Rev: 477 $
 */
@PlTO
public interface BCiRetailCarPeriodStatisticOTO extends BCiOutputDataObject {

	/**
	 * @return the sales target 
	 */
	Integer getSalesTarget();

	/**
	 * @return current state/count for this month
	 */
	Integer getCurrent();

}
