package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;

/**
 * <p>
 * Title: {@link BCiCarModelSetConditionTemplateTestParameter}
 * </p>
 * <p>
 * Description: Car model set condition template test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.08.2018 16:01
 */
public interface BCiCarModelSetConditionTemplateTestParameter {

	/**
	 * @return template type
	 */
	BCnCustomerContractConditionTemplateType getTemplateType();

	/**
	 * @return customer contract type id list
	 */
	List<BCcDataId> getCustomerContractTypeIdList();

}
