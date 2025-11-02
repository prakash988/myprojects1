package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.List;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationRestrictionValueType;

/**
 * <p>
 * Title: {@link BCnProtocolAuthorizationRestrictionType}
 * </p>
 * <p>
 * Description: The protocol authorization discount type
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 8.10.2021 9:22:00
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolAuthorizationRestrictionType implements BCiLocalizedEnumItem {

	ALL(
			"Amount, Percentage",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONDISCOUNTTYPE_ALL,
			List.of(BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE, BCnProtocolAuthorizationRestrictionValueType.AMOUNT)),
	PERCENTAGE(
			"Percentage",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONDISCOUNTTYPE_PERCENTAGE,
			List.of(BCnProtocolAuthorizationRestrictionValueType.PERCENTAGE)),
	AMOUNT(
			"Amount",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONDISCOUNTTYPE_AMOUNT,
			List.of(BCnProtocolAuthorizationRestrictionValueType.AMOUNT));

	private final String text;
	private final BCiResourceKey localizationKey;
	private final List<BCnProtocolAuthorizationRestrictionValueType> supportedRestrictionValueTypeList;

	BCnProtocolAuthorizationRestrictionType(
			String aText,
			BCiResourceKey aLocalizationKey,
			List<BCnProtocolAuthorizationRestrictionValueType> aSupportedRestrictionValueTypeList) {
		text = aText;
		localizationKey = aLocalizationKey;
		supportedRestrictionValueTypeList = aSupportedRestrictionValueTypeList;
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

	/**
	 * @return the list of supported restriction value types
	 */
	public List<BCnProtocolAuthorizationRestrictionValueType> getSupportedRestrictionValueTypeList() {
		return supportedRestrictionValueTypeList;
	}
}