package com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiBerechnungFbcVfwPlanerAktuellesErgebnisNonTransactionalFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungConfigurationITO;

/**
 * <p>
 * Title: {@link BCcFbcVfwPlanerAktuelleErgebnisJob}
 * </p>
 * <p>
 * Description: Job which is responsible for calculation of VFW aktuelle Ergebnis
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
public class BCcFbcVfwPlanerAktuelleErgebnisJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiBerechnungFbcVfwPlanerAktuellesErgebnisNonTransactionalFacade fbcVfwPlanerAktuellesErgebnisNonTransactionalFacade;

	@Override
	protected void executeJob() {

		// Prepare import parameters
		BCigdDatenverarbeitungConfigurationITO configuration = new BCcgdDatenverarbeitungConfigurationITO();

		// Execute import
		this.fbcVfwPlanerAktuellesErgebnisNonTransactionalFacade.runDatenverarbeitung(configuration);
	}

	@Override
	protected String getJobName() {
		return "FBC-VFW aktuelle Ergebnis";
	}

}
