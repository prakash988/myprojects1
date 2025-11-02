package com.bcpraha.prj.psafs.bl.facade.car;

/**
 * <p>
 * Title: {@link BCcCarTestParameter}
 * </p>
 * <p>
 * Description: Car test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 3. 3. 2014 13:17:31
 * @version $Rev$
 */
public class BCcCarTestParameter implements BCiCarTestParameter {

	private final BCiCarExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcCarTestParameter}
	 * 
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcCarTestParameter(BCiCarExpectedExceptions aExpectedExceptions) {
		this.expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCiCarExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}

}
