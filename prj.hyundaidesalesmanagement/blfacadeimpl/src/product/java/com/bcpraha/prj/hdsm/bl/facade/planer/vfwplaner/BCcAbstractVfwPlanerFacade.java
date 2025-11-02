package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerManagementPermissionOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerManagementPermissionOTO;

/**
 * <p>
 * Title: {@link BCcAbstractVfwPlanerFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 02.05.2020 1:31
 */
@Service
public abstract class BCcAbstractVfwPlanerFacade extends BCcAbstractPlanerFacade implements BCiAbstractVfwPlanerFacade {

	/**
	 * Gets supported jahre
	 *
	 * @return List of jahre
	 */
	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public List<Integer> getSupportedJahre() {
		return planerCommons.getSupportedJahre(BCnModellSetGruppe.VFW);
	}

	/* NPTASK ladislav.nagy 01.04.2020 22:00 Wht do we support Stichtag in 2020 ? */
	@Override
	protected String getStichtagPeriodeIntervalInvalidText() {
		return BCsLocalizator.getText(BCrgHDSMBundle.IN_DEM_VON_IHNEN_GEWAHLTEN_ZEITRAUM_IST_DIE_VORFUHRWAGEN_RI);
	}

	@Override
	protected String getNoPlanerDataMessageText() {
		return BCsLocalizator.getText(BCrgHDSMBundle.FUR_DEN_AUSGEWAHLTEN_HANDLER_UND_DAS_AUSGEWAHLTE_KALENDERJA1);
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.PERMIT_ALL)
	public BCiPlanerManagementPermissionOTO getPlanerViewsPermissionLevel() {
		BCcgdPlanerManagementPermissionOTO permissionOTO = new BCcgdPlanerManagementPermissionOTO();
		permissionOTO.setViewLwPlanerBrowsePermissionLevel(planerSecurityResolver.resolvePlanerListViewingPermissionLevel(getSessionBenutzer()));
		return permissionOTO;
	}

}
