package com.bcpraha.prj.sdsc.bl.facade.participation;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCcParticipationTestParameter}
 * </p>
 * <p>
 * Description: Participation test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.01.2019 15:45
 */
public class BCcParticipationTestParameter extends BCcCommonTestParameter implements BCiParticipationTestParameter {

	private final BCcDataId agreementId;
	private final String saleCompetitionEmail;
	private final BCnSalesmanType salesmanType;
	private final Integer expectedUserBrowseViewCount;
	private final List<BCnWidgetType> expectedParticipationWidgetList;
	private final List<BCnWidgetType> expectedDealerParticipationWidgetList;
	private final List<BCnWidgetType> expectedUserListWidgetList;
	private final BCiParticipationExpectedException expectedException;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aAgreementId agreement id
	 * @param aSaleCompetitionEmail email
	 * @param aSalesmanType salesman type
	 * @param aExpectedUserBrowseViewCount expected user browse view count
	 * @param aExpectedParticipationWidgetList widget list
	 * @param aExpectedDealerParticipationWidgetList dealer widget list
	 * @param aExpectedUserListWidgetList widget list
	 * @param aExpectedException expected exceptions
	 */
	public BCcParticipationTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aAgreementId,
			String aSaleCompetitionEmail,
			BCnSalesmanType aSalesmanType,
			Integer aExpectedUserBrowseViewCount,
			List<BCnWidgetType> aExpectedParticipationWidgetList,
			List<BCnWidgetType> aExpectedDealerParticipationWidgetList,
			List<BCnWidgetType> aExpectedUserListWidgetList,
			BCiParticipationExpectedException aExpectedException) {
		super(aUserTestParameter);
		agreementId = aAgreementId;
		saleCompetitionEmail = aSaleCompetitionEmail;
		salesmanType = aSalesmanType;
		expectedUserBrowseViewCount = aExpectedUserBrowseViewCount;
		expectedParticipationWidgetList = aExpectedParticipationWidgetList;
		expectedDealerParticipationWidgetList = aExpectedDealerParticipationWidgetList;
		expectedUserListWidgetList = aExpectedUserListWidgetList;
		expectedException = aExpectedException;
	}

	@Override
	public BCcDataId getAgreementId() {
		return agreementId;
	}

	@Override
	public String getSaleCompetitionEmail() {
		return saleCompetitionEmail;
	}

	@Override
	public BCnSalesmanType getSalesmanType() {
		return salesmanType;
	}

	@Override
	public Integer getExpectedUserBrowseViewCount() {
		return expectedUserBrowseViewCount;
	}

	@Override
	public List<BCnWidgetType> getExpectedParticipationWidgetList() {
		return expectedParticipationWidgetList;
	}

	@Override
	public List<BCnWidgetType> getExpectedDealerParticipationWidgetList() {
		return expectedDealerParticipationWidgetList;
	}

	@Override
	public List<BCnWidgetType> getExpectedUserListWidgetList() {
		return expectedUserListWidgetList;
	}

	@Override
	public BCiParticipationExpectedException getExpectedException() {
		return expectedException;
	}
}
