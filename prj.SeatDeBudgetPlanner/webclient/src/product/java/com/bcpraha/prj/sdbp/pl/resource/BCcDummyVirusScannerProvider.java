package com.bcpraha.prj.sdbp.pl.resource;

import com.bcpraha.prj.sdbp.bl.common.resource.BCiVirusScannerProvider;
import com.bcpraha.prj.sdbp.bl.common.resource.BCnVirusScanResultType;

/**
 * <p>
 * Title: {@link BCcDummyVirusScannerProvider}
 * </p>
 * <p>
 * Description: Dummy virus scanner provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2022 13:40
 */
public class BCcDummyVirusScannerProvider implements BCiVirusScannerProvider {

	/**
	 *
	 */
	public BCcDummyVirusScannerProvider() {
	}

	@Override
	public BCiVirusScannerResult scanData(byte[] aBinaryData) {
		return new BCiVirusScannerResult() {
			@Override
			public BCnVirusScanResultType getResultType() {
				return BCnVirusScanResultType.UNKNOWN;
			}

			@Override
			public String getVirusScanVersion() {
				return null;
			}
		};
	}

}
