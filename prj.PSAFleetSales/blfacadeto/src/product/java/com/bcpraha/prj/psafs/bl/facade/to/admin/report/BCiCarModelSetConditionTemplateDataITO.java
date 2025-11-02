package com.bcpraha.prj.psafs.bl.facade.to.admin.report;

import java.util.List;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;

/**
 * <p>
 * Title: {@link BCiCarModelSetConditionTemplateDataITO}
 * </p>
 * <p>
 * Description: Car model set condition template data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2018 13:14
 */
@PlTO
public interface BCiCarModelSetConditionTemplateDataITO extends BCiInputDataObject {

	/**
	 * @return car model set id
	 */
	@NotNull
	BCcDataId getCarModelSetId();

	/**
	 * @return template type
	 */
	@NotNull
	BCnCustomerContractConditionTemplateType getTemplateType();

	/**
	 * @return customer contract type list
	 */
	@NotNull
	@Size(min = 1)
	List<BCcDataId> getCustomerContractTypeList();

}
