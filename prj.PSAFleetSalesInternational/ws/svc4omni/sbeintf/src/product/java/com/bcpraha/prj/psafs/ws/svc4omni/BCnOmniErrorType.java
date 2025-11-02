package com.bcpraha.prj.psafs.ws.svc4omni;

/**
 * <p>
 * Title: {@link BCnOmniErrorType}
 * </p>
 * <p>
 * Description: Omni Error Type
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
public enum BCnOmniErrorType {
	TECHNICAL_ERROR("ERR_001"),
	UNKNOWN_CUSTOMER_CODE("ERR_002"),
	UNKNOWN_DEALER_CODE("ERR_003"),
	INSUFFICIENT_DATA("ERR_004"),
	NO_ACCESSIBLE_PROTOCOL_FOR_DEALER("ERR_005"),
	UNSUPPORTED_LANGUAGE("ERR_006");

	private final String code;

	BCnOmniErrorType(String aCode) {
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
	public BCnOmniErrorType[] getAllErrorCodes() {
		return values();
	}

	/**
	 * @param aCode code
	 * @return omni error type
	 */
	public static BCnOmniErrorType findByCode(String aCode) {

		for (BCnOmniErrorType locItem : values()) {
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
