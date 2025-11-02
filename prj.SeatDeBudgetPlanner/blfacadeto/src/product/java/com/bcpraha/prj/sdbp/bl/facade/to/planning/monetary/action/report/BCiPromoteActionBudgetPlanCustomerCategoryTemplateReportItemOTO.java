package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO}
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
public interface BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return the customer category name
	 */
	@NotNull
	String getCustomerCategoryName();

	/**
	 * @return the customer category code
	 */
	@NotNull
	String getCustomerCategoryCode();

	/**
	 * @return report item list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO> getCarBrandReportItemList();

}
