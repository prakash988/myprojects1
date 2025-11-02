package com.bcpraha.prj.psafs.bl.facade.extsys;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcExternalSystemLogTestParameter}
 * </p>
 * <p>
 * Description: External system log test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Simon Kohout
 * @version $Rev$
 * @date 4. 4. 2014 9:12:12
 */
public class BCcExternalSystemLogTestParameter implements BCiExternalSystemLogTestParameter {

	private final Integer expectedExternalSystemLogCount;
	private final BCiExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcExternalSystemLogTestParameter}
	 *
	 * @param aExpectedExternalSystemLogCount expected log count
	 * @param aExpectedExceptions expected exception
	 */
	public BCcExternalSystemLogTestParameter(Integer aExpectedExternalSystemLogCount, BCiExpectedExceptions aExpectedExceptions) {
		super();
		expectedExternalSystemLogCount = aExpectedExternalSystemLogCount;
		expectedExceptions = aExpectedExceptions;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see BCiExternalSystemLogTestParameter#getExpectedExternalSystemLogCount()
	 */
	@Override
	public Integer getExpectedExternalSystemLogCount() {
		return expectedExternalSystemLogCount;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see BCiExternalSystemLogTestParameter#getExpectedExceptions()
	 */
	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

}
