package com.bcpraha.prj.sdbp.dal.common.planning.monetary;

import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionSectionDocumentType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcPromoteActionSectionDocumentTypeEnumUserType}
 * </p>
 * <p>
 * Description: Promote action section document type enum user type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.02.2020 16:47
 */
public class BCcPromoteActionSectionDocumentTypeEnumUserType extends BCcCommonEnumUserType<BCnPromoteActionSectionDocumentType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.monetary.BCcPromoteActionSectionDocumentTypeEnumUserType";

	/**
	 * Constructs {@link BCcPromoteActionSectionDocumentTypeEnumUserType}
	 */
	public BCcPromoteActionSectionDocumentTypeEnumUserType() {
		super(BCnPromoteActionSectionDocumentType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
