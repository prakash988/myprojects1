package com.bcpraha.prj.psafs.dal.common.extsys;

import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalBankProductDeletionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcExternalBankProductDeletionTypeEnumUserType}</p>
 * <p>Description: User type for external bank product deletion type enum</p>
 * <p>Copyright: Copyright (c) 2020 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 170 $
 * @date 30.1.2020 14:42:39
 */
public class BCcExternalBankProductDeletionTypeEnumUserType extends BCcCommonEnumUserType<BCnExternalBankProductDeletionType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.extsys.BCcExternalBankProductDeletionTypeEnumUserType";

	/**
	 * Constructs {@link BCcExternalBankProductDeletionTypeEnumUserType}
	 */
	public BCcExternalBankProductDeletionTypeEnumUserType() {
		super(BCnExternalBankProductDeletionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
