package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;

/**
 * <p>
 * Title: {@link BCnBenutzerManualType}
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
public enum BCnBenutzerManualType implements BCiLocalizedEnumItem {

	/* @formatter:off */
	;
	/* @formatter:on */

	private final String systemFileName;
	private final String fileExtension;
	private final boolean isCustomerContext;
	private final BCiResourceKey userFileNameLocalizationKey;
	private final BCiResourceKey userManualNameLocalizationKey;

	BCnBenutzerManualType(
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
