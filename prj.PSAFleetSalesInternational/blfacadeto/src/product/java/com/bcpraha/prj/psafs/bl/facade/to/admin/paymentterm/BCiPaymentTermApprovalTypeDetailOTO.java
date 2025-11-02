package com.bcpraha.prj.psafs.bl.facade.to.admin.paymentterm;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiPaymentTermApprovalTypeDetailOTO}
 * </p>
 * <p>
 * Description: Payment term approval type data OTO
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
public interface BCiPaymentTermApprovalTypeDetailOTO extends BCiOutputDataObject, BCiMarketContextAwareOTO {

	/**
	 * @return change timestamp
	 */
	@Nullable(value = true)
	Long getChangeTimestamp();

	/**
	 * @return authorization list
	 */
	@Valid
	@NotNull
	List<BCiPaymentTermApprovalTypeAuthorizationItemOTO> getAuthorizationList();

	/* Permission */

	/**
	 * @return modification permission
	 */
	BCnPermissionLevel getPaymentTermApprovalTypeModificationPermissionLevel();
}
