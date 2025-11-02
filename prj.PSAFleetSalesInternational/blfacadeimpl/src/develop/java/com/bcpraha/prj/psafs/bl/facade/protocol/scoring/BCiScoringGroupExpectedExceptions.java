package com.bcpraha.prj.psafs.bl.facade.protocol.scoring;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiScoringGroupExpectedExceptions}
 * </p>
 * <p>
 * Description: Scoring group expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 26.07.2023 9:00
 */
public interface BCiScoringGroupExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected scoring group base data  exception
	 */
	Class<?> getExpectedScoringGroupBaseDataException();

	/**
	 * @return expected scoring group base data for new exception
	 */
	Class<?> getExpectedScoringGroupBaseDataForNewException();

	/**
	 * @return expected scoring group attributes validation exception
	 */
	Class<?> getExpectedScoringGroupAttributesValidationException();

	/**
	 * @return expected available protocol type list exception
	 */
	Class<?> getExpectedAvailableProtocolTypeListException();

	/**
	 * @return expected scoring group protocol types addition exception
	 */
	Class<?> getExpectedScoringGroupProtocolTypesAdditionException();

	/**
	 * @return expected scoring group state modification exception
	 */
	Class<?> getExpectedScoringGroupStateModificationException();

	/**
	 * @return expected scoring groups update exception
	 */
	Class<?> getExpectedScoringGroupsUpdatingException();

	/**
	 * @return expected scoring group history data  exception
	 */
	Class<?> getExpectedScoringGroupHistoryDataException();

}
