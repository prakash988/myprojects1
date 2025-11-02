package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.plan;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.common.planning.BCnDataSourceType;

/**
 * <p>
 * Title: {@link BCiPromoteActionBudgetPlanDataITO}
 * </p>
 * <p>
 * Description: Promote Action Plan Template Data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.02.2020 9:57
 */
public interface BCiPromoteActionBudgetPlanDataITO extends BCiOutputDataObject {

	/**
	 * @return the data source type
	 */
	@NotNull
	BCnDataSourceType getDataSourceType();

	/**
	 * @return report item list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionBudgetPlanCustomerCategoryDataItemITO> getCustomerCategoryDataItemList();
}
