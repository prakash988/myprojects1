package com.bcpraha.prj.sdsc.bl.facade.competition;

/**
 * <p>
 * Title: {@link BCiCompetitionExpectedExceptions}
 * </p>
 * <p>
 * Description: Competition Expected Exceptions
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
public interface BCiCompetitionExpectedExceptions {

	/**
	 * @return expected exception for testing modifyCompetitionIntroductionViewConfiguration.
	 */
	Class<?> getExpectedModifyCompetitionIntroductionViewConfigurationException();

	/**
	 * @return expected exception for testing modifyCompetitionInformationViewConfiguration.
	 */
	Class<?> getExpectedModifyCompetitionInformationViewConfigurationException();

	/**
	 * @return expected exception for testing modifyCompetitionRulesViewConfiguration.
	 */
	Class<?> getExpectedModifyCompetitionRulesViewConfigurationException();

	/**
	 * @return expected exception for testing modifyCompetitionSalesmanTrophiesViewConfiguration.
	 */
	Class<?> getExpectedModifyCompetitionSalesmanTrophiesViewConfigurationException();

	/**
	 * @return expected exception get competition overview
	 */
	Class<?> getExpectedGetCompetitionOverviewException();

}
