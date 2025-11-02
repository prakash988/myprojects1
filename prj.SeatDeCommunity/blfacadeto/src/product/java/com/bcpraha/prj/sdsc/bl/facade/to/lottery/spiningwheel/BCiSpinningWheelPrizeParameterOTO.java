package com.bcpraha.prj.sdsc.bl.facade.to.lottery.spiningwheel;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnLotteryPrizeParameterType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSpinningWheelPrizeParameterOTO}
 * </p>
 * <p>
 * Description: Spinning wheel prize parameter OTO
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
 * @date 10. 8. 2017 16:31:52
 */
@PlTO
public interface BCiSpinningWheelPrizeParameterOTO extends BCiOutputDataObject {

	/**
	 * @return spinning wheel prize parameter id
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSC_LOTTERY_PRIZE_PARAM_DEF_ENTITY.LOTTERY_PRIZE_PARAM_DEF_ID_NULLABLE)
	BCcDataId getSpinningWheelPrizeParameterId();

	/**
	 * @return is parameter required
	 */
	boolean isMandatory();

	/**
	 * @return parameter type
	 */
	@NotNull
	BCnLotteryPrizeParameterType getParameterType();

	/**
	 * @return label
	 */
	String getLabel();

	/**
	 * @return value
	 */
	String getValue();

	/**
	 * @return available value list
	 */
	List<BCiKeyValueOTO<BCcDataId, String>> getAvailableValueList();

}
