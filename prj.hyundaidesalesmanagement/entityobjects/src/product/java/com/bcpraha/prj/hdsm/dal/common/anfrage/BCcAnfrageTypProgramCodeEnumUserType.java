package com.bcpraha.prj.hdsm.dal.common.anfrage;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;

/**
 * <p>
 * Title: {@link BCcAnfrageTypProgramCodeEnumUserType}
 * </p>
 * <p>
 * Description: Kulanz Typ Program Code Enum User Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 11:27
 */
public class BCcAnfrageTypProgramCodeEnumUserType extends BCcAbstractEnumStringUserType<BCnAnfrageTypProgramCode> {
    public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.anfrage.BCcAnfrageTypProgramCodeEnumUserType";

    /**
     * Constructor
     */
    public BCcAnfrageTypProgramCodeEnumUserType() {
        super(BCnAnfrageTypProgramCode.class);
    }
}