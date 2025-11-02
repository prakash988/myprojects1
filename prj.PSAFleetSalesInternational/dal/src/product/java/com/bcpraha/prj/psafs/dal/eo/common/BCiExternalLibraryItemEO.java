package com.bcpraha.prj.psafs.dal.eo.common;

/**
 * <p>
 * Title: {@link BCiExternalLibraryItemEO}
 * </p>
 * <p>
 * Description: External library item EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.11.2020 12:33
 */
public interface BCiExternalLibraryItemEO extends BCiLibraryItemEO {

	/**
	 * @return external item code
	 */
	String getExternalItemCode();

	/**
	 * @return external code or internal if the external code is null
	 */
	default String getExternalItemCodeOrDefault() {

		String externalItemCode = getExternalItemCode();
		if (externalItemCode == null) {
			return getItemCode();
		}

		return externalItemCode;
	}

}
