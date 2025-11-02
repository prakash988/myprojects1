package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonSecurityResolver;
import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;
import org.springframework.stereotype.Service;

/**
 * <p>
 * Title: {@link BCcAnfrageAnlassSecurityResolver}
 * </p>
 * <p>
 * Description: Anfrage Anlass Security Resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 15:34
 */
@Service
public class BCcAnfrageAnlassSecurityResolver extends BCcCommonSecurityResolver<BCnAnfrageAnlassSecurityAction> implements BCiAnfrageAnlassSecurityResolver {

    @Override
    public Class<BCnAnfrageAnlassSecurityAction> getSecurityActionClass() {
        return BCnAnfrageAnlassSecurityAction.class;
    }

    @Override
    public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, Long aLong, BCnAnfrageAnlassSecurityAction aSecurityAction) {
        throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
    }

    @Override
    public BCnPermissionLevel resolvePermissionLevel(BCiSessionBenutzer aSessionUser, BCnAnfrageAnlassSecurityAction aSecurityAction) {

        if (BCnAnfrageAnlassSecurityAction.VIEW_ANFRAGE_ANLASS_LIST.equals(aSecurityAction)) {
            return resolveAnfrageAnlassViewingPermissionLevel(aSessionUser);
        }
        if (BCnAnfrageAnlassSecurityAction.MODIFY_ANFRAGE_ANLASS.equals(aSecurityAction)) {
            return resolveAnfrageAnlassModifyPermissionLevel(aSessionUser);
        }
        if (BCnAnfrageAnlassSecurityAction.DELETE_ANFRAGE_ANLASS.equals(aSecurityAction)) {
            return resolveAnfrageAnlassDeletePermissionLevel(aSessionUser);
        }
        else {
            throw new IllegalArgumentException("Unknown security action [" + aSecurityAction + "]!");
        }
    }

    @Override
    public BCnPermissionLevel resolveAnfrageAnlassViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
        return resolveBasicPermissionLevel(aSessionBenutzer, BCnAnfrageAnlassSecurityAction.VIEW_ANFRAGE_ANLASS_LIST);
    }

    @Override
    public BCnPermissionLevel resolveAnfrageAnlassModifyPermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
        return resolveBasicPermissionLevel(aSessionBenutzer, BCnAnfrageAnlassSecurityAction.MODIFY_ANFRAGE_ANLASS);
    }

    @Override
    public BCnPermissionLevel resolveAnfrageAnlassDeletePermissionLevel(BCiSessionBenutzer aSessionBenutzer) {
        return resolveBasicPermissionLevel(aSessionBenutzer, BCnAnfrageAnlassSecurityAction.DELETE_ANFRAGE_ANLASS);
    }

}