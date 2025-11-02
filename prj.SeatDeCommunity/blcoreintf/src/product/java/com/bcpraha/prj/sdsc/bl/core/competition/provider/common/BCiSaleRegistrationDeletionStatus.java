package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationDeletionStatus}
 * </p>
 * <p>
 * Description: Sale registration deletion result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.11.2019 10:29
 */
public interface BCiSaleRegistrationDeletionStatus {

	/**
	 * @return is possible to delete sale registration
	 */
	boolean isPossibleToDeleteSaleRegistration();

	/**
	 * Gets map with the possibility to delete trophy sale evaluation of the given trophy sale evaluation group
	 *
	 * @return map with possibilities to delete trophy sale evaluation
	 */
	Map<BCcDataId, Boolean> getTrophySaleEvaluationDeletionPossibilityMap();

	/**
	 * Gets map with the possibility to delete lottery sale evaluation of the given lottery sale evaluation group
	 *
	 * @return map with possibilities to delete lottery sale evaluation
	 */
	Map<BCcDataId, Boolean> getLotterySaleEvaluationDeletionPossibilityMap();

}
