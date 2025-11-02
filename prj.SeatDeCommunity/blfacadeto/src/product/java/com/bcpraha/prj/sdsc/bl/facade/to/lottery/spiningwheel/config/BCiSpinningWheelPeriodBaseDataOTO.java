package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel.config;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelTheme;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPeriodBaseDataOTO}
 * </p>
 * <p>
 * Description: Spinning wheel period base data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 16.07.2024 16:08
 */
@PlTO
@BlTO
public interface BCiSpinningWheelPeriodBaseDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return spinning wheel period id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	BCcDataId getSpinningWheelPeriodId();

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

	/**
	 * @return top line
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TOP_LINE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TOP_LINE_LENGTH)
	String getTopLine();

	/**
	 * @return title
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TITLE_LENGTH)
	String getTitle();

	/**
	 * @return top line
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SUBTITLE_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SUBTITLE_LENGTH)
	String getSubtitle();

	/**
	 * @return description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.DESCRIPTION_LENGTH)
	String getDescription();

	/**
	 * @return spinning wheel theme
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SPINNING_WHEEL_THEME_NULLABLE)
	BCnSpinningWheelTheme getSpinningWheelTheme();

	/* Activity permissions */

	/**
	 * Indicates whether "spinning wheel period" can be modified or not
	 *
	 * @return permission level for the "spinning wheel period" modification
	 */
	BCnPermissionLevel getSpinningWheelPeriodBaseDataModificationPermissionLevel();
}
