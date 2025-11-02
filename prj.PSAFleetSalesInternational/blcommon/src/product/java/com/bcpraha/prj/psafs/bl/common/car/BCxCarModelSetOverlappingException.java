package com.bcpraha.prj.psafs.bl.common.car;

import java.util.List;

import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.prj.psafs.bl.common.BCxBusinessException;

/**
 * <p>
 * Title: {@link BCxCarModelSetOverlappingException}
 * </p>
 * <p>
 * Description: Car model set overlapping exception
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 29.03.2021 16:13
 */
public class BCxCarModelSetOverlappingException extends BCxBusinessException {

	private final String customMessage;
	private final String suggestion;
	private final BCnMessageType messageType;
	private final List<BCcCarModelSet> carModelSetList;

	/**
	 * Instantiates a new car model set overlapping exception.
	 *
	 * @param aCustomMessage the a custom message
	 * @param aSuggestion the a suggestion
	 * @param aMessageType the a message type
	 * @param aCarModelSetList the a car model set list
	 */
	public BCxCarModelSetOverlappingException(
			String aCustomMessage,
			String aSuggestion,
			BCnMessageType aMessageType,
			List<BCcCarModelSet> aCarModelSetList) {
		customMessage = aCustomMessage;
		suggestion = aSuggestion;
		messageType = aMessageType;
		carModelSetList = aCarModelSetList;
	}

	/**
	 * Gets custom message.
	 *
	 * @return the custom message
	 */
	public String getCustomMessage() {
		return customMessage;
	}

	/**
	 * Gets suggestion.
	 *
	 * @return the suggestion
	 */
	public String getSuggestion() {
		return suggestion;
	}

	/**
	 * Gets message type.
	 *
	 * @return the message type
	 */
	public BCnMessageType getMessageType() {
		return messageType;
	}

	/**
	 * Gets car model set list.
	 *
	 * @return the car model set list
	 */
	public List<BCcCarModelSet> getCarModelSetList() {
		return carModelSetList;
	}

	/**
	 * The type B cc car model set.
	 */
	public static class BCcCarModelSet {

		private final String carModelSetName;
		private final String carModelSetCode;

		/**
		 * Instantiates a new B cc car model set.
		 *
		 * @param aCarModelSetName the a car model set name
		 * @param aCarModelSetCode the a car model set code
		 */
		public BCcCarModelSet(String aCarModelSetName, String aCarModelSetCode) {
			carModelSetName = aCarModelSetName;
			carModelSetCode = aCarModelSetCode;
		}

		/**
		 * Gets car model set name.
		 *
		 * @return the car model set name
		 */
		public String getCarModelSetName() {
			return carModelSetName;
		}

		/**
		 * Gets car model set code.
		 *
		 * @return the car model set code
		 */
		public String getCarModelSetCode() {
			return carModelSetCode;
		}
	}

}
