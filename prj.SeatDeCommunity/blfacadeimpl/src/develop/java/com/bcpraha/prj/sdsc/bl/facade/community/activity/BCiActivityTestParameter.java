package com.bcpraha.prj.sdsc.bl.facade.community.activity;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiActivityTestParameter}
 * </p>
 * <p>
 * Description: Activity test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 7.12.2016 8:52:48
 * @version $Rev$
 */
public interface BCiActivityTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets member identifier
	 * 
	 * @return member identifier
	 */
	BCcDataId getMemberId();

	/**
	 * @return the expected number of activities
	 */
	Integer getExpectedActivityCount();

	/**
	 * @return expected exceptions
	 */
	BCiActivityExpectedExceptions getExpectedExceptions();

}
