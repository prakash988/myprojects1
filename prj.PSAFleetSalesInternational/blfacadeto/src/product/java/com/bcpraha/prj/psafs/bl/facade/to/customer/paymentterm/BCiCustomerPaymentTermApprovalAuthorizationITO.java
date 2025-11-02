package com.bcpraha.prj.psafs.bl.facade.to.customer.paymentterm;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerPaymentTermApprovalAuthorizationITO}
 * </p>
 * <p>
 * Description: Customer payment term approval authorization ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.04.2023 0:35
 */
@PlTO
public interface BCiCustomerPaymentTermApprovalAuthorizationITO extends BCiOutputDataObject {

	/**
	 * @return authorization id
	 */
	@Nullable(false)
	BCcDataId getCustomerPaymentTermApprovalAuthorizationId();

	/**
	 * @return is approved
	 */
	boolean isApproved();

	/**
	 * @return comment
	 */
	String getComment();

}
