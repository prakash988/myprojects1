package com.bcpraha.prj.sdsc.bl.facade.to.lottery.slotmachine.config;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSlotMachinePeriodDetailOTO}
 * </p>
 * <p>
 * Description: Slot machine period detail OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.09.2017 14:34
 */
@PlTO
public interface BCiSlotMachinePeriodDetailOTO extends BCiVersionable, BCiOutputDataObject {

	/**
	 * @return slot machine period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSlotMachinePeriodId();

	/**
	 * @return is slot machine state
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_PERIOD_STATE_NULLABLE)
	BCnSlotMachinePeriodState getState();

	/**
	 * @return slot machine mode
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_MODE_NULLABLE)
	BCnSlotMachineMode getSlotMachineMode();

	/**
	 * @return period name
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_NAME_LENGTH)
	String getPeriodName();

	/**
	 * @return title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SLOT_MACHINE_INFO_ENTITY.TITLE_LENGTH)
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
	BCiSlotMachinePeriodExtraSecurityActionOTO getExtraSecurityAction();

	/* Activity permissions */

	/**
	 * Indicates whether "period" can be deleted or not
	 *
	 * @return permission level for the "period" deletion
	 */
	BCnPermissionLevel getSlotMachinePeriodDeletionPermissionLevel();

	/**
	 * Indicates whether "period" can be published or not
	 *
	 * @return permission level for the "period" publication
	 */
	BCnPermissionLevel getSlotMachinePeriodPublicationPermissionLevel();

	/**
	 * Indicates whether "period" can be withdraw or not
	 *
	 * @return permission level for the "period" withdrawal
	 */
	BCnPermissionLevel getSlotMachinePeriodWithdrawalPermissionLevel();

	/**
	 * Indicates whether "period" can be validated or not
	 *
	 * @return permission level for the "period" validation
	 */
	BCnPermissionLevel getSlotMachinePeriodValidationPermissionLevel();

	/* View/Tab permissions */

	/**
	 * @return permission level for accessing period base data
	 */
	BCnPermissionLevel getViewSlotMachinePeriodBaseDataPermissionLevel();

	/**
	 * @return permission level for accessing info layout definition data
	 */
	BCnPermissionLevel getViewSlotMachineInfoLayoutDefinitionDataPermissionLevel();

	/**
	 * @return permission level for accessing panel layout definition data
	 */
	BCnPermissionLevel getViewSlotMachinePanelLayoutDefinitionDataPermissionLevel();

	/**
	 * @return permission level for accessing rules definition data
	 */
	BCnPermissionLevel getViewSlotMachineRulesDefinitionDataPermissionLevel();

	/**
	 * @return permission level for accessing overview definition data
	 */
	BCnPermissionLevel getViewSlotMachineOverviewDefinitionDataPermissionLevel();

	/**
	 * @return permission level for accessing prize overview definition data
	 */
	BCnPermissionLevel getViewSlotMachinePrizeOverviewDefinitionDataPermissionLevel();

	/**
	 * @return permission level for accessing prize category list
	 */
	BCnPermissionLevel getViewSlotMachinePrizeCategoryListPermissionLevel();

	/**
	 * @return slot machine preview view permission level
	 */
	BCnPermissionLevel getViewSlotMachinePreviewPermissionLevel();

}
