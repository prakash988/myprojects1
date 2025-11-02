package com.bcpraha.prj.hdsm.bl.facade.system;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.hdsm.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.hdsm.bl.facade.datenverarbeitung.BCiSourceDataImporterNonTransactionalFacade;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCcgdDatenverarbeitungConfigurationITO;
import com.bcpraha.prj.hdsm.common.to.datenverarbeitung.BCigdDatenverarbeitungConfigurationITO;

/**
 * <p>
 * Title: {@link BCcSourceDataImportJob}
 * </p>
 * <p>
 * Description: Implementation of source data import job.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 09.04 23:38:34
 */
@Service
public class BCcSourceDataImportJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiSourceDataImporterNonTransactionalFacade sourceDataImporterFacade;

	@Override
	protected void executeJob() {

		// Prepare import parameters
		BCigdDatenverarbeitungConfigurationITO configuration = new BCcgdDatenverarbeitungConfigurationITO();

		// Execute import
		this.sourceDataImporterFacade.runDatenverarbeitung(configuration);
	}

	@Override
	protected String getJobName() {
		return "SourceDataImportJob";
	}

}
