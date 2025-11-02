package com.bcpraha.prj.sdsc.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiMailingListTestParameter}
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
 * @date 15.03.2024 9:59
 */
public interface BCiMailingListTestParameter extends BCiExpectedExceptionsProvider<BCiMailingListExpectedExceptions> {

	/**
	 * @return mailing list id
	 */
	BCcDataId getMailingListId();

	/**
	 * @return mailing list item id
	 */
	BCcDataId getMailingListItemId();

	/**
	 * @return email
	 */
	String getEmail();

	/**
	 * @return expected mailing list count
	 */
	Integer getExpectedMailingListCount();

	/**
	 * @return expected mailing list widget list
	 */
	List<BCnWidgetType> getExpectedMailingListWidgetList();
}
