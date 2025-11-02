package com.bcpraha.prj.psafs.bl.common.to.finance.approval;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.mail.BCiCommonDynamicLocalizedMailDataOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalNotificationMailDataOTO}
 * </p>
 * <p>
 * Description: financial approval notification mail data
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 27.09.2022 8:20
 */
public interface BCiFinancialApprovalNotificationMailDataOTO extends BCiCommonDynamicLocalizedMailDataOTO {

	/**
	 * @return financial approval id
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * @return market name
	 */
	String getMarketName();

	/**
	 * @return mandant
	 */
	BCnMandant getMandant();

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
}
