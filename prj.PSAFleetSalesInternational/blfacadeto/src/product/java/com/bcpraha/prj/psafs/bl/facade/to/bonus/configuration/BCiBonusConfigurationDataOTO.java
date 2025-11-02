package com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusCalculationType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusValueType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiBonusConfigurationDataOTO}
 * </p>
 * <p>
 * Description: Bonus Configuration Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 29.07.2021 14:18
 */
@PlTO
@BlTO
public interface BCiBonusConfigurationDataOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * Gets bonus id.
	 *
	 * @return the bonus id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_ID_NULLABLE)
	BCcDataId getBonusId();

	/**
	 * @return the bonus type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_TYPE_NULLABLE)
	BCnBonusType getBonusType();

	/**
	 * @return the bonus calculation type
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DBO_BONUS_ENTITY.BONUS_CALCULATION_TYPE_NULLABLE)
	BCnBonusCalculationType getBonusCalculationType();

	/**
	 * @return the bonus value type
	 */
	@NotNull
	BCnBonusValueType getBonusValueType();

	/**
	 * @return the currency symbol (used with {@link BCnBonusValueType#AMOUNT})
	 */
	@NotNull
	String getCurrencySymbol();

	/**
	 * @return the list of bonus levels
	 */
	@NotNull
	@Valid
	List<BCiBonusLevelOTO> getBonusLevelList();

	/**
	 * @return the maximal number of the bonus levels
	 */
	@NotNull
	Integer getMaximalBonusLevelCount();

	/**
	 * @return the total target volume
	 */
	@Min(0)
	Integer getTotalTargetVolume();

	/**
	 * @return the current volume
	 */
	@Min(0)
	Integer getCurrentVolume();

	/**
	 * @return the current bonus level name
	 */
	String getCurrentBonusLevelName();

	/**
	 * @return the current paid volume
	 */
	@Min(0)
	Integer getCurrentPaidVolume();

	/**
	 * @return the price per car
	 */
	@Min(0)
	BigDecimal getPricePerCar();

	/**
	 * @return thew current paid amount
	 */
	@Min(0)
	BigDecimal getCurrentPaidAmount();

	/**
	 * @return the list of the bonus car models
	 */
	@Valid
	List<BCiBonusCarModelItemOTO> getBonusCarModelList();

	/* Security actions */

	/**
	 * Indicates whether "bonus configuration data" can be modified or not
	 *
	 * @return permission level for the "bonus configuration data" modification
	 */
	BCnPermissionLevel getBonusConfigurationDataModificationPermissionLevel();

	/**
	 * @return the permission level for adding the car model to the list
	 */
	BCnPermissionLevel getBonusCarModelAddingPermissionLevel();

	/* Field securities */

	/**
	 * Indicates whether "current paid volume" field is visible or not
	 *
	 * @return permission level for "current paid volume" field visibility
	 */
	BCnPermissionLevel getCurrentPaidVolumeFieldPermissionLevel();

	/**
	 * Indicates whether "price per car" field can be modified or not
	 *
	 * @return permission level for "price per car" field modification
	 */
	BCnPermissionLevel getPricePerCarFieldPermissionLevel();

	/**
	 * Indicates whether the bonus car model list is visible or not
	 *
	 * @return permission level for the bonus car model list visibility
	 */
	BCnPermissionLevel getViewBonusCarModelListPermissionLevel();

}
