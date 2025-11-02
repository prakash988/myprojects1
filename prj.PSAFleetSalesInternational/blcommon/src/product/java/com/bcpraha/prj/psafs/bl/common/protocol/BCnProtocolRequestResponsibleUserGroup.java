package com.bcpraha.prj.psafs.bl.common.protocol;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnProtocolRequestResponsibleUserGroup}
 * </p>
 * <p>
 * Description: Protocol request responsible user group
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 22.9.2020 21:50
 */
@PlEnum(generateConstants = true)
public enum BCnProtocolRequestResponsibleUserGroup implements BCiPersistentItem<String>, BCiLocalizedEnumItem {

	OWNER(
			"O",
			"Owner",
			BCrgPSAFSBundle.SYSTEM_ENUM_PROTOCOLREQUESTRESPONSIBLEUSERGROUP_OWNER
	),
	MANAGER(
			"M",
			"Manager",
			BCrgPSAFSBundle.SYSTEM_ENUM_PROTOCOLREQUESTRESPONSIBLEUSERGROUP_MANAGER
	),
	BACK_OFFICER(
			"B",
			"Back Officer",
			BCrgPSAFSBundle.SYSTEM_ENUM_PROTOCOLREQUESTRESPONSIBLEUSERGROUP_BACKOFFICER);

	private final String itemCode;
	private final String text;
	private final BCiResourceKey localizationKey;

	BCnProtocolRequestResponsibleUserGroup(String aItemCode, String aText, BCiResourceKey aLocalizationKey) {
		itemCode = aItemCode;
		text = aText;
		localizationKey = aLocalizationKey;
	}

	@Override
	public String getItemCode() {
		return itemCode;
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
	 * Finds item according to the code
	 *
	 * @param aItemCode Internal code
	 * @return type by item code
	 */
	public static BCnProtocolRequestResponsibleUserGroup findItem(String aItemCode) {
		return BCsCommonUtils.findItem(BCnProtocolRequestResponsibleUserGroup.values(), aItemCode);
	}
}