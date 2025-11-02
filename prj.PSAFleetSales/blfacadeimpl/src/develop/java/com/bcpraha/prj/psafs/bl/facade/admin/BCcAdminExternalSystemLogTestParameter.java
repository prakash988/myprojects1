package com.bcpraha.prj.psafs.bl.facade.admin;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcAdminExternalSystemLogTestParameter}
 * </p>
 * <p>
 * Description: Admn external system log test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Simon Kohout
 * @date 4. 4. 2014 9:12:12
 * @version $Rev$
 */
public class BCcAdminExternalSystemLogTestParameter implements BCiAdminExternalSystemLogTestParameter {

	private final Integer expectedExternalSystemLogCount;
	private final BCiExpectedExceptions expectedExcpetions;

	/**
	 * Constructs {@link BCcAdminExternalSystemLogTestParameter}
	 * 
	 * @param aExpectedExternalSystemLogCount expected log count
	 * @param aExpectedExceptions expected exception
	 */
	public BCcAdminExternalSystemLogTestParameter(Integer aExpectedExternalSystemLogCount, BCiExpectedExceptions aExpectedExceptions) {
		super();
		expectedExternalSystemLogCount = aExpectedExternalSystemLogCount;
		expectedExcpetions = aExpectedExceptions;
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.prj.psafs.bl.facade.admin.BCiAdminExternalSystemLogTestParameter#getExpectedExternalSystemLogCount()
	 */
	@Override
	public Integer getExpectedExternalSystemLogCount() {
		return expectedExternalSystemLogCount;
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.prj.psafs.bl.facade.admin.BCiAdminExternalSystemLogTestParameter#getExpectedExceptions()
	 */
	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExcpetions;
	}

}
