package com.bcpraha.prj.psafs.bl.core.extsys.incident;

import com.bcpraha.lib.customer.psa.incidmgmt.BCiPsaIncidentMessageDefinition;
import com.bcpraha.lib.customer.psa.incidmgmt.BCiPsaIncidentMessageSender;
import com.bcpraha.lib.customer.psa.incidmgmt.BCnPsaIncidentMessageType;

/**
 * <p>
 * Title: {@link BCnPsaIncidentMessageDefinition}
 * </p>
 * <p>
 * Description: Defines the incident messages
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author linhart1
 * @date 23.02.21 11:56
 */
public enum BCnPsaIncidentMessageDefinition implements BCiPsaIncidentMessageDefinition {

	/* core notifications: */
	CORE_ERROR_INDUS_NOTIFICATION(BCnPsaIncidentMessageType.ERROR_NOTIFY_INDUS_CELL, "ERRCR001",
			BCnPsaIncidentMessageSender.CORE,
			"Core System Error",
			"Fatal core error ocurred, error class: '%s'. Exception message: '%s'"),

	/* external system notifications: */
	EXTSYS_PROCESS_FINISH_INFO_NOTIFICATION(BCnPsaIncidentMessageType.INFO, "INFES001",
			BCnPsaIncidentMessageSender.EXTSYS, "Operation Info",
			"External system operation '%s' finished without exceptions. "
					+ "Result info: '%s'. "
					+ "Duration: '%s'."
	),
	EXTSYS_PROCESS_FINISH_ERROR_STUDY_NOTIFICATION(BCnPsaIncidentMessageType.ERROR_NOTIFY_STUDY_CELL, "ERRES001",
			BCnPsaIncidentMessageSender.EXTSYS, "Operation Error",
			"External system operation '%s' "
					+ "finished with exception of class '%s'. "
					+ "Result info: '%s'. "
					+ "Duration: '%s'. "
					+ "Exception message: '%s'."
	);

	private final BCnPsaIncidentMessageType messageType;
	private final String messageCode;
	private final BCiPsaIncidentMessageSender messageSender;
	private final String messageShortInfo;
	private final String messageContent;

	BCnPsaIncidentMessageDefinition(
			BCnPsaIncidentMessageType aMessageType,
			String aMessageCode,
			BCiPsaIncidentMessageSender aMessageSender,
			String aMessageShortInfo,
			String aMessageContent) {
		messageType = aMessageType;
		messageCode = aMessageCode;
		messageSender = aMessageSender;
		messageShortInfo = aMessageShortInfo;
		messageContent = aMessageContent;
	}

	@Override
	public BCnPsaIncidentMessageType getMessageType() {
		return messageType;
	}

	@Override
	public String getUppercaseCharacterMessageCode() {
		return messageCode;
	}

	@Override
	public BCiPsaIncidentMessageSender getMessageSender() {
		return messageSender;
	}

	@Override
	public String getMessageShortInfo() {
		return messageShortInfo;
	}

	@Override
	public String getMessageContent() {
		return messageContent;
	}

	@Override
	public String getName() {
		return name();
	}

}
