package com.bcpraha.prj.psafs.dal.common.car;

import com.bcpraha.prj.psafs.bl.common.car.BCnCarBonusApplicationBuyBackType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonEnumUserType;


/**
 * <p>Title: {@link BCcCarBonusApplicationBuyBackTypeEnumUserType}</p>
 * <p>Description: User type for car bonus application buy back type enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 21:44:39
 * @version $Rev: 170 $
 *
 */
public class BCcCarBonusApplicationBuyBackTypeEnumUserType extends BCcCommonEnumUserType<BCnCarBonusApplicationBuyBackType> {

	public static final String PATH = "com.bcpraha.prj.psafs.dal.common.car.BCcCarBonusApplicationBuyBackTypeEnumUserType"; 
	
	/**
	 * Constructs {@link BCcCarBonusApplicationBuyBackTypeEnumUserType}
	 */
	public BCcCarBonusApplicationBuyBackTypeEnumUserType() {
		super(BCnCarBonusApplicationBuyBackType.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}

}
