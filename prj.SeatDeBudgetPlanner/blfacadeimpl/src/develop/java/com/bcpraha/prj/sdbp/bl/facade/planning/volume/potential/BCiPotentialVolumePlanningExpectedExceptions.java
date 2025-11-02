package com.bcpraha.prj.sdbp.bl.facade.planning.volume.potential;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningExpectedExceptions}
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
public interface BCiPotentialVolumePlanningExpectedExceptions {

	/**
	 * @return expected get planning overview exception
	 */
	Class<?> getExpectedGetPotentialVolumePlanOverviewException();

	/**
	 * @return expected get planning data exception
	 */
	Class<?> getExpectedGetPotentialVolumePlanTotalDataException();

	/**
	 * @return expected create potential volume plan exception
	 */
	Class<?> getExpectedCreatePotentialVolumePlanException();

	/**
	 * @return expected get potential volume plan detail exception
	 */
	Class<?> getExpectedGetPotentialVolumePlanDetailException();

	/**
	 * @return expected get potential volume planning section data exception
	 */
	Class<?> getExpectedGetPotentialVolumePlanningSectionDataException();

	/**
	 * @return expected get potential volume planning section data for new exception
	 */
	Class<?> getExpectedGetPotentialVolumePlanningSectionDataForNewException();

	/**
	 * @return expected get changed potential volume planning section data exception
	 */
	Class<?> getExpectedGetChangedPotentialVolumePlanningSectionDataException();

	/**
	 * @return expected create potential volume planning section exception
	 */
	Class<?> getExpectedCreatePotentialVolumePlanningSectionException();

	/**
	 * @return expected modify potential volume planning section exception
	 */
	Class<?> getExpectedModifyPotentialVolumePlanningSectionException();

	/**
	 * @return expected delete potential volume planning section exception
	 */
	Class<?> getExpectedDeletePotentialVolumePlanningSectionException();

	/**
	 * @return expected calculation plan exception
	 */
	Class<?> getExpectedCalculatePotentialVolumePlanDataException();

	/**
	 * @return expected publish plan exception
	 */
	Class<?> getExpectedPublishPotentialVolumePlanException();

	/**
	 * @return expected freeze plan exception
	 */
	Class<?> getExpectedFreezePotentialVolumePlanException();

	/**
	 * @return expected validate plan exception
	 */
	Class<?> getExpectedValidatePotentialVolumePlanException();

	/**
	 * @return expected get potential volume plan report exception
	 */
	Class<?> getExpectedGetPotentialVolumePlanReportException();

}
