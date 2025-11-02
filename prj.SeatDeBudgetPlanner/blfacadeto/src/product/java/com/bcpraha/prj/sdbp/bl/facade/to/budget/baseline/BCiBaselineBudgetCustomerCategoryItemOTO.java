package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetCustomerCategoryItemOTO}
 * </p>
 * <p>
 * Description: Baseline Budget Customer Category Item
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.03.2021 14:50
 */
@PlTO
public interface BCiBaselineBudgetCustomerCategoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return customer category name
	 */
	String getCustomerCategoryName();

	/**
	 * @return customer category code
	 */
	String getCustomerCategoryCode();

	/**
	 * @return car model item list
	 */
	@Valid
	List<BCiBaselineBudgetCarModelItemOTO> getCarModelItemList();
}
