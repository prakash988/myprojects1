package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCarModelAttributeTypeEnumUserType}</p>
 * <p>Description: User type for car model attribute type enum</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 170 $
 * @date 17.5.2018 21:11:39
 */
public class BCcCarModelAttributeTypeEnumUserType extends BCcCommonEnumUserType<BCnCarModelAttributeType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarModelAttributeTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarModelAttributeTypeEnumUserType}
	 */
	public BCcCarModelAttributeTypeEnumUserType() {
		super(BCnCarModelAttributeType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
