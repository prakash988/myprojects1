package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO}
 * </p>
 * <p>
 * Description: Promote Action Plan Customer Category Template Item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.02.2020 10:00
 */
public interface BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO extends BCiOutputDataObject {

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
	List<BCiPromoteActionBudgetPlanCarBrandDataItemITO> getCarBrandDataItemList();
}
