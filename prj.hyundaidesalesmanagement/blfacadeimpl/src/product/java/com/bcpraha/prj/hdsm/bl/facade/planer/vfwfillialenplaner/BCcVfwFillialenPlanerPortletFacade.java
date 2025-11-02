package com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner;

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

import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwfillialenplaner.BCiVfwFillialenPlanerCore;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerPortletFacade;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletRequestITO;

/**
 * <p>
 * Title: {@link BCcVfwFillialenPlanerPortletFacade}
 * </p>
 * <p>
 * Description: Vfw Fillialen Planer Portlet Facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 18-02-2022 16:54
 */
@Validated
@Service
public class BCcVfwFillialenPlanerPortletFacade extends BCcAbstractPlanerPortletFacade implements BCiVfwFillialenPlanerPortletFacade {

	/* NPTASK ladislav.nagy 02.05.2020 11:56  Dedit od BCcAbstractLwPlanerFacade nebo nechat nezavisle ?  */

	@Autowired
	private BCiVfwFillialenPlanerCore vfwFillialenPlanerCore;

	/* LPTASK ladislav.nagy 19.05.2020 22:14  Think about this construct. */
	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return vfwFillialenPlanerCore;
	}

	;

	@Override
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiPortletBasicInfoOTO getPortletBasicInfo() {
		BCnPermissionLevel searchHaendlerInPortletPermissionLevel = planerSecurityResolver.resolvePortletSearchHaendlerPermissionLevel(
				getSessionBenutzer());

		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.VFW_FILLIALEN);

		return createPortletBasicInfo(
				searchHaendlerInPortletPermissionLevel,
				calculationDate,
				planerCommons.getSupportedJahre(BCnModellSetGruppe.VFW_FILLIALEN));
	}

	/* LPTASK ladislav.nagy 06.01.2021 13:59 A similar code for LW - think whether to move a part of the code into an abstract parent. */
	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.VIEW_PLANER_DETAIL)
	public BCiOutputDataObject getPortletData(@Valid @ValidTO BCiPortletRequestITO aRequestITO) {
		Long requestIdHaendler = aRequestITO.getIdHaendler();

		Date calculationDate = planerCommons.getDefaultCalculationDate(BCnModellSetGruppe.VFW_FILLIALEN);
		int jahr = BCsHMDDateUtils.getDatePart(calculationDate, Calendar.YEAR);

		BCiAbstractPlanerCore planerCore = getAbstractPlanerCore();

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
		return BCsLocalizator.getText(BCrgHDSMBundle.FUR_DEN_AUSGEWAHLTEN_HANDLER_UND_DAS_AUSGEWAHLTE_KALENDERJA3);
	}

	;

}
