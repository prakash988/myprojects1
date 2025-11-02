package com.bcpraha.prj.hdsm.bl.common.util;

import java.util.Map;

import org.apache.commons.lang3.StringUtils;

/**
 * <p>
 * Title: {@link BCsMailUtils}
 * </p>
 * <p>
 * Description: Utility methods for the email processing
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 22-08-2023 13:09
 */
public class BCsMailUtils {

	/**
	 * @param aTitle HTML title content
	 * @param aBody HTML text between the BODY tags
	 * @param aCharset charset - if no is given the method uses the default utf-8
	 * @return HTML text for the HTML email
	 */
	public static String buildSimpleHtmlEmailBody(final String aTitle, final String aBody, final String aCharset) {
		String charset = StringUtils.defaultString(aCharset, "utf-8");

		StringBuilder builder = new StringBuilder();
		builder.append("<!DOCTYPE html>");
		builder.append("<html>");
		builder.append("<head><meta http-equiv=\"Content-Type\" content=\"text/html; charset=");
		builder.append(charset);
		builder.append("\" /><title>");
		builder.append(aTitle);
		builder.append("</title></head><body>");
		builder.append(aBody);
		builder.append("</body></html>");

		return builder.toString();
	}

	/**
	 * @param aText text to be formatted
	 * @param aParamMap map of parameters to be substituted in the given text
	 * @return formatted text
	 */
	public static String formatText(final String aText, final Map<String, Object> aParamMap) {
		if (aText == null) {
			return null;
		}

		String result = aText;
		for (Map.Entry<String, Object> entry : aParamMap.entrySet()) {
			result = result.replace(entry.getKey(), entry.getValue() != null ? entry.getValue().toString() : "");
		}
		return result;
	}
}
