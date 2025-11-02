package com.bcpraha.prj.psafs.bl.facade.contact;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcContactFacadeTestParameter}
 * </p>
 * <p>
 * Description: Contact facade test parameter implementation
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 16. 12. 2013 14:21:22
 * @version $Rev$
 */
public class BCcContactFacadeTestParameter extends BCcCommonTestParameter implements BCiContactFacadeTestParameter {

	private final BCiContactTestParameter contactTestParameter;
	private final BCiContactPersonTestParameter contactPersonTestParameter;

	/**
	 * Constructs {@link BCcContactFacadeTestParameter}
	 * 
	 * @param aUserTestParameter user test parameter
	 * @param aContactTestParameter contact test parameter
	 * @param aContactPersonTestParameter contact person test parameter
	 */
	public BCcContactFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiContactTestParameter aContactTestParameter,
			BCiContactPersonTestParameter aContactPersonTestParameter) {

		super(aUserTestParameter);
		this.contactTestParameter = aContactTestParameter;
		this.contactPersonTestParameter = aContactPersonTestParameter;
	}

	@Override
	public BCiContactTestParameter getContactTestParameter() {
		return this.contactTestParameter;
	}

	@Override
	public BCiContactPersonTestParameter getContactPersonTestParameter() {
		return this.contactPersonTestParameter;
	}

}
