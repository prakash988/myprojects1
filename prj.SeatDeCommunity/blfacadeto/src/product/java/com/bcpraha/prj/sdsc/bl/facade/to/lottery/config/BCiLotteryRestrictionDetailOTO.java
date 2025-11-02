package com.bcpraha.prj.sdsc.bl.facade.to.lottery.config;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryRestrictionType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiLotteryRestrictionDetailOTO}
 * </p>
 * <p>
 * Description: Lottery restriction detail
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 17.07.2024 11:51
 */
@PlTO
public interface BCiLotteryRestrictionDetailOTO extends BCiVersionable, BCiOutputDataObject {

	/**
	 * @return lottery restriction id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_RESTRICTION_ID_NULLABLE)
	BCcDataId getLotteryRestrictionId();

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
	 * @return salesman
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.SALESMAN_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getSalesman();

	/**
	 * @return lottery period
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getLotteryPeriod();

	/**
	 * @return prize category
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_RESTRICTION_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getPrizeCategory();

	/* Activity permissions */

	/**
	 * Indicates whether "lottery restriction" can be modified or not
	 *
	 * @return permission level for the "lottery restriction" modified
	 */
	BCnPermissionLevel getLotteryRestrictionModificationPermissionLevel();

	/**
	 * Indicates whether "lottery restriction" can be deleted or not
	 *
	 * @return permission level for the "lottery restriction" deletion
	 */
	BCnPermissionLevel getLotteryRestrictionDeletionPermissionLevel();
}
