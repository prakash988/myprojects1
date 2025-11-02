package com.bcpraha.prj.psafs.dal.dao.common;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcResourceKeyEO;

/**
 * <p>
 * Title: {@link BCcDatabaseResourceKey}
 * </p>
 * <p>
 * Description: Localization resource key
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2023 13:28
 */
public class BCcDatabaseResourceKey implements BCiResourceKey {

	private static final long serialVersionUID = 3926036420539571184L;

	private final BCcResourceKeyEO resourceKeyEO;
	private final String defaultValue;

	/**
	 * @param aResourceKeyEO resource key EO resource key EO
	 * @param aDefaultValue default value
	 */
	public static BCcDatabaseResourceKey createInstance(BCcResourceKeyEO aResourceKeyEO, String aDefaultValue) {
		return new BCcDatabaseResourceKey(aResourceKeyEO, aDefaultValue);
	}

	private BCcDatabaseResourceKey(BCcResourceKeyEO aResourceKeyEO, String aDefaultValue) {
		resourceKeyEO = aResourceKeyEO;
		defaultValue = aDefaultValue == null ? StringUtils.EMPTY : aDefaultValue;
	}

	@Override
	public String getID() {
		if (resourceKeyEO != null) {
			return resourceKeyEO.getResourceKeyId().toString();
		}
		return "DUMMY";
	}

	@Override
	public String getName() {
		if (resourceKeyEO != null) {
			return resourceKeyEO.getResourceKeyName();
		}
		return "DUMMY";
	}

	@Override
	public String getResourceKeyString() {
		return StringUtils.EMPTY;
	}

	@Override
	public String getKeyIDStartSeparator() {
		return StringUtils.EMPTY;
	}

	@Override
	public String getKeyIDEndSeparator() {
		return StringUtils.EMPTY;
	}

	/**
	 * @return default value
	 */
	public String getDefaultValue() {
		return defaultValue;
	}

	/**
	 * @return resource key id
	 */
	public BCcDataId getResourceKeyId() {
		if (resourceKeyEO != null) {
			return resourceKeyEO.getResourceKeyId();
		}
		return null;
	}
}
