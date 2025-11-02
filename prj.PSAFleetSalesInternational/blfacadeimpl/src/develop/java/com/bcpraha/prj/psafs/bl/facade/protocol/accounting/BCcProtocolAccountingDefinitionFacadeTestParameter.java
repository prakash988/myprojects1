package com.bcpraha.prj.psafs.bl.facade.protocol.accounting;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcProtocolAccountingDefinitionFacadeTestParameter}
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
 * @date 22.05.2023 11:30
 */
public class BCcProtocolAccountingDefinitionFacadeTestParameter extends BCcCommonTestParameter
		implements BCiProtocolAccountingDefinitionFacadeTestParameter {

	private final BCiProtocolAccountingDefinitionTestParameter protocolAccountingDefinitionTestParameter;

	/**
	 * Constructs {@link BCcProtocolAccountingDefinitionFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aProtocolAccountingDefinitionTestParameter protocol accounting definition test parameter
	 */
	public BCcProtocolAccountingDefinitionFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiProtocolAccountingDefinitionTestParameter aProtocolAccountingDefinitionTestParameter) {
		super(aUserTestParameter);
		protocolAccountingDefinitionTestParameter = aProtocolAccountingDefinitionTestParameter;
	}

	/**
	 * @return the protocolAccountingDefinitionTestParameter
	 */
	@Override
	public BCiProtocolAccountingDefinitionTestParameter getProtocolAccountingDefinitionTestParameter() {
		return protocolAccountingDefinitionTestParameter;
	}
}
