package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiVfwPlanerAktuelleErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2019.BCiVfwPlaner2019Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2020.BCiVfwPlaner2020Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2021.BCiVfwPlaner2021Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2022.BCiVfwPlaner2022Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.vfwplaner2023.BCiVfwPlaner2023Facade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCcBerechnungVfwPlanerAktuellesErgebnisNonTransactionalFacade}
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
 * @author Richard Lipka
 * @date 4/12/2019 9:54 AM
 */
@Service
public class BCcBerechnungVfwPlanerAktuellesErgebnisNonTransactionalFacade extends BCcBerechnungPlanerAktuellesErgebnisNonTransactionalFacade
		implements BCiBerechnungVfwPlanerAktuellesErgebnisNonTransactionalFacade {

	@Autowired
	private BCiVfwPlanerAktuelleErgebnisService vfwPlanerAktuelleErgebnisService;

	@Autowired
	private BCiVfwPlaner2019Facade vfwPlaner2019Facade;

	@Autowired
	private BCiVfwPlaner2020Facade vfwPlaner2020Facade;

	@Autowired
	private BCiVfwPlaner2021Facade vfwPlaner2021Facade;

	@Autowired
	private BCiVfwPlaner2022Facade vfwPlaner2022Facade;

	@Autowired
	private BCiVfwPlaner2023Facade vfwPlaner2023Facade;

	@Override
	protected void checkPermissionToStartDatenverarbeitung() {
		/* HPTASK Stefan Felber 09.04 17:09:20  IMPLEMENT */
	}

	@Override
	protected String getAsyncProcessName() {
		return "Calculate VFW-Planer aktuelle Ergebnis";
	}

	@Override
	public BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(
			BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration) {

		BCiDatenverarbeitungProgressInfoOTO result = doPlanerDatenverarbeitung(
				aProcessTask,
				vfwPlanerAktuelleErgebnisService,
				BCnModellSetGruppe.VFW);

		int currentJahr = Calendar.getInstance().get(Calendar.YEAR);
		switch (currentJahr) {
		case 2019:
			vfwPlaner2019Facade.createVfwPlanerReportSync(2019);
			break;
		case 2020:
			vfwPlaner2020Facade.createVfwPlanerReportSync(2020);
			break;
		case 2021:
			vfwPlaner2021Facade.createVfwPlanerReportSync(2021);
			break;
		case 2022:
			vfwPlaner2022Facade.createVfwPlanerReportSync(2022);
			break;
		case 2023:
			vfwPlaner2023Facade.createVfwPlanerReportSync(2023);
			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported year.", null);
		}

		return result;
	}
}
