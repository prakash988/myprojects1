package com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationModificationResultOTO}
 * </p>
 * <p>
 * Description: Protocol solicitation base data modification result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2023 15:47
 */
@PlTO
public interface BCiProtocolSolicitationModificationResultOTO extends BCiProtocolSolicitationCommonModificationResultOTO {

	/**
	 * @return protocol info
	 */
	@Valid
	BCiProtocolSolicitationProtocolInfoOTO getProtocolInfo();

}
