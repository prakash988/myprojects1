package com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.async.BCsProcessUtils;
import com.bcpraha.prj.hdsm.bl.common.BCxFatalException;
import com.bcpraha.prj.hdsm.bl.common.datenverarbeitung.BCnDatenverarbeitungTyp;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnJvzType;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnModellSetGruppe;
import com.bcpraha.prj.hdsm.bl.common.util.BCsHMDDateUtils;
import com.bcpraha.prj.hdsm.bl.facade.planer.BCiAbstractPlanerAktuellesErgebnisService;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCiDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungProgressInfoOTO;
import com.bcpraha.prj.hdsm.dal.dao.BCiDaoManager;

/**
 * <p>
 * Title: {@link BCcBerechnungPlanerAktuellesErgebnisNonTransactionalFacade}
 * </p>
 * <p>
 * Description: Berechnung Planer aktuelle ergebnis non transactional abstract class
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/12/2019 10:26 AM
 */
public abstract class BCcBerechnungPlanerAktuellesErgebnisNonTransactionalFacade extends BCcNoTransactionalFacade {

	@Autowired
	protected BCiDaoManager daoManager;

	/**
	 * Planer datenverarbeitung
	 *
	 * @param aProcessTask process task
	 * @param aPlanerAktuelleErgebnisService aktuelle ergebnis service
	 * @param aModellSetGruppe LW or VWF model set group
	 * @return datenverarbeitung process info OTO
	 */
	public BCiDatenverarbeitungProgressInfoOTO doPlanerDatenverarbeitung(
			BCcProcessTask<BCigdDatenverarbeitungProgressInfoOTO> aProcessTask,
			BCiAbstractPlanerAktuellesErgebnisService aPlanerAktuelleErgebnisService,
			BCnModellSetGruppe aModellSetGruppe) {

		Date calculationDate = BCsHMDDateUtils.getCurrentDateWithoutTime();

		BCigdDatenverarbeitungProgressInfoOTO progressInfo = new BCcgdDatenverarbeitungProgressInfoOTO();
		BCsDatenverarbeitungFacadeHelper.reinitDatenverarbeitungProgressInfoOto(progressInfo);

		aProcessTask.setData(progressInfo);
		aProcessTask.setPhase("Berechnung " + aModellSetGruppe.getName() + " Planer Aktuelles Ergebnis");
		aProcessTask.setProgress(0);

		progressInfo.setCountOfAllManagedRecords(0);

		progressInfo.setIdDatenverarbeitung(aPlanerAktuelleErgebnisService.createAndSaveDatenverarbeitung(BCnModellSetGruppe.LW.equals(aModellSetGruppe)
				? BCnDatenverarbeitungTyp.BERECHNUNG_LW_PLANER_AKTUELLES_ERGEBNIS
				: BCnDatenverarbeitungTyp.BERECHNUNG_VFW_PLANER_AKTUELLES_ERGEBNIS));

		// Delete all aktuelle ergebnis for modell set gruppe
		daoManager.getPlanerDAO().deleteAllAktuelleErgebnis(aModellSetGruppe);

		// Get all active haendler in list
		BCnJvzType jvzType = BCnModellSetGruppe.LW.equals(aModellSetGruppe) ? BCnJvzType.LW : BCnJvzType.VFW;
		List<Long> haendlerList = aPlanerAktuelleErgebnisService.getNeuwagenAktivAndJvzDefinedIdHaendlerList(calculationDate, jvzType, null);

		int size = haendlerList.size();
		int index = 0;

		progressInfo.setCountOfAllWaitingToProcess(size);

		// Go throw all Haendler and update or insert aktuelle ergebnis
		for (Long idHaendler : haendlerList) {

			++index;

			aProcessTask.setProgress(BCsProcessUtils.getProcessTaskProgress(index, size));

			try {
				aPlanerAktuelleErgebnisService.calculateAndInsertAktuelleErgebnis(calculationDate, idHaendler, progressInfo);
				progressInfo.setCountOfAllManagedRecords(progressInfo.getCountOfAllManagedRecords() + 1);
			}
			catch (
					BCxFatalException e) {
				aPlanerAktuelleErgebnisService.updateDatenverarbeitung(aProcessTask.getData());
				// Such exception should lead to import interruption.
				// It is caused by the aspect {@link com.bcpraha.prj.hdsm.bl.facade.common.aspect.BCcAsyncFacadeAroundAspect}.
				// The import ends up with a state FAILED.
				throw (e);
			}
			catch (Exception e) {
				aPlanerAktuelleErgebnisService.updateDatenverarbeitung(aProcessTask.getData());
			}
		}

		// Update latest state in Datenverarbeitung tables
		aPlanerAktuelleErgebnisService.finishDatenverarbeitung(aProcessTask.getData());

		aProcessTask.setProgress(BCsProcessUtils.PROCESS_COMPLETE_CONST);

		return progressInfo;
	}

}
