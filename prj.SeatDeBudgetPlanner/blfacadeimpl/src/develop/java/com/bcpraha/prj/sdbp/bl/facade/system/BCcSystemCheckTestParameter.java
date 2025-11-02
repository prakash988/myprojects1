package com.bcpraha.prj.sdbp.bl.facade.system;

import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSystemCheckTestParameter}
 * </p>
 * <p>
 * Description: The system check test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 17.7.2022 22:10:22
 * @version $Rev: 403 $
 */
public class BCcSystemCheckTestParameter extends BCcCommonTestParameter implements BCiSystemCheckTestParameter {

	/**
	 * Constructs {@link BCcSystemCheckTestParameter}
	 * 
	 * @param aUser Test user
	 */
	public BCcSystemCheckTestParameter(BCiUserTestParameter aUser) {
		super(aUser);
	}

}
