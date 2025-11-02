package com.bcpraha.prj.psafs.bl.common.to.customer;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.prj.psafs.bl.common.to.mail.BCiCommonDynamicLocalizedMailDataOTO;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalNotificationMailDataOTO}
 * </p>
 * <p>
 * Description: Customer payment term notification mail data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 06.06.2023 14:42
 */
public interface BCiCustomerPaymentTermApprovalNotificationMailDataOTO extends BCiCommonDynamicLocalizedMailDataOTO {

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return bcc
	 */
	String getBcc();

	/**
	 * @return customer name
	 */
	String getCustomerName();

	/**
	 * @return url
	 */
	String getUrl();

	/**
	 * @return url text resource key
	 */
	BCiResourceKey getUrlTextResourceKey();
}
