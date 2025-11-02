package com.bcpraha.prj.sdsc.bl.core.competition.provider.common;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnCustomActionPostProcessingType;

/**
 * <p>Title: {@link BCcCompetitionCustomActionResult}</p>
 * <p>Description: Competition custom action result</p>
 * <p>Copyright: Copyright (c) 2018 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2672 $
 * @date 17.9.2012 14:52:39
 */
public class BCcCompetitionCustomActionResult implements BCiCompetitionCustomActionResult {

	private final BCnMessageType messageType;
	private final String message;
	private final BCnCustomActionPostProcessingType postProcessingType;
	private final boolean forcedUpdateSalesmanTrophies;

	/**
	 * Constructs {@link BCcCompetitionCustomActionResult}
	 *
	 * @param aMessageType Message type
	 * @param aMessage Message
	 * @param aPostProcessingType Type of post processing
	 * @param aForcedUpdateSalesmanTrophies Indicates whether the trophies have to be updated or not
	 */
	public BCcCompetitionCustomActionResult(
			BCnMessageType aMessageType,
			String aMessage,
			BCnCustomActionPostProcessingType aPostProcessingType,
			boolean aForcedUpdateSalesmanTrophies) {
		super();
		if ((aMessageType != null) && (aMessage == null)) {
			throw new IllegalArgumentException("Message type is defined but the message is not specified [null]!");
		}
		if ((aMessageType == null) && (aMessage != null)) {
			throw new IllegalArgumentException("Message is defined but the message type is not specified [null]!");
		}

		messageType = aMessageType;
		message = aMessage;
		postProcessingType = aPostProcessingType;
		forcedUpdateSalesmanTrophies = aForcedUpdateSalesmanTrophies;
	}

	/**
	 * Constructs {@link BCcCompetitionCustomActionResult}
	 *
	 * @param aPostProcessingType Type of post processing
	 */
	public BCcCompetitionCustomActionResult(
			BCnCustomActionPostProcessingType aPostProcessingType) {
		this(null, null, aPostProcessingType, false);
	}

	@Override
	public boolean isMessage() {
		return message != null;
	}

	@Override
	public BCnMessageType getMessageType() {
		return messageType;
	}

	@Override
	public String getMessage() {
		return message;
	}

	@Override
	public BCnCustomActionPostProcessingType getPostProcessingType() {
		return postProcessingType;
	}

	@Override
	public boolean isForcedUpdateSalesmanTrophies() {
		return forcedUpdateSalesmanTrophies;
	}

}
