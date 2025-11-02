package com.bcpraha.prj.psafs.bl.common.param;

import com.bcpraha.common.test.param.BCcTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcCommonTestParameter}
 * </p>
 * <p>
 * Description: Abstract parent for all test parameters, implements the functionality of indexing
 * parameters
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 28. 11. 2013 9:34:11
 * @version $Rev$
 */
public abstract class BCcCommonTestParameter extends BCcTestParameter implements BCiCommonTestParameter {

	private final BCiUserTestParameter userTestParameter;
	
	/**
	 * Constructs {@link BCcCommonTestParameter}
	 * 
	 * @param aUserTestParameter user test parameter
	 */
	public BCcCommonTestParameter(BCiUserTestParameter aUserTestParameter) {
		this.userTestParameter = aUserTestParameter;
	}
	
	@Override
	public BCiUserTestParameter getUser(){
		return this.userTestParameter;
	}
}
