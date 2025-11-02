package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungMeldungTyp;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.core.planer.BCiAbstractPlanerCore;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerCache;
import com.bcpraha.prj.hdsm.bl.core.planer.cache.BCiPlanerModellSetCache;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCcDatenverarbeitungFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerEventForNotConsolidatedRichtlinieOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPlanerRichtlinieEvaluationDeltaTO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.BCcPlanerAktuellesErgebnisEO;

/**
 * <p>
 * Title: {@link BCcAbstractPlanerAktuellesErgebnisService}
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
 * @date 25.06.2020 23:19
 */
public abstract class BCcAbstractPlanerAktuellesErgebnisService extends BCcDatenverarbeitungFacade
		implements BCiAbstractPlanerAktuellesErgebnisService {

	@Autowired
	private BCiCommonPlanerDAO commonPlanerDAO;

	@Autowired
	private BCiHaendlerDAO haendlerDAO;

	abstract protected BCiAbstractPlanerCore getAbstractPlanerCore();

	abstract protected String getNutzungTyp();

	@Override
	@Transactional
	public List<Long> getNeuwagenAktivAndJvzDefinedIdHaendlerList(Date aDatum, BCnJvzType aJvzType, Long aIdHaendler) {
		return haendlerDAO.getNeuwagenAktivAndJvzDefinedIdHaendlerList(aDatum, aJvzType, aIdHaendler);
	}

	private int getCountOfMissingCarsInModellSet(
			BCiPlanerModellSetCache aModellSetCache,
			BCiPlanerEventForNotConsolidatedRichtlinieOTO aPlanerEventForNotConsolidatedRichtlinie) {
		int overfulling = getAbstractPlanerCore().calculateCountOfOverfulfillingOrMissingBestellungenFromPlanerEventForNotConsolidatedRichtlinie(
				aModellSetCache, aPlanerEventForNotConsolidatedRichtlinie, true, true);
		if (overfulling > 0) {
			return 0;
		}
		else {
			return (-1) * overfulling;
		}
	}

	@Override
	@Transactional
	public void calculateAndInsertAktuelleErgebnis(
			Date aCalculationDate,
			Long aIdHaendler,
			BCigdDatenverarbeitungProgressInfoOTO aProgressInfo) {

		try {
			/* NPTASK ladislav.nagy 25.06.2020 21:54 Improve work with the link to PlanerCore (year independence)  */
			/* NPTASK ladislav.nagy 25.06.2020 21:57  What date and year has to be used? (Begin of the new year)*/
			BCiPlanerCache planerCache = getAbstractPlanerCore().getPlanerInputData(
					BCsHMDDateUtils.getDatePart(aCalculationDate, Calendar.YEAR),
					aCalculationDate,
					aIdHaendler);
			BCcPlanerAktuellesErgebnisEO eo = new BCcPlanerAktuellesErgebnisEO();

			/* NPTASK ladislav.nagy 25.06.2020 22:06  Why to set IdHaendler as well as haendlerEO?? Do we need both of them in EO??  */
			eo.setIdHaendler(aIdHaendler);
			/* NPTASK ladislav.nagy 25.06.2020 22:08 Avoid the direct link to DAO. */
			BCcHaendlerEO haendlerEO = haendlerDAO.getHaendler(aIdHaendler);
			eo.setHaendlerEO(haendlerEO);
			/* HPTASK ladislav.nagy 25.06.2020 22:15 Do not used hard string. */
			eo.setNutzungTyp(getNutzungTyp());
			eo.setDatum(aCalculationDate);

			// And now calculate and set the counts

			int gueltigAnzahl = 0;
			int karenzzeitAnzahl = 0;
			int ausnahmegenehmigungAnzahl = 0;
			int rotAnzahl = 0;

			BCiPlanerRichtlinieEvaluationDeltaTO summedEvaluationDeltas;
			BCiPlanerRichtlinieEvaluationDeltaTO summedEvaluationDeltasOfSubModellSet;

			BCiPlanerEventForNotConsolidatedRichtlinieOTO notConsolidatedRichtlinieOTO;
			for (BCiPlanerModellSetCache ms : planerCache.getModellSetCacheList()) {

				// Sum only counts from the Haupt-ModellSets
				if (ms.getModellSetEO().getIdModellSetAlsHaupt() == null) {

					BCiPlanerEventForNotConsolidatedRichtlinieOTO planerEventForNotConsolidatedRichtlinie = ms.findNotConsolidatedRichtlinieEventWithDetailsForADate(
							aCalculationDate);
					summedEvaluationDeltas = planerEventForNotConsolidatedRichtlinie.getSummedEvaluationDeltas();

					gueltigAnzahl += summedEvaluationDeltas.getGueltigAnzahl();
					karenzzeitAnzahl += summedEvaluationDeltas.getKarenzzeitAnzahl();
					ausnahmegenehmigungAnzahl += summedEvaluationDeltas.getAusnahmegenehmigungAnzahl();

					int missingAnzahlOfHauptModellSet = getCountOfMissingCarsInModellSet(ms, planerEventForNotConsolidatedRichtlinie);
					int summedMissingAnzahlOfSubModellSets = 0;

					for (BCiPlanerModellSetCache ms2 : planerCache.getModellSetCacheList()) {
						if (ms.getModellSetEO().equals(ms2.getModellSetEO().getModelSetAlsHaupt())) {
							summedEvaluationDeltasOfSubModellSet = ms2.findNotConsolidatedRichtlinieEventWithDetailsForADate(
									aCalculationDate).getSummedEvaluationDeltas();
							summedMissingAnzahlOfSubModellSets += getCountOfMissingCarsInModellSet(ms2, planerEventForNotConsolidatedRichtlinie);
						}
					}
					rotAnzahl += Math.max(missingAnzahlOfHauptModellSet, summedMissingAnzahlOfSubModellSets);
				}
			}

			eo.setAnzahlGewertet(gueltigAnzahl + karenzzeitAnzahl + ausnahmegenehmigungAnzahl);
			/* NPTASK ladislav.nagy 25.06.2020 23:09  Recommend to HMD to change the logic and to show a count of gueltigAnzahl instead of gueltigAnzahl + ausnahmegenehmigungAnzahl */
			eo.setAnzahlGewertetOhneKarenz(gueltigAnzahl + ausnahmegenehmigungAnzahl);
			eo.setAnzahlRot(rotAnzahl);
			eo.setAnzahlGrau(karenzzeitAnzahl);

			commonPlanerDAO.insertAktuellesErgebnis(eo);

		}
		catch (Exception e) {
			this.addDatenverarbeitungMeldungAndActualizeCounters(aProgressInfo, BCnDatenverarbeitungMeldungTyp.ERROR,
					buildMeldung(String.valueOf(aIdHaendler), "%s", e.getLocalizedMessage()));
			throw e;
		}

	}
}