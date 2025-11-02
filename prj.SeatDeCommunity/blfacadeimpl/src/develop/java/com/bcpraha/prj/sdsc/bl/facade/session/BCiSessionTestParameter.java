package com.bcpraha.prj.sdsc.bl.facade.session;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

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
 * @version $Rev: 403 $
 * @date 6.2.2013 23:32:26
 */
public interface BCiSessionTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets expected display name
	 *
	 * @return expected display name
	 */
	String getExpectedDisplayName();

	/**
	 * @return highlight id list
	 */
	List<BCcDataId> getExpectedHighlightIdList();

	/**
	 * @return competition id list
	 */
	List<BCcDataId> getExpectedCompetitionIdList();

	/**
	 * Gets expected widget list
	 *
	 * @return expected widget list
	 */
	List<BCnWidgetType> getExpectedHomeWidgetList();

	/**
	 * Gets expected notification count
	 *
	 * @return expected notification count
	 */
	int getExpectedNotificationCount();

	/**
	 * Gets expected exceptions
	 *
	 * @return expected exceptions
	 */
	BCiSessionExpectedExceptions getExpectedExceptions();
}