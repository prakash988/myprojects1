package com.bcpraha.prj.sdbp.bl.core.extsys.common;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCiProgressHolder;
import com.bcpraha.prj.sdbp.bl.core.planning.parameter.BCiPlanningParameterResolver;
import com.bcpraha.prj.sdbp.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalCommonPageableImportProvider}
 * </p>
 * <p>
 * Description: External pageable import provider.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/25/2021 2:10 PM
 */
public interface BCiExternalCommonPageableImportProvider<T, V extends BCiExternalDataIdentifier> extends BCiExternalCommonImportProvider {

	/**
	 * @param aSessionUser session user
	 * @param aPlanningParameterResolver planning parameter resolver instance
	 * @param aExternalSystemLogId external system log ID
	 * @param aViolationCollector violation collector
	 * @param aProgressHolder progress holder
	 * @param aLastImportedDataIdentifier the identifier of the last imported data
	 * @return <code>true</code> if any data were imported; <code>false</code> otherwise
	 */
	V importExternalData(
			BCiSessionUser aSessionUser,
			BCiPlanningParameterResolver aPlanningParameterResolver,
			BCcDataId aExternalSystemLogId,
			StringBuilder aViolationCollector,
			BCiProgressHolder aProgressHolder,
			V aLastImportedDataIdentifier);

	/**
	 * @param aSessionUser session user
	 * @param aPlanningParameterResolver planning parameter resolver instance
	 * @param aExternalSystemLogId external system log ID
	 * @param aViolationCollector violation collector
	 * @param aProgressHolder progress holder
	 * @param aDataList data list
	 */
	void importExternalData(
			BCiSessionUser aSessionUser,
			BCiPlanningParameterResolver aPlanningParameterResolver,
			BCcDataId aExternalSystemLogId,
			StringBuilder aViolationCollector,
			BCiProgressHolder aProgressHolder,
			List<T> aDataList);

	/**
	 * May be overridden and called when there is some post-processing needed
	 *
	 * @param aViolationCollector violation collector
	 */
	default void afterImport(StringBuilder aViolationCollector) {
	}

}
