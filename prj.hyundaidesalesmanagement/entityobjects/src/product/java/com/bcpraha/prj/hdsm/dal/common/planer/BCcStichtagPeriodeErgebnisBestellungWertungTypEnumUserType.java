package com.bcpraha.prj.hdsm.dal.common.planer;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;

/**
 * <p>
 * Title: {@link BCcStichtagPeriodeErgebnisBestellungWertungTypEnumUserType}
 * </p>
 * <p>
 * Description: Stichtag Periode Ergebnis Quelle
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/24/2019 6:52 AM
 */
public class BCcStichtagPeriodeErgebnisBestellungWertungTypEnumUserType extends BCcAbstractEnumStringUserType<BCnBestellungWertungTyp> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.planer.BCcStichtagPeriodeErgebnisBestellungWertungTypEnumUserType";

	/**
	 * Constructs {@link BCcStichtagPeriodeErgebnisBestellungWertungTypEnumUserType}
	 */
	public BCcStichtagPeriodeErgebnisBestellungWertungTypEnumUserType() {
		super(BCnBestellungWertungTyp.class);
	}

}
