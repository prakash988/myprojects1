package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCiFbcVfwPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.BCiVfwFilialenPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCcBerechnungVfwFilialenPlanerStichtagPeriodErgebnisNonTransactional}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 21.03.2022 12:34
 */
public class BCcBerechnungVfwFilialenPlanerStichtagPeriodErgebnisNonTransactional extends BCcBerechnungPlanerStichtagPeriodErgebnisNonTransactional implements BCiBerechnungVfwFilialenPlanerStichtagPeriodErgebnisNonTransactional {

	@Autowired
	private BCiVfwFilialenPlanerStichtagPeriodeErgebnisService fbcVfwPlanerStichtagPeriodeErgebnisCore;


	@Override
	protected BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(
			BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration) {
		return doPlanerDatenverarbeitung(aProcessTask, fbcVfwPlanerStichtagPeriodeErgebnisCore, BCnModellSetGruppe.FBC_VFW);
	}

	@Override
	protected void checkPermissionToStartDatenverarbeitung() {
		//* HPTASK Richard Lipka 4/15/2019 11:39 AM implement */
	}

	@Override
	protected String getAsyncProcessName() {
		return "Calculate FBC-VFW-Planer Stichtag period ergebnis non transactional";
	}
}
