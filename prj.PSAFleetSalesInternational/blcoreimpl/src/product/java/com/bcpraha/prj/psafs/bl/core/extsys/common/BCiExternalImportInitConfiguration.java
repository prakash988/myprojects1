package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.io.IOException;
import java.io.InputStream;
import java.util.function.BiFunction;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalImportInitConfiguration}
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
 * @date 18.10.2020 13:38
 */
public interface BCiExternalImportInitConfiguration<T extends BCiExternalImportResult<?>> {

	/**
	 * @return creates new geos import result
	 */
	BiFunction<BCcDataId, BCiExternalImportSourceMetadataResolver, T> getImportResultResolver();

	/**
	 * @return progress holder resolver
	 */
	BCiProgressHolderResolver getProgressHolderResolver();

	interface BCiExternalImportSourceMetadataResolver {

		/**
		 * @param aExternalImportSourceMetadataParser external import source metadata parser
		 * @return metadata
		 */
		String resolveMetadata(BCiExternalImportSourceMetadataParser aExternalImportSourceMetadataParser);

	}

	interface BCiExternalImportSourceMetadataParser {

		/**
		 * Parses input stream to metadata
		 *
		 * @param aInputStream input stream
		 * @return metadata
		 * @throws IOException exception
		 */
		String parseMetadata(InputStream aInputStream) throws IOException;

	}

}
