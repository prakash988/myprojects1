package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.math.BigDecimal;
import java.util.Date;

import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnPrizeRefusalDeadlineType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePrizeCategoryMonetaryDataITO}
 * </p>
 * <p>
 * Description: Slot machine prize category monetary data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.05.2019 9:41
 */
@PlTO
@BlTO
public interface BCiSlotMachinePrizeCategoryMonetaryDataITO extends BCiInputDataObject {

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getSlotMachinePrizeCategoryId();

	/**
	 * @return price
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRICE_NULLABLE)
	@Min(value = 0)
	BigDecimal getPrice();

	/**
	 * @return prize refusal deadline type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_REFUSAL_DEADLINE_TYPE_NULLABLE)
	BCnPrizeRefusalDeadlineType getPrizeRefusalDeadlineType();

	/**
	 * @return refusal decision period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DECISION_PERIOD_NULLABLE)
	@Min(value = 0)
	Integer getRefusalDecisionPeriod();

	/**
	 * @return prize refusal deadline
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.REFUSAL_DECISION_PERIOD_NULLABLE)
	Date getPrizeRefusalDeadline();

	/**
	 * @return prize available at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_AVAILABLE_AT_NULLABLE)
	Date getPrizeAvailableAt();

	/**
	 * @return prize count
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_COUNT_NULLABLE)
	@Min(value = 1)
	Integer getPrizeCount();

	/**
	 * @return is prize split possible
	 */
	boolean isPrizeSplitPossible();

}
