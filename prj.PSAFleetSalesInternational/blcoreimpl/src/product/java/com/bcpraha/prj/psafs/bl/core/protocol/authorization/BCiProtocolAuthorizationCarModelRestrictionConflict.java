package com.bcpraha.prj.psafs.bl.core.protocol.authorization;

import java.math.BigDecimal;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationCarModelType;

/**
 * <p>
 * Title: {@link BCiProtocolAuthorizationCarModelRestrictionConflict}
 * </p>
 * <p>
 * Description: Protocol authorization car model restriction conflict
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 03.11.2021 13:59
 */
public interface BCiProtocolAuthorizationCarModelRestrictionConflict {

	/**
	 * @return car model type
	 */
	BCnProtocolAuthorizationCarModelType getCarModelType();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return promo code
	 */
	String getPromoCode();

	/**
	 * @return entered value
	 */
	BigDecimal getRequestedValue();

	/**
	 * @return restriction value (maximal discount / minimal margin)
	 */
	BigDecimal getRestrictionValue();

}
