package com.bcpraha.prj.sdbp.dal.common.planning;

import com.bcpraha.prj.sdbp.bl.common.planning.BCnValueContextType;
import com.bcpraha.prj.sdbp.dal.common.BCcCommonEnumUserType;

/**
 * <p>
 * Title: {@link BCcValueContextTypeEnumUserType}
 * </p>
 * <p>
 * Description: value context type eum type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/7/2019 1:31 PM
 */
public class BCcValueContextTypeEnumUserType extends BCcCommonEnumUserType<BCnValueContextType> {

	public static final String PATH = "com.bcpraha.prj.sdbp.dal.common.planning.BCcValueContextTypeEnumUserType";

	/**
	 * Constructs {@link BCcValueContextTypeEnumUserType}
	 */
	public BCcValueContextTypeEnumUserType() {
		super(BCnValueContextType.class);
	}
}
