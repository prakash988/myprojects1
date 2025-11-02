package com.bcpraha.prj.psafs.bl.facade.protocol;

import com.bcpraha.lib.customer.psa.ws.common.BCiPsaErrorCode;

/**
 * <p>
 * Title: {@link BCnPpasStudySubmissionErrorType}
 * </p>
 * <p>
 * Description: Ppas Study Submission Error Type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 14.01.2022 15:30
 */
public enum BCnPpasStudySubmissionErrorType implements BCiPsaErrorCode {

	TECHNICAL_ERROR("WS-SPS_001", "Technical error"),
	UNKNOWN_PROTOCOL_CODE("WS-SPS_002", "Unknown protocol ID in Fleet Sales"),
	INCONSISTENCY_BETWEEN_TWO_IDS("WS-SPS_003", "Inconsistency between the two IDs"), /* HPTASK vojtech.foret 21.01.2022 11:23  */
	INCONSISTENT_DATA("WS-SPS_004", "Inconsistent data"),
	OPEN_CHANGE_REQUEST_MISSING("WS-SPS_005", "There is no open change request for the protocol"),
	INVALID_PROTOCOL_STATUS("WS-SPS_006", "The protocol status is invalid"),
	INSUFFICIENT_PROTOCOL_MANDATORY_DATA("WS-SPS_007", "Missing mandatory data on protocol level"),
	INSUFFICIENT_CAR_MODEL_MANDATORY_DATA("WS-SPS_008", "Missing mandatory data on discount line level"),
	STUDY_CODE_ALREADY_EXISTS("WS-SPS_009", "The study ID has already been received by Fleet Sales"),
	INVALID_MARKET_FOR_PROTOCOL("WS-SPS_010", "Sent country/market does not match the market of the protocol"),
	ADDITIONAL_LCDV_VERSIONS("WS-SPS_011", "Additional LCDV-Versions have been sent"),
	BONUS_CONDITIONS_CHANGED("WS-SPS_012", "Bonus conditions have been changed in CONTRIB during manual study");

	private final String code;
	private final String defaultMessage;

	BCnPpasStudySubmissionErrorType(String aCode, String aDefaultMessage) {
		code = aCode;
		defaultMessage = aDefaultMessage;
	}

	public int getOrdinal() {
		return this.ordinal();
	}

	public String getDefaultMessage() {
		return defaultMessage;
	}

	public BCiPsaErrorCode[] getAllErrorCodes() {
		return values();
	}

	/**
	 * @param aCode code
	 * @return study submission error type
	 */
	public static BCnPpasStudySubmissionErrorType findByCode(String aCode) {

		for (BCnPpasStudySubmissionErrorType locItem : values()) {
			if (locItem.value().equals(aCode)) {
				return locItem;
			}
		}

		return null;
	}

	public String value() {
		return code;
	}
}
