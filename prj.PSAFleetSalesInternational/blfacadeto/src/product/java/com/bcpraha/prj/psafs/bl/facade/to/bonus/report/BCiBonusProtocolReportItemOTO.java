package com.bcpraha.prj.psafs.bl.facade.to.bonus.report;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiBonusProtocolReportItemOTO}
 * </p>
 * <p>
 * Description: bonus protocol report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/29/2022 2:27 PM
 */
public interface BCiBonusProtocolReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol code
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
	 * @return protocol state
	 */
	String getProtocolState();
}
