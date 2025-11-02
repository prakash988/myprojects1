package com.bcpraha.prj.psafs.bl.common.protocol;

import java.util.List;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.prj.psafs.bl.common.BCxBusinessException;

/**
 * <p>
 * Title: {@link BCxProtocolReleasingException}
 * </p>
 * <p>
 * Description: Protocol releasing exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.06.2021 14:32
 */
public class BCxProtocolReleasingException extends BCxBusinessException {

	private final List<String> problemList;
	private final String title;
	private final String customMessage;
	private final BCnMessageType messageType;

	/**
	 * @param aProblemList problem list
	 * @param aTitle title
	 * @param aCustomMessage custom message
	 * @param aMessageType message type
	 */
	public BCxProtocolReleasingException(
			List<String> aProblemList,
			String aTitle, String aCustomMessage,
			BCnMessageType aMessageType) {
		problemList = aProblemList;
		title = aTitle;
		customMessage = aCustomMessage;
		messageType = aMessageType;
	}

	/**
	 * @return problem list
	 */
	public List<String> getProblemList() {
		return problemList;
	}

	/**
	 * @return title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @return custom message
	 */
	public String getCustomMessage() {
		return customMessage;
	}

	/**
	 * @return message type
	 */
	public BCnMessageType getMessageType() {
		return messageType;
	}
}
