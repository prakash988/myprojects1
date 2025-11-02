package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiBerechnungLwPlanerAktuellesErgebnisNonTransactionalFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungConfigurationITO;

/**
 * <p>
 * Title: {@link BCcLwPlanerAktuelleErgebnisJob}
 * </p>
 * <p>
 * Description: Job which is responsible for calculation of LW aktuelle Ergebnis
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka, Stefan Felber
 * @date 3/28/2019 8:02 AM
 */
@Service
public class BCcLwPlanerAktuelleErgebnisJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiBerechnungLwPlanerAktuellesErgebnisNonTransactionalFacade berechnungLwPlanerAktuellesErgebnisNonTransactionalFacade;

	@Override
	protected void executeJob() {

		// Prepare import parameters
		BCigdDatenverarbeitungConfigurationITO configuration = new BCcgdDatenverarbeitungConfigurationITO();

		// Execute import
		this.berechnungLwPlanerAktuellesErgebnisNonTransactionalFacade.runDatenverarbeitung(configuration);
	}
	@Override
	protected String getJobName() {
		return "LW planer aktuelles Ergebnis";
	}



}
