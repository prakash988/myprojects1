package com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO}
 * </p>
 * <p>
 * Description: financial approval authorization rule mandant restriction flat cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 27.07.2022 15:15
 */
@BlTO
public interface BCiFinancialApprovalAuthorizationRuleMandantRestrictionFlatCellValueOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the financial approval authorization rule mandant restriction
	 */
	BCcDataId getFinancialApprovalAuthorizationRuleMandantRestrictionId();

	/**
	 * @return the identifier of the financial approval authorization rule version
	 */
	BCcDataId getFinancialApprovalAuthorizationRuleVersionId();

	/**
	 * @return the identifier of the financial approval authorization rule
	 */
	BCcDataId getFinancialApprovalAuthorizationRuleId();

	/**
	 * @return the identifier of the mandant
	 */
	BCcDataId getMandantId();

	/**
	 * @return the car utilization type
	 */
	BCnCarUtilizationType getCarUtilizationType();

	/**
	 * @return extended value supported
	 */
	boolean isExtendedValueSupported();

	/**
	 * @return the change date
	 */
	Date getChangeDate();
}
