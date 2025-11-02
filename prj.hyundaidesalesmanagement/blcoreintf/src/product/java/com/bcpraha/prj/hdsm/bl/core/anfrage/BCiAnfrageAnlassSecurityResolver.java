package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.bl.core.common.BCiCommonSecurityResolver;

import com.bcpraha.prj.hdsm.bl.core.session.BCiSessionBenutzer;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassSecurityResolver}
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
 * @date 26.04.2023 15:35
 */
public interface BCiAnfrageAnlassSecurityResolver extends BCiCommonSecurityResolver<BCnAnfrageAnlassSecurityAction> {
    /**
     * Resolves permission level for Anfrage Anlass
     *
     * @param aSessionBenutzer Session benutzer
     * @return permission level for view anfrage anlass
     */
    BCnPermissionLevel resolveAnfrageAnlassViewingPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

    /**
     * Resolves permission level for Anfrage Anlass
     *
     * @param aSessionBenutzer Session benutzer
     * @return permission level for modify anfrage anlass
     */
    BCnPermissionLevel resolveAnfrageAnlassModifyPermissionLevel(BCiSessionBenutzer aSessionBenutzer);

    /**
     * Resolves permission level for Anfrage Anlass
     *
     * @param aSessionBenutzer Session benutzer
     * @return permission level for delete anfrage anlass
     */
    BCnPermissionLevel resolveAnfrageAnlassDeletePermissionLevel(BCiSessionBenutzer aSessionBenutzer);
}