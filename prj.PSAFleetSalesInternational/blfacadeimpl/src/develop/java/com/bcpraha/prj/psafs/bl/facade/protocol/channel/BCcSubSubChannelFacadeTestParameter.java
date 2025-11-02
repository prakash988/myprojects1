package com.bcpraha.prj.psafs.bl.facade.protocol.channel;

import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcSubSubChannelFacadeTestParameter}
 * </p>
 * <p>
 * Description: sub sub channel facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.04.2023 23:20
 */
public class BCcSubSubChannelFacadeTestParameter extends BCcCommonTestParameter implements BCiSubSubChannelFacadeTestParameter {
	private final BCiSubSubChannelTestParameter subSubChannelTestParameter;

	/**
	 * Constructs {@link BCcSubSubChannelFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aSubSubChannelTestParameter sub sub channel test parameter
	 */
	public BCcSubSubChannelFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiSubSubChannelTestParameter aSubSubChannelTestParameter) {
		super(aUserTestParameter);
		subSubChannelTestParameter = aSubSubChannelTestParameter;
	}

	@Override
	public BCiSubSubChannelTestParameter getSubSubChannelTestParameter() {
		return subSubChannelTestParameter;
	}
}
