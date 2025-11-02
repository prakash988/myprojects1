package com.bcpraha.prj.psafs.bl.core.protocol;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;

/**
 * <p>
 * Title: {@link BCiProtocolRequestCarModelEffectiveData}
 * </p>
 * <p>
 * Description: Protocol request car model effective data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.10.2022 15:45
 */
public interface BCiProtocolRequestCarModelEffectiveData {

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return relevant car count
	 */
	Integer getCarCount();

	/**
	 * @return relevant discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return relevant discount type
	 */
	BCnDiscountType getDiscountType();

	/**
	 * @return relevant dealer rest margin
	 */
	BigDecimal getDealerRestMargin();

	/**
	 * @return relevant dealer rest margin amount
	 */
	BigDecimal getDealerRestMarginAmount();
}
