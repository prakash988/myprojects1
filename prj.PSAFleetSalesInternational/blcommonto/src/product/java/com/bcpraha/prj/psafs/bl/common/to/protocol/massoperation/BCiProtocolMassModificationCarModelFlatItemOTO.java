package com.bcpraha.prj.psafs.bl.common.to.protocol.massoperation;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelFlatItemOTO}
 * </p>
 * <p>
 * Description: Protocol Mass Modification Car Model Rule Item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 17.05.2024 11:05
 */
@BlTO
@PlTO(idProperty = "protocolMassModificationCarModelId")
public interface BCiProtocolMassModificationCarModelFlatItemOTO extends BCiOutputDataObject {

	/**
	 * @return protocol mass modification car model id
	 */
	BCcDataId getProtocolMassModificationCarModelId();

	/**
	 * @return protocol base condition car model id
	 */
	BCcDataId getProtocolBaseConditionCarModelId();

	/**
	 * @return car model code
	 */
	String getCarModelCode();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return car model update rule
	 */
	BCnProtocolMassModificationCarModelUpdateRule getCarModelUpdateRule();

	/**
	 * @return original car model update rule
	 */
	BCnProtocolMassModificationCarModelUpdateRule getOriginalCarModelUpdateRule();

	/**
	 * @return modified car model update rule
	 */
	BCnProtocolMassModificationCarModelUpdateRule getModifiedCarModelUpdateRule();

	/**
	 * @return car model update rule change date
	 */
	Date getCarModelUpdateRuleChangeDate();

	/**
	 * @return discount basis type
	 */
	BCnProtocolMassModificationCarModelDiscountBasisType getDiscountBasisType();

	/**
	 * @return original discount basis type
	 */
	BCnProtocolMassModificationCarModelDiscountBasisType getOriginalDiscountBasisType();

	/**
	 * @return modified discount basis type
	 */
	BCnProtocolMassModificationCarModelDiscountBasisType getModifiedDiscountBasisType();

	/**
	 * @return discount basis type change date
	 */
	Date getDiscountBasisTypeChangeDate();

	/**
	 * @return discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return original discount
	 */
	BigDecimal getOriginalDiscount();

	/**
	 * @return modified discount
	 */
	BigDecimal getModifiedDiscount();

	/**
	 * @return discount change date
	 */
	Date getDiscountChangeDate();

}
