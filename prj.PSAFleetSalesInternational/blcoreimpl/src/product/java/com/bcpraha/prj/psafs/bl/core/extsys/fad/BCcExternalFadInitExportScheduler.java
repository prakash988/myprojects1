package com.bcpraha.prj.psafs.bl.core.extsys.fad;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcExternalFadInitExportScheduler}
 * </p>
 * <p>
 * Description: External FAD export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.02.2023 13:07
 */
@Component
@Scope(value = "prototype")
public class BCcExternalFadInitExportScheduler extends BCcExternalFadExportScheduler implements BCiExternalFadExportScheduler {

	/**
	 * @param aExternalSystemId external system id
	 */
	public BCcExternalFadInitExportScheduler(BCcDataId aExternalSystemId) {
		super(aExternalSystemId, false);
	}

}
