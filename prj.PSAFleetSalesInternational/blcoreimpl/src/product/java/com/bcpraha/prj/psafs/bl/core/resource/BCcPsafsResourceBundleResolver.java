package com.bcpraha.prj.psafs.bl.core.resource;

import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.resmng.i18n.BCcAbstractResourceBundleResolver;
import com.bcpraha.common.resmng.i18n.BCiResourceBundleResolver;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.dal.dao.common.BCcDatabaseResourceKey;

/**
 * <p>
 * Title: {@link BCcPsafsResourceBundleResolver}
 * </p>
 * <p>
 * Description: PSAFS resource bundle resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 16:17
 */

public class BCcPsafsResourceBundleResolver extends BCcAbstractResourceBundleResolver implements BCiPsafsResourceBundleResolver {

	private BCiResourceBundleResolver defaultResourceBundleResolver;

	private final Logger log = LoggerFactory.getLogger(BCcPsafsResourceBundleResolver.class);

	@Autowired
	private BCcDatabaseLocalizationCache localizationDbCache;

	/**
	 * @param aDefaultResourceBundleResolver default resource bundle resolver
	 */
	public BCcPsafsResourceBundleResolver(BCiResourceBundleResolver aDefaultResourceBundleResolver) {
		super();
		defaultResourceBundleResolver = aDefaultResourceBundleResolver;
	}

	@Override
	protected String getLocalizedResource(BCiResourceKey aResourceKey, Locale aLocale, Object... aArgs) {
		String value = null;
		if (aResourceKey instanceof BCcDatabaseResourceKey) {

			BCcDatabaseResourceKey resourceKey = (BCcDatabaseResourceKey) aResourceKey;
			if (resourceKey.getResourceKeyId() != null) {
				value = localizationDbCache.resolveLocalizedValue(resourceKey.getResourceKeyId(), aLocale);
			}
			if (value == null) {
				value = resourceKey.getDefaultValue();
			}

		}
		else {
			value = defaultResourceBundleResolver.resolveLocalizedResource(aResourceKey, aLocale, aArgs);
		}
		return value;
	}

	@Override
	protected Logger getLog() {
		return log;
	}

	@Override
	protected Locale getDefaultLocale() {
		return BCsLocaleContextHolder.getLocale();
	}

	@Override
	public void setDefaultResourceBundleResolver(BCiResourceBundleResolver aDefaultResourceBundleResolver) {
		defaultResourceBundleResolver = aDefaultResourceBundleResolver;
	}
}
