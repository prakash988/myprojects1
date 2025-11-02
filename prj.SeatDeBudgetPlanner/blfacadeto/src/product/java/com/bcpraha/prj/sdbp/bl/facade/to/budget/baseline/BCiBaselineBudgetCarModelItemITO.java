package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiInputDataObject;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetCarModelItemITO}
 * </p>
 * <p>
 * Description: Baseline Budget Car Model Item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 12.03.2021 15:01
 */
public interface BCiBaselineBudgetCarModelItemITO extends BCiInputDataObject {

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return the UPE
	 */
	BigDecimal getUpe();

	/**
	 * @return the budget
	 */
	BigDecimal getBudget();

	/**
	 * @return the portion for leasing
	 */
	BigDecimal getLeasingRate();

	/**
	 * @return the portion for financing
	 */
	BigDecimal getFinancingRate();

	/**
	 * @return the portion for service
	 */
	BigDecimal getServiceRate();

	/**
	 * @return the portion for maintenance
	 */
	BigDecimal getMaintenanceRate();
}
