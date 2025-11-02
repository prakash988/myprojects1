package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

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
 * Title: {@link BCiSlotMachinePrizeCategoryMonetaryDataOTO}
 * </p>
 * <p>
 * Description: Slot machine prize category monetary data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2019 9:32
 */
@PlTO
public interface BCiSlotMachinePrizeCategoryMonetaryDataOTO extends BCiOutputDataObject {

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getSlotMachinePrizeCategoryId();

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
	 * Resolves permission level for slot machine prize category price modification
	 *
	 * @return permission level for slot machine prize category price modification
	 */
	BCnPermissionLevel getSlotMachinePrizeCategoryPriceModificationPermissionLevel();

	/**
	 * Resolves permission level for slot machine prize category other monetary settings modification
	 *
	 * @return permission level for slot machine prize category other monetary settings modification
	 */
	BCnPermissionLevel getSlotMachinePrizeCategoryOtherMonetarySettingsModificationPermissionLevel();

	/* Activity permissions */

	/**
	 * Indicates whether "slot machine prize category monetary" can be modified or not
	 *
	 * @return permission level for the "slot machine prize category monetary" modification
	 */
	BCnPermissionLevel getSlotMachinePrizeCategoryMonetaryDataModificationPermissionLevel();

}
