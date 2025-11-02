package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2021.BCiLwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.lwplaner.lwplaner2023.BCiLwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerAktuellesErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.BCiLwPlanerAktuelleErgebnisService;

/**
 * <p>
 * Title: {@link BCcLwPlanerAktuelleErgebnisService}
 * </p>
 * <p>
 * Description: Core service which is responsible for calculating of aktuelle ergebnis for LW
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 3/28/2019 10:06 AM
 */
@Service
public class BCcLwPlanerAktuelleErgebnisService extends BCcAbstractPlanerAktuellesErgebnisService
		implements BCiLwPlanerAktuelleErgebnisService {

//	@Autowired
//	private BCiCommonPlanerDAO planerDAO;
//
//	@Autowired
//	private BCiHaendlerDAO haendlerDAO;
//
//	@Autowired
//	private BCiLwPlaner2020DAO lwPlanerDAO;

	@Autowired
	private BCiLwPlaner2023Core lwPlanerCore;

	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return lwPlanerCore;
	}

	@Override
	protected String getNutzungTyp() {
		return "LW";
	}

// DELETE REFACTORED CODE
//
//		Calendar calendar = new GregorianCalendar();
//		calendar.setTime(aCalculationDate);
//		int jahr = calendar.get(Calendar.YEAR);
//
//		try {
//			BCcHaendlerEO haendlerEO = haendlerDAO.getHaendler(aIdHaendler);
//			// Read common planer input data
//			BCiPlanerCache planerInputData = lwPlanerCore.getPlanerInputDataWithoutModellSet(
//					jahr,
//					aCalculationDate,
//					haendlerEO.getIdHaendler(),
//					BCnModellSetGruppe.LW);
//			List<BCiPlanerBestellungOTO> bestellungList = lwPlanerDAO.getBestellungList(
//					jahr,
//					planerInputData.getIdHaendlerList());
//
//			// Get modell set for requested jahr
//			List<BCcModellSetEO> modellSets = new ArrayList<>(lwPlanerDAO.getPlanerModellSetListForYear(jahr));
//
//			// INSERT
//			BCcPlanerAktuellesErgebnisEO aktuelleErgebnisToInsertEO = lwPlanerCore.calculateAktuelleErgebnisForHaendler(
//					aCalculationDate,
//					new BCcPlanerAktuellesErgebnisEO(),
//					haendlerEO,
//					BCnModellSetGruppe.LW,
//					bestellungList,
//					modellSets,
//					planerInputData.getObsoleteModellSetsMinAnzahlMap());
//			planerDAO.insertAktuellesErgebnis(aktuelleErgebnisToInsertEO);
//
//		}
//		catch (Exception e) {
//			this.addDatenverarbeitungMeldungAndActualizeCounters(aProgressInfo, BCnDatenverarbeitungMeldungTyp.ERROR,
//					buildMeldung(String.valueOf(aIdHaendler), "%s", e.getLocalizedMessage()));
//			throw e;
//		}
//	}

}
