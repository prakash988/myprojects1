package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolSolicitationAnalysisFieldType}
 * </p>
 * <p>
 * Description: protocol solicitation analysis field type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 08.11.2023 12:36
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolSolicitationAnalysisFieldType implements BCiLocalizedEnumItem {

	CURRENT_DISCOUNT("Current Discount", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSOLICITATIONANALYSISFIELDTYPE_CURRENT),
	MANUAL_SOLICITATION_RATIO("Manual Solicitation Ration", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSOLICITATIONANALYSISFIELDTYPE_MANUALS),
	AVERAGE_REQUESTED_DISCOUNT("Average Requested Discount", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSOLICITATIONANALYSISFIELDTYPE_AVERAGE),
	AVERAGE_APPROVED_DISCOUNT("Average Approved Discount", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSOLICITATIONANALYSISFIELDTYPE_AVERAGE1),
	NEW_DISCOUNT("New Discount", BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLSOLICITATIONANALYSISFIELDTYPE_NEWDISC);

	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolSolicitationAnalysisFieldType(String aText, BCiResourceKey aLocalizationKey) {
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