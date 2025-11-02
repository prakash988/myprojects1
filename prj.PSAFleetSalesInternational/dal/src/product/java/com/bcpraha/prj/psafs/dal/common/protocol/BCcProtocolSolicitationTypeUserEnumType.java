package com.bcpraha.prj.psafs.dal.common.protocol;

import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationTypeUserEnumType}
 * </p>
 * <p>
 * Description: Protocol solicitation type user enum type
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
public class BCcProtocolSolicitationTypeUserEnumType extends BCcCommonEnumUserType<BCnProtocolSolicitationType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.protocol.BCcProtocolSolicitationTypeUserEnumType";

	/**
	 * Constructs {@link BCcProtocolStateEnumUserType}
	 */
	public BCcProtocolSolicitationTypeUserEnumType() {
		super(BCnProtocolSolicitationType.class);
	}

}