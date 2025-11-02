package com.bcpraha.prj.sdbp.pl.common;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;

/**
 * <p>
 * Title: {@link BCsControllerHelper}
 * </p>
 * <p>
 * Description: Helper for controllers
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jiri.pergl
 * @date 17. 3. 2014 8:06:54
 * @version $Rev$
 */

public final class BCsControllerHelper {

	/**
	 * Creates normalized string which is used as the parameters for the url.
	 * 
	 * @param aUrlParams parameters
	 * @return normalized string for url params.
	 */
	public static String buildUrlParams(Map<String, String> aUrlParams) {
		if (!aUrlParams.isEmpty()) {
			List<String> params = new ArrayList<>(aUrlParams.size());
			for (String param : aUrlParams.keySet()) {
				params.add(param + "=" + aUrlParams.get(param));
			}
			return "?" + StringUtils.join(params, "&");
		}
		return "";
	}

}
