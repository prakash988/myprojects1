package com.bcpraha.prj.psafs.bl.common.to.car;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiExternalCarModelOptionItemOTO}
 * </p>
 * <p>
 * Description: Car model option item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.01.2022 15:14
 */
@BlTO
public interface BCiExternalCarModelOptionItemOTO extends BCiOutputDataObject {

	/**
	 * Gets minimal valid since.
	 *
	 * @return the minimal valid since
	 */
	Date getMinimalValidSince();

	/**
	 * Gets maximal valid until.
	 *
	 * @return the maximal valid until
	 */
	Date getMaximalValidUntil();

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

}
