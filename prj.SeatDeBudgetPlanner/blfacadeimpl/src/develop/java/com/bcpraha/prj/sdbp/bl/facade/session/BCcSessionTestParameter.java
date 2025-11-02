package com.bcpraha.prj.sdbp.bl.facade.session;

import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSessionTestParameter}
 * </p>
 * <p>
 * Description: Session test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 6.2.2013 23:34:22
 * @version $Rev: 403 $
 */
public class BCcSessionTestParameter extends BCcCommonTestParameter implements BCiSessionTestParameter {

	private final String expectedDisplayName;

	/**
	 * Constructs {@link BCcSessionTestParameter}
	 * 
	 * @param aUser Test user
	 * @param aExpectedDisplayName Expected display name
	 */
	public BCcSessionTestParameter(BCiUserTestParameter aUser, String aExpectedDisplayName) {
		super(aUser);
		expectedDisplayName = aExpectedDisplayName;
	}

	@Override
	public String getExpectedDisplayName() {
		return expectedDisplayName;
	}
}
