package com.bcpraha.prj.hdsm.dal.common.datenverarbeitung;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungTyp;

/**
 * <p>
 * Title: {@link BCcDatenverarbeitungTypEnumUserType}
 * </p>
 * <p>
 * Description: Own defined {@link BCnDatenverarbeitungTyp} for Hibernate internal.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 10.04.2019 11:42:25
 */
public class BCcDatenverarbeitungTypEnumUserType extends BCcAbstractEnumStringUserType<BCnDatenverarbeitungTyp> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.datenverarbeitung.BCcDatenverarbeitungTypEnumUserType";

	/**
	 * Constructor
	 */
	public BCcDatenverarbeitungTypEnumUserType() {
		super(BCnDatenverarbeitungTyp.class);
	}

}
