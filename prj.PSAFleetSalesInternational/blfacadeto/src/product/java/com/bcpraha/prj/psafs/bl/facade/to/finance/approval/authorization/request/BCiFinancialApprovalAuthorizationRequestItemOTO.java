package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.request;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationState;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.finance.BCnFinancialApprovalState;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiMarketMandantContextAwareOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRequestItemOTO}
 * </p>
 * <p>
 * Description: Financial approval authorization request item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.08.2022 16:41
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRequestItemOTO extends BCiMarketMandantContextAwareOTO, BCiOutputDataObject {

	/**
	 * @return financial approval authorization id
	 */
	BCcDataId getFinancialApprovalAuthorizationId();

	/**
	 * @return authorization code
	 */
	String getFinancialApprovalAuthorizationCode();

	/**
	 * @return authorization type
	 */
	BCnFinancialApprovalAuthorizationType getFinancialApprovalAuthorizationType();

	/**
	 * @return financial approval id
	 */
	BCcDataId getFinancialApprovalId();

	/**
	 * @return the financial approval create date
	 */
	Date getCreatedAt();

	/**
	 * @return car
	 */
	Integer getTotalCarCount();

	/**
	 * @return financial approval state
	 */
	BCnFinancialApprovalState getFinancialApprovalState();

	/**
	 * @return financial approval authorization state
	 */
	BCnFinancialApprovalAuthorizationState getFinancialApprovalAuthorizationState();

}
