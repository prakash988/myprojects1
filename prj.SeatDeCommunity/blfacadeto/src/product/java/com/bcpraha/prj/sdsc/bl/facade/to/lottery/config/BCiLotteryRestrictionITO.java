package com.bcpraha.prj.sdsc.bl.facade.to.lottery.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiLotteryRestrictionITO}
 * </p>
 * <p>
 * Description: Lottery restriction ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:55
 */
@PlTO
public interface BCiLotteryRestrictionITO extends BCiInputDataObject {

	/**
	 * @return restriction type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.RESTRICTION_TYPE_NULLABLE)
	BCnLotteryRestrictionType getRestrictionType();

	/**
	 * @return restriction mode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.RESTRICTION_MODE_NULLABLE)
	BCnLotteryRestrictionMode getRestrictionMode();

	/**
	 * @return salesman id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SALESMAN_ID_NULLABLE)
	BCcDataId getSalesmanId();

	/**
	 * @return lottery period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getLotteryPeriodId();

	/**
	 * @return prize category id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCcDataId getPrizeCategoryId();
}
