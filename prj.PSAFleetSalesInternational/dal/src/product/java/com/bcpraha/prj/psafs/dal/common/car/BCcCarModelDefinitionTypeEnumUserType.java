package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;

/**
 * <p>Title: {@link BCcCarModelDefinitionTypeEnumUserType}</p>
 * <p>Description: User type for car model definition type enum</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 170 $
 * @date 17.5.2018 21:11:39
 */
public class BCcCarModelDefinitionTypeEnumUserType extends BCcCommonEnumUserType<BCnCarModelDefinitionType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarModelDefinitionTypeEnumUserType";

	/**
	 * Constructs {@link BCcCarModelDefinitionTypeEnumUserType}
	 */
	public BCcCarModelDefinitionTypeEnumUserType() {
		super(BCnCarModelDefinitionType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
