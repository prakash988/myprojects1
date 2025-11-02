package com.bcpraha.prj.psafs.dal.common.extsys;

import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemOperationState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcExternalSystemOperationStateEnumUserType}</p>
 * <p>Description: User type for external system operation state enum</p>
 * <p>Copyright: Copyright (c) 2022 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 170 $
 * @date 17.5.2022 11:37:39
 */
public class BCcExternalSystemOperationStateEnumUserType extends BCcCommonEnumUserType<BCnExternalSystemOperationState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.extsys.BCcExternalSystemOperationStateEnumUserType";

	/**
	 * Constructs {@link BCcExternalSystemOperationStateEnumUserType}
	 */
	public BCcExternalSystemOperationStateEnumUserType() {
		super(BCnExternalSystemOperationState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
