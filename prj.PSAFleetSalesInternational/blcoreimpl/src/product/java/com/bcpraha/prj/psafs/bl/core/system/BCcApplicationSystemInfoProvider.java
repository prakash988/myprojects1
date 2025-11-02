package com.bcpraha.prj.psafs.bl.core.system;

/**
 * <p>
 * Title: {@link BCcApplicationSystemInfoProvider}
 * </p>
 * <p>
 * Description: Application system info provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 27.03.2023 18:27
 */
public class BCcApplicationSystemInfoProvider implements BCiApplicationSystemInfoProvider {

	private final String applicationVersion;
	private final String revisionNumber;

	/**
	 * @param aApplicationVersion application version
	 * @param aRevisionNumber revision number
	 */
	public BCcApplicationSystemInfoProvider(String aApplicationVersion, String aRevisionNumber) {
		applicationVersion = aApplicationVersion;
		revisionNumber = aRevisionNumber;
	}

	public String getApplicationVersion() {
		return applicationVersion;
	}

	@Override
	public String getRevisionNumber() {
		return revisionNumber;
	}
}
