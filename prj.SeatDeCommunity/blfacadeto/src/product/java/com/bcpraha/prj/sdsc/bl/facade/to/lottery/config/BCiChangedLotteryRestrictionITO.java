package com.bcpraha.prj.sdsc.bl.facade.to.lottery.config;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiChangedLotteryRestrictionITO}
 * </p>
 * <p>
 * Description: Changed lottery restriction ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:57
 */
@PlTO
public interface BCiChangedLotteryRestrictionITO extends BCiLotteryRestrictionITO, BCiVersionable {

	/**
	 * @return lottery restriction id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_RESTRICTION_ID_NULLABLE)
	BCcDataId getLotteryRestrictionId();
}
