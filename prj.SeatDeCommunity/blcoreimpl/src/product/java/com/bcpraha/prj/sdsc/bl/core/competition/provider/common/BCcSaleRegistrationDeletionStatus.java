package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import java.util.Collections;
import java.util.Map;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcSaleRegistrationDeletionStatus}
 * </p>
 * <p>
 * Description: Sale registration deletion status
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.11.2019 11:41
 */
public final class BCcSaleRegistrationDeletionStatus implements BCiSaleRegistrationDeletionStatus {

	private final boolean possibleToDeleteSaleRegistration;
	private final Map<BCcDataId, Boolean> trophySaleEvaluationDeletionPossibilityMap;
	private final Map<BCcDataId, Boolean> lotterySaleEvaluationDeletionPossibilityMap;

	/**
	 * @param aPossibleToDeleteSaleRegistration is possible to delete sale registration
	 * @param aTrophySaleEvaluationDeletionPossibilityMap map
	 * @param aLotterySaleEvaluationDeletionPossibilityMap map
	 */
	public BCcSaleRegistrationDeletionStatus(
			boolean aPossibleToDeleteSaleRegistration,
			Map<BCcDataId, Boolean> aTrophySaleEvaluationDeletionPossibilityMap,
			Map<BCcDataId, Boolean> aLotterySaleEvaluationDeletionPossibilityMap) {
		possibleToDeleteSaleRegistration = aPossibleToDeleteSaleRegistration;
		trophySaleEvaluationDeletionPossibilityMap = aTrophySaleEvaluationDeletionPossibilityMap != null
				? Collections.unmodifiableMap(aTrophySaleEvaluationDeletionPossibilityMap)
				: null;
		lotterySaleEvaluationDeletionPossibilityMap = aLotterySaleEvaluationDeletionPossibilityMap != null
				? Collections.unmodifiableMap(aLotterySaleEvaluationDeletionPossibilityMap)
				: null;
	}

	@Override
	public boolean isPossibleToDeleteSaleRegistration() {
		return possibleToDeleteSaleRegistration;
	}

	@Override
	public Map<BCcDataId, Boolean> getTrophySaleEvaluationDeletionPossibilityMap() {
		return trophySaleEvaluationDeletionPossibilityMap;
	}

	@Override
	public Map<BCcDataId, Boolean> getLotterySaleEvaluationDeletionPossibilityMap() {
		return lotterySaleEvaluationDeletionPossibilityMap;
	}
}
