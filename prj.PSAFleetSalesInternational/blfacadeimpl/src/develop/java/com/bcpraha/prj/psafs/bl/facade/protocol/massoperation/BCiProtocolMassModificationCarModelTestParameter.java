package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import java.math.BigDecimal;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCiExpectedExceptionsProvider;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelTestParameter}
 * </p>
 * <p>
 * Description: Protocol mass modification car model test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 12:33
 */
public interface BCiProtocolMassModificationCarModelTestParameter
		extends BCiExpectedExceptionsProvider<BCiProtocolMassModificationCarModelExpectedExceptions> {

	/**
	 * @return protocol mass operation id
	 */
	BCcDataId getProtocolMassOperationId();

	/**
	 * @return protocol mass modification car model id
	 */
	BCcDataId getProtocolMassModificationCarModelId();

	/**
	 * @return protocol mass modification car model update rule
	 */
	BCnProtocolMassModificationCarModelUpdateRule getCarModelUpdateRule();

	/**
	 * @return protocol mass modification car model discount basis type
	 */
	BCnProtocolMassModificationCarModelDiscountBasisType getDiscountBasisType();

	/**
	 * @return discount
	 */
	BigDecimal getDiscount();

	/**
	 * @return expected protocol mass modification car model count
	 */
	Integer getExpectedProtocolMassModificationCarModelCount();

}
