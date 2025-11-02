package com.bcpraha.prj.hdsm.bl.facade.planer.lwplaner.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiBerechnungLwPlanerStichtagPeriodErgebnisNonTransactional;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungConfigurationITO;

/**
 * <p>
 * Title: {@link BCcLwPlanerStichtagPeriodeErgebnisJob}
 * </p>
 * <p>
 * Description: Calculate LW planer stichtag period ergebnis
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 4/5/2019 1:29 PM
 */
@Service
public class BCcLwPlanerStichtagPeriodeErgebnisJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiBerechnungLwPlanerStichtagPeriodErgebnisNonTransactional lwPlanerStichtagPeriodErgebnisNonTransactional;

	@Override
	protected void executeJob() {
		// Prepare import parameters
		BCigdDatenverarbeitungConfigurationITO configuration = new BCcgdDatenverarbeitungConfigurationITO();

		// Execute import
		lwPlanerStichtagPeriodErgebnisNonTransactional.runDatenverarbeitung(configuration);
	}

	@Override
	protected String getJobName() {
		return "LW planer stichtag period ergebnis ergebnis job";
	}
}
