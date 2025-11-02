package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiPromoteActionAnalysisFilterBaselineBudgetITO}
 * </p>
 * <p>
 * Description: The promote action analysis filter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.03.2023 22:13
 */
@PlTO
public interface BCiPromoteActionAnalysisFilterBaselineBudgetITO extends BCiInputDataObject {

	/**
	 * Gets car brand
	 *
	 * @return car brand
	 */
	@NotNull
	BCnCarBrand getCarBrand();

	/**
	 * Gets baseline budget id
	 *
	 * @return baseline budget id
	 */
	@NotNull
	BCcDataId getBaselineBudgetId();
}
