package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetPlanDataOTO}
 * </p>
 * <p>
 * Description: Baseline Budget Plan Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.03.2021 14:24
 */
@PlTO
public interface BCiBaselineBudgetPlanDataOTO extends BCiOutputDataObject {

	/**
	 * @return customer category item list
	 */
	@Valid
	List<BCiBaselineBudgetCustomerCategoryItemOTO> getCustomerCategoryItemList();

}
