package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiPromoteActionBudgetPlanCarBrandDataItemITO}
 * </p>
 * <p>
 * Description: Promote Action Plan Car Brand Template Item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.02.2020 9:56
 */
public interface BCiPromoteActionBudgetPlanCarBrandDataItemITO extends BCiOutputDataObject {

	/**
	 * @return car brand
	 */
	@NotNull
	BCnCarBrand getCarBrand();

	/**
	 * @return report item list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionBudgetPlanCarModelDataItemITO> getCarModelDataItemList();
}
