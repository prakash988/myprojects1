package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiProtocolAccountingDefinitionFacadeTestParameter}
 * </p>
 * <p>
 * Description: Protocol accounting definition facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 22.05.2023 10:12
 */
public interface BCiProtocolAccountingDefinitionFacadeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return protocol accounting definition test parameter
	 */
	BCiProtocolAccountingDefinitionTestParameter getProtocolAccountingDefinitionTestParameter();
}
