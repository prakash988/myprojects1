package com.bcpraha.prj.psafs.dal.common.system;

import com.bcpraha.prj.psafs.bl.common.system.BCnFinancingProviderContext;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcFinancingProviderContextEnumUserType}</p>
 * <p>Description: User type for he financing provider context enum</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 15.12.2018 22:03:39
 */
public class BCcFinancingProviderContextEnumUserType extends BCcCommonEnumUserType<BCnFinancingProviderContext> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.system.BCcFinancingProviderContextEnumUserType";

	/**
	 * Constructs {@link BCcFinancingProviderContextEnumUserType}
	 */
	public BCcFinancingProviderContextEnumUserType() {
		super(BCnFinancingProviderContext.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
