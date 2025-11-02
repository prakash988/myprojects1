package com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPaymentTermApprovalTypeITO}
 * </p>
 * <p>
 * Description: Payment term approval type data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 05.04.2023 16:21
 */
@PlTO
public interface BCiPaymentTermApprovalTypeITO extends BCiInputDataObject {

	/**
	 * @return market id
	 */
	@NotNull
	BCcDataId getMarketId();

	/**
	 * @return change timestamp
	 */
	Long getChangeTimestamp();

	/**
	 * @return authorization list
	 */
	@Valid
	@NotNull
	List<BCiPaymentTermApprovalTypeAuthorizationItemITO> getAuthorizationList();
}
