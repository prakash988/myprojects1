package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPeriodDetailOTO}
 * </p>
 * <p>
 * Description: Spinning wheel period detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 14:40
 */
@PlTO
public interface BCiSpinningWheelPeriodDetailOTO extends BCiVersionable, BCiOutputDataObject {

	/**
	 * @return spinning wheel period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSpinningWheelPeriodId();

	/**
	 * @return is spinning wheel state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SPINNING_WHEEL_PERIOD_STATE_NULLABLE)
	BCnSpinningWheelPeriodState getState();

	/**
	 * @return period name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_LENGTH)
	String getPeriodName();

	/**
	 * @return title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TITLE_LENGTH)
	String getTitle();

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

	/**
	 * Null if all extra actions are hidden
	 *
	 * @return extra security action
	 */
	@Valid
	@Nullable(true)
	BCiSpinningWheelPeriodExtraSecurityActionOTO getExtraSecurityAction();

	/* Activity permissions */

	/**
	 * Indicates whether "period" can be deleted or not
	 *
	 * @return permission level for the "period" deletion
	 */
	BCnPermissionLevel getSpinningWheelPeriodDeletionPermissionLevel();

	/**
	 * Indicates whether "period" can be published or not
	 *
	 * @return permission level for the "period" publication
	 */
	BCnPermissionLevel getSpinningWheelPeriodPublicationPermissionLevel();

	/**
	 * Indicates whether "period" can be withdraw or not
	 *
	 * @return permission level for the "period" withdrawal
	 */
	BCnPermissionLevel getSpinningWheelPeriodWithdrawalPermissionLevel();

	/**
	 * Indicates whether "period" can be validated or not
	 *
	 * @return permission level for the "period" validation
	 */
	BCnPermissionLevel getSpinningWheelPeriodValidationPermissionLevel();

	/* View/Tab permissions */

	/**
	 * @return permission level for accessing period base data
	 */
	BCnPermissionLevel getViewSpinningWheelPeriodBaseDataPermissionLevel();

	/**
	 * @return permission level for accessing rules definition data
	 */
	BCnPermissionLevel getViewSpinningWheelRulesDefinitionDataPermissionLevel();

	/**
	 * @return permission level for accessing prize category list
	 */
	BCnPermissionLevel getViewSpinningWheelPrizeCategoryListPermissionLevel();

	/**
	 * @return spinning wheel preview view permission level
	 */
	BCnPermissionLevel getViewSpinningWheelPreviewPermissionLevel();
}
