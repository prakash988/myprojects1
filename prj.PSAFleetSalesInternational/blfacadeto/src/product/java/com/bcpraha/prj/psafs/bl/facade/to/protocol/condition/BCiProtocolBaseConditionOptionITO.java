package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import java.math.BigDecimal;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionOptionITO}
 * </p>
 * <p>
 * Description: Protocol base condition option ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.09.2022 0:17
 */
@PlTO
public interface BCiProtocolBaseConditionOptionITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return protocol base condition option id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.PROTOCOL_BASE_CONDITION_OPTION_ID_NULLABLE)
	BCcDataId getProtocolBaseConditionOptionId();

	/**
	 * @return discount
	 */
	@Min(BCsCommonConsts.MINIMAL_PROTOCOL_BASE_CONDITION_OPTION_DISCOUNT)
	@Max(BCsCommonConsts.MAXIMAL_PROTOCOL_BASE_CONDITION_OPTION_DISCOUNT)
	@Nullable(value = BCcgTOConstraintMetadata.DPR_PROTOCOL_BASE_CONDITION_OPTION_ENTITY.DISCOUNT_NULLABLE)
	BigDecimal getDiscount();
}
