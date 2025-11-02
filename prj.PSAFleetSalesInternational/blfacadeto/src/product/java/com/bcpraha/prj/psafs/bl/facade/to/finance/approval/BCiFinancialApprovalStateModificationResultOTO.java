package com.bcpraha.prj.psafs.bl.facade.to.finance.approval;

import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalStateModificationResultOTO}
 * </p>
 * <p>
 * Description: Financial Approval State Modification Result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 20.06.2022 10:46
 */
@PlTO
@BlTO
public interface BCiFinancialApprovalStateModificationResultOTO extends BCiModificationResultOTO {

	/**
	 * Determines whether the "is international" flag must be decided by user
	 *
	 * @return is international flag needed
	 */
	boolean getIsManualInternationalFlagNeeded();

}
