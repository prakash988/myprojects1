package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.derivative.BCcExternalCommonIfdbDerivedExportProvider;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsExportProvider}
 * </p>
 * <p>
 * Description: External profleets data provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.05.2018 9:42
 */
@Service
public class BCcExternalProfleetsExportProvider extends BCcExternalCommonIfdbDerivedExportProvider
		implements BCiExternalProfleetsExportProvider {

	@Override
	protected Set<BCnIfdbDataType> getSupportedIfdbDataTypeSet() {
		Set<BCnIfdbDataType> dataTypeSet = Stream.of(
				BCnIfdbDataType.PROTOCOL,
				BCnIfdbDataType.PROTOCOL_CAR_MODEL,
				BCnIfdbDataType.PROTOCOL_CAR_MODEL_OPTION,
				BCnIfdbDataType.PROTOCOL_LEASER,
				BCnIfdbDataType.PROTOCOL_DEALER_ACCESS,
				BCnIfdbDataType.PROTOCOL_PROMO_CODE,
				BCnIfdbDataType.CUSTOMER,
				BCnIfdbDataType.CUSTOMER_LEASER,
				BCnIfdbDataType.CAR_MODEL,
				BCnIfdbDataType.CAR_MODEL_VERSION,
				BCnIfdbDataType.FLEET_CODE,
				BCnIfdbDataType.USER,
				BCnIfdbDataType.BONUS,
				BCnIfdbDataType.BONUS_PROTOCOL,
				BCnIfdbDataType.BONUS_CAR_MODEL,
				BCnIfdbDataType.BONUS_EXCLUDED_CUSTOMER,
				BCnIfdbDataType.BONUS_EXCLUDED_CUSTOMER_LEASER,
				BCnIfdbDataType.BONUS_INTERNATIONAL_CUSTOMER).collect(Collectors.toSet());

		return dataTypeSet;
	}

	@Override
	protected String getOutputPath() {
		return BCcExternalProfleetsConfiguration.getOutputPath();
	}
}
