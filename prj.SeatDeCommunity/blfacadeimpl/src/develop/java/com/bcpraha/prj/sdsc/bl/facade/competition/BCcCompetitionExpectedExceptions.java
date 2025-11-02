package com.bcpraha.prj.sdsc.bl.facade.competition;

/**
 * <p>
 * Title: {@link BCcCompetitionExpectedExceptions}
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
 * @date 1/25/2019 9:21 AM
 */
public class BCcCompetitionExpectedExceptions implements BCiCompetitionExpectedExceptions {

	private final Class<?> expectedModifyCompetitionIntroductionViewConfigurationException;
	private final Class<?> expectedModifyCompetitionInformationViewConfigurationException;
	private final Class<?> expectedModifyCompetitionRulesViewConfigurationException;
	private final Class<?> expectedModifyCompetitionSalesmanTrophiesViewConfigurationException;
	private final Class<?> expectedGetCompetitionOverviewException;

	/**
	 * @param aExpectedModifyCompetitionIntroductionViewConfigurationException expected exception
	 * @param aExpectedModifyCompetitionInformationViewConfigurationException expected exception
	 * @param aExpectedModifyCompetitionRulesViewConfigurationException expected exception
	 * @param aExpectedModifyCompetitionSalesmanTrophiesViewConfigurationException expected exception
	 * @param aExpectedGetCompetitionOverviewException expected exception
	 */
	public BCcCompetitionExpectedExceptions(
			Class<?> aExpectedModifyCompetitionIntroductionViewConfigurationException,
			Class<?> aExpectedModifyCompetitionInformationViewConfigurationException,
			Class<?> aExpectedModifyCompetitionRulesViewConfigurationException,
			Class<?> aExpectedModifyCompetitionSalesmanTrophiesViewConfigurationException,
			Class<?> aExpectedGetCompetitionOverviewException) {
		expectedModifyCompetitionIntroductionViewConfigurationException = aExpectedModifyCompetitionIntroductionViewConfigurationException;
		expectedModifyCompetitionInformationViewConfigurationException = aExpectedModifyCompetitionInformationViewConfigurationException;
		expectedModifyCompetitionRulesViewConfigurationException = aExpectedModifyCompetitionRulesViewConfigurationException;
		expectedModifyCompetitionSalesmanTrophiesViewConfigurationException = aExpectedModifyCompetitionSalesmanTrophiesViewConfigurationException;
		expectedGetCompetitionOverviewException = aExpectedGetCompetitionOverviewException;
	}

	@Override
	public Class<?> getExpectedModifyCompetitionIntroductionViewConfigurationException() {
		return expectedModifyCompetitionIntroductionViewConfigurationException;
	}

	@Override
	public Class<?> getExpectedModifyCompetitionInformationViewConfigurationException() {
		return expectedModifyCompetitionInformationViewConfigurationException;
	}

	@Override
	public Class<?> getExpectedModifyCompetitionRulesViewConfigurationException() {
		return expectedModifyCompetitionRulesViewConfigurationException;
	}

	@Override
	public Class<?> getExpectedModifyCompetitionSalesmanTrophiesViewConfigurationException() {
		return expectedModifyCompetitionSalesmanTrophiesViewConfigurationException;
	}

	@Override
	public Class<?> getExpectedGetCompetitionOverviewException() {
		return expectedGetCompetitionOverviewException;
	}
}
