package com.bcpraha.prj.sdsc.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCcMailingListTestParameter}
 * </p>
 * <p>
 * Description: Mailing list test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 15.03.2024 10:42
 */
public class BCcMailingListTestParameter implements BCiMailingListTestParameter {

	private final BCcDataId mailingListId;
	private final BCcDataId mailingListItemId;
	private final String email;
	private final Integer expectedMailingListCount;
	private final List<BCnWidgetType> expectedMailingListWidgetList;

	private final BCiMailingListExpectedExceptions mailingListExpectedExceptions;

	/**
	 * @param aMailingListId mailing list id
	 * @param aEmail email
	 * @param aExpectedMailingListCount expected mailing list count
	 * @param aMailingListExpectedExceptions expected exceptions
	 */
	public BCcMailingListTestParameter(
			BCcDataId aMailingListId,
			BCcDataId aMailingListItemId,
			String aEmail,
			Integer aExpectedMailingListCount,
			List<BCnWidgetType> aExpectedMailingListWidgetList,
			BCiMailingListExpectedExceptions aMailingListExpectedExceptions) {
		mailingListId = aMailingListId;
		mailingListItemId = aMailingListItemId;
		email = aEmail;
		expectedMailingListCount = aExpectedMailingListCount;
		expectedMailingListWidgetList = aExpectedMailingListWidgetList;
		mailingListExpectedExceptions = aMailingListExpectedExceptions;
	}

	@Override
	public BCcDataId getMailingListId() {
		return mailingListId;
	}

	@Override
	public BCcDataId getMailingListItemId() {
		return mailingListItemId;
	}

	@Override
	public String getEmail() {
		return email;
	}

	@Override
	public Integer getExpectedMailingListCount() {
		return expectedMailingListCount;
	}

	@Override
	public List<BCnWidgetType> getExpectedMailingListWidgetList() {
		return expectedMailingListWidgetList;
	}

	@Override
	public BCiMailingListExpectedExceptions getExpectedExceptions() {
		return mailingListExpectedExceptions;
	}
}
