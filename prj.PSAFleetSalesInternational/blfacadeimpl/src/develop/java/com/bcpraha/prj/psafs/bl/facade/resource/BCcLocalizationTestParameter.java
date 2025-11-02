package com.bcpraha.prj.psafs.bl.facade.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcLocalizationTestParameter}
 * </p>
 * <p>
 * Description: Localization test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 31.05.2023 15:13
 */
public class BCcLocalizationTestParameter extends BCcCommonTestParameter implements BCiLocalizationTestParameter {

	private final BCcDataId resourceKeyId;
	private final BCcDataId localeId;

	/**
	 * Constructs {@link BCcCommonTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aResourceKeyId resource key id
	 * @param aLocaleId locale id
	 */
	public BCcLocalizationTestParameter(BCiUserTestParameter aUserTestParameter, BCcDataId aResourceKeyId, BCcDataId aLocaleId) {
		super(aUserTestParameter);
		resourceKeyId = aResourceKeyId;
		localeId = aLocaleId;
	}

	@Override
	public BCcDataId getResourceKeyId() {
		return resourceKeyId;
	}

	@Override
	public BCcDataId getLocaleId() {
		return localeId;
	}
}
