package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.function.BiFunction;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCcExternalImportInitConfiguration}
 * </p>
 * <p>
 * Description: External import init configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.10.2020 13:39
 */
public class BCcExternalImportInitConfiguration<T extends BCiExternalImportResult<?>> implements BCiExternalImportInitConfiguration<T> {

	private final BiFunction<BCcDataId, BCiExternalImportSourceMetadataResolver, T> importResultResolver;
	private final BCiProgressHolderResolver progressHolderResolver;

	/**
	 * External import init configuration
	 *
	 * @param aImportResultResolver result resolver
	 * @param aProgressHolderResolver progress holder resolver
	 */
	public BCcExternalImportInitConfiguration(
			BiFunction<BCcDataId, BCiExternalImportSourceMetadataResolver, T> aImportResultResolver,
			BCiProgressHolderResolver aProgressHolderResolver) {
		importResultResolver = aImportResultResolver;
		progressHolderResolver = aProgressHolderResolver;
	}

	/**
	 * @return the importResultResolver
	 */
	@Override
	public BiFunction<BCcDataId, BCiExternalImportSourceMetadataResolver, T> getImportResultResolver() {
		return importResultResolver;
	}

	/**
	 * @return the progressHolderResolver
	 */
	public BCiProgressHolderResolver getProgressHolderResolver() {
		return progressHolderResolver;
	}
}
