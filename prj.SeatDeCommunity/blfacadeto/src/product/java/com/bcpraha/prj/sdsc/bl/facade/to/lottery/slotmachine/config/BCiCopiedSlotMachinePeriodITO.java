package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCopiedSlotMachinePeriodITO}
 * </p>
 * <p>
 * Description: Copied slot machine period ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.11.2017 10:09
 */
@PlTO
public interface BCiCopiedSlotMachinePeriodITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the competition
	 */
	@Nullable(value = false)
	BCcDataId getCompetitionId();

	/**
	 * @return the identifier of the slot machine period
	 */
	@Nullable(value = false)
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return period name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_LENGTH)
	String getPeriodName();

	/**
	 * @return the start date of the lottery period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return the end date of the lottery period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

}
