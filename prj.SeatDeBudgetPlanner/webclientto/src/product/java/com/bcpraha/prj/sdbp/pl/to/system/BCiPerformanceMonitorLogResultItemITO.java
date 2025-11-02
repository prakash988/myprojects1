package com.bcpraha.prj.sdbp.pl.to.system;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPerformanceMonitorLogResultItemITO}
 * </p>
 * <p>
 * Description: Stress test log result item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10. 1. 2017 9:36:32
 * @version $Rev$
 */
@PlTO
public interface BCiPerformanceMonitorLogResultItemITO extends BCiInputDataObject {

	/**
	 * @return request id
	 */
	@NotNull
	String getRequestId();

	/**
	 * @return start timestamp
	 */
	@NotNull
	Long getStartTimestamp();

	/**
	 * @return end timestamp
	 */
	@NotNull
	Long getEndTimestamp();

}
