package com.bcpraha.prj.psafs.ws.svc4omni;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiOmniLeadTimeTypeLocalizationTO}
 * </p>
 * <p>
 * Description: The Omni lead time type localization TO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 09.05.2023 11:15
 */
public interface BCiOmniLeadTimeTypeLocalizationTO extends BCiOutputDataObject {

	/**
	 * @return the localized value
	 */
	String getLeadTimeType();

	/**
	 * @return the language code
	 */
	String getLanguageCode();

}
