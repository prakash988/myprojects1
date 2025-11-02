package com.bcpraha.prj.sdbp.bl.common.context;

import java.util.Locale;
import java.util.TimeZone;

import org.springframework.context.i18n.LocaleContext;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.i18n.TimeZoneAwareLocaleContext;

/**
 * <p>
 * Title: {@link BCsLocaleContextHolder}
 * </p>
 * <p>
 * Description: Locale Context Holder
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 01.02.2021 16:07
 */
public class BCsLocaleContextHolder {

	/**
	 * @return locale
	 */
	public static Locale getLocale() {
		return LocaleContextHolder.getLocale();
	}

	private static Locale getLocale(LocaleContext aLocaleContext) {
		return aLocaleContext != null ? aLocaleContext.getLocale() : null;
	}

	/**
	 * @param aLocale locale
	 */
	public static void setLocale(Locale aLocale) {
		LocaleContext localeContext = getLocaleContext();

		Locale formattingLocale = getFormattingLocale(localeContext);
		TimeZone timeZone = getTimeZone(localeContext);

		LocaleContext newLocaleContext = new BCcLocaleContext(aLocale, formattingLocale, timeZone);
		LocaleContextHolder.setLocaleContext(newLocaleContext, true);
	}

	/**
	 * @return formatting locale
	 */
	public static Locale getFormattingLocale() {
		LocaleContext localeContext = getLocaleContext();
		Locale formattingLocale = getFormattingLocale(localeContext);
		return formattingLocale != null ? formattingLocale : getLocale();
	}

	private static Locale getFormattingLocale(LocaleContext aLocaleContext) {
		return aLocaleContext instanceof BCcLocaleContext ? ((BCcLocaleContext) aLocaleContext).getFormattingLocale() : null;
	}

	/**
	 * @param aFormattingLocale formatting locale
	 */
	public static void setFormattingLocale(Locale aFormattingLocale) {
		LocaleContext localeContext = getLocaleContext();

		Locale locale = getLocale(localeContext);
		TimeZone timeZone = getTimeZone(localeContext);

		LocaleContext newLocaleContext = new BCcLocaleContext(locale, aFormattingLocale, timeZone);
		LocaleContextHolder.setLocaleContext(newLocaleContext, true);
	}

	/**
	 * @return timezone
	 */
	public static TimeZone getTimeZone() {
		return LocaleContextHolder.getTimeZone();
	}

	private static TimeZone getTimeZone(LocaleContext aLocaleContext) {
		return aLocaleContext instanceof TimeZoneAwareLocaleContext ? ((TimeZoneAwareLocaleContext) aLocaleContext).getTimeZone() : null;
	}

	/**
	 * @param aTimeZone timezone
	 */
	public static void setTimeZone(TimeZone aTimeZone) {
		LocaleContext localeContext = getLocaleContext();

		Locale locale = getLocale(localeContext);
		Locale formattingLocale = getFormattingLocale(localeContext);

		LocaleContext newLocaleContext = new BCcLocaleContext(locale, formattingLocale, aTimeZone);
		LocaleContextHolder.setLocaleContext(newLocaleContext, true);
	}

	/**
	 * @param aLocale default locale
	 */
	public static void setDefaultLocale(Locale aLocale) {
		LocaleContextHolder.setDefaultLocale(aLocale);
	}

	/**
	 * @param aTimeZone default time zone
	 */
	public static void setDefaultTimeZone(TimeZone aTimeZone) {
		LocaleContextHolder.setDefaultTimeZone(aTimeZone);
	}

	/**
	 * @return locale context
	 */

	public static LocaleContext getLocaleContext() {
		return LocaleContextHolder.getLocaleContext();
	}

	/**
	 * @param aLocale locale
	 * @param aFormattingLocale formatting locale
	 * @param aTimeZone time zone
	 */
	public static void setLocaleContext(Locale aLocale, Locale aFormattingLocale, TimeZone aTimeZone) {
		LocaleContext newLocaleContext = new BCcLocaleContext(aLocale, aFormattingLocale, aTimeZone);
		LocaleContextHolder.setLocaleContext(newLocaleContext, true);
	}

	/**
	 * Reset the LocaleContext for the current thread.
	 */
	public static void resetLocaleContext() {
		LocaleContextHolder.resetLocaleContext();
	}
}
