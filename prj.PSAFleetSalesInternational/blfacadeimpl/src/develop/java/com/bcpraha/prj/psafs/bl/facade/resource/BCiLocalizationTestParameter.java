package com.bcpraha.prj.psafs.bl.facade.resource;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;

/**
 * <p>
 * Title: {@link BCiLocalizationTestParameter}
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
 * @date 31.05.2023 15:12
 */
public interface BCiLocalizationTestParameter extends BCiCommonTestParameter {

	/**
	 * @return resource key id
	 */
	BCcDataId getResourceKeyId();

	/**
	 * @return locale id
	 */
	BCcDataId getLocaleId();

}
