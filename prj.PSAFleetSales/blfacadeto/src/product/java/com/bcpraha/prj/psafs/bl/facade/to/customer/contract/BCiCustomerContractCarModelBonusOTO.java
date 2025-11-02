package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.math.BigDecimal;
import java.util.Map;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerContractCarModelBonusOTO}
 * </p>
 * <p>
 * Description: Customer contract car model bonus OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 10. 1. 2014 15:49:46
 */
@PlTO(idProperty = "customerContractConditionCarModelId")
public interface BCiCustomerContractCarModelBonusOTO extends BCiCustomerContractCarModelBonusInfoOTO {

	/**
	 * @return the number of cars
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CAR_COUNT_NULLABLE)
	Integer getCarCount();

	/**
	 * @return the bonus
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.BONUS_NULLABLE)
	BigDecimal getBonus();

	/**
	 * @return the volume bonus
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.VOLUME_BONUS_NULLABLE)
	BigDecimal getVolumeBonus();

	/**
	 * @return the action bonus
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ACTION_BONUS_NULLABLE)
	BigDecimal getActionBonus();

	/**
	 * @return the comment for the bonus
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.BONUS_COMMENT_NULLABLE)
	String getBonusComment();

	/**
	 * @return the advertising subsidy
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	BigDecimal getAdvertisingSubsidy();

	/**
	 * @return the map of advertising subsidy steps
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.ADVERTISING_SUBSIDY_NULLABLE)
	Map<String, BigDecimal> getAdvertisingSubsidyMap();

	/**
	 * @return the action code
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.ACTION_CODE_NULLABLE)
	String getActionCode();

	/**
	 * @return car model name tooltip
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	String getCarModelNameTooltip();

	/**
	 * Indicates whether any car bonus application has been applied for this car model within the
	 * customer contract period
	 *
	 * @return <code>true</code> if any car bonus application has been applied; otherwise
	 * 		<code>false</code>
	 */
	boolean isCarBonusApplicationApplied();

	/**
	 * Indicates whether the car count value is required when the discount is set
	 *
	 * @return <code>true</code> if the car count value is required; otherwise <code>false</code>
	 */
	boolean isCarCountRequired();

	/* Action securities */

	/**
	 * Indicates whether "car model" can be modified or not
	 *
	 * @return permission level for the "car model" modification
	 */
	BCnPermissionLevel getCarModelModificationPermissionLevel();

	/**
	 * Indicates whether "car model" can be removed or not
	 *
	 * @return permission level for the "car model" removal
	 */
	BCnPermissionLevel getCarModelRemovalPermissionLevel();

	/**
	 * Indicates whether a "affected lcdv codes report" can be generated
	 *
	 * @return permission level for the "affected lcdv codes report" can be generated
	 */
	BCnPermissionLevel getCarModelAffectedLcdvCodesReportGenerationPermissionLevel();

	/* Field securities */

	/**
	 * Indicates whether "car model comment" can be modified or not
	 *
	 * @return permission level for the "car model comment" modification
	 */
	BCnPermissionLevel getCarModelCommentModificationPermissionLevel();

	/**
	 * Indicates whether "car count" can be modified or not
	 *
	 * @return permission level for the "car count" modification
	 */
	BCnPermissionLevel getCarCountModificationPermissionLevel();

	/**
	 * Indicates whether "discount" can be modified or not
	 *
	 * @return permission level for the "discount" modification
	 */
	BCnPermissionLevel getDiscountModificationPermissionLevel();

	/**
	 * Indicates whether "bonus" can be modified or not
	 *
	 * @return permission level for the "bonus" modification
	 */
	BCnPermissionLevel getBonusModificationPermissionLevel();

	/**
	 * Indicates whether "volume bonus" can be modified or not
	 *
	 * @return permission level for the "volume bonus" modification
	 */
	BCnPermissionLevel getVolumeBonusModificationPermissionLevel();

	/**
	 * Indicates whether "action bonus" can be modified or not
	 *
	 * @return permission level for the "action bonus" modification
	 */
	BCnPermissionLevel getActionBonusModificationPermissionLevel();

	/**
	 * Indicates whether "bonus comment" can be modified or not
	 *
	 * @return permission level for the "bonus comment" modification
	 */
	BCnPermissionLevel getBonusCommentModificationPermissionLevel();

	/**
	 * Indicates whether "advertising subsidy" can be modified or not
	 *
	 * @return permission level for the "advertising subsidy" modification
	 */
	BCnPermissionLevel getAdvertisingSubsidyModificationPermissionLevel();

	/**
	 * Indicates whether "advertising subsidy steps" can be modified or not
	 *
	 * @return permission level for the "advertising subsidy steps" modification
	 */
	BCnPermissionLevel getAdvertisingSubsidyStepsModificationPermissionLevel();

	/**
	 * Indicates whether "advertising subsidy" can be modified or not
	 *
	 * @return permission level for the "advertising subsidy" modification
	 */
	BCnPermissionLevel getOriginalAdvertisingSubsidyModificationPermissionLevel();

	/**
	 * Indicates whether "action code" can be modified or not
	 *
	 * @return permission level for the "action code" modification
	 */
	BCnPermissionLevel getActionCodeModificationPermissionLevel();

}
