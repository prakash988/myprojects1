package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnEmailTemplateType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcEmailTemplateTypeEnumUserType}
 * </p>
 * <p>
 * Description: financial approval email type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 20.09.2022 8:14
 */
public class BCcEmailTemplateTypeEnumUserType extends BCcCommonEnumUserType<BCnEmailTemplateType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcEmailTemplateTypeEnumUserType";

	/**
	 * Constructs {@link BCcEmailTemplateTypeEnumUserType}
	 */
	public BCcEmailTemplateTypeEnumUserType() {
		super(BCnEmailTemplateType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}
}
