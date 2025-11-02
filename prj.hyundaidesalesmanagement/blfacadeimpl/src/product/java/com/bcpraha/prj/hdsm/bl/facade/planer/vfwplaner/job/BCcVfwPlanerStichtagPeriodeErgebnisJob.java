package com.bcpraha.prj.hdsm.bl.facade.planer.vfwplaner.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiBerechnungVfwPlanerStichtagPeriodErgebnisNonTransactional;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungConfigurationITO;

/**
 * <p>
 * Title: {@link BCcVfwPlanerStichtagPeriodeErgebnisJob}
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
public class BCcVfwPlanerStichtagPeriodeErgebnisJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiBerechnungVfwPlanerStichtagPeriodErgebnisNonTransactional vfwPlanerStichtagPeriodErgebnisNonTransactional;

	@Override
	protected void executeJob() {
		// Prepare import parameters
		BCigdDatenverarbeitungConfigurationITO configuration = new BCcgdDatenverarbeitungConfigurationITO();

		// Execute import
		vfwPlanerStichtagPeriodErgebnisNonTransactional.runDatenverarbeitung(configuration);
	}

	@Override
	protected String getJobName() {
		return "VFW planer stichtag period ergebnis ergebnis job";
	}
}
