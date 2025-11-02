package com.bcpraha.prj.psafs.ws.svc4c1st;

/**
 * <p>
 * Title: {@link BCnC1stErrorType}
 * </p>
 * <p>
 * Description: C1st Error Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 19.01.2023 9:19
 */
public enum BCnC1stErrorType {
	TECHNICAL_ERROR("ERR_001"),
	UNKNOWN_DEALER_CODE("ERR_002"),
	INSUFFICIENT_DATA("ERR_003");

	private final String code;

	BCnC1stErrorType(String aCode) {
		code = aCode;
	}

	/**
	 * Gets ordinal
	 *
	 * @return ordinal
	 */
	public int getOrdinal() {
		return this.ordinal();
	}

	/**
	 * Gets all error codes
	 *
	 * @return all error codes
	 */
	public BCnC1stErrorType[] getAllErrorCodes() {
		return values();
	}

	/**
	 * @param aCode code
	 * @return omni error type
	 */
	public static BCnC1stErrorType findByCode(String aCode) {

		for (BCnC1stErrorType locItem : values()) {
			if (locItem.value().equals(aCode)) {
				return locItem;
			}
		}

		return null;
	}

	/**
	 * @return value
	 */
	public String value() {
		return code;
	}
}
