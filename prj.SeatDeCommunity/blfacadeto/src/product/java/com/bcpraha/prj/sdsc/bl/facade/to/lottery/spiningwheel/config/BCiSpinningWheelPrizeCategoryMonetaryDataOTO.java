package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import javax.validation.constraints.Min;

import com.bcpraha.common.common.BCiLocalizedEnumOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeCategoryMonetaryDataOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize category monetary data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:20
 */
@PlTO
public interface BCiSpinningWheelPrizeCategoryMonetaryDataOTO extends BCiOutputDataObject {

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getSpinningWheelPrizeCategoryId();

	/**
	 * @return price
	 */
//	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRICE_NULLABLE)
	@Min(value = 0)
	BigDecimal getPrice();

	/**
	 * @return prize refusal deadline type
	 */
//	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_REFUSAL_DEADLINE_TYPE_NULLABLE)
	BCnPrizeRefusalDeadlineType getPrizeRefusalDeadlineType();

	/**
	 * @return refusal decision period
	 */
//	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DECISION_PERIOD_NULLABLE)
	@Min(value = 0)
	Integer getRefusalDecisionPeriod();

	/**
	 * @return prize refusal deadline
	 */
//	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DECISION_PERIOD_NULLABLE)
	Date getPrizeRefusalDeadline();

	/**
	 * @return available refusal deadline type list
	 */
//	@NotNull
	List<BCiLocalizedEnumOTO> getAvailablePrizeRefusalDeadlineTypeList();

	/**
	 * @return prize available at
	 */
//	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_AVAILABLE_AT_NULLABLE)
	Date getPrizeAvailableAt();

	/**
	 * @return prize count
	 */
//	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_COUNT_NULLABLE)
	@Min(value = 1)
	Integer getPrizeCount();

	/**
	 * @return is prize split possible
	 */
	boolean isPrizeSplitPossible();

	/* Field permissions */

	/**
	 * Resolves permission level for spinning wheel prize category price modification
	 *
	 * @return permission level for spinning wheel prize category price modification
	 */
	BCnPermissionLevel getSpinningWheelPrizeCategoryPriceModificationPermissionLevel();

	/**
	 * Resolves permission level for spinning wheel prize category other monetary settings modification
	 *
	 * @return permission level for spinning wheel prize category other monetary settings modification
	 */
	BCnPermissionLevel getSpinningWheelPrizeCategoryOtherMonetarySettingsModificationPermissionLevel();

	/* Activity permissions */

	/**
	 * Indicates whether "spinning wheel prize category monetary" can be modified or not
	 *
	 * @return permission level for the "spinning wheel prize category monetary" modification
	 */
	BCnPermissionLevel getSpinningWheelPrizeCategoryMonetaryDataModificationPermissionLevel();
}
