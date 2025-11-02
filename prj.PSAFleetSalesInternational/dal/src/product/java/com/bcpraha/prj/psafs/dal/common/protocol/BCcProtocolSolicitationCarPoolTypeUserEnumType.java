package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationCarPoolType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationCarPoolTypeUserEnumType}
 * </p>
 * <p>
 * Description: Protocol solicitation car pool type user enum type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.09.2023 9:34
 */
public class BCcProtocolSolicitationCarPoolTypeUserEnumType extends BCcCommonEnumUserType<BCnProtocolSolicitationCarPoolType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSolicitationCarPoolTypeUserEnumType";

	/**
	 * Constructs {@link BCcProtocolStateEnumUserType}
	 */
	public BCcProtocolSolicitationCarPoolTypeUserEnumType() {
		super(BCnProtocolSolicitationCarPoolType.class);
	}

}