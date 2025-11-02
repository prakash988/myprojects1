package com.bcpraha.prj.sdsc.bl.facade.session;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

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
 * @version $Rev: 403 $
 * @date 6.2.2013 23:34:22
 */
public class BCcSessionTestParameter extends BCcCommonTestParameter implements BCiSessionTestParameter {

	private final String expectedDisplayName;
	private final List<BCcDataId> expectedHighlightIdList;
	private final List<BCcDataId> expectedCompetitionIdList;
	private final List<BCnWidgetType> expectedHomeWidgetList;
	private final int expectedNotificationCount;
	private final BCiSessionExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcSessionTestParameter}
	 *
	 * @param aUser Test user
	 * @param aExpectedDisplayName Expected display name
	 * @param aExpectedHighlightIdList highlight id list
	 * @param aExpectedCompetitionIdList competition id list
	 * @param aExpectedHomeWidgetList expected home widget list
	 * @param aExpectedNotificationCount expected notification count
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcSessionTestParameter(
			BCiUserTestParameter aUser,
			String aExpectedDisplayName,
			List<BCcDataId> aExpectedHighlightIdList,
			List<BCcDataId> aExpectedCompetitionIdList,
			List<BCnWidgetType> aExpectedHomeWidgetList,
			int aExpectedNotificationCount,
			BCiSessionExpectedExceptions aExpectedExceptions) {
		super(aUser);
		expectedDisplayName = aExpectedDisplayName;
		expectedHighlightIdList = aExpectedHighlightIdList;
		expectedCompetitionIdList = aExpectedCompetitionIdList;
		expectedHomeWidgetList = aExpectedHomeWidgetList;
		expectedNotificationCount = aExpectedNotificationCount;
		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public String getExpectedDisplayName() {
		return expectedDisplayName;
	}

	@Override
	public List<BCcDataId> getExpectedHighlightIdList() {
		return expectedHighlightIdList;
	}

	@Override
	public List<BCcDataId> getExpectedCompetitionIdList() {
		return expectedCompetitionIdList;
	}

	@Override
	public List<BCnWidgetType> getExpectedHomeWidgetList() {
		return expectedHomeWidgetList;
	}

	@Override
	public int getExpectedNotificationCount() {
		return expectedNotificationCount;
	}

	@Override
	public BCiSessionExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}
}
