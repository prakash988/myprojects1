package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnPortletType;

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
 * @version $Rev$
 */
public class BCcSessionTestParameter extends BCcCommonTestParameter implements BCiSessionTestParameter {

	private final String expectedDisplayName;
	private final List<BCnPortletType> expectedPortletList;
	private final boolean expectedSystemMessage;

	/**
	 * Constructs {@link BCcSessionTestParameter}
	 * 
	 * @param aUser Test user
	 * @param aExpectedDisplayName Expected display name
	 * @param aExpectedPortletList Expected list of portlets
	 * @param aIsExpectedSystemMessage Indicates whether the system message is expected or not
	 */
	public BCcSessionTestParameter(
			BCiUserTestParameter aUser,
			String aExpectedDisplayName,
			List<BCnPortletType> aExpectedPortletList,
			boolean aIsExpectedSystemMessage) {
		super(aUser);
		expectedDisplayName = aExpectedDisplayName;
		expectedPortletList = aExpectedPortletList;
		expectedSystemMessage = aIsExpectedSystemMessage;
	}

	@Override
	public String getExpectedDisplayName() {
		return expectedDisplayName;
	}

	@Override
	public List<BCnPortletType> expectedPortletList() {
		return expectedPortletList;
	}

	@Override
	public boolean isExpectedSystemMessage() {
		return expectedSystemMessage;
	}

}
