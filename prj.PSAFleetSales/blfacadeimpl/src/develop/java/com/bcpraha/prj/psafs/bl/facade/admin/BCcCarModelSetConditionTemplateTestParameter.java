package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;

/**
 * <p>
 * Title: {@link BCcCarModelSetConditionTemplateTestParameter}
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
 * @date 01.08.2018 16:02
 */
public class BCcCarModelSetConditionTemplateTestParameter implements BCiCarModelSetConditionTemplateTestParameter {

	private final BCnCustomerContractConditionTemplateType templateType;
	private final List<BCcDataId> customerContractTypeIdList;

	/**
	 * @param aTemplateType template type
	 * @param aCustomerContractTypeIdList customer contract type id list
	 */
	public BCcCarModelSetConditionTemplateTestParameter(
			BCnCustomerContractConditionTemplateType aTemplateType,
			List<BCcDataId> aCustomerContractTypeIdList) {

		templateType = aTemplateType;
		customerContractTypeIdList = aCustomerContractTypeIdList;
	}

	@Override
	public BCnCustomerContractConditionTemplateType getTemplateType() {
		return templateType;
	}

	@Override
	public List<BCcDataId> getCustomerContractTypeIdList() {
		return customerContractTypeIdList;
	}
}
