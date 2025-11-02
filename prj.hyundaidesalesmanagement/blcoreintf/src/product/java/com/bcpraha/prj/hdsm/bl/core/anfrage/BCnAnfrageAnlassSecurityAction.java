package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.common.spring.common.security.BCiSecurityAction;

/**
 * <p>
 * Title: {@link BCnAnfrageAnlassSecurityAction}
 * </p>
 * <p>
 * Description: Anfrage Anlass Security Action
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 15:15
 */

public enum BCnAnfrageAnlassSecurityAction implements BCiSecurityAction {
    VIEW_ANFRAGE_ANLASS_LIST,
    MODIFY_ANFRAGE_ANLASS,
    DELETE_ANFRAGE_ANLASS,
    /**
     * Permission to define all fields in Anfrage-Anlass (Anlass is not used);
     * if disabled, only the grid textbausteine and field Aktiv can be defined
     */
    DEFINE_FIELDS_ANFRAGE_ANLASS
}