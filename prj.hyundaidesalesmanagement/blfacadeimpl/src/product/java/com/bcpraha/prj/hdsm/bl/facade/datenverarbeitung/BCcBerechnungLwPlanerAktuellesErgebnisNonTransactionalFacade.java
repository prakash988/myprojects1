package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.Calendar;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsExceptionFactory;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.BCiLwPlanerAktuelleErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2019.BCiLwPlaner2019Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2020.BCiLwPlaner2020Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2021.BCiLwPlaner2021Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2022.BCiLwPlaner2022Facade;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.lwplaner2023.BCiLwPlaner2023Facade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;

/**
 * <p>
 * Title: {@link BCcBerechnungLwPlanerAktuellesErgebnisNonTransactionalFacade}
 * </p>
 * <p>
 * Description: Berechnung LW-Planer aktuelles ergebnis non transactional facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 12.04 08:25:47
 */
@Service
public class BCcBerechnungLwPlanerAktuellesErgebnisNonTransactionalFacade extends BCcBerechnungPlanerAktuellesErgebnisNonTransactionalFacade implements BCiBerechnungLwPlanerAktuellesErgebnisNonTransactionalFacade {

	@Autowired
	private BCiLwPlanerAktuelleErgebnisService lwPlanerAktuelleErgebnisService;

	@Autowired
	private BCiLwPlaner2021Facade lwPlaner2021Facade;

	@Autowired
	private BCiLwPlaner2022Facade lwPlaner2022Facade;

	@Autowired
	private BCiLwPlaner2023Facade lwPlaner2023Facade;

	@Override
	protected void checkPermissionToStartDatenverarbeitung() {
		/* HPTASK Stefan Felber 09.04 17:09:20  IMPLEMENT */
	}

	@Override
	protected String getAsyncProcessName() {
		return "Calculate LW-Planer aktuelle Ergebnis";
	}

	@Override
	public BCiDatenverarbeitungProgressInfoOTO doDatenverarbeitung(
			BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask, BCiDatenverarbeitungConfigurationITO aConfiguration) {
		BCiDatenverarbeitungProgressInfoOTO result = doPlanerDatenverarbeitung(
				aProcessTask,
				lwPlanerAktuelleErgebnisService,
				BCnModellSetGruppe.LW);

		/* LPTASK ladislav.nagy 10.01.2021 2:50  Do not pass the year as a parameter. The facade must know it. */
		// TODO - UNCOMMENT WHEN LW 2023 ACTIVATED
		int currentJahr = BCsHMDDateUtils.getCurrentYear();
		switch (currentJahr) {
		case 2021:
			lwPlaner2021Facade.createLwPlanerReportSync(2021);
			break;
		case 2022:
			lwPlaner2022Facade.createLwPlanerReportSync(2022);
			break;
		case 2023:
			lwPlaner2023Facade.createLwPlanerReportSync(2023);
			break;
		default:
			throw BCsExceptionFactory.illegalArgumentException("Unsupported year.", null);
		}

		return result;
	}


}
