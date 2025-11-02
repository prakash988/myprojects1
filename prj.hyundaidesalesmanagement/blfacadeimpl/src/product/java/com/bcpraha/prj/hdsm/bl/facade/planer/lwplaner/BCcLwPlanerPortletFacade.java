package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner;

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
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2020.BCiLwPlaner2020Core;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2021.BCiLwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2022.BCiLwPlaner2022Core;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2023.BCiLwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerPortletFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletRequestITO;

/**
 * <p>
 * Title: {@link BCcLwPlanerPortletFacade}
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
 * @date 02.05.2020 11:41
 */
@Validated
@Service
public class BCcLwPlanerPortletFacade extends BCcAbstractPlanerPortletFacade implements BCiLwPlanerPortletFacade {

	/* NPTASK ladislav.nagy 02.05.2020 11:56  Dedit od BCcAbstractLwPlanerFacade nebo nechat nezavisle ?  */

	@Autowired
	private BCiLwPlaner2020Core lwPlaner2020Core;

	@Autowired
	private BCiLwPlaner2021Core lwPlaner2021Core;

	@Autowired
	private BCiLwPlaner2022Core lwPlaner2022Core;

	@Autowired
	private BCiLwPlaner2023Core lwPlaner2023Core;

	/* LPTASK ladislav.nagy 19.05.2020 22:14  Think about this construct. */
	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return lwPlaner2020Core;
	}

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiPortletBasicInfoOTO getPortletBasicInfo() {
		BCnPermissionLevel searchHaendlerInPortletPermissionLevel = planerSecurityResolver.resolvePortletSearchHaendlerPermissionLevel(
				getSessionBenutzer());

		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.LW);

		return createPortletBasicInfo(
				searchHaendlerInPortletPermissionLevel,
				calculationDate,
				planerCommons.getSupportedJahre(BCnModellSetGruppe.LW));
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiOutputDataObject getPortletData(@Valid @ValidTO BCiPortletRequestITO aRequestITO) {
		Long requestIdHaendler = aRequestITO.getIdHaendler();

		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.LW);
		int jahr = BCsHMDDateUtils.getDatePart(calculationDate, Calendar.YEAR);

		BCiAbstractPlanerCore planerCore;
		if (jahr == 2020) {
			planerCore = lwPlaner2020Core;
		}
		else if (jahr == 2021) {
			planerCore = lwPlaner2021Core;
		}
		else if (jahr == 2022) {
			planerCore = lwPlaner2022Core;
		}
		else if (jahr == 2023) {
			planerCore = lwPlaner2023Core;
		}
		else {
			/* NPTASK ladislav.nagy 02.05.2020 12:15 Consolidate how to return InsteadOfMessage. */
			/* LPTASK ladislav.nagy 02.05.2020 12:15 Localize */
			throw new BCxLocalizableException("Das aktuelle Jahr ist zur Zeit vom Portlet noch nicht unterstützt.", null);
		}

		/* HPTASK ladislav.nagy 21.05.2020 10:00 Should we really check it so? What about a new dealer that starts tomorrow or a dealer whose NW contract ended yesterday? */
		// Check if data should be evaluated
		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.LW)) {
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
		return BCsLocalizator.getText(BCrgHDSMBundle.FUR_DEN_AUSGEWAHLTEN_HANDLER_UND_DAS_AUSGEWAHLTE_KALENDERJA);
	}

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
//		if (haendlerCore.isNeuwagenVertragOfMainHaendlerAktivAndJvzDefined(requestIdHaendler, calculationDate, BCnJvzType.LW)) {
//			BCiPlanerCache planerCache = lwPlaner2020Core.getPlanerInputData(jahr, calculationDate, requestIdHaendler);
//			return resolvePortletData(planerCache);
//		}
//		else {
//			return fillAndGetNoPlanerDataMessage(new BCcgdMessageOTO());
//		}
//	}

//	private BCiOutputDataObject resolvePortletData(BCiPlanerCache aInputData) {
//		BCiPortletDataOTO dataWithoutMinAnzahl = lwPlaner2020Core.calculatePlanerErgebnis(
//				aInputData.getJahr(),
//				aInputData.getCalculationForDate(),
//				aInputData.getObsoleteBestellungenList(),
//				aInputData.getObsoleteModellSetsList(),
//				aInputData.getHauptHaendlerEO(),
//				aInputData.getObsoleteModellSetsMinAnzahlMap(),
//				aInputData.getStichtagPeriodeErgebnis());
//		return calculatePortletDataWithMinAnzahl(dataWithoutMinAnzahl, aInputData, BCnModellSetGruppe.LW);
//	}

// 	@Override
//	protected String getNoPlanerDataMessageText() {
//		return BCsLocalizator.getText(BCrgHDSMBundle.FUR_DEN_AUSGEWAHLTEN_HANDLER_UND_DAS_AUSGEWAHLTE_KALENDERJA);
//	}

}
