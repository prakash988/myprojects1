package com.bcpraha.prj.psafs.bl.common.to.extsys.fpc;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalFpcCarModelVersionOptionOTO}
 * </p>
 * <p>
 * Description: External FPC car model option item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.01.2023 11:04
 */
@BlTO
public interface BCiExternalFpcCarModelVersionOptionOTO extends BCiOutputDataObject {

	/**
	 * Gets external car model version id.
	 *
	 * @return the external car model version id
	 */
	BCcDataId getExternalCarModelVersionId();

	/**
	 * Gets external car model option id.
	 *
	 * @return the external car model option id
	 */
	BCcDataId getExternalCarModelOptionId();

	/**
	 * Gets minimal price.
	 *
	 * @return the minimal price
	 */
	BigDecimal getMinimalPrice();

	/**
	 * Gets maximal price.
	 *
	 * @return the maximal price
	 */
	BigDecimal getMaximalPrice();

	/**
	 * Gets start date order.
	 *
	 * @return the start date order
	 */
	Date getStartDateOrder();

	/**
	 * Gets end date order.
	 *
	 * @return the end date order
	 */
	Date getEndDateOrder();

	/**
	 * @return sales date
	 */
	Date getStartDateSales();

	/**
	 * @return sales date
	 */
	Date getEndDateSales();

}
