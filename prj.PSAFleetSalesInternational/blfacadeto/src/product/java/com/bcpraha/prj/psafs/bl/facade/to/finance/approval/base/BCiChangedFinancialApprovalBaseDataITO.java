package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.base;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiChangedFinancialApprovalBaseDataITO}
 * </p>
 * <p>
 * Description: Changed Financial Approval Base Data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 20.04.2022 19:11
 */
@PlTO
public interface BCiChangedFinancialApprovalBaseDataITO extends BCiFinancialApprovalITO, BCiVersionable {

	/**
	 * @return identifier of the financial approval
	 */
	BCcDataId getFinancialApprovalId();
}
