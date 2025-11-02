package com.bcpraha.prj.hdsm.dal.common.datenverarbeitung;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungArt;

/**
 * <p>
 * Title: {@link BCcDatenverarbeitungArtEnumUserType}
 * </p>
 * <p>
 * Description: Own defined {@link BCnDatenverarbeitungArt} import/export/berechnung type for Hibernate internal.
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
public class BCcDatenverarbeitungArtEnumUserType extends BCcAbstractEnumStringUserType<BCnDatenverarbeitungArt> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.datenverarbeitung.BCcDatenverarbeitungArtEnumUserType";

	/**
	 * Constructor
	 */
	public BCcDatenverarbeitungArtEnumUserType() {
		super(BCnDatenverarbeitungArt.class);
	}

}
