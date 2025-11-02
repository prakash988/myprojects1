package com.bcpraha.prj.psafs.bl.common.to.protocol.condition;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelOptionType;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionOptionItemOTO}
 * </p>
 * <p>
 * Description: Protocol base condition option item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.09.2022 9:28
 */
@BlTO
@PlTO(idProperty = "protocolBaseConditionOptionId")
public interface BCiProtocolBaseConditionOptionItemOTO extends BCiOutputDataObject {

	/**
	 * @return external car model option id
	 */
	BCcDataId getProtocolBaseConditionOptionId();

	/**
	 * @return is selected (sent to contrib)
	 */
	boolean isSelected();

	/**
	 * @return protocol base condition id
	 */
	BCcDataId getProtocolBaseConditionId();

	/**
	 * @return car model option code
	 */
	String getCarModelOptionCode();

	/**
	 * @return car model option name
	 */
	String getCarModelOptionName();

	/**
	 * @return car model option type
	 */
	BCnCarModelOptionType getCarModelOptionType();

	/**
	 * @return car model option category name
	 */
	String getCarModelOptionCategoryName();

	/**
	 * @return discount
	 */
	BigDecimal getDiscount();

}
