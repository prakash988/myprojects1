package com.bcpraha.prj.psafs.bl.core.protocol.validator;

import java.util.List;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.util.BCsHtmlMessageUtils;
import com.bcpraha.prj.psafs.bl.core.protocol.authorization.BCiProtocolAuthorizationCarModelRestrictionConflict;

/**
 * <p>
 * Title: {@link BCcCommonProtocolAuthorizationBusinessRule}
 * </p>
 * <p>
 * Description: Common Protocol Authorization Business Rule
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 02.05.2022 11:45
 */
public abstract class BCcCommonProtocolAuthorizationBusinessRule<T> extends BCcCommonProtocolBusinessRule<T> {

	/**
	 * Create a messages string skeleton (in case some conflict exists).
	 *
	 * @param aRestrictionConflictResourceKey restriction conflict resource key
	 * @param aProtocolAuthorizationLevel protocol authorization level
	 * @return messages string
	 */
	protected StringBuilder createInitialMessagesString(
			BCiResourceKey aRestrictionConflictResourceKey,
			BCnProtocolAuthorizationLevel aProtocolAuthorizationLevel) {

		StringBuilder messagesString = new StringBuilder();
		messagesString.append("<strong>");
		messagesString.append(BCsLocalizator.getText(aRestrictionConflictResourceKey));
		messagesString.append("</strong><br/><br/>");
		messagesString.append("<b>");
		messagesString.append(BCsLocalizator.getText(BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDDISCOUNTCONFLICT_AUTHORIZA));
		messagesString.append(":</b> ");
		messagesString.append(aProtocolAuthorizationLevel);
		messagesString.append("<br/><br/>");
		return messagesString;
	}

	/**
	 * Append an HTML table for displaying car model restriction conflicts.
	 *
	 * @param aMessagesString messages string
	 * @param aRestrictionConflictList car model restriction conflict list
	 * @param aRequestedValueResourceKey requested (entered) value resource key
	 * @param aRestrictionValueResourceKey restriction value resource key
	 */
	protected void appendCarModelRestrictionConflictTable(
			StringBuilder aMessagesString,
			List<BCiProtocolAuthorizationCarModelRestrictionConflict> aRestrictionConflictList,
			BCiResourceKey aRequestedValueResourceKey,
			BCiResourceKey aRestrictionValueResourceKey) {

		aMessagesString.append("<table style='text-align:left'><tr>");  // table for messages with a header row, left-aligned content by default
		BCsHtmlMessageUtils.appendTableHeaderField(
				aMessagesString,
				BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDDISCOUNTCONFLICT_CARMODELID,
				null);
		BCsHtmlMessageUtils.appendTableHeaderField(aMessagesString, BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDDISCOUNTCONFLICT_CARMODELN, null);
		BCsHtmlMessageUtils.appendTableHeaderField(aMessagesString, BCrgPSAFSBundle.CORE_PROTOCOL_VALIDATOR_REQUESTEDDISCOUNTCONFLICT_PROMOCODE, null);
		BCsHtmlMessageUtils.appendTableHeaderField(aMessagesString, aRequestedValueResourceKey, "right");
		BCsHtmlMessageUtils.appendTableHeaderField(aMessagesString, aRestrictionValueResourceKey, "right");
		aMessagesString.append("</tr>");

		for (BCiProtocolAuthorizationCarModelRestrictionConflict restrictionConflict : aRestrictionConflictList) {
			aMessagesString.append("<tr>");  // new table row (works as a newline)
			BCsHtmlMessageUtils.appendTableField(aMessagesString, restrictionConflict.getCarModelCode(), null, false);
			BCsHtmlMessageUtils.appendTableField(aMessagesString, restrictionConflict.getCarModelName(), null, false);
			BCsHtmlMessageUtils.appendTableField(aMessagesString, restrictionConflict.getPromoCode(), null, false);
			BCsHtmlMessageUtils.appendTableField(aMessagesString, restrictionConflict.getRequestedValue(), "right", true);
			BCsHtmlMessageUtils.appendTableField(aMessagesString, restrictionConflict.getRestrictionValue(), "right", true);
			aMessagesString.append("</tr>");
		}
		aMessagesString.append("</table><br/>");
	}

}
