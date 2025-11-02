package com.bcpraha.prj.psafs.bl.common.finance;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition}
 * </p>
 * <p>
 * Description: financial approval rule authorization mandant field definition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 28.07.2022 9:37
 */
public interface BCiFinancialApprovalAuthorizationRuleMandantFieldDefinition {

	/**
	 * @return the field identification
	 */
	String getFieldIdent();

	/**
	 * @return the identifier of the mandant
	 */
	BCcDataId getMandantId();

	/**
	 * @return the car utilization type
	 */
	BCnCarUtilizationType getCarUtilizationType();
}
