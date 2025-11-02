package com.bcpraha.prj.hdsm.bl.facade.planer.fbcvfwplaner.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiBerechnungFbcVfwPlanerStichtagPeriodErgebnisNonTransactional;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiBerechnungVfwPlanerStichtagPeriodErgebnisNonTransactional;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungConfigurationITO;

/**
 * <p>
 * Title: {@link BCcFbcVfwPlanerStichtagPeriodeErgebnisJob}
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
 * @author tomas.vinkler
 * @date 19.10.2021
 */
@Service
public class BCcFbcVfwPlanerStichtagPeriodeErgebnisJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiBerechnungFbcVfwPlanerStichtagPeriodErgebnisNonTransactional fbcVfwPlanerStichtagPeriodErgebnisNonTransactional;

	@Override
	protected void executeJob() {
		// Prepare import parameters
		BCigdDatenverarbeitungConfigurationITO configuration = new BCcgdDatenverarbeitungConfigurationITO();

		// Execute import
		fbcVfwPlanerStichtagPeriodErgebnisNonTransactional.runDatenverarbeitung(configuration);
	}

	@Override
	protected String getJobName() {
		return "FBC-VFW planer stichtag period ergebnis ergebnis job";
	}
}
