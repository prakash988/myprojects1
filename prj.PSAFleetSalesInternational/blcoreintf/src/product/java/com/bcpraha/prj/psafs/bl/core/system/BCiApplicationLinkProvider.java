package com.bcpraha.prj.psafs.bl.core.system;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiApplicationLinkProvider}
 * </p>
 * <p>
 * Description: Application link provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.09.2022 12:35
 */
public interface BCiApplicationLinkProvider {

	/**
	 * @param aFinancialApprovalId financial approval id
	 * @param aMobileApplication mobile application
	 * @return url to financial approval detail
	 */
	String getFinancialApprovalUrl(BCcDataId aFinancialApprovalId, boolean aMobileApplication);

	/**
	 * @param aCustomerPaymentTermApprovalId customer payment term approval id
	 * @param aMobileApplication mobile application
	 * @return url to customer payment term approval detail
	 */
	String getCustomerPaymentTermApprovalUrl(BCcDataId aCustomerPaymentTermApprovalId, boolean aMobileApplication);

	/**
	 * @param aCustomerId customer id
	 * @param aMobileApplication mobile application
	 * @return url to customer detail
	 */
	String getCustomerUrl(BCcDataId aCustomerId, boolean aMobileApplication);

}
