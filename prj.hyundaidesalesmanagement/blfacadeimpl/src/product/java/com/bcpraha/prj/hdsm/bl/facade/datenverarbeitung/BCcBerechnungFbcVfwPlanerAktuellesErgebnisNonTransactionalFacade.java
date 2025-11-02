package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.BCiFbcVfwPlanerAktuelleErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.fbcvfwplaner2021.BCiFbcVfwPlaner2021Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.fbcvfwplaner2022.BCiFbcVfwPlaner2022Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.fbcvfwplaner2023.BCiFbcVfwPlaner2023Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiVfwPlanerAktuelleErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2019.BCiVfwPlaner2019Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2020.BCiVfwPlaner2020Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2021.BCiVfwPlaner2021Facade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCcBerechnungFbcVfwPlanerAktuellesErgebnisNonTransactionalFacade}
 * </p>
 * <p>
 * Description: Berechnung VFW-Planer aktuelles ergebnis non transactional facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 19.10.2021
 */
@Service
public class BCcBerechnungFbcVfwPlanerAktuellesErgebnisNonTransactionalFacade extends BCcBerechnungPlanerAktuellesErgebnisNonTransactionalFacade
		implements BCiBerechnungFbcVfwPlanerAktuellesErgebnisNonTransactionalFacade {

	@Autowired
	private BCiFbcVfwPlanerAktuelleErgebnisService fbcVfwPlanerAktuelleErgebnisService;

	@Autowired
	private BCiFbcVfwPlaner2021Facade fbcVfwPlaner2021Facade;

	@Autowired
	private BCiFbcVfwPlaner2022Facade fbcVfwPlaner2022Facade;

	@Autowired
	private BCiFbcVfwPlaner2023Facade fbcVfwPlaner2023Facade;

	@Override
	protected void checkPermissionToStartDatenverarbeitung() {
		/* HPTASK Stefan Felber 09.04 17:09:20  IMPLEMENT */
	}

	@Override
	protected String getAsyncProcessName() {
		return "Calculate FBC-VFW-Planer aktuelle Ergebnis";
	}

	@Override
	public BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(
			BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration) {

		BCiDatenverarbeitungProgressInfoOTO result = doPlanerDatenverarbeitung(
				aProcessTask,
				fbcVfwPlanerAktuelleErgebnisService,
				BCnModellSetGruppe.FBC_VFW);

		int currentJahr = Calendar.getInstance().get(Calendar.YEAR);
		switch (currentJahr) {
		case 2021:
			fbcVfwPlaner2021Facade.createFbcVfwPlanerReportSync(2021);
			break;
		case 2022:
			fbcVfwPlaner2022Facade.createFbcVfwPlanerReportSync(2022);
			break;
		case 2023:
			fbcVfwPlaner2023Facade.createFbcVfwPlanerReportSync(2023);
			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported year.", null);
		}

		return result;
	}
}
