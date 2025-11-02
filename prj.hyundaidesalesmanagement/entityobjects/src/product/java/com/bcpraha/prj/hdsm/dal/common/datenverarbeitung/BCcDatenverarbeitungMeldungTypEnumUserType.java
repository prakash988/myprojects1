package com.bcpraha.prj.hdsm.dal.common.datenverarbeitung;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungMeldungTyp;

/**
 * <p>
 * Title: {@link BCcDatenverarbeitungMeldungTypEnumUserType}
 * </p>
 * <p>
 * Description: A class used by hibernate to work with instances of
 * {@link BCnDatenverarbeitungMeldungTyp}.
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
public class BCcDatenverarbeitungMeldungTypEnumUserType extends BCcAbstractEnumStringUserType<BCnDatenverarbeitungMeldungTyp> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.datenverarbeitung.BCcDatenverarbeitungMeldungTypEnumUserType";

	/**
	 * Constructor
	 */
	public BCcDatenverarbeitungMeldungTypEnumUserType() {
		super(BCnDatenverarbeitungMeldungTyp.class);
	}
}
