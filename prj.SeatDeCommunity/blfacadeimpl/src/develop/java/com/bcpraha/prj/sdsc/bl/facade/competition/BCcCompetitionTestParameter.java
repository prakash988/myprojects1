package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCcCompetitionTestParameter}
 * </p>
 * <p>
 * Description: Competition Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 1/25/2019 9:22 AM
 */
public class BCcCompetitionTestParameter extends BCcCommonTestParameter implements BCiCompetitionTestParameter {

	private final BCcDataId competitionId;
	private final BCcDataId competitionOverviewId;
	private final List<BCnWidgetType> expectedCompetitionIntroductionViewConfigurationWidgetList;
	private final List<BCnWidgetType> expectedCompetitionInformationViewConfigurationWidgetList;
	private final List<BCnWidgetType> expectedCompetitionRulesViewConfigurationWidgetList;
	private final BCiCompetitionExpectedExceptions competitionExpectedExceptions;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter.
	 * @param aCompetitionId competition id.
	 * @param aCompetitionOverviewId competition overview id
	 * @param aExpectedCompetitionIntroductionViewConfigurationWidgetList competition introduction view configuration expected widget list.
	 * @param aExpectedCompetitionInformationViewConfigurationWidgetList competition information view configuration expected widget list.
	 * @param aExpectedCompetitionRulesViewConfigurationWidgetList competition rules view configuration view configuration expected widget list.
	 * @param aCompetitionExpectedExceptions list of expected exceptions.
	 */
	public BCcCompetitionTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aCompetitionId,
			BCcDataId aCompetitionOverviewId,
			List<BCnWidgetType> aExpectedCompetitionIntroductionViewConfigurationWidgetList,
			List<BCnWidgetType> aExpectedCompetitionInformationViewConfigurationWidgetList,
			List<BCnWidgetType> aExpectedCompetitionRulesViewConfigurationWidgetList,
			BCiCompetitionExpectedExceptions aCompetitionExpectedExceptions) {
		super(aUserTestParameter);
		competitionId = aCompetitionId;
		competitionOverviewId = aCompetitionOverviewId;
		expectedCompetitionIntroductionViewConfigurationWidgetList = aExpectedCompetitionIntroductionViewConfigurationWidgetList;
		expectedCompetitionInformationViewConfigurationWidgetList = aExpectedCompetitionInformationViewConfigurationWidgetList;
		expectedCompetitionRulesViewConfigurationWidgetList = aExpectedCompetitionRulesViewConfigurationWidgetList;
		competitionExpectedExceptions = aCompetitionExpectedExceptions;
	}

	@Override
	public BCcDataId getCompetitionId() {
		return competitionId;
	}

	@Override
	public BCcDataId getCompetitionOverviewId() {
		return competitionOverviewId;
	}

	@Override
	public List<BCnWidgetType> getExpectedCompetitionIntroductionViewConfigurationWidgetList() {
		return expectedCompetitionIntroductionViewConfigurationWidgetList;
	}

	@Override
	public List<BCnWidgetType> getExpectedCompetitionInformationViewConfigurationWidgetList() {
		return expectedCompetitionInformationViewConfigurationWidgetList;
	}

	@Override
	public List<BCnWidgetType> getExpectedCompetitionRulesViewConfigurationWidgetList() {
		return expectedCompetitionRulesViewConfigurationWidgetList;
	}

	@Override
	public BCiCompetitionExpectedExceptions getExpectedExceptions() {
		return competitionExpectedExceptions;
	}
}
