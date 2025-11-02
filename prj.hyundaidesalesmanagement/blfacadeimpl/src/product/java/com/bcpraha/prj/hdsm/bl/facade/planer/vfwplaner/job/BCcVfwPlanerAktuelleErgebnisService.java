package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2021.BCiVfwPlaner2021Core;
import com.bcpraha.prj.hdsm.bl.core.planer.vfwplaner.vfwplaner2023.BCiVfwPlaner2023Core;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCcAbstractPlanerAktuellesErgebnisService;
import com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.BCiVfwPlanerAktuelleErgebnisService;

/**
 * <p>
 * Title: {@link BCcVfwPlanerAktuelleErgebnisService}
 * </p>
 * <p>
 * Description: Core service which is responsible for calculating of aktuelle ergebnis for VFW.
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
public class BCcVfwPlanerAktuelleErgebnisService extends BCcAbstractPlanerAktuellesErgebnisService
		implements BCiVfwPlanerAktuelleErgebnisService {

	@Autowired
	private BCiVfwPlaner2023Core vfwPlanerCore;

	@Override
	protected BCiAbstractPlanerCore getAbstractPlanerCore() {
		return vfwPlanerCore;
	}

	@Override
	protected String getNutzungTyp() {
		return "VFW";
	}

// DELETE REFACTORED CODE
//
//	@Override
//	@Transactional
//	public List<Long> getNeuwagenAktivAndJvzDefinedIdHaendlerList(Date aDatum, BCnJvzType aJvzType, Long aIdHaendler) {
//		return haendlerDAO.getNeuwagenAktivAndJvzDefinedIdHaendlerList(aDatum, aJvzType, aIdHaendler);
//	}
//
//	@Override
//	@Transactional
//	public void calculateAndInsertAktuelleErgebnis(
//			Date aCalculationDate,
//			Long aIdHaendler,
//			BCigdDatenverarbeitungProgressInfoOTO aProgressInfo) {
//
//		Calendar calendar = new GregorianCalendar();
//		calendar.setTime(aCalculationDate);
//		int jahr = calendar.get(Calendar.YEAR);
//
//		BCcHaendlerEO haendlerEO = null;
//		try {
//			haendlerEO = haendlerDAO.getHaendler(aIdHaendler);
//			// Read common planer input data
//			BCiPlanerCache planerInputData = vfwPlanerCore.getPlanerInputDataWithoutModellSet(
//					jahr,
//					aCalculationDate,
//					haendlerEO.getIdHaendler(),
//					BCnModellSetGruppe.VFW);
//
//			List<BCiPlanerBestellungOTO> bestellungList = vfwPlanerDAO.getBestellungList(
//					jahr,
//					planerInputData.getIdHaendlerList());
//
//			// Get modell set for requested jahr
//			List<BCcModellSetEO> modellSets = new ArrayList<>(vfwPlanerDAO.getPlanerModellSetListForYear(jahr));
//
//			// INSERT
//			BCcPlanerAktuellesErgebnisEO aktuelleErgebnisEO = vfwPlanerCore.calculateAktuelleErgebnisForHaendler(
//					aCalculationDate,
//					new BCcPlanerAktuellesErgebnisEO(),
//					haendlerEO,
//					BCnModellSetGruppe.VFW,
//					bestellungList,
//					modellSets,
//					planerInputData.getObsoleteModellSetsMinAnzahlMap());
//			planerDAO.insertAktuellesErgebnis(aktuelleErgebnisEO);
//
//		}
//		catch (Exception e) {
//			this.addDatenverarbeitungMeldungAndActualizeCounters(aProgressInfo, BCnDatenverarbeitungMeldungTyp.ERROR,
//					buildMeldung(haendlerEO != null ? haendlerEO.getNummer() : "", "%s", e.getLocalizedMessage()));
//			throw e;
//		}
//	}

}
