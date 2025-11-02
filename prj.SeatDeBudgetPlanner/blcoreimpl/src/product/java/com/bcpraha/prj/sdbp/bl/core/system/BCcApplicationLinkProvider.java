package com.bcpraha.prj.sdbp.bl.core.system;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

/**
 * <p>
 * Title: {@link BCcApplicationLinkProvider}
 * </p>
 * <p>
 * Description: Application link provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.04.2021 15:15
 */
@Service
public class BCcApplicationLinkProvider implements BCiApplicationLinkProvider {

	private static final String SESSION_ID_PARAM = "SESSIONID";

	@Override
	public String getLoginUrl() {
		String url = resolveUrl(BCcApplicationLinkConfiguration.getLoginUrl(), null, null, false);
		return url;
	}

	private String resolveUrl(
			String aBaseUrl,
			String aAdditionalParameters,
			String aSessionId,
			boolean aMandatoryUrl) {

		if (StringUtils.isBlank(aBaseUrl)) {
			if (aMandatoryUrl) {
				throw new IllegalArgumentException("Cant create valid link without base url! ");
			}
			return null;
		}

		StringBuilder sb = new StringBuilder();
		sb.append(aBaseUrl);

		boolean firstParam = true;
		if (!StringUtils.isBlank(aSessionId)) {
			sb.append("?" + SESSION_ID_PARAM + "=").append(aSessionId);
			firstParam = false;
		}

		if (!StringUtils.isBlank(aAdditionalParameters)) {
			sb.append(firstParam ? "?" : "&");
			sb.append(aAdditionalParameters);
		}

		String url = sb.toString();
		return url;
	}

}
