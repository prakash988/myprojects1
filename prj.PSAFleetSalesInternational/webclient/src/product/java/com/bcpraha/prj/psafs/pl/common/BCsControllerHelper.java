package com.bcpraha.prj.psafs.pl.common;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

/**
 * <p>Title: {@link BCsControllerHelper}</p>
 * <p>Description: Helper for controllers</p>
 * <p>Copyright: Copyright (c) 2014 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author jiri.pergl
 * @date 17. 3. 2014 8:06:54
 * @version $Rev$
 *
 */

@Component
public class BCsControllerHelper {
	
	/**
	 * Creates normalized string which is used as the parameters for the url.
	 * @param aUrlParams parameters
	 * @return normalized string for url params.
	 */
	public String buildUrlParams(Map<String, String> aUrlParams) {
		if (!aUrlParams.isEmpty()) {
			List<String> params = new ArrayList<>(aUrlParams.size());
			for (Entry<String, String>  urlParamEntry : aUrlParams.entrySet()) {
				String param = urlParamEntry.getKey();
				String value = urlParamEntry.getValue();
				if (StringUtils.isEmpty(value)) {
					value = "";
				}
				else {
					value = URLEncoder.encode(value, StandardCharsets.UTF_8);
				}

				params.add(param + "=" + value);
			}
			return "?" + StringUtils.join(params, "&");
		}
		return "";
	}

}
