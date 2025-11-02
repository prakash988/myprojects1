package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetPlanDataITO}
 * </p>
 * <p>
 * Description: Baseline Budget Plan Data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.03.2021 14:41
 */
public interface BCiBaselineBudgetPlanDataITO extends BCiInputDataObject {

	/**
	 * @return customer category item list
	 */
	@Valid
	List<BCiBaselineBudgetCustomerCategoryItemITO> getCustomerCategoryItemList();
}
