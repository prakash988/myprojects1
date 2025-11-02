package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.BCiLwPlanerTOHelper;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPlanerManagementPermissionOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerManagementPermissionOTO;

/**
 * <p>
 * Title: {@link BCcAbstractLwPlanerFacade}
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
 * @date 02.05.2020 1:26
 */
@Service
public abstract class BCcAbstractLwPlanerFacade extends BCcAbstractPlanerFacade implements BCiAbstractLwPlanerFacade {

	@Autowired
	protected BCiLwPlanerTOHelper lwPlanerTOHelper;

	protected abstract boolean getIsAsfPlanner();

	private static int ASF_YEAR_START = 2024;

	/**
	 * Gets supported jahre
	 *
	 * @return List of jahre
	 */
	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public List<Integer> getSupportedJahre() {
		var result =  planerCommons.getSupportedJahre(BCnModellSetGruppe.LW);

		if (getIsAsfPlanner()) {
			result = result.stream().filter(w -> w >= ASF_YEAR_START).collect(Collectors.toList());
		}
		else {
			result = result.stream().filter(w -> w < ASF_YEAR_START).collect(Collectors.toList());
		}

		return result;
	}

	@Override
	protected String getStichtagPeriodeIntervalInvalidText() {
		return BCsLocalizator.getText(BCrgHDSMBundle.IN_DEM_VON_IHNEN_GEWAHLTEN_ZEITRAUM_IST_DIE_LAGERWAGEN_RICH);
	}

	@Override
	protected String getNoPlanerDataMessageText() {
		return BCsLocalizator.getText(BCrgHDSMBundle.FUR_DEN_AUSGEWAHLTEN_HANDLER_UND_DAS_AUSGEWAHLTE_KALENDERJA);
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
