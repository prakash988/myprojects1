package com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential;

/**
 * <p>
 * Title: {@link BCcPotentialVolumePlanningExpectedExceptions}
 * </p>
 * <p>
 * Description: Potential volume planning expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.10.2021 16:02
 */
public class BCcPotentialVolumePlanningExpectedExceptions implements BCiPotentialVolumePlanningExpectedExceptions {

	private final Class<?> expectedGetPotentialVolumePlanOverviewException;
	private final Class<?> expectedGetPotentialVolumePlanTotalDataException;
	private final Class<?> expectedCreatePotentialVolumePlanException;
	private final Class<?> expectedGetPotentialVolumePlanDetailException;
	private final Class<?> expectedGetPotentialVolumePlanningSectionDataException;
	private final Class<?> expectedGetPotentialVolumePlanningSectionDataForNewException;
	private final Class<?> expectedGetChangedPotentialVolumePlanningSectionDataException;
	private final Class<?> expectedCreatePotentialVolumePlanningSectionException;
	private final Class<?> expectedModifyPotentialVolumePlanningSectionException;
	private final Class<?> expectedDeletePotentialVolumePlanningSectionException;
	private final Class<?> expectedCalculatePotentialVolumePlanDataException;
	private final Class<?> expectedPublishPotentialVolumePlanException;
	private final Class<?> expectedFreezePotentialVolumePlanException;
	private final Class<?> expectedValidatePotentialVolumePlanException;
	private final Class<?> expectedGetPotentialVolumePlanReportException;

	/**
	 * @param aExpectedException expected exception
	 */
	public BCcPotentialVolumePlanningExpectedExceptions(Class<?> aExpectedException) {
		expectedGetPotentialVolumePlanOverviewException = aExpectedException;
		expectedGetPotentialVolumePlanTotalDataException = aExpectedException;
		expectedCreatePotentialVolumePlanException = aExpectedException;
		expectedGetPotentialVolumePlanDetailException = aExpectedException;
		expectedGetPotentialVolumePlanningSectionDataException = aExpectedException;
		expectedGetPotentialVolumePlanningSectionDataForNewException = aExpectedException;
		expectedGetChangedPotentialVolumePlanningSectionDataException = aExpectedException;
		expectedCreatePotentialVolumePlanningSectionException = aExpectedException;
		expectedModifyPotentialVolumePlanningSectionException = aExpectedException;
		expectedDeletePotentialVolumePlanningSectionException = aExpectedException;
		expectedCalculatePotentialVolumePlanDataException = aExpectedException;
		expectedPublishPotentialVolumePlanException = aExpectedException;
		expectedFreezePotentialVolumePlanException = aExpectedException;
		expectedValidatePotentialVolumePlanException = aExpectedException;
		expectedGetPotentialVolumePlanReportException = aExpectedException;
	}

