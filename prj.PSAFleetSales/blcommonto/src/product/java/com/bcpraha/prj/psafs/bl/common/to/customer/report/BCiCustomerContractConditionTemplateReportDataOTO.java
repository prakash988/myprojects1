package com.bcpraha.prj.psafs.bl.common.to.customer.report;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;

/**
 * <p>
 * Title: {@link BCiCustomerContractConditionTemplateReportDataOTO}
 * </p>
 * <p>
 * Description: Car model set condition template report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.07.2018 11:44
 */
public interface BCiCustomerContractConditionTemplateReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return template type
	 */
	@NotNull
	BCnCustomerContractConditionTemplateType getTemplateType();

	/**
	 * @return the carModelSetCode
	 */
	@NotNull
	String getCarModelSetCode();

	/**
	 * @return report item list
	 */
	@NotNull
	@Valid
	List<BCiCustomerContractConditionTemplateReportItemOTO> getReportItemList();

	/**
	 * @return customer contract type name list
	 */
	@NotNull
	List<String> getCustomerContractTypeNameList();

	/**
	 * @return true, if the template contains the contract condition data; false in case of simple template
	 */
	boolean isDataIncluded();

}
