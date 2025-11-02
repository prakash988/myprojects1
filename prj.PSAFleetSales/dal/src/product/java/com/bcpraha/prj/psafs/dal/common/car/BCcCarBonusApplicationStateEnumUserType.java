package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationState;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCarBonusApplicationStateEnumUserType}</p>
 * <p>Description: User type for car bonus application state enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev: 170 $
 *
 */
public class BCcCarBonusApplicationStateEnumUserType extends BCcCommonEnumUserType<BCnCarBonusApplicationState> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationStateEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCarBonusApplicationStateEnumUserType}
	 */
	public BCcCarBonusApplicationStateEnumUserType() {
		super(BCnCarBonusApplicationState.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
