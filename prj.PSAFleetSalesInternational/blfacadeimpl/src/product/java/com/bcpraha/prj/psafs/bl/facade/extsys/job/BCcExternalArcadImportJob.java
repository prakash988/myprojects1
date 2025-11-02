package com.bcpraha.prj.psafs.bl.facade.extsys.job;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.facade.common.job.BCcCommonSessionScheduledJob;
import com.bcpraha.prj.psafs.bl.facade.extsys.BCiExternalSystemFacade;

/**
 * <p>
 * Title: {@link BCcExternalArcadImportJob}
 * </p>
 * <p>
 * Description: External arcad import job
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 9. 12. 2013 10:44:04
 */
@Service
public class BCcExternalArcadImportJob extends BCcCommonSessionScheduledJob {

	@Autowired
	private BCiExternalSystemFacade externalSystemFacade;

	@Override
	protected void executeJob() {
		externalSystemFacade.importExternalArcadData();
	}

	@Override
	protected String getJobName() {
		return "Arcad import";
	}
}
