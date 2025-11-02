package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCarModelAttributeStateEnumUserType}</p>
 * <p>Description: User type for car model attribute state enum</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 170 $
 * @date 17.5.2018 21:11:39
 */
public class BCcCarModelAttributeStateEnumUserType extends BCcCommonEnumUserType<BCnCarModelAttributeState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeStateEnumUserType";

	/**
	 * Constructs {@link BCcCarModelAttributeStateEnumUserType}
	 */
	public BCcCarModelAttributeStateEnumUserType() {
		super(BCnCarModelAttributeState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
