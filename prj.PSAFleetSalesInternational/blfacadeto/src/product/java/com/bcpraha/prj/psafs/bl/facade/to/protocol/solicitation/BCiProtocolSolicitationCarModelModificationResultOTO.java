package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationCarModelModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol soliciation car model modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 15:08
 */
@PlTO
public interface BCiProtocolSolicitationCarModelModificationResultOTO extends BCiProtocolSolicitationCommonModificationResultOTO {

	/**
	 * @return the "current" for the protocol solicitation car model browse view  If the current item was not changed, the method returns <code>null</code>
	 */
	@Valid
	BCiProtocolSolicitationCarModelItemOTO getCurrentProtocolSolicitationCarModelItem();

}
