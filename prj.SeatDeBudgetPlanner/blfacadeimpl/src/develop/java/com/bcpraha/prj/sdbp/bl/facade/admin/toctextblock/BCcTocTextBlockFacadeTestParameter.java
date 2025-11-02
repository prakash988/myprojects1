package com.bcpraha.prj.sdbp.bl.facade.admin.toctextblock;

import com.bcpraha.prj.sdbp.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcTocTextBlockFacadeTestParameter}
 * </p>
 * <p>
 * Description: Toc Text Block Facade Test Parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 12.10.2023 10:52
 */
public class BCcTocTextBlockFacadeTestParameter extends BCcCommonTestParameter implements BCiTocTextBlockFacadeTestParameter {

	private final BCiTocTextBlockTestParameter tocTextBlockTestParameter;
	private final BCiTocTextBlockPromoteActionTestParameter tocTextBlockPromoteActionTestParameter;

	/**
	 * Constructs {@link BCcTocTextBlockFacadeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aTocTextBlockTestParameter toc text block test parameter
	 * @param aTocTextBlockPromoteActionTestParameter toc text block promote action test parameter
	 */
	public BCcTocTextBlockFacadeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCiTocTextBlockTestParameter aTocTextBlockTestParameter,
			BCiTocTextBlockPromoteActionTestParameter aTocTextBlockPromoteActionTestParameter) {
		super(aUserTestParameter);
		tocTextBlockTestParameter = aTocTextBlockTestParameter;
		tocTextBlockPromoteActionTestParameter = aTocTextBlockPromoteActionTestParameter;
	}

	@Override
	public BCiTocTextBlockTestParameter getTocTextBlockTestParameter() {
		return tocTextBlockTestParameter;
	}

	@Override
	public BCiTocTextBlockPromoteActionTestParameter getTocTextBlockPromoteActionTestParameter() {
		return tocTextBlockPromoteActionTestParameter;
	}
}
