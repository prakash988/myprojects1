package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbProtocolCarModel;

/**
 * <p>
 * Title: {@link BCiExternalIfdbProtocolCarModelExportProvider}
 * </p>
 * <p>
 * Description: External ifdb protocol car model export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.11.2020 10:21
 */
public interface BCiExternalIfdbProtocolCarModelExportProvider extends BCiExternalIfdbCommonExportProvider {

	/**
	 * @return resolve csv serializer
	 */
	BCiCsvSerializer<BCiIfdbProtocolCarModel> resolveCsvSerializer();

}
