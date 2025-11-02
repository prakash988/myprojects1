package com.bcpraha.prj.psafs.bl.common.to.finance.approval.authorization.rule;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBooleanCellValueOTO;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO}
 * </p>
 * <p>
 * Description: financial approval authorization rule mandant restriction cell value OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 27.07.2022 15:43
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleMandantRestrictionCellValueOTO extends BCiBooleanCellValueOTO {

	/**
	 * @return the identifier of the financial approval authorization rule mandant restriction
	 */
	BCcDataId getFinancialApprovalAuthorizationRuleMandantRestrictionId();

	/**
	 * @return the car utilization type
	 */
	BCnCarUtilizationType getCarUtilizationType();

	/**
	 * @return extended value supported
	 */
	boolean isExtendedValueSupported();

	/**
	 * @return extended value
	 */
	String getExtendedValue();

	/**
	 * @return is conflict
	 */
	boolean isConflict();

	/**
	 * @return conflict info
	 */
	String getConflictInfo();
}
