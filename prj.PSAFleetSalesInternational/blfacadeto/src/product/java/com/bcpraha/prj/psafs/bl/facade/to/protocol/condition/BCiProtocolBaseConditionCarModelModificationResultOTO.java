package com.bcpraha.prj.psafs.bl.facade.to.protocol.condition;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolBaseConditionCarModelModificationResultOTO}
 * </p>
 * <p>
 * Description: BCiProtocol base condition car model modification result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.12.2022 16:11
 */
@PlTO
public interface BCiProtocolBaseConditionCarModelModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return current item
	 */
	@Valid
	BCiProtocolBaseConditionCarModelItemOTO getCurrentProtocolBaseConditionCarModelItem();

}
