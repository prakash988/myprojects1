package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiStringCellValueOTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCarModelItemOTO}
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
@PlTO(idProperty = "carModelId")
public interface BCiProtocolSolicitationCarModelItemOTO extends BCiOutputDataObject {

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
	BCiIntegerCellValueOTO getRequestedCarCount();

	/**
	 * @return requested discount
	 */
	BCiBigDecimalCellValueOTO getRequestedDiscount();

	/**
	 * @return is defualt discount
	 */
	boolean isDefaultDiscount();

	/**
	 * @return comment
	 */
	BCiStringCellValueOTO getCarModelComment();

	/**
	 * @return sort order
	 */
	Integer getSortOrder();

}
