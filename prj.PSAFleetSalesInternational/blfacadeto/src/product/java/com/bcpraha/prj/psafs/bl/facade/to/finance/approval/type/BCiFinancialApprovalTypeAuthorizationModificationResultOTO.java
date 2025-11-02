package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.type;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalTypeAuthorizationModificationResultOTO}
 * </p>
 * <p>
 * Description: Financial approval type modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.06.2022 13:54
 */
@PlTO
public interface BCiFinancialApprovalTypeAuthorizationModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return financial approval type authorization item
	 */
	@Valid
	BCiFinancialApprovalTypeAuthorizationItemOTO getCurrentFinancialApprovalTypeAuthorizationItem();

}
