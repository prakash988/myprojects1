package com.bcpraha.prj.psafs.bl.facade.contact;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCcContactPersonTestParameter}
 * </p>
 * <p>
 * Description: Contact person test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 16. 12. 2013 14:22:07
 * @version $Rev$
 */
public class BCcContactPersonTestParameter implements BCiContactPersonTestParameter {

	private final BCiExpectedExceptions expectedExceptions;
	private final BCcDataId contactPersonId;

	/**
	 * Constructs {@link BCcContactPersonTestParameter}
	 * @param aContactPersonId contact person id
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcContactPersonTestParameter(BCcDataId aContactPersonId, BCiExpectedExceptions aExpectedExceptions) {

		super();
		this.expectedExceptions = aExpectedExceptions;
		this.contactPersonId = aContactPersonId;
	}

	@Override
	public BCiExpectedExceptions getExpectedExceptions() {
		return this.expectedExceptions;
	}

	@Override
	public BCcDataId getContactPersonId() {
		return this.contactPersonId;
	}

}
