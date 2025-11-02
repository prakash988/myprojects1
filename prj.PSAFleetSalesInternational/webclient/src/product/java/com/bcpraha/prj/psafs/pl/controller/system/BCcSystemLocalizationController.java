package com.bcpraha.prj.psafs.pl.controller.system;

import java.io.InputStream;
import java.util.Locale;

import javax.servlet.ServletContext;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bcpraha.common.spring.web.controller.BCcAbstractDownloadMediaController;
import com.bcpraha.common.spring.web.file.BCcFileHolder;
import com.bcpraha.common.spring.web.view.BCcMediaDownloadView;

/**
 * <p>
 * Title: {@link BCcSystemLocalizationController}
 * </p>
 * <p>
 * Description: System localization controller
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author petr.darbujan
 * @date 12.08.2020 12:04
 */

@Controller
@RequestMapping(value = "/system")
public class BCcSystemLocalizationController extends BCcAbstractDownloadMediaController {

	private final Logger log = LoggerFactory.getLogger(BCcSystemLocalizationController.class);

	@Autowired(required = false)
	private ServletContext servletContext;

	/**
	 * Downloads manual
	 *
	 * @param aModelMap the model map
	 * @param aBundle the name of externalized i18n bundle, e.g. "EXT", "BC"
	 * @param aLocaleTag the locale tag
	 * @param aBuildType the build type
	 * @param aBuildProfile the build profile
	 */
	@RequestMapping(value = "/readExternalizedLangFile" + EXTENSION_TYPE)
	public void readLangFile(
			ModelMap aModelMap,
			@RequestParam(value = "bundle", required = true) String aBundle,
			@RequestParam(value = "localeTag", required = true) String aLocaleTag,
			@RequestParam(value = "buildType", required = true) String aBuildType,
			@RequestParam(value = "buildProfile", required = true) String aBuildProfile) {

		Locale locale = Locale.forLanguageTag(aLocaleTag);
		byte[] bytes = resolveResourceBundle(aBundle, aBuildType, aBuildProfile, locale);
		BCcFileHolder fileHolder = new BCcFileHolder("lang", bytes, "text/javascript");

		aModelMap.addAttribute(BCcMediaDownloadView.MEDIA_FILE, fileHolder);
	}

	private byte[] resolveResourceBundle(String aBundle, String aBuildType, String aBuildProfile, Locale aLocale) {

		String toolkit = aBuildProfile.split("-")[0];
		String packageName = resolvePackageName(aBundle, toolkit);
		String directoryPath;
		if ("PSAFS".equals(aBundle)) {
			directoryPath = "/static/i18n/" + aBundle + "/" + toolkit + "/";
		}
		else {
			directoryPath = "/static/run/" + aBuildType + "/" + aBuildProfile + "/resources" + packageName + "/i18n/";
		}

		Locale locale = aLocale;
		while (locale != null) {
			byte[] bytes = loadResourceBundle(directoryPath, aBundle, locale);
			if (bytes != null) {
				return bytes;
			}
			locale = resolveBasicLocale(locale);
		}
		log.error("No localization bundle has been found! [" + aLocale + "]!");
		return new byte[0];
	}

	private Locale resolveBasicLocale(Locale aSourceLocale) {
		if (StringUtils.isNotEmpty(aSourceLocale.getVariant())) {
			return new Locale(aSourceLocale.getLanguage(), aSourceLocale.getCountry());
		}

		if (StringUtils.isNotEmpty(aSourceLocale.getCountry())) {
			return new Locale(aSourceLocale.getLanguage());
		}

		return null;
	}

	private String resolvePackageName(String aBundle, String aToolkit) {
		if ("EXT".equals(aBundle)) {
			return "/locale";
		}
		else if ("BC".equals(aBundle)) {
			return "/BC";
		}
		else if ("PSAFS".equals(aBundle)) {
			return "/";
		}
		else {
			throw new IllegalArgumentException("Unsupported bundle! [" + aBundle + "]");
		}
	}

	private byte[] loadResourceBundle(String aDirectoryPath, String aFileNamePrefix, Locale aLocale) {
		String resourcePath = aDirectoryPath + aFileNamePrefix + "-lang-" + aLocale.toString() + ".js";

		byte[] fileData = null;
		try (InputStream inputStream = this.servletContext.getResourceAsStream(resourcePath)) {
			fileData = (IOUtils.toByteArray(inputStream));
		}
		catch (Throwable ex) {
			log.debug("Localization bundle can not be loaded! [" + resourcePath + "]");
		}

		return fileData;
	}
}
