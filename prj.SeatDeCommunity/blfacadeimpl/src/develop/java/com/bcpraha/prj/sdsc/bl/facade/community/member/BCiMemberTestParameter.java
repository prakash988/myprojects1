package com.bcpraha.prj.sdsc.bl.facade.community.member;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiMemberTestParameter}
 * </p>
 * <p>
 * Description: Member test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 20.10.2016 22:12:48
 */
public interface BCiMemberTestParameter extends BCiCommonTestParameter {

	/**
	 * Gets member identifier
	 *
	 * @return member identifier
	 */
	BCcDataId getMemberId();

	/**
	 * Gets contact member identifier for sending the contact request
	 *
	 * @return contact member identifier
	 */
	BCcDataId getSendRequestContactMemberId();

	/**
	 * Gets contact member identifier for accepting the contact request
	 *
	 * @return contact member identifier
	 */
	BCcDataId getAcceptRequestContactMemberId();

	/**
	 * Gets contact member identifier for refusing the contact request
	 *
	 * @return contact member identifier
	 */
	BCcDataId getRefuseRequestContactMemberId();

	/**
	 * Gets contact member identifier for deletion of the contact
	 *
	 * @return contact member identifier
	 */
	BCcDataId getDeleteContactMemberId();

	/**
	 * @return the search pattern
	 */
	String getSearchPattern();

	/**
	 * @return the expected number of members
	 */
	Integer getExpectedMemberCount();

	/**
	 * @return the expected number of new members
	 */
	Integer getExpectedNewMemberCount();

	/**
	 * @return the expected search result number of members
	 */
	Integer getExpectedSearchResultMemberCount();

	/**
	 * @return the expected number of member contacts
	 */
	Integer getExpectedMemberContactCount();

	/**
	 * @return expected widget list.
	 */
	List<BCnWidgetType> getExpectedMemberWidgetList();

	/**
	 * @return expected exceptions
	 */
	BCiMemberExpectedExceptions getExpectedExceptions();

}
