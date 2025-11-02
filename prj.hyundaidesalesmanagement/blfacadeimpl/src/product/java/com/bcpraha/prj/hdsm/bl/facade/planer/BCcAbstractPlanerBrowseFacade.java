package com.bcpraha.prj.hdsm.bl.facade.planer;

import java.util.ArrayList;
import java.util.List;

import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.hdsm.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.hdsm.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.hdsm.bl.facade.common.BCiAbstractBrowseFacade;

/**
 * <p>
 * Title: {@link BCcAbstractPlanerBrowseFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 02.05.2020 0:12
 */
public abstract class BCcAbstractPlanerBrowseFacade extends BCcCommonFacade implements BCiAbstractBrowseFacade {

	/**
	 * Gets Planer browse export
	 *
	 * @param aFilter data filter
	 * @return ID of document
	 */
	@Override
	@Transactional(propagation = Propagation.NOT_SUPPORTED)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PLANER_SECURITY_ACTION.EXPORT_PLANER_LIST)
	public String getPlanerBrowseExportAsyncProcess(BCiExportDataFilterITO<?> aFilter) {
		return getTransactionalAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<Long>) aProcessTask -> createPlanerBrowseExport(
				aFilter,
				aProcessTask));
	}

	/**
	 * @param aFilter data filter
	 * @param aProcessTask process task writable object of asynchronous process
	 * @return identifier of stored export document
	 */
	protected abstract Long createPlanerBrowseExport(BCiExportDataFilterITO<?> aFilter, BCcProcessTask<Long> aProcessTask);

}
