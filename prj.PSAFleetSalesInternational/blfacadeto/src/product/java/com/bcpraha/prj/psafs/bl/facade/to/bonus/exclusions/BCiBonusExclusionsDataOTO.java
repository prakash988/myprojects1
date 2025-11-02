package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBonusExclusionsDataOTO}
 * </p>
 * <p>
 * Description: Bonus Exclusions Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29.07.2021 14:19
 */
@PlTO
@BlTO
public interface BCiBonusExclusionsDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets bonus id.
	 *
	 * @return the bonus id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_ID_NULLABLE)
	BCcDataId getBonusId();

	/**
	 * @return car utilization condition
	 */
	@NotNull
	BCiCarUtilizationExclusionConditionOTO getCarUtilizationExclusionCondition();

	/**
	 * @return customer exclusion condition
	 */
	BCiCustomerExclusionConditionOTO getCustomerExclusionCondition();

	/**
	 * @return customer subsidiary exclusion condition
	 */
	@NotNull
	BCiCustomerSubsidiaryExclusionConditionOTO getCustomerSubsidiaryExclusionCondition();

	/**
	 * @return leaser exclusion condition
	 */
	@NotNull
	BCiLeaserExclusionConditionOTO getLeaserExclusionCondition();

	/**
	 * @return car model exclusion condition
	 */
	@NotNull
	BCiCarModelExclusionConditionOTO getCarModelExclusionCondition();

	/* Security actions */

	/**
	 * Indicates whether "bonus exclusions data" can be modified or not
	 *
	 * @return permission level for the "bonus exclusions data" modification
	 */
	BCnPermissionLevel getBonusExclusionsDataModificationPermissionLevel();
}
