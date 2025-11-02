package com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;

/**
 * <p>
 * Title: {@link BCcKundenauftragsbankNodeTypeEnumUserType}
 * </p>
 * <p>
 * Description: kunden auftrag bank node type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 28.10.2022 11:24
 */
public class BCcKundenauftragsbankNodeTypeEnumUserType extends BCcAbstractEnumStringUserType<BCnKundenauftragsbankNodeTyp> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.kundenauftragsbank.BCcKundenauftragsbankNodeTypeEnumUserType";

	/**
	 * Constructs {@link BCcKundenauftragsbankNodeTypeEnumUserType}
	 */
	public BCcKundenauftragsbankNodeTypeEnumUserType() {
		super(BCnKundenauftragsbankNodeTyp.class);
	}

}