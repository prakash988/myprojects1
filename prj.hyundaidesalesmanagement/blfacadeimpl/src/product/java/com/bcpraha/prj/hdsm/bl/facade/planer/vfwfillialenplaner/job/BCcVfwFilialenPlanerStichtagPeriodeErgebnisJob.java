package com.bcpraha.prj.hdsm.bl.facade.planer.vfwfillialenplaner.job;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.prj.hdsm.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiBerechnungFbcVfwPlanerStichtagPeriodErgebnisNonTransactional;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiBerechnungVfwFilialenPlanerStichtagPeriodErgebnisNonTransactional;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungConfigurationITO;

/**
 * <p>
 * Title: {@link BCcVfwFilialenPlanerStichtagPeriodeErgebnisJob}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 21.03.2022 12:39
 */
public class BCcVfwFilialenPlanerStichtagPeriodeErgebnisJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiBerechnungVfwFilialenPlanerStichtagPeriodErgebnisNonTransactional vfwFilialenPlanerStichtagPeriodErgebnisNonTransactional;

	@Override
	protected void executeJob() {
		// Prepare import parameters
		BCigdDatenverarbeitungConfigurationITO configuration = new BCcgdDatenverarbeitungConfigurationITO();

		// Execute import
		vfwFilialenPlanerStichtagPeriodErgebnisNonTransactional.runDatenverarbeitung(configuration);
	}

	@Override
	protected String getJobName() {
		return "VFW-FILIALEN planer stichtag period ergebnis ergebnis job";
	}
}

