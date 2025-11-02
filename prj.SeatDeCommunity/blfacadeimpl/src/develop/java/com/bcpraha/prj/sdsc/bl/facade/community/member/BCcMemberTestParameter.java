package com.bcpraha.prj.sdsc.bl.facade.community.member;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCcMemberTestParameter}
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
 * @date 17. 10. 2016 22:10:03
 */
public class BCcMemberTestParameter extends BCcCommonTestParameter implements BCiMemberTestParameter {

	private final BCcDataId memberId;
	private final BCcDataId sendRequestContactMemberId;
	private final BCcDataId acceptRequestContactMemberId;
	private final BCcDataId refuseRequestContactMemberId;
	private final BCcDataId deleteContactMemberId;
	private final String searchPattern;
	private final Integer expectedMemberCount;
	private final Integer expectedNewMemberCount;
	private final Integer expectedMemberSearchResultCount;
	private final Integer expectedMemberContactCount;
	private final List<BCnWidgetType> expectedMemberWidgetList;

	private final BCiMemberExpectedExceptions expectedExceptions;

	/**
	 * Constructs {@link BCcMemberTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aMemberId identifier of the member
	 * @param aSendRequestContactMemberId identifier of the contact member (for sending of the contact
	 * 		request)
	 * @param aAcceptRequestContactMemberId identifier of the contact member (for accepting the
	 * 		contact request)
	 * @param aRefuseRequestContactMemberId identifier of the contact member (for refusing the contact
	 * 		request)
	 * @param aDeleteContactMemberId identifier of the contact member (for deletion of the contact)
	 * @param aSearchPattern the search pattern
	 * @param aExpectedMemberCount the expected number of the members
	 * @param aExpectedNewMemberCount new member count
	 * @param aExpectedMemberSearchResultCount the expected number of search result the members
	 * @param aExpectedMemberContactCount the expected number of the member contacts
	 * @param aExpectedMemberWidgetList list of expected widgets.
	 * @param aExpectedExceptions expected exceptions
	 */
	public BCcMemberTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aMemberId,
			BCcDataId aSendRequestContactMemberId,
			BCcDataId aAcceptRequestContactMemberId,
			BCcDataId aRefuseRequestContactMemberId,
			BCcDataId aDeleteContactMemberId,
			String aSearchPattern,
			Integer aExpectedMemberCount,
			Integer aExpectedNewMemberCount, Integer aExpectedMemberSearchResultCount,
			Integer aExpectedMemberContactCount,
			List<BCnWidgetType> aExpectedMemberWidgetList,
			BCiMemberExpectedExceptions aExpectedExceptions) {
		super(aUserTestParameter);

		memberId = aMemberId;
		sendRequestContactMemberId = aSendRequestContactMemberId;
		acceptRequestContactMemberId = aAcceptRequestContactMemberId;
		refuseRequestContactMemberId = aRefuseRequestContactMemberId;
		deleteContactMemberId = aDeleteContactMemberId;
		searchPattern = aSearchPattern;
		expectedMemberCount = aExpectedMemberCount;
		expectedNewMemberCount = aExpectedNewMemberCount;
		expectedMemberContactCount = aExpectedMemberContactCount;
		expectedMemberSearchResultCount = aExpectedMemberSearchResultCount;
		expectedMemberWidgetList = aExpectedMemberWidgetList;

		expectedExceptions = aExpectedExceptions;
	}

	@Override
	public BCcDataId getMemberId() {
		return memberId;
	}

	@Override
	public BCcDataId getSendRequestContactMemberId() {
		return sendRequestContactMemberId;
	}

	@Override
	public BCcDataId getAcceptRequestContactMemberId() {
		return acceptRequestContactMemberId;
	}

	@Override
	public BCcDataId getRefuseRequestContactMemberId() {
		return refuseRequestContactMemberId;
	}

	@Override
	public BCcDataId getDeleteContactMemberId() {
		return deleteContactMemberId;
	}

	@Override
	public String getSearchPattern() {
		return searchPattern;
	}

	@Override
	public Integer getExpectedMemberCount() {
		return expectedMemberCount;
	}

	/**
	 * @return the expectedNewMemberCount
	 */
	@Override
	public Integer getExpectedNewMemberCount() {
		return expectedNewMemberCount;
	}

	@Override
	public Integer getExpectedMemberContactCount() {
		return expectedMemberContactCount;
	}

	@Override
	public List<BCnWidgetType> getExpectedMemberWidgetList() {
		return expectedMemberWidgetList;
	}

	@Override
	public BCiMemberExpectedExceptions getExpectedExceptions() {
		return expectedExceptions;
	}

	@Override
	public Integer getExpectedSearchResultMemberCount() {
		return expectedMemberSearchResultCount;
	}

}
