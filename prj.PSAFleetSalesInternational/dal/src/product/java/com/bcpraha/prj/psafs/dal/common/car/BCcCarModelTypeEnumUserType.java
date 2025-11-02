package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCarModelTypeEnumUserType}</p>
 * <p>Description: User type for car model type enum</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 170 $
 * @date 26.6.2018 16:02:39
 */
public class BCcCarModelTypeEnumUserType extends BCcCommonEnumUserType<BCnCarModelType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarModelTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarModelTypeEnumUserType}
	 */
	public BCcCarModelTypeEnumUserType() {
		super(BCnCarModelType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
