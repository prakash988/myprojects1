package com.bcpraha.prj.psafs.bl.core.extsys.bodistri;

import java.util.Set;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.derivative.BCcExternalCommonIfdbDerivedExportProvider;

/**
 * <p>
 * Title: {@link BCcExternalBoDistriExportProvider}
 * </p>
 * <p>
 * Description: External BO Distri export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.11.2020 10:29
 */
@Service
public class BCcExternalBoDistriExportProvider extends BCcExternalCommonIfdbDerivedExportProvider
		implements BCiExternalBoDistriExportProvider {

	@Override
	protected Set<BCnIfdbDataType> getSupportedIfdbDataTypeSet() {
		return Set.of(
				BCnIfdbDataType.PROTOCOL,
				BCnIfdbDataType.PROTOCOL_PROMO_CODE,
				BCnIfdbDataType.CUSTOMER,
				BCnIfdbDataType.FLEET_CODE,
				BCnIfdbDataType.USER);
	}

	@Override
	protected String getOutputPath() {
		return BCcExternalBoDistriConfiguration.getOutputPath();
	}
}
