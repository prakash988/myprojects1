package com.bcpraha.prj.sdbp.bl.facade.extsys;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.prj.sdbp.bl.core.extsys.dwh.BCiExternalDwhProvider;
import com.bcpraha.prj.sdbp.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcCommonFacade;

/**
 * <p>
 * Title: {@link BCcExternalSystemFacade}
 * </p>
 * <p>
 * Description: The external system facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 9:29 AM
 */
@Service
public class BCcExternalSystemFacade extends BCcCommonFacade implements BCiExternalSystemFacade {


	@Autowired
	private BCiExternalDwhProvider externalDwhProvider;


	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_DWH_DATA)
	public String getImportExternalDwhDataAsyncProcess() {

		String pId = getAsyncProcessExecutor().<BCcDataId>createAsyncProcessTask(
				aProcessTask -> externalDwhProvider.importExternalData(getSessionUser(), aProcessTask));

		return pId;
	}

	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.EXTERNAL_SYSTEM_SECURITY_ACTION.IMPORT_DWH_DATA)
	public void importExternalDwhData() {
		externalDwhProvider.importExternalData(getSessionUser(), null);
	}
}
