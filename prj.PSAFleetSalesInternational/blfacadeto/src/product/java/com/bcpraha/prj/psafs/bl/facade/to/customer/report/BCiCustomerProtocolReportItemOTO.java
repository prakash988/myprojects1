package com.bcpraha.prj.psafs.bl.facade.to.customer.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerProtocolReportItemOTO}
 * </p>
 * <p>
 * Description: customer protocol report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.03.2022 13:27
 */
public interface BCiCustomerProtocolReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return mandant name
	 */
	String getMandantName();

	/**
	 * @return protocol code string
	 */
	String getProtocolCode();

	/**
	 * @return promo code
	 */
	String getPromoCode();

	/**
	 * @return the protocol level
	 */
	String getProtocolLevel();

	/**
	 * @return protocol sales type
	 */
	String getProtocolSalesType();

	/**
	 * @return the formatted valid since date
	 */
	String getValidSinceValue();

	/**
	 * @return the formatted valid until date
	 */
	String getValidUntilValue();

	/**
	 * @return the back color
	 */
	String getBackColor();

	/**
	 * @return the fore color
	 */
	String getForeColor();
}
