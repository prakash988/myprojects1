package com.bcpraha.prj.psafs.ws.svc4c1st;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;

/**
 * <p>
 * Title: {@link BCiC1stProtocolRequestCarModelTO}
 * </p>
 * <p>
 * Description: C1ST Protocol Request Car Model TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 10.02.2023 13:08
 */
public interface BCiC1stProtocolRequestCarModelTO extends BCiOutputDataObject {

	/**
	 * Gets car model code
	 *
	 * @return car model code
	 */
	String getCarModelName();

	/**
	 * Gets car count
	 *
	 * @return car count
	 */
	Integer getCarCount();

	/**
	 * Gets request discount
	 *
	 * @return request discount
	 */
	BigDecimal getRequestDiscount();

	/**
	 * Gets discount comment
	 *
	 * @return discount comment
	 */
	String getDiscountComment();

	/**
	 * Gets protocol request car model state
	 *
	 * @return protocol request car model state
	 */
	BCnProtocolRequestCarModelState getProtocolRequestCarModelState();

	/**
	 * Gets protocol request car model valid since
	 *
	 * @return protocol request car model valid since
	 */
	Date getProtocolRequestCarModelValidSince();

	/**
	 * Gets approved discount
	 *
	 * @return approved discount
	 */
	BigDecimal getApprovedDiscount();

}
