package com.bcpraha.prj.psafs.bl.facade.system;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiSecurityActionFacadeTestParameter}
 * </p>
 * <p>
 * Description: SecurityActionFacadeTestParameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 03-05-2023 10:46
 */
public interface BCiSecurityActionFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return SecurityActionTestParam
	 */
	BCiSecurityActionTestParameter getSecurityActionTestParameter();
}
