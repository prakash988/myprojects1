package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCsProcessUtils;
import com.bcpraha.prj.hdsm.bl.common.BCxFatalException;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungTyp;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiPlanerStichtagPeriodeErgebnisService;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.dal.dao.haendler.BCiHaendlerDAO;
import com.bcpraha.prj.hdsm.dal.dao.planer.BCiCommonPlanerDAO;
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetGruppeEO;
import com.bcpraha.prj.hdsm.dal.eo.planer.stichtag.BCcPlanerStichtagPeriodeMessungEO;

/**
 * <p>
 * Title: {@link BCcBerechnungPlanerStichtagPeriodErgebnisNonTransactional}
 * </p>
 * <p>
 * Description: Berechnung VFW-Planer stichtag period ergebnis non transactional interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/15/2019 11:14 AM
 */
public abstract class BCcBerechnungPlanerStichtagPeriodErgebnisNonTransactional extends BCcNoTransactionalFacade {

	@Autowired
	private BCiHaendlerDAO haendlerDAO;

	@Autowired
	private BCiCommonPlanerDAO planerDAO;

	/**
	 * Planer datenverarbeitung
	 *
	 * @param aProcessTask process task
	 * @param aPlanerStichtagPeriodeErgebnisCore Planer Stichtag period ergebnis core
	 * @param aModellSetGruppe LW or VWF model set group
	 * @return datenverarbeitung process info OTO
	 */
	public BCiDatenverarbeitungProgressInfoOTO doPlanerDatenverarbeitung(
			BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask,
			BCiPlanerStichtagPeriodeErgebnisService aPlanerStichtagPeriodeErgebnisCore,
			BCnModellSetGruppe aModellSetGruppe) {

		BCigdDatenverarbeitungProgressInfoOTO progressInfo = new BCcgdDatenverarbeitungProgressInfoOTO();
		BCsDatenverarbeitungFacadeHelper.reinitDatenverarbeitungProgressInfoOto(progressInfo);

		aProcessTask.setData(progressInfo);
		aProcessTask.setPhase("Berechnung " + aModellSetGruppe.getName() + " Planer stichtag period ergebnis");
		aProcessTask.setProgress(0);

		progressInfo.setCountOfAllManagedRecords(0);

		progressInfo.setIdDatenverarbeitung(aPlanerStichtagPeriodeErgebnisCore.createAndSaveDatenverarbeitung(BCnModellSetGruppe.LW.equals(
				aModellSetGruppe)
				? BCnDatenverarbeitungTyp.BERECHNUNG_LW_PLANER_STICHTAG_PERIODE_ERGEBNIS
				: BCnDatenverarbeitungTyp.BERECHNUNG_VFW_PLANER_STICHTAG_PERIODE_ERGEBNIS));

		Date datum = new Date();
		Calendar calendar = new GregorianCalendar();
		calendar.setTime(datum);
		int jahr = calendar.get(Calendar.YEAR);

		BCcModellSetGruppeEO modellSetGruppe = planerDAO.getModellSetGruppeEO(aModellSetGruppe, jahr);

		BCcPlanerStichtagPeriodeMessungEO planerStichtagPeriodeMessung = planerDAO.findPlanerStichtagPeriodeMessungByDatumAndModellSetGruppe(datum, modellSetGruppe);

		if (planerStichtagPeriodeMessung != null) {

			// Reset IST_LETZTE_MESSUNG flag on the last messung
			BCcPlanerStichtagPeriodeMessungEO latestPlanerStichtagPeriodeMessung = planerDAO.findPlanerStichtagPeriodeMessung(
					planerStichtagPeriodeMessung.getPlanerStichtagPeriode(),
					true);
			aPlanerStichtagPeriodeErgebnisCore.setLetztePlanerStichtagPeriodMessung(latestPlanerStichtagPeriodeMessung, false);

			// Update haendler Stand
			aPlanerStichtagPeriodeErgebnisCore.createStichtagMessungProtocolForAllHaendler(planerStichtagPeriodeMessung, datum, jahr);

			// Get haendler stand list
			List<Long> haendlerList = haendlerDAO.getHaendlerListFromHaendlerStandWithPositiveWirdAusgewertet(planerStichtagPeriodeMessung);

			int size = haendlerList.size();
			int index = 0;

			progressInfo.setCountOfAllWaitingToProcess(size);

			for (Long idHaendler : haendlerList) {

				++index;

				aProcessTask.setProgress(BCsProcessUtils.getProcessTaskProgress(index, size));

				try {
					if (!planerDAO.existStichtagPeriodeErgebnisForHaendler(idHaendler, planerStichtagPeriodeMessung)) {
						aPlanerStichtagPeriodeErgebnisCore.calculateStichtagPeriodErgebnis(
								progressInfo,
								jahr,
								planerStichtagPeriodeMessung.getPlanerStichtagPeriode().getStichtagDatum(),
								modellSetGruppe.getId(),
								idHaendler,
								planerStichtagPeriodeMessung);
						progressInfo.setCountOfAllManagedRecords(progressInfo.getCountOfAllManagedRecords() + 1);

						if (index % 100 == 0) {  // Just update state in Datenverarbeitung tables after each 100 processed records
							aPlanerStichtagPeriodeErgebnisCore.updateDatenverarbeitung(aProcessTask.getData());
						}
					} else {
						// We skip calculation so let's report it as ignored
						progressInfo.setCountOfIgnored(progressInfo.getCountOfIgnored() + 1);
					}
				}
				catch (BCxFatalException e) {
					aPlanerStichtagPeriodeErgebnisCore.updateDatenverarbeitung(aProcessTask.getData());
					// Such exception should lead to import interruption.
					// It is caused by the aspect {@link com.bcpraha.prj.hdsm.bl.facade.common.aspect.BCcAsyncFacadeAroundAspect}.
					// The import ends up with a state FAILED.
					throw (e);
				}
				catch (Exception e) {
					aPlanerStichtagPeriodeErgebnisCore.updateDatenverarbeitung(aProcessTask.getData());
				}
			}

			// Set IST_LETZTE_MESSUNG flag to new last Stichtag Periode Messung
			aPlanerStichtagPeriodeErgebnisCore.setLetztePlanerStichtagPeriodMessung(planerStichtagPeriodeMessung, true);

		}

		// Update latest state in Datenverarbeitung tables
		aPlanerStichtagPeriodeErgebnisCore.finishDatenverarbeitung(aProcessTask.getData());

		aProcessTask.setProgress(BCsProcessUtils.PROCESS_COMPLETE_CONST);

		return progressInfo;

	}
}
