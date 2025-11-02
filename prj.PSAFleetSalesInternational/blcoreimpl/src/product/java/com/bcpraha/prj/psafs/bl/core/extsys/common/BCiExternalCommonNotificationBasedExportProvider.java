package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.OutputStream;

import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalCommonNotificationBasedExportProvider}
 * </p>
 * <p>
 * Description: External common notification based export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.11.2020 10:30
 */
public interface BCiExternalCommonNotificationBasedExportProvider<ContextHolder extends BCiExternalMarketMandantExportContextHolder, ExportMetadata extends BCiExternalCommonExportMetadata> {

	/**
	 * Exports data and returns export metadata
	 *
	 * @param aSessionUser session user
	 * @param aOutputStream output stream
	 * @param aExportContextHolder export context holder
	 * @return export metadata
	 */
	ExportMetadata exportData(BCiSessionUser aSessionUser, OutputStream aOutputStream, ContextHolder aExportContextHolder);

	/**
	 * Performs rollback
	 *
	 * @param aExportContextHolder export context holder
	 */
	void performRollback(ContextHolder aExportContextHolder);

}
