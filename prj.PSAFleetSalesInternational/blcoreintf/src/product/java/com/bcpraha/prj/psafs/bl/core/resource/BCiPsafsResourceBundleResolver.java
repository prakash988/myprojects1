package com.bcpraha.prj.psafs.bl.core.resource;

import com.bcpraha.common.resmng.i18n.BCiResourceBundleResolver;

/**
 * <p>
 * Title: {@link BCiPsafsResourceBundleResolver}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.05.2023 16:44
 */
public interface BCiPsafsResourceBundleResolver extends BCiResourceBundleResolver {

	/**
	 * @param aDefaultResourceBundleResolver default resource bundle resolver
	 */
	void setDefaultResourceBundleResolver(BCiResourceBundleResolver aDefaultResourceBundleResolver);

}
