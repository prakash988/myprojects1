package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner;

import java.util.Calendar;
import java.util.Date;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.resmng.BCcResourceKey;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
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
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.BCiLwPlanerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2020.BCiLwPlaner2020Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.BCiVfwPlanerTOHelper;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2020.BCiVfwPlaner2020Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2021.BCiVfwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2022.BCiVfwPlaner2022Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2023.BCiVfwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerPortletFacade;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.BCiLwPlanerPortletFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCcgdPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletRequestITO;
import com.bcpraha.prj.hdsm.common.to.planer.BCigdPortletDataOTO;

/**
 * <p>
 * Title: {@link BCcVfwPlanerPortletFacade}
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
 * @date 02.05.2020 12:36
 */
@Validated
@Service
public class BCcVfwPlanerPortletFacade extends BCcAbstractPlanerPortletFacade implements BCiVfwPlanerPortletFacade {

	/* NPTASK ladislav.nagy 02.05.2020 11:56  Dedit od BCcAbstractLwPlanerFacade nebo nechat nezavisle ?  */

	@Autowired
	private BCiVfwPlaner2020Core vfwPlaner2020Core;

	@Autowired
	private BCiVfwPlaner2021Core vfwPlaner2021Core;

	@Autowired
	private BCiVfwPlaner2022Core vfwPlaner2022Core;

	@Autowired
	private BCiVfwPlaner2023Core vfwPlaner2023Core;

	/* LPTASK ladislav.nagy 19.05.2020 22:14  Think about this construct. */
	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return vfwPlaner2020Core;
	};

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiPortletBasicInfoOTO getPortletBasicInfo() {
		BCnPermissionLevel searchHaendlerInPortletPermissionLevel = planerSecurityResolver.resolvePortletSearchHaendlerPermissionLevel(
				getSessionBenutzer());

		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.VFW);

		return createPortletBasicInfo(
				searchHaendlerInPortletPermissionLevel,
				calculationDate,
				planerCommons.getSupportedJahre(BCnModellSetGruppe.VFW));
	}

	/* LPTASK ladislav.nagy 06.01.2021 13:59 A similar code for LW - think whether to move a part of the code into an abstract parent. */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiOutputDataObject getPortletData(@Valid @ValidTO BCiPortletRequestITO aRequestITO) {
		Long requestIdHaendler = aRequestITO.getIdHaendler();

		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.VFW);
		int jahr = BCsHMDDateUtils.getDatePart(calculationDate, Calendar.YEAR);

		BCiAbstractPlanerCore planerCore;
		if (jahr == 2020) {
			planerCore = vfwPlaner2020Core;
		}
		else if (jahr == 2021) {
			planerCore = vfwPlaner2021Core;
		}
		else if (jahr == 2022) {
			planerCore = vfwPlaner2022Core;
		}
		else if (jahr == 2023) {
			planerCore = vfwPlaner2023Core;
		}
		else {
			/* NPTASK ladislav.nagy 02.05.2020 12:15 Consolidate how to return InsteadOfMessage. */
			/* LPTASK ladislav.nagy 02.05.2020 12:15 Localize */
			throw new BCxLocalizableException("Das aktuelle Jahr ist zur Zeit vom Portlet noch nicht unterstützt.", null);
		}

		// Check if data should be evaluated
		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.VFW)) {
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
		return BCsLocalizator.getText(BCrgHDSMBundle.FUR_DEN_AUSGEWAHLTEN_HANDLER_UND_DAS_AUSGEWAHLTE_KALENDERJA1);
	};


//	@Override
//	@Transactional(readOnly = true)
//	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
//	public BCiOutputDataObject getPortletData(@Valid @ValidTO BCiPortletRequestITO aRequestITO) {
//		Long requestIdHaendler = aRequestITO.getIdHaendler();
//
//		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.LW);
//		int jahr = BCsHMDDateUtils.getDatePart(calculationDate, Calendar.YEAR);
//
//		if (jahr != 2020) {
//			/* LPTASK ladislav.nagy 02.05.2020 12:15 Localize */
//			throw new BCxLocalizableException("Das aktuelle Jahr ist zur Zeit vom Portlet noch nicht unterstützt.", null);
//		}
//
//		// Check if data should be evaluated
//		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.VFW)) {
//			BCiPlanerCache inputData = vfwPlaner2020Core.getPlanerInputData(jahr, calculationDate, requestIdHaendler);
//			BCiOutputDataObject result = resolvePortletData(inputData);
//
//			/* HPTASK ladislav.nagy 30.03.2020 14:39  Change the following code. But anyway a bigger refactoring will be necessary because of more test time periods (and not only from-to). */
//			// If the list of ModellSets is empty, then show a message instead of it
//			if ((result instanceof BCigdPortletDataOTO) && (((BCigdPortletDataOTO) result).getResources().isEmpty())) {
//				((BCigdPortletDataOTO) result).setInsteadOfResourcesMessage("Keine Messung bis 30.04.2020");
//			}
//			return result;
//		}
//		else {
//			return fillAndGetNoPlanerDataMessage(new BCcgdMessageOTO());
//		}
//	}
//
//	private BCiOutputDataObject resolvePortletData(BCiPlanerCache aPlanerCache) {
//		BCiPortletDataOTO dataWithoutMinAnzahl = vfwPlaner2020Core.calculatePlanerErgebnis(
//				aPlanerCache.getJahr(),
//				aPlanerCache.getCalculationForDate(),
//				aPlanerCache.getObsoleteBestellungenList(),
//				aPlanerCache.getObsoleteModellSetsList(),
//				aPlanerCache.getHauptHaendlerEO(),
//				aPlanerCache.getObsoleteModellSetsMinAnzahlMap(),
//				aPlanerCache.getStichtagPeriodeErgebnis());
//		/* HPTASK ladislav.nagy 02.04.2020 11:06  je v predkovy, lze pouzit vfwPlaner2020Core misto lwPlaner2020Core. */
//		return calculatePortletDataWithMinAnzahl(dataWithoutMinAnzahl, aPlanerCache, BCnModellSetGruppe.VFW);
//	}

//	@Override
//	protected String getNoPlanerDataMessageText() {
//		return BCsLocalizator.getText(BCrgHDSMBundle.FUR_DEN_AUSGEWAHLTEN_HANDLER_UND_DAS_AUSGEWAHLTE_KALENDERJA1);
//	}

}
