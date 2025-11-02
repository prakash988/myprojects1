package com.bcpraha.prj.sdbp.bl.common.context;

import java.util.Locale;
import java.util.TimeZone;

import org.springframework.context.i18n.SimpleLocaleContext;
import org.springframework.lang.Nullable;

/**
 * <p>
 * Title: {@link BCcLocaleContext}
 * </p>
 * <p>
 * Description: Locale Context
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.02.2021 15:03
 */
public class BCcLocaleContext extends SimpleLocaleContext {

	@Nullable
	private final Locale formattingLocale;

	/**
	 * @param aLocale the Locale to expose
	 * @param aFormattingLocale formatting locale
	 * @param aTimeZone the TimeZone to expose
	 */
	public BCcLocaleContext(
			@Nullable Locale aLocale,
			@Nullable Locale aFormattingLocale,
			@Nullable TimeZone aTimeZone) {

		super(aLocale);
		formattingLocale = aFormattingLocale;
	}

	/**
	 * @return formatting locale
	 */
	@Nullable
	public Locale getFormattingLocale() {
		return formattingLocale;
	}

}
