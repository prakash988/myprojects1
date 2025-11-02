package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.io.OutputStream;
import java.util.Collection;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonExportProvider;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;

/**
 * <p>
 * Title: {@link BCiExternalC1stInitCommonExportProvider}
 * </p>
 * <p>
 * Description: External C1st INIT common export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.10.2022 17:06
 */
public interface BCiExternalC1stInitCommonExportProvider<T, S extends BCcCommonPersistentEO> extends BCiExternalCommonExportProvider {

	/**
	 * @param aOutputStream output stream
	 * @return csv serializer
	 */
	BCiCsvSerializer<T> initializeExport(OutputStream aOutputStream);

	/**
	 * Export data
	 *
	 * @param aOutputStream output stream
	 * @param aCsvSerializer export context holder
	 * @param aData record
	 */
	void exportData(OutputStream aOutputStream, BCiCsvSerializer<T> aCsvSerializer, S aData);

	/**
	 * Export data
	 *
	 * @param aOutputStream output stream
	 * @param aCsvSerializer export context holder
	 * @param aData record
	 */
	void exportData(OutputStream aOutputStream, BCiCsvSerializer<T> aCsvSerializer, Collection<S> aData);

	/**
	 * @return resolve export name
	 */
	String resolveExportName();

}
