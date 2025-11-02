package com.bcpraha.prj.psafs.bl.facade.to.customer.contract;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiCustomerContractCarModelBonusInfoOTO}
 * </p>
 * <p>
 * Description: Customer contract car model bonus info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2015 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 15. 11. 2015 13:05:46
 */
@PlTO
public interface BCiCustomerContractCarModelBonusInfoOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the car model in the context of the customer contract condition. It can be <code>null</code>
	 * 		for the new car model	records
	 */
	@Nullable(true)
	BCcDataId getCustomerContractConditionCarModelId();

	/**
	 * @return the identifier of the car model. It can be <code>null</code> for the new car model
	 * 		records
	 */
	@Nullable(true)
	BCcDataId getCarModelId();

	/**
	 * @return the car model type. It can be <code>null</code> for the new car model records
	 */
	@Nullable(true)
	BCnCarModelType getCarModelType();

	/**
	 * @return the name of the car model
	 */
	@Nullable(value = BCcgTOConstraintMetadata.LCU_CONTRACT_CONDITION_CAR_MODEL_ENTITY.CAR_MODEL_ID_NULLABLE)
	String getCarModelName();

	/**
	 * @return the comment for the car model
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.CAR_MODEL_COMMENT_NULLABLE)
	String getCarModelComment();

	/**
	 * @return the discount
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DCU_CONTRACT_CAR_MODEL_BONUS_ENTITY.DISCOUNT_NULLABLE)
	BigDecimal getDiscount();

}
