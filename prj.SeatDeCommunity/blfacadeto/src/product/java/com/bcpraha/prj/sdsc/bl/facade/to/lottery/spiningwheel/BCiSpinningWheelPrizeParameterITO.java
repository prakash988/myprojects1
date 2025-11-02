package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeParameterITO}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @version $Rev$
 * @date 14. 8. 2017 11:41:56
 */
@PlTO
public interface BCiSpinningWheelPrizeParameterITO extends BCiInputDataObject {

	/**
	 * @return spinning wheel prize parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	BCcDataId getSpinningWheelPrizeParameterId();

	/**
	 * @return prize parameter definition option id
	 */
	BCcDataId getPrizeParameterDefinitionOptionId();

	/**
	 * @return value
	 */
	String getValue();

}
