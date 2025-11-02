package com.bcpraha.prj.hdsm.dal.common.common;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.common.BCnAdminInternAllClassification;

/**
 * <p>
 * Title: {@link BCcHyundaiInternAllClassificationEnumUserType}
 * </p>
 * <p>
 * Description: Own defined {@link BCnAdminInternAllClassification} user type for Hibernate internal
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 11:06
 */
public class BCcHyundaiInternAllClassificationEnumUserType extends BCcAbstractEnumStringUserType<BCnAdminInternAllClassification> {
    public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.common.BCcHyundaiInternAllClassificationEnumUserType";

    /**
     * Constructor
     */
    public BCcHyundaiInternAllClassificationEnumUserType() {
        super(BCnAdminInternAllClassification.class);
    }
}
