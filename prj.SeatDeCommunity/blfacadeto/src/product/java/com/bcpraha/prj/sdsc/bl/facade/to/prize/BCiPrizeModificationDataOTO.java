package com.bcpraha.prj.sdsc.bl.facade.to.prize;

import java.util.Date;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiPrizeModificationDataOTO}
 * </p>
 * <p>
 * Description: Prize modification data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2019 14:57
 */
@PlTO
public interface BCiPrizeModificationDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets identifier of the prize
	 *
	 * @return identifier of the prize
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.PRIZE_ID_NULLABLE)
	BCcDataId getPrizeId();

	/**
	 * @return the name of the prize
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_NAME_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_NAME_LENGTH)
	String getPrizeName();

	/**
	 * @return is active
	 */
	boolean isActive();

	/**
	 * @return prize available at
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_DEFINITION_ENTITY.PRIZE_AVAILABLE_AT_NULLABLE)
	Date getPrizeAvailableAt();

	/**
	 * @return the date/time when the prize was won
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.WON_AT_NULLABLE)
	Date getWonAt();

	/**
	 * @return won by
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.SALESMAN_ID_NULLABLE)
	BCiKeyValueOTO<BCcDataId, String> getSalesman();

	/**
	 * @return prize count
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.PRIZE_COUNT_NULLABLE)
	Integer getPrizeCount();

	/**
	 * @return is refused
	 */
	boolean isPrizeRefused();

	/**
	 * @return description
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.DESCRIPTION_NULLABLE)
	@Size(max = BCcgTOConstraintMetadata.DSC_PRIZE_ENTITY.DESCRIPTION_LENGTH)
	String getDescription();

	/* Field permission */

	/**
	 * @return permission for "salesman" field modification
	 */
	BCnPermissionLevel getPrizeSalesmanModificationPermissionLevel();

	/**
	 * @return permission for "isRefused" field modification
	 */
	BCnPermissionLevel getIsPrizeRefusedModificationPermissionLevel();

	/**
	 * @return permission for "prizeCount" field modification
	 */
	BCnPermissionLevel getPrizeCountModificationPermissionLevel();
}
