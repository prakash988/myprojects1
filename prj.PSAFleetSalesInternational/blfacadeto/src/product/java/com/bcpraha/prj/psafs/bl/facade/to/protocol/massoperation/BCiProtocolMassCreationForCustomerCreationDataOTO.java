package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolMassCreationForCustomerCreationDataOTO}
 * </p>
 * <p>
 * Description: Protocol mass creation for customer creation data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.09.2024 13:11
 */
@PlTO
public interface BCiProtocolMassCreationForCustomerCreationDataOTO extends BCiProtocolMassCreationForCustomerDefinitionOTO {

	/**
	 * @return customer id
	 */
	@NotNull
	BCcDataId getCustomerId();

}
