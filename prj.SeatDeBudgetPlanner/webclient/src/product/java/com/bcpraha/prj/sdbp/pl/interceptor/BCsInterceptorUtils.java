package com.bcpraha.prj.sdbp.pl.interceptor;

import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import com.bcpraha.common.util.cipher.BCsCipherUtils;

/**
 * <p>
 * Title: {@link BCsInterceptorUtils}
 * </p>
 * <p>
 * Description: The interceptor utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 25.02.2020 22:52
 */
public final class BCsInterceptorUtils {

	private static final String KEY = "1k2E3y+-";

	/**
	 * Encode parameters
	 *
	 * @param aRequest the request
	 * @return encoded parameters
	 */
	public static Map<String, String> encodeParams(HttpServletRequest aRequest) {
		Map<String, String> map = new HashMap<>();
		Enumeration<String> names = aRequest.getParameterNames();
		while (names.hasMoreElements()) {
			String name = names.nextElement();
			String val = Arrays.toString(aRequest.getParameterValues(name));
			if ("password".equalsIgnoreCase(name)) {
				String ciphered;
				try {
					ciphered = BCsCipherUtils.encryptString(val, KEY);
				}
				catch (Throwable t) {
					ciphered = val;
				}
				val = ciphered;
			}
			map.put(name, val);
		}
		return map;
	}

}
