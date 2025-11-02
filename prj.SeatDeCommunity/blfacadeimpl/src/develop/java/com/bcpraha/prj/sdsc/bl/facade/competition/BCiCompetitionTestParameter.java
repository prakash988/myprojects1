package com.bcpraha.prj.sdsc.bl.facade.competition;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiCompetitionTestParameter}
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
 * @date 1/25/2019 9:20 AM
 */
public interface BCiCompetitionTestParameter extends BCiCommonTestParameter {

	/**
	 * @return competition id.
	 */
	BCcDataId getCompetitionId();

	/**
	 * @return competition overview id
	 */
	BCcDataId getCompetitionOverviewId();

	/**
	 * @return expected Competition Introduction View Configuration widget list .
	 */
	List<BCnWidgetType> getExpectedCompetitionIntroductionViewConfigurationWidgetList();

	/**
	 * @return expected Competition Information View Configuration widget list.
	 */
	List<BCnWidgetType> getExpectedCompetitionInformationViewConfigurationWidgetList();

	/**
	 * @return expected Competition Rules View Configuration widget list.
	 */
	List<BCnWidgetType> getExpectedCompetitionRulesViewConfigurationWidgetList();

	/**
	 * @return Expected exceptions.
	 */
	BCiCompetitionExpectedExceptions getExpectedExceptions();

}
