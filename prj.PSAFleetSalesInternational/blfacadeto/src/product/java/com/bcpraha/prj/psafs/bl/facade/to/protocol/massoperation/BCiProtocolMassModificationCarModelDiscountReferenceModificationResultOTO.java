package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol mass modification car model d reference
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.09.2024 10:55
 */
@PlTO
public interface BCiProtocolMassModificationCarModelDiscountReferenceModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return is reload required
	 */
	boolean isReloadRequired();

	/**
	 * @return current item
	 */
	@Valid
	@NotNull
	BCiProtocolMassModificationCarModelItemOTO getCurrentItem();

}