	/**
	 * @param aExpectedGetPotentialVolumePlanOverviewException exception
	 * @param aExpectedGetPotentialVolumePlanTotalDataException exception
	 * @param aExpectedCreatePotentialVolumePlanException exception
	 * @param aExpectedGetPotentialVolumePlanDetailException exception
	 * @param aExpectedGetPotentialVolumePlanningSectionDataException exception
	 * @param aExpectedGetPotentialVolumePlanningSectionDataForNewException exception
	 * @param aExpectedGetChangedPotentialVolumePlanningSectionDataException exception
	 * @param aExpectedCreatePotentialVolumePlanningSectionException exception
	 * @param aExpectedModifyPotentialVolumePlanningSectionException exception
	 * @param aExpectedDeletePotentialVolumePlanningSectionException exception
	 * @param aExpectedCalculatePotentialVolumePlanDataException exception
	 * @param aExpectedPublishPotentialVolumePlanException exception
	 * @param aExpectedFreezePotentialVolumePlanException exception
	 * @param aExpectedValidatePotentialVolumePlanException exception
	 * @param aExpectedGetPotentialVolumePlanReportException exception
	 */
	public BCcPotentialVolumePlanningExpectedExceptions(
			Class<?> aExpectedGetPotentialVolumePlanOverviewException, Class<?> aExpectedGetPotentialVolumePlanTotalDataException,
			Class<?> aExpectedCreatePotentialVolumePlanException,
			Class<?> aExpectedGetPotentialVolumePlanDetailException,
			Class<?> aExpectedGetPotentialVolumePlanningSectionDataException,
			Class<?> aExpectedGetPotentialVolumePlanningSectionDataForNewException,
			Class<?> aExpectedGetChangedPotentialVolumePlanningSectionDataException,
			Class<?> aExpectedCreatePotentialVolumePlanningSectionException,
			Class<?> aExpectedModifyPotentialVolumePlanningSectionException,
			Class<?> aExpectedDeletePotentialVolumePlanningSectionException,
			Class<?> aExpectedCalculatePotentialVolumePlanDataException,
			Class<?> aExpectedPublishPotentialVolumePlanException,
			Class<?> aExpectedFreezePotentialVolumePlanException,
			Class<?> aExpectedValidatePotentialVolumePlanException,
			Class<?> aExpectedGetPotentialVolumePlanReportException) {

		expectedGetPotentialVolumePlanOverviewException = aExpectedGetPotentialVolumePlanOverviewException;
		expectedGetPotentialVolumePlanTotalDataException = aExpectedGetPotentialVolumePlanTotalDataException;
		expectedCreatePotentialVolumePlanException = aExpectedCreatePotentialVolumePlanException;
		expectedGetPotentialVolumePlanDetailException = aExpectedGetPotentialVolumePlanDetailException;
		expectedGetPotentialVolumePlanningSectionDataException = aExpectedGetPotentialVolumePlanningSectionDataException;
		expectedGetPotentialVolumePlanningSectionDataForNewException = aExpectedGetPotentialVolumePlanningSectionDataForNewException;
		expectedGetChangedPotentialVolumePlanningSectionDataException = aExpectedGetChangedPotentialVolumePlanningSectionDataException;
		expectedCreatePotentialVolumePlanningSectionException = aExpectedCreatePotentialVolumePlanningSectionException;
		expectedModifyPotentialVolumePlanningSectionException = aExpectedModifyPotentialVolumePlanningSectionException;
		expectedDeletePotentialVolumePlanningSectionException = aExpectedDeletePotentialVolumePlanningSectionException;
		expectedCalculatePotentialVolumePlanDataException = aExpectedCalculatePotentialVolumePlanDataException;
		expectedPublishPotentialVolumePlanException = aExpectedPublishPotentialVolumePlanException;
		expectedFreezePotentialVolumePlanException = aExpectedFreezePotentialVolumePlanException;
		expectedValidatePotentialVolumePlanException = aExpectedValidatePotentialVolumePlanException;
		expectedGetPotentialVolumePlanReportException = aExpectedGetPotentialVolumePlanReportException;
	}

	@Override
	public Class<?> getExpectedGetPotentialVolumePlanOverviewException() {
		return expectedGetPotentialVolumePlanOverviewException;
	}

	@Override
	public Class<?> getExpectedGetPotentialVolumePlanTotalDataException() {
		return expectedGetPotentialVolumePlanTotalDataException;
	}

	@Override
	public Class<?> getExpectedCreatePotentialVolumePlanException() {
		return expectedCreatePotentialVolumePlanException;
	}

	@Override
	public Class<?> getExpectedGetPotentialVolumePlanDetailException() {
		return expectedGetPotentialVolumePlanDetailException;
	}

	@Override
	public Class<?> getExpectedGetPotentialVolumePlanningSectionDataException() {
		return expectedGetPotentialVolumePlanningSectionDataException;
	}

	@Override
	public Class<?> getExpectedGetPotentialVolumePlanningSectionDataForNewException() {
		return expectedGetPotentialVolumePlanningSectionDataForNewException;
	}

	@Override
	public Class<?> getExpectedGetChangedPotentialVolumePlanningSectionDataException() {
		return expectedGetChangedPotentialVolumePlanningSectionDataException;
	}

	@Override
	public Class<?> getExpectedCreatePotentialVolumePlanningSectionException() {
		return expectedCreatePotentialVolumePlanningSectionException;
	}

	@Override
	public Class<?> getExpectedModifyPotentialVolumePlanningSectionException() {
		return expectedModifyPotentialVolumePlanningSectionException;
	}

	@Override
	public Class<?> getExpectedDeletePotentialVolumePlanningSectionException() {
		return expectedDeletePotentialVolumePlanningSectionException;
	}

	@Override
	public Class<?> getExpectedCalculatePotentialVolumePlanDataException() {
		return expectedCalculatePotentialVolumePlanDataException;
	}

	@Override
	public Class<?> getExpectedPublishPotentialVolumePlanException() {
		return expectedPublishPotentialVolumePlanException;
	}

	@Override
	public Class<?> getExpectedFreezePotentialVolumePlanException() {
		return expectedFreezePotentialVolumePlanException;
	}

	@Override
	public Class<?> getExpectedValidatePotentialVolumePlanException() {
		return expectedValidatePotentialVolumePlanException;
	}

	@Override
	public Class<?> getExpectedGetPotentialVolumePlanReportException() {
		return expectedGetPotentialVolumePlanReportException;
	}
}
