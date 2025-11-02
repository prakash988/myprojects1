package com.bcpraha.prj.hdsm.bl.facade.session;

import java.util.List;

import com.bcpraha.prj.hdsm.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.hdsm.common.to.session.BCnPortletType;

/**
 * <p>
 * Title: {@link BCiSessionTestParameter}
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
 * @date 6.2.2013 23:32:26
 * @version $Rev: 2252 $
 */
public interface BCiSessionTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets expected display name
	 * 
	 * @return expected display name
	 */
	String getExpectedDisplayName();

	/**
	 * Gets list of expected portlets
	 * 
	 * @return list of expected portlets
	 */
	List<BCnPortletType> expectedPortletList();

	/**
	 * Indicates whether the system message is expected or not
	 * 
	 * @return <code>true</code> if the system message is expected
	 */
	boolean isExpectedSystemMessage();

	/**
	 * SSO ticket
	 *
	 * @return SSO ticket to be used in test
	 */
	String getSsoTicket();

	/**
	 * Expected exception to be thrown.
	 *
	 * @ the Exception
	 */
	Class<? extends Exception> getExpectedException();
}
