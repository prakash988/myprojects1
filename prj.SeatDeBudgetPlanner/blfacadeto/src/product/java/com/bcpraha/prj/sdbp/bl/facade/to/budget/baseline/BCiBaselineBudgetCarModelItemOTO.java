package com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetCarModelItemOTO}
 * </p>
 * <p>
 * Description: Baseline Budget Car Model Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 05.03.2021 14:25
 */
@PlTO
public interface BCiBaselineBudgetCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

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
