package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.report;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO}
 * </p>
 * <p>
 * Description: promote action budget plan car brand template report item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/16/2019 2:10 PM
 */
public interface BCiPromoteActionBudgetPlanCarBrandTemplateReportItemOTO extends BCiOutputDataObject {

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return report item list
	 */
	@Valid
	@NotNull
	List<BCiPromoteActionBudgetPlanCarModelTemplateReportItemOTO> getCarModelReportItemList();

}
