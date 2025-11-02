package com.bcpraha.prj.hdsm.dal.common.retailforecast;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnVertriebKanalTyp;

/**
 * <p>
 * Title: {@link BCcVertriebKanalTypEnumUserType}
 * </p>
 * <p>
 * Description: Own defined {@link BCnVertriebKanalTyp}
 * Description: BCcVertriebKanalTypEnumUserType
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 11:40
 */
public class BCcVertriebKanalTypEnumUserType extends BCcAbstractEnumStringUserType<BCnVertriebKanalTyp> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.retailforecast.BCcVertriebKanalTypEnumUserType";

	/**
	 * Constructor
	 */
	public BCcVertriebKanalTypEnumUserType() {
		super(BCnVertriebKanalTyp.class);
	}
}