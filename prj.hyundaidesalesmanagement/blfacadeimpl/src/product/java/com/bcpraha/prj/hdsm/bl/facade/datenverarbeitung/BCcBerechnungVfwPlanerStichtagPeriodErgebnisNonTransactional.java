package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiVfwPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCcBerechnungVfwPlanerStichtagPeriodErgebnisNonTransactional}
 * </p>
 * <p>
 * Description: Berechnung VFW-Planer stichtag period ergebnis non transactional class
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/15/2019 7:27 AM
 */
@Service
public class BCcBerechnungVfwPlanerStichtagPeriodErgebnisNonTransactional extends BCcBerechnungPlanerStichtagPeriodErgebnisNonTransactional implements BCiBerechnungVfwPlanerStichtagPeriodErgebnisNonTransactional {

	@Autowired
	private BCiVfwPlanerStichtagPeriodeErgebnisService vfwPlanerStichtagPeriodeErgebnisCore;


	@Override
	protected BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(
			BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration) {
		return doPlanerDatenverarbeitung(aProcessTask, vfwPlanerStichtagPeriodeErgebnisCore, BCnModellSetGruppe.VFW);
	}

	@Override
	protected void checkPermissionToStartDatenverarbeitung() {
		//* HPTASK Richard Lipka 4/15/2019 11:39 AM implement */
	}

	@Override
	protected String getAsyncProcessName() {
		return "Calculate VFW-Planer Stichtag period ergebnis non transactional";
	}

}
