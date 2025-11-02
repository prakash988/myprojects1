package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationITO}
 * </p>
 * <p>
 * Description: Financial approval authorization ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.06.2022 13:37
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationITO extends BCiInputDataObject {

	/**
	 * @return authorization id
	 */
	BCcDataId getFinancialApprovalAuthorizationId();

	/**
	 * @return is approved
	 */
	boolean isApproved();

	/**
	 * @return comment
	 */
	String getComment();
}
