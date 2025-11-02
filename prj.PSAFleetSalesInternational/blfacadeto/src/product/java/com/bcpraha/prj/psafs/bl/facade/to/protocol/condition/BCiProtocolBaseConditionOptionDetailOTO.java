package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import java.math.BigDecimal;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionOptionDetailOTO}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.09.2022 0:14
 */
@PlTO
public interface BCiProtocolBaseConditionOptionDetailOTO extends BCiOutputDataObject, BCiVersionable {

	/**
	 * @return external car model option id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.PROTOCOL_BASE_CONDITION_OPTION_ID_NULLABLE)
	BCcDataId getProtocolBaseConditionOptionId();

	/**
	 * @return car model option code
	 */
	String getCarModelOptionCode();

	/**
	 * @return car model option name
	 */
	String getCarModelOptionName();

	/**
	 * @return car model option type
	 */
	BCnCarModelOptionType getCarModelOptionType();

	/**
	 * @return car model option category name
	 */
	String getCarModelOptionCategoryName();

	/**
	 * @return discount
	 */
	@Min(BCsCommonConsts.MINIMAL_PROTOCOL_BASE_CONDITION_OPTION_DISCOUNT)
	@Max(BCsCommonConsts.MAXIMAL_PROTOCOL_BASE_CONDITION_OPTION_DISCOUNT)
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_NULLABLE)
	BigDecimal getDiscount();

	/**
	 * @return currency symbol
	 */
	@Nullable(value = false)
	String getCurrencySymbol();

	/* Action permission */

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getProtocolBaseConditionOptionModificationPermissionLevel();

}
