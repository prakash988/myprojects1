package com.bcpraha.prj.psafs.bl.common.to.protocol.condition;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionCarModelItemOTO}
 * </p>
 * <p>
 * Description: ProtocolBaseConditionCarModelItemOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 02-08-2023 08:23
 */
@BlTO
@PlTO
public interface BCiProtocolBaseConditionCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * Gets car model id.
	 *
	 * @return car model ID
	 */
	BCcDataId getCarModelId();

	/**
	 * Gets Protocol Type id.
	 *
	 * @return Protocol Type id.
	 */
	BCcDataId getProtocolTypeId();

	/**
	 * Gets default discount.
	 *
	 * @return default discount
	 */
	BigDecimal getDefaultDiscount();

}
