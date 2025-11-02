package com.bcpraha.prj.psafs.bl.core.bonus;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiBonusCoreService}
 * </p>
 * <p>
 * Description: Bonus Core Service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/29/2021 11:49 AM
 */
public interface BCiBonusCoreService {

	/**
	 * Updates bonus.
	 *
	 * @param aSessionUser session user
	 * @param aBonusId Identifier of the bonus
	 */
	void updateBonus(BCiSessionUser aSessionUser, BCcDataId aBonusId);

	/**
	 * @param aBonusId the bonus id
	 */
	void updateBonusPayments(BCcDataId aBonusId);

	/**
	 * Resolves bonus owner
	 *
	 * @param aBonusId the bonus id
	 * @return bonus owner
	 */
	BCcDataId resolveBonusOwner(BCcDataId aBonusId);

	/**
	 * Validates car models
	 *
	 * @param aBonusId the bonus id
	 */
	void validateBonusCarModels(BCcDataId aBonusId);

	/**
	 * Validates car models
	 *
	 * @param aBonusId the bonus id
	 * @param aCarModelIdList car model ids
	 */
	void validateBonusCarModels(BCcDataId aBonusId, List<BCcDataId> aCarModelIdList);

	/**
	 * Resolves is car model relevant
	 *
	 * @param aBonusId the bonus id
	 * @param aCarModelId the car model id
	 * @return is car model relevant for bonus
	 */
	boolean resolveIsBonusCarModelRelevant(BCcDataId aBonusId, BCcDataId aCarModelId);
}
