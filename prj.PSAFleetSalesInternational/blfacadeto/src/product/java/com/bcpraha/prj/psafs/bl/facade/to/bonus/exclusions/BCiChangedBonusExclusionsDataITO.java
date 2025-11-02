package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedBonusExclusionsDataITO}
 * </p>
 * <p>
 * Description: Changed Bonus Exclusions Data ITO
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
public interface BCiChangedBonusExclusionsDataITO extends BCiInputDataObject, BCiVersionable {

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
	@Valid
	BCiCarUtilizationExclusionConditionITO getCarUtilizationExclusionCondition();

	/**
	 * @return customer exclusion condition
	 */
	@Valid
	BCiBonusExclusionListConditionITO getCustomerExclusionCondition();

	/**
	 * @return customer subsidiary exclusion condition
	 */
	@Valid
	BCiBonusExclusionListConditionITO getCustomerSubsidiaryExclusionCondition();

	/**
	 * @return customer subsidiary exclusion condition
	 */
	@Valid
	BCiBonusExclusionListConditionITO getLeaserExclusionCondition();

	/**
	 * @return car model exclusion condition
	 */
	@Valid
	BCiBonusExclusionListConditionITO getCarModelExclusionCondition();

}
