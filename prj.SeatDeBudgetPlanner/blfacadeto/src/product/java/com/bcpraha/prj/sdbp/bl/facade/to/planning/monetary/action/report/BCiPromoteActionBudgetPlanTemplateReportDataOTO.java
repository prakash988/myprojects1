package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report;

import java.math.BigDecimal;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;

/**
 * <p>
 * Title: {@link BCiPromoteActionBudgetPlanTemplateReportDataOTO}
 * </p>
 * <p>
 * Description: The promote action plan template report data OTO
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
public interface BCiPromoteActionBudgetPlanTemplateReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return promote action name
	 */
	@NotNull
	String getPromoteActionName();

	/**
	 * @return promote action version number
	 */
	@NotNull
	Integer getPromoteActionVersionNumber();

	/**
	 * @return the data source type
	 */
	@NotNull
	BCnDataSourceType getDataSourceType();

	/**
	 * @return the vatRate
	 */
	BigDecimal getVatRate();

	/**
	 * @return report item list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionBudgetPlanCustomerCategoryTemplateReportItemOTO> getCustomerCategoryReportItemList();

}
