package com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankColumnTyp;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnBestellungWertungTyp;
import com.bcpraha.prj.hdsm.dal.common.planer.BCcStichtagPeriodeErgebnisBestellungWertungTypEnumUserType;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankColumnTypEnumUserType}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 30.11.2022 12:26
 */
public class BCcKundenauftragsbankColumnTypEnumUserType extends BCcAbstractEnumStringUserType<BCnKundenauftragsbankColumnTyp> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank.BCcKundenauftragsbankColumnTypEnumUserType";

	/**
	 * Constructs {@link BCcStichtagPeriodeErgebnisBestellungWertungTypEnumUserType}
	 */
	public BCcKundenauftragsbankColumnTypEnumUserType() {
		super(BCnKundenauftragsbankColumnTyp.class);
	}

}