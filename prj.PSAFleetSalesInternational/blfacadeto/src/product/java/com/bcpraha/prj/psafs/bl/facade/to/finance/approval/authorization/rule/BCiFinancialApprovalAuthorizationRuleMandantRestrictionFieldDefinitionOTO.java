package com.bcpraha.prj.psafs.bl.facade.to.finance.approval.authorization.rule;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;

/**
 * <p>
 * Title: {@link BCiFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO}
 * </p>
 * <p>
 * Description: The protocol authorization promo code group field definition OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 17.10.2021 22:22
 */
@PlTO
public interface BCiFinancialApprovalAuthorizationRuleMandantRestrictionFieldDefinitionOTO extends BCiOutputDataObject {

	/**
	 * @return car utilization type
	 */
	BCnCarUtilizationType getCarUtilizationType();

	/**
	 * @return the (grouped) field definition list
	 */
	List<BCiGridFieldDefinitionOTO> getFieldDefinitionList();

}
