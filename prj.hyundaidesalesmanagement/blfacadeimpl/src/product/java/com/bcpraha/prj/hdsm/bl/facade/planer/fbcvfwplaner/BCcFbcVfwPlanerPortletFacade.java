package com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner;

import java.util.Calendar;
import java.util.Date;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2021.BCiFbcVfwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2022.BCiFbcVfwPlaner2022Core;
import com.bcpraha.prj.hdsm.bl.core.planer.fbcvfwplaner.fbcvfwplaner2023.BCiFbcVfwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerPortletFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletRequestITO;

/**
 * <p>
 * Title: {@link BCcFbcVfwPlanerPortletFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 19.10.2021 2:06
 */
@Validated
@Service
public class BCcFbcVfwPlanerPortletFacade extends BCcAbstractPlanerPortletFacade implements BCiFbcVfwPlanerPortletFacade {

	@Autowired
	private BCiFbcVfwPlaner2021Core fbcVfwPlaner2021Core;

	@Autowired
	private BCiFbcVfwPlaner2022Core fbcVfwPlaner2022Core;

	@Autowired
	private BCiFbcVfwPlaner2023Core fbcVfwPlaner2023Core;

	/* LPTASK ladislav.nagy 19.05.2020 22:14  Think about this construct. */
	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return fbcVfwPlaner2023Core;
	}

	;

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiPortletBasicInfoOTO getPortletBasicInfo() {
		BCnPermissionLevel searchHaendlerInPortletPermissionLevel = planerSecurityResolver.resolvePortletSearchHaendlerPermissionLevel(
				getSessionBenutzer());

		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.FBC_VFW);

		return createPortletBasicInfo(
				searchHaendlerInPortletPermissionLevel,
				calculationDate,
				planerCommons.getSupportedJahre(BCnModellSetGruppe.FBC_VFW));
	}

	/* LPTASK ladislav.nagy 06.01.2021 13:59 A similar code for LW and VFW - think whether to move a part of the code into an abstract parent. */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiOutputDataObject getPortletData(@Valid @ValidTO BCiPortletRequestITO aRequestITO) {
		Long requestIdHaendler = aRequestITO.getIdHaendler();

		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.FBC_VFW);
		int jahr = BCsHMDDateUtils.getDatePart(calculationDate, Calendar.YEAR);

		BCiAbstractPlanerCore planerCore;
		if (jahr == 2021) {
			planerCore = fbcVfwPlaner2021Core;
		}
		else if (jahr == 2022) {
			planerCore = fbcVfwPlaner2022Core;
		}
		else if (jahr == 2023) {
			planerCore = fbcVfwPlaner2023Core;
		}
		else {
			/* NPTASK ladislav.nagy 02.05.2020 12:15 Consolidate how to return InsteadOfMessage. */
			/* LPTASK ladislav.nagy 02.05.2020 12:15 Localize */
			throw new BCxLocalizableException("Das aktuelle Jahr ist zur Zeit vom Portlet noch nicht unterstützt.", null);
		}

		// Check if data should be evaluated
		//if (haendlerCore.isNeuwagenBussinesCenterVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.VFW)) {
		var fbc = fbcVfwPlaner2023Core.getVBdFbcVfwPlanerEO(requestIdHaendler);
		if (fbc!=null && fbc.getIstVfwMessung()) {
			BCiPlanerCache planerCache = planerCore.getPlanerInputData(jahr, calculationDate, requestIdHaendler);
			return resolvePortletDataFromCache(planerCache);
		}
		/* HPTASK ladislav.nagy 02.05.2020 22:16  Discuss with Mr. Lee whether there will be a situation when we show a message instead of ModellSets.*/
		else {
			return createNoPlanerDataMessage();
		}
	}

	/* LPTASK ladislav.nagy 02.05.2020 22:27  Change localization key  */
	@Override
	protected String getNoPlanerDataMessageText() {
		//return BCsLocalizator.getText(BCrgHDSMBundle.FUR_DEN_AUSGEWAHLTEN_HANDLER_UND_DAS_AUSGEWAHLTE_KALENDERJA1);
		return BCsLocalizator.getText(BCrgHDSMBundle.FUR_DEN_AUSGEWAHLTEN_HANDLER_LIEGT_KEIN_FLEETBUSINESSCENTER);
	}

	;

}
