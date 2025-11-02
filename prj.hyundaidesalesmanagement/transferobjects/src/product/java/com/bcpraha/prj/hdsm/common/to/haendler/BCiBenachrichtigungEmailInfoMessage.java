package com.bcpraha.prj.hdsm.common.to.haendler;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.prj.hdsm.bl.common.haendler.BCnBenachrichtigungEmailModelInfoMessageType;

/**
 * <p>
 * Title: {@link BCiBenachrichtigungEmailInfoMessage}
 * </p>
 * <p>
 * Description: BCiBenachrichtigungEmailInfoMessage
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 13.08.2020 13:24
 */
@BlTO
public interface BCiBenachrichtigungEmailInfoMessage extends BCiOutputDataObject {

	/**
	 * @return count of bestellungen used in portlet
	 */
	Integer getCount();

	/**
	 * @return number of days for Karenzzeit that would lead to missing car
	 */
	Integer getTagenZumEndeKarenzzeit();

	/**
	 * @return the message type
	 */
	BCnBenachrichtigungEmailModelInfoMessageType getBenachrichtigungEmailModelInfoMessageType();

	/**
	 * @return Information about cars that have to be replaced (because the Karenzzeit or Ausnahmegenehmigung will run out).
	 */
	String getWarningMessage();
}
