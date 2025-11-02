package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetCustomerCategoryItemITO}
 * </p>
 * <p>
 * Description: Baseline Budget Customer Category Item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.03.2021 15:00
 */
public interface BCiBaselineBudgetCustomerCategoryItemITO extends BCiInputDataObject {

	/**
	 * @return customer category code
	 */
	String getCustomerCategoryCode();

	/**
	 * @return car model item list
	 */
	@Valid
	List<BCiBaselineBudgetCarModelItemITO> getCarModelItemList();
}
