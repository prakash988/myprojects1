package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.math.BigDecimal;
import java.util.Map;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCiCarModelITO;

/**
 * <p>
 * Title: {@link BCiCustomerContractCarModelBonusITO}
 * </p>
 * <p>
 * Description: Customer contract car model bonus ITO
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
@PlTO
public interface BCiCustomerContractCarModelBonusITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the car model. It can be <code>null</code> for the new car model
	 * 		records
	 */
	@Nullable(true)
	BCcDataId getCustomerContractConditionCarModelId();

	/**
	 * @return the comment for the car model
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	String getCarModelComment();

	/**
	 * @return the number of cars
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CAR_COUNT_NULLABLE)
	Integer getCarCount();

	/**
	 * @return the discount
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.DISCOUNT_NULLABLE)
	BigDecimal getDiscount();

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
	 * @return the custom car model definition
	 */
	@Valid
	@Nullable(true)
	BCiCarModelITO getCustomCarModel();

	/**
	 * @return identification of the new custom car model
	 */
	@Nullable(true)
	String getNewCustomCarModelIdent();

}
