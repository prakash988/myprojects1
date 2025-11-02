package com.bcpraha.prj.psafs.bl.facade.session;

import java.util.List;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.to.session.BCnPortletType;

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
 * @version $Rev$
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
}
