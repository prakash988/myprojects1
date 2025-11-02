package com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCarModelFlatItemOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation car model item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 14:36
 */
@BlTO
public interface BCiProtocolSolicitationCarModelFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol base condition car model id
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return current car count
	 */
	Integer getCurrentCarCount();

	/**
	 * @return current discount
	 */
	BigDecimal getCurrentDiscount();

	/**
	 * @return requested car count
	 */
	Integer getRequestedCarCount();

	/**
	 * @return requested discount
	 */
	BigDecimal getRequestedDiscount();

	/**
	 * @return default discount
	 */
	BigDecimal getDefaultDiscount();

	/**
	 * @return comment
	 */
	String getCarModelComment();

	/**
	 * @return change date
	 */
	Date getChangeDate();

	/**
	 * @return sort order
	 */
	Integer getSortOrder();

}
