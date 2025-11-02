package com.bcpraha.prj.hdsm.bl.facade.session;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.hdsm.bl.common.system.BCiBenutzerTestParameter;
import com.bcpraha.prj.hdsm.common.to.session.BCnPortletType;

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
 * @version $Rev: 2252 $
 * @date 6.2.2013 23:34:22
 */
public class BCcSessionTestParameter extends BCcCommonTestParameter implements BCiSessionTestParameter {

	private final String expectedDisplayName;
	private final List<BCnPortletType> expectedPortletList;
	private final boolean expectedSystemMessage;

	private final String ssoTicket;
	private Class<? extends Exception> expectedException;

	/**
	 * Constructs {@link BCcSessionTestParameter}
	 *
	 * @param aUser Test user
	 * @param aExpectedDisplayName Expected display name
	 * @param aExpectedPortletList Expected list of portlets
	 * @param aIsExpectedSystemMessage Indicates whether the system message is expected or not
	 * @param aSsoTicket SSO ticket
	 * @param aExpectedException can be set to {@code null}
	 */
	public BCcSessionTestParameter(
			BCiBenutzerTestParameter aUser,
			String aExpectedDisplayName,
			List<BCnPortletType> aExpectedPortletList,
			boolean aIsExpectedSystemMessage,
			String aSsoTicket,
			Class<? extends Exception> aExpectedException) {
		super(aUser);
		expectedDisplayName = aExpectedDisplayName;
		expectedPortletList = aExpectedPortletList;
		expectedSystemMessage = aIsExpectedSystemMessage;
		ssoTicket = aSsoTicket;
		expectedException = aExpectedException;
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

	/**
	 * @return the ssoTicket
	 */
	public String getSsoTicket() {
		return ssoTicket;
	}

	/**
	 * @return the expectedException
	 */
	public Class<? extends Exception> getExpectedException() {
		return expectedException;
	}
}
