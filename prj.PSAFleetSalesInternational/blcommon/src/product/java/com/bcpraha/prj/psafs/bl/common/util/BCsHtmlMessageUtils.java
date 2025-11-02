package com.bcpraha.prj.psafs.bl.common.util;

import org.apache.commons.lang3.StringUtils;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCsHtmlMessageUtils}
 * </p>
 * <p>
 * Description: HTML Utils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 04.05.2022 18:59
 */
public final class BCsHtmlMessageUtils {

	/**
	 * Append formatted field to a messages string, forming an HTML table header cell.
	 *
	 * @param aMessagesString messages string
	 * @param aFieldResourceKey field resource key
	 * @param aAlignment alignment (options: left (by default), right, center,...)
	 */
	public static void appendTableHeaderField(
			StringBuilder aMessagesString,
			BCiResourceKey aFieldResourceKey,
			String aAlignment) {

		aMessagesString.append("<th"); // header cell of a(n invisible) table
		if (aAlignment != null) {
			appendCssAlignment(aMessagesString, aAlignment);
		}
		aMessagesString.append(">");
		aMessagesString.append(BCsLocalizator.getText(aFieldResourceKey));
		aMessagesString.append("</th>");
	}

	/**
	 * Append formatted field to the messages string, forming an HTML table cell.
	 *
	 * @param aMessagesString messages string
	 * @param aValue value - some different types will be formatted appropriately as a string
	 * @param aAlignment alignment (left/right/center/...)
	 * @param aIsPercentage is percentage
	 */
	public static void appendTableField(
			StringBuilder aMessagesString,
			Object aValue,
			String aAlignment, boolean aIsPercentage) {

		String valueString;
		if (aValue == null) {
			valueString = StringUtils.EMPTY;
		}
		else {
			if (aValue instanceof BCiResourceKey) {
				valueString = BCsLocalizator.getText((BCiResourceKey) aValue);
			}
			else if (aValue instanceof Number) {
				valueString = BCsCommonUtils.formatNumberForExport((Number) aValue);
			}
			else {
				valueString = aValue.toString();
			}
			if (aIsPercentage) {
				valueString += "%";
			}
		}

		aMessagesString.append("<td");  // cell of a(n invisible) table
		if (aAlignment != null) {
			appendCssAlignment(aMessagesString, aAlignment);
		}
		aMessagesString.append(">");
		aMessagesString.append(valueString);
		aMessagesString.append("</td>");
	}

	private static void appendCssAlignment(StringBuilder aMessagesString, String aAlignment) {
		aMessagesString.append(" style='text-align:");
		aMessagesString.append(aAlignment);
		aMessagesString.append("'");
	}
}
