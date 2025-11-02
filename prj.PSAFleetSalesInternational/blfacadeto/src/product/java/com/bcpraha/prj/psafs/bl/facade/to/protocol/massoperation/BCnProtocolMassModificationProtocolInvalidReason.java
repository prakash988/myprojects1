package com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolMassModificationProtocolInvalidReason}
 * </p>
 * <p>
 * Description: Protocol mass modification protocol invalid reason
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.04.2024 13:00
 */
public enum BCnProtocolMassModificationProtocolInvalidReason implements BCiLocalizedEnumItem {

	CONFIDENTIAL_PROTOCOL("Protocol is confidential", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLMASSMODIFICATIONPROTOCOLINVALIDREASON),
	IN_PROCESS_PROTOCOL("Protocol in process", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLMASSMODIFICATIONPROTOCOLINVALIDREASON1),
	TERMINATED_PROTOCOL(
			"Protocol is terminated",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLMASSMODIFICATIONPROTOCOLINVALIDREASON4),
	CANCELED_PROTOCOL(
			"Protocol is cancelled",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLMASSMODIFICATIONPROTOCOLINVALIDREASON5),
	USED_IN_OTHER_OPEN_MASS_OPERATION(
			"Protocol is used in other mass operation",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLMASSMODIFICATIONPROTOCOLINVALIDREASON2),
	OTHER_LEASER("Other leaser", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLMASSMODIFICATIONPROTOCOLINVALIDREASON3);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolMassModificationProtocolInvalidReason(String aText, BCiResourceKey aLocalizationKey) {
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public String getName() {
		return name();
	}

}