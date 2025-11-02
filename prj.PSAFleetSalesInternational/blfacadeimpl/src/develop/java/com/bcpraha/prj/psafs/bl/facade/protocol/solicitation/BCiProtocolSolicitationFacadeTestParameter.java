package com.bcpraha.prj.psafs.bl.facade.protocol.solicitation;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolSolicitationFacadeTestParameter}
 * </p>
 * <p>
 * Description: Protocol solicitation facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 02.03.2023 14:32
 */
public interface BCiProtocolSolicitationFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return protocol solicitation test parameter
	 */
	BCiProtocolSolicitationTestParameter getProtocolSolicitationTestParameter();

}
