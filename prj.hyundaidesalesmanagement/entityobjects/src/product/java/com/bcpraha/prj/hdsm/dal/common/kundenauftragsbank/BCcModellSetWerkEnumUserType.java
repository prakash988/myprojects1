package com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnModellSetWerk;

/**
 * <p>
 * Title: {@link BCcModellSetWerkEnumUserType}
 * </p>
 * <p>
 * Description: Modell Set Werk
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 28.10.2022 15:55
 */
public class BCcModellSetWerkEnumUserType extends BCcAbstractEnumStringUserType<BCnModellSetWerk> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank.BCcModellSetWerkEnumUserType";

	/**
	 * Constructs {@link BCcModellSetWerkEnumUserType}
	 */
	public BCcModellSetWerkEnumUserType() {
		super(BCnModellSetWerk.class);
	}

	@Override
	protected boolean isNullSupported()
	{
		return true;
	}


}