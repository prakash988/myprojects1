package com.bcpraha.prj.psafs.bl.common.system;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;

/**
 * <p>
 * Title: {@link BCnUserManualType}
 * </p>
 * <p>
 * Description: Enums for the manuals
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jiri.pergl
 * @date 22. 4. 2014 15:42:58
 * @version $Rev$
 */
@PlEnum(generateConstants = true)
public enum BCnUserManualType implements BCiLocalizedEnumItem {

	/* @formatter:off */
	GENERAL("GENERAL", "pdf", false, BCrgPSAFSBundle.SYSTEM_MANUAL_GENERAL, BCrgPSAFSBundle.SYSTEM_MANUAL_GENERAL),
	CUSTOMER_CONDITION("CUSTOMER_CONDITION", "pdf", false, BCrgPSAFSBundle.SYSTEM_MANUAL_CUSTOMER_CONDITION, BCrgPSAFSBundle.SYSTEM_MANUAL_CUSTOMER_CONDITION),
	CUSTOMER_PORTAL("CUSTOMER_PORTAL", "pdf", true, BCrgPSAFSBundle.SYSTEM_MANUAL_CUSTOMER_PORTAL, BCrgPSAFSBundle.SYSTEM_MANUAL_CUSTOMER_PORTAL_DISPLAYNAME),
	SALES_CONDITION("SALES_CONDITION", "pdf", false, BCrgPSAFSBundle.SYSTEM_MANUAL_SALES_CONDITION, BCrgPSAFSBundle.SYSTEM_MANUAL_SALES_CONDITION);
	/* @formatter:on */

	private final String systemFileName;
	private final String fileExtension;
	private final boolean isCustomerContext;
	private final BCiResourceKey userFileNameLocalizationKey;
	private final BCiResourceKey userManualNameLocalizationKey;

	BCnUserManualType(
			final String aSystemFileName,
			final String aFileExtension,
			boolean aIsCustomerContext,
			final BCiResourceKey aUserFileNameLocalizationKey,
			final BCiResourceKey aUserManualNameLocalizationKey) {
		this.systemFileName = aSystemFileName;
		this.fileExtension = aFileExtension;
		this.isCustomerContext = aIsCustomerContext;
		this.userFileNameLocalizationKey = aUserFileNameLocalizationKey;
		this.userManualNameLocalizationKey = aUserManualNameLocalizationKey;
	}

	@Override
	public String getText() {
		return systemFileName;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return userManualNameLocalizationKey;
	}

	/**
	 * @return localization key.
	 */
	public BCiResourceKey getUserFileNameLocalizationKey() {
		return userFileNameLocalizationKey;
	}

	@Override
	public String getName() {
		return name();
	}

	/**
	 * @return the isCustomerContext
	 */
	public boolean isCustomerContext() {
		return isCustomerContext;
	}

	/**
	 * @return the fileExtension
	 */
	public String getFileExtension() {
		return fileExtension;
	}

}
