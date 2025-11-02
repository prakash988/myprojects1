package com.bcpraha.prj.sdbp.bl.common.system;

import java.util.Locale;
import java.util.stream.Stream;

import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.sdbp.bl.common.i18n.BCrgSDBPBundle;

/**
 * <p>
 * Title: {@link BCnLanguage}
 * </p>
 * <p>
 * Description: Language
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.08.2022 15:49
 */
@PlEnum
public enum BCnLanguage implements BCiLocalizedEnumItem {
	ENGLISH("English", BCrgSDBPBundle.SESSION_ENUM_LANGUAGE_ENGLISH, Locale.UK),
	GERMAN("German", BCrgSDBPBundle.SESSION_ENUM_LANGUAGE_GERMAN, Locale.GERMANY);

	private final String text;
	private final BCiResourceKey localizationKey;
	private final Locale locale;

	BCnLanguage(String aText, BCiResourceKey aLocalizationKey, Locale aLocale) {
		text = aText;
		localizationKey = aLocalizationKey;
		locale = aLocale;
	}

	@Override
	public String getName() {
		return name();
	}

	@Override
	public String getText() {
		return text;
	}

	@Override
	public BCiResourceKey getLocalizationKey() {
		return localizationKey;
	}

	/**
	 * @return locale
	 */
	public Locale getLocale() {
		return locale;
	}

	/**
	 * @param aLocale locale
	 * @return language
	 */
	public static BCnLanguage resolveLanguage(Locale aLocale) {

		BCnLanguage language = Stream.of(BCnLanguage.values()).filter(e -> BCsObjectUtils.objectsEqual(
				e.getLocale().getLanguage(),
				aLocale.getLanguage())).findFirst().orElseThrow(() -> new IllegalStateException("Unsupported locale [" + aLocale + "]"));
		return language;
	}

}