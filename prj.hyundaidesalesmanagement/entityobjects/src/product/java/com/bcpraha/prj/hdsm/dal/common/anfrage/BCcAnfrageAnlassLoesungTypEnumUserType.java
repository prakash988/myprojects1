package com.bcpraha.prj.hdsm.dal.common.anfrage;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;


/**
 * <p>
 * Title: {@link BCcAnfrageAnlassLoesungTypEnumUserType}
 * </p>
 * <p>
 * Description: Kulanz Anlass Loesung Typ Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 11:41
 */
public class BCcAnfrageAnlassLoesungTypEnumUserType extends BCcAbstractEnumStringUserType<BCnAnfrageAnlassLoesungTyp> {
    public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.anfrage.BCcAnfrageAnlassLoesungTypEnumUserType";

    /**
     * Constructor
     */
    public BCcAnfrageAnlassLoesungTypEnumUserType() {
        super(BCnAnfrageAnlassLoesungTyp.class);
    }
}
