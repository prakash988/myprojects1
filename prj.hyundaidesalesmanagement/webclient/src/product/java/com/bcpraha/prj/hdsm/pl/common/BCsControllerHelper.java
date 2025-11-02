package com.bcpraha.prj.hdsm.pl.common;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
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
 * @version $Rev$
 * @date 17. 3. 2014 8:06:54
 */

@Component
public class BCsControllerHelper {

	/**
	 * Creates normalized string which is used as the parameters for the url.
	 *
	 * @param aUrlParams parameters
	 * @return normalized string for url params.
	 */
	public String buildUrlParams(Map<String, String> aUrlParams) {
		if (!aUrlParams.isEmpty()) {
			List<String> params = new ArrayList<>(aUrlParams.size());
			for (Entry<String, String> urlParamEntry : aUrlParams.entrySet()) {
				String param = urlParamEntry.getKey();
				String value = urlParamEntry.getValue();
				if (StringUtils.isEmpty(value)) {
					value = "";
				}
				else {
					try {
						value = URLEncoder.encode(value, "UTF-8");
					}
					catch (UnsupportedEncodingException ex) {
						throw new IllegalStateException("Unexcepted exception while encoding the URL parameter [" + value + "]", ex);
					}
				}

				params.add(param + "=" + value);
			}
			return "?" + StringUtils.join(params, "&");
		}
		return "";
	}

}
