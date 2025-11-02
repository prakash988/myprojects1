package com.bcpraha.prj.psafs.bl.common.context;

import java.util.Locale;
import java.util.TimeZone;

import org.springframework.context.i18n.SimpleTimeZoneAwareLocaleContext;
import org.springframework.lang.Nullable;

import com.bcpraha.common.common.datamng.BCcDataId;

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
public class BCcLocaleContext extends SimpleTimeZoneAwareLocaleContext {

	@Nullable
	private final BCcDataId localeId;

	@Nullable
	private final BCcDataId formattingLocaleId;

	@Nullable
	private final Locale formattingLocale;

	@Nullable
	private final TimeZone marketTimeZone;

	/**
	 * @param aLocaleId locale id
	 * @param aLocale the Locale to expose
	 * @param aFormattingLocaleId formatting locale id
	 * @param aFormattingLocale formatting locale
	 * @param aTimeZone the TimeZone to expose
	 * @param aMarketTimeZone market time zone
	 */
	public BCcLocaleContext(
			@Nullable BCcDataId aLocaleId,
			@Nullable Locale aLocale,
			@Nullable BCcDataId aFormattingLocaleId,
			@Nullable Locale aFormattingLocale,
			@Nullable TimeZone aTimeZone,
			@Nullable TimeZone aMarketTimeZone) {

		super(aLocale, aTimeZone);
		localeId = aLocaleId;
		formattingLocaleId = aFormattingLocaleId;
		formattingLocale = aFormattingLocale;
		marketTimeZone = aMarketTimeZone;
	}

	/**
	 * @return formatting locale
	 */
	@Nullable
	public Locale getFormattingLocale() {
		return formattingLocale;
	}

	/**
	 * @return market time zone
	 */
	@Nullable
	public TimeZone getMarketTimeZone() {
		return marketTimeZone;
	}

	/**
	 * @return locale id
	 */
	@Nullable
	public BCcDataId getLocaleId() {
		return localeId;
	}

	/**
	 * @return formatting locale id
	 */
	@Nullable
	public BCcDataId getFormattingLocaleId() {
		return formattingLocaleId;
	}
}
