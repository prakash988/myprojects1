package com.bcpraha.prj.psafs.bl.common.to.customer.report;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiCustomerContractConditionTemplateReportItemOTO}
 * </p>
 * <p>
 * Description: Report item OTO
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
public interface BCiCustomerContractConditionTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model code
	 */
	@NotNull
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	@NotNull
	String getCarModelName();

	/**
	 * @return the action code connected to the car model. It has to be NULL in case {@link BCiCustomerContractConditionTemplateReportDataOTO#isDataIncluded()} false
	 */
	String getActionCode();

	/**
	 * @return the list of bonus data connected to the car model. It has to be NULL in case {@link BCiCustomerContractConditionTemplateReportDataOTO#isDataIncluded()} false
	 */
	@Valid
	List<BCiCustomerContractConditionBonusTemplateReportItemOTO> getBonusList();

}
