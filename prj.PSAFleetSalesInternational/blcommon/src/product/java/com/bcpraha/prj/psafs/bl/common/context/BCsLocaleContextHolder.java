package com.bcpraha.prj.psafs.bl.common.context;

import java.util.Locale;
import java.util.TimeZone;

import org.springframework.context.i18n.LocaleContext;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.context.i18n.TimeZoneAwareLocaleContext;

import com.bcpraha.common.common.datamng.BCcDataId;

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
	 * @return locale id
	 */
	public static BCcDataId getLocaleId() {
		LocaleContext localeContext = getLocaleContext();
		BCcDataId localeId = getLocaleId(localeContext);
		return localeId;
	}

	private static BCcDataId getLocaleId(LocaleContext aLocaleContext) {
		return aLocaleContext instanceof BCcLocaleContext ? ((BCcLocaleContext) aLocaleContext).getLocaleId() : null;
	}

	/**
	 * @param aLocaleId locale id
	 * @param aLocale locale
	 */
	public static void setLocale(BCcDataId aLocaleId, Locale aLocale) {
		LocaleContext localeContext = getLocaleContext();

		BCcDataId formattingLocaleId = getFormattingLocaleId(localeContext);
		Locale formattingLocale = getFormattingLocale(localeContext);
		TimeZone timeZone = getTimeZone(localeContext);
		TimeZone marketTimeZone = getMarketTimeZone(localeContext);

		LocaleContext newLocaleContext = new BCcLocaleContext(
				aLocaleId,
				aLocale,
				formattingLocaleId,
				formattingLocale,
				timeZone, marketTimeZone);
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

	private static BCcDataId getFormattingLocaleId(LocaleContext aLocaleContext) {
		return aLocaleContext instanceof BCcLocaleContext ? ((BCcLocaleContext) aLocaleContext).getFormattingLocaleId() : null;
	}

	/**
	 * @param aFormattingLocaleId formatting locale id
	 * @param aFormattingLocale formatting locale
	 */
	public static void setFormattingLocale(BCcDataId aFormattingLocaleId, Locale aFormattingLocale) {
		LocaleContext localeContext = getLocaleContext();

		BCcDataId localeId = getLocaleId(localeContext);
		Locale locale = getLocale(localeContext);
		TimeZone timeZone = getTimeZone(localeContext);
		TimeZone marketTimeZone = getMarketTimeZone(localeContext);

		LocaleContext newLocaleContext = new BCcLocaleContext(
				localeId,
				locale,
				aFormattingLocaleId,
				aFormattingLocale,
				timeZone,
				marketTimeZone);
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

		BCcDataId localeId = getLocaleId(localeContext);
		Locale locale = getLocale(localeContext);
		BCcDataId formattingLocaleId = getFormattingLocaleId(localeContext);
		Locale formattingLocale = getFormattingLocale(localeContext);
		TimeZone marketTimeZone = getMarketTimeZone(localeContext);

		LocaleContext newLocaleContext = new BCcLocaleContext(
				localeId,
				locale,
				formattingLocaleId,
				formattingLocale,
				aTimeZone, marketTimeZone);
		LocaleContextHolder.setLocaleContext(newLocaleContext, true);
	}

	/**
	 * @return market time zone
	 */
	public static TimeZone getMarketTimeZone() {
		LocaleContext localeContext = getLocaleContext();
		TimeZone marketTimeZone = getMarketTimeZone(localeContext);
		return marketTimeZone != null ? marketTimeZone : getTimeZone();
	}

	private static TimeZone getMarketTimeZone(LocaleContext aLocaleContext) {
		return aLocaleContext instanceof BCcLocaleContext ? ((BCcLocaleContext) aLocaleContext).getMarketTimeZone() : null;
	}

	/**
	 * @param aMarketTimeZone market time zone
	 */
	public static void setMarketTimeZone(TimeZone aMarketTimeZone) {
		LocaleContext localeContext = getLocaleContext();

		BCcDataId localeId = getLocaleId(localeContext);
		Locale locale = getLocale(localeContext);
		BCcDataId formattingLocaleId = getFormattingLocaleId(localeContext);
		Locale formattingLocale = getFormattingLocale(localeContext);
		TimeZone timeZone = getTimeZone(localeContext);

		LocaleContext newLocaleContext = new BCcLocaleContext(
				localeId,
				locale,
				formattingLocaleId,
				formattingLocale,
				timeZone,
				aMarketTimeZone);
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
	 * @param aLocaleId locale id
	 * @param aLocale locale
	 * @param aFormattingLocaleId formatting locale id
	 * @param aFormattingLocale formatting locale
	 * @param aTimeZone time zone
	 * @param aMarketTimeZone market time zone
	 */
	public static void setLocaleContext(
			BCcDataId aLocaleId,
			Locale aLocale,
			BCcDataId aFormattingLocaleId,
			Locale aFormattingLocale,
			TimeZone aTimeZone,
			TimeZone aMarketTimeZone) {
		LocaleContext newLocaleContext = new BCcLocaleContext(
				aLocaleId,
				aLocale,
				aFormattingLocaleId,
				aFormattingLocale,
				aTimeZone,
				aMarketTimeZone);
		LocaleContextHolder.setLocaleContext(newLocaleContext, true);
	}

	/**
	 * Reset the LocaleContext for the current thread.
	 */
	public static void resetLocaleContext() {
		LocaleContextHolder.resetLocaleContext();
	}
}
