package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCustomActionPostProcessingType;

/**
 * <p>Title: {@link BCiCompetitionCustomActionResult}</p>
 * <p>Description: Competition custom action result</p>
 * <p>Copyright: Copyright (c) 2017 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2383 $
 * @date 17.1.2018 12:02:42
 */
public interface BCiCompetitionCustomActionResult {

	/**
	 * Indicates whether the message
	 *
	 * @return <code>true</code> whether the user message should be displayed; otherwise <code>false</code>
	 */
	boolean isMessage();

	/**
	 * Gets message type. It returns <code>null</code> if {@link #isMessage()} is <code>false</code>
	 *
	 * @return message type
	 */
	BCnMessageType getMessageType();

	/**
	 * Gets user message. It returns <code>null</code> if {@link #isMessage()} is <code>false</code>
	 *
	 * @return user message
	 */
	String getMessage();

	/**
	 * Gets type of post-processing action.
	 *
	 * @return type of post-processing action.
	 */
	BCnCustomActionPostProcessingType getPostProcessingType();

	/**
	 * Indicates whether the salesman trophies has to be updated
	 *
	 * @return <code>true</code> if the salesman trophies has to be updated; otherwise <code>false</code>
	 */
	boolean isForcedUpdateSalesmanTrophies();

}
