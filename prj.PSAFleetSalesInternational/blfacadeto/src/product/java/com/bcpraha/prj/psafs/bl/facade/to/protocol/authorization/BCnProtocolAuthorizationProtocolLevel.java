package com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization;

import java.util.Set;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;

/**
 * <p>
 * Title: {@link BCnProtocolAuthorizationProtocolLevel}
 * </p>
 * <p>
 * Description: protocol level
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/19/2020 10:24 AM
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolAuthorizationProtocolLevel implements BCiLocalizedEnumItem {

	ALL(
			"All",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONPROTOCOLLEVEL_ALL,
			Set.of(BCnProtocolLevel.NATIONAL, BCnProtocolLevel.LOCAL)),
	NATIONAL(
			"National",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONPROTOCOLLEVEL_NATIONAL,
			Set.of(BCnProtocolLevel.NATIONAL)),
	LOCAL(
			"Local",
			BCrgPSAFSBundle.PROTOCOL_ENUM_PROTOCOLAUTHORIZATIONPROTOCOLLEVEL_LOCAL,
			Set.of(BCnProtocolLevel.LOCAL));

	private final String text;
	private final BCiResourceKey localizationKey;
	private final Set<BCnProtocolLevel> supportedProtocolLevelSet;

	BCnProtocolAuthorizationProtocolLevel(String aText, BCiResourceKey aLocalizationKey, Set<BCnProtocolLevel> aSupportedProtocolLevelSet) {
		text = aText;
		localizationKey = aLocalizationKey;
		supportedProtocolLevelSet = aSupportedProtocolLevelSet;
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
	 * @return the supported protocol levels
	 */
	public Set<BCnProtocolLevel> getSupportedProtocolLevelSet() {
		return supportedProtocolLevelSet;
	}
}