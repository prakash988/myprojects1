package com.bcpraha.prj.psafs.bl.core.extsys.sdh;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiCsvModifier;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.BCcExternalIfdbProtocolCarModelCsvModifier;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.derivative.BCcExternalCommonIfdbDerivedExportProvider;

/**
 * <p>
 * Title: {@link BCcExternalSdhExportProvider}
 * </p>
 * <p>
 * Description: External SDH export provider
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
public class BCcExternalSdhExportProvider extends BCcExternalCommonIfdbDerivedExportProvider
		implements BCiExternalSdhExportProvider {

	@Autowired
	private BCcExternalIfdbProtocolCarModelCsvModifier protocolCarModelCsvModifier;

	@Override
	protected Set<BCnIfdbDataType> getSupportedIfdbDataTypeSet() {
		return Set.of(
				BCnIfdbDataType.PROTOCOL,
				BCnIfdbDataType.PROTOCOL_CAR_MODEL,
				BCnIfdbDataType.PROTOCOL_CAR_MODEL_OPTION,
				BCnIfdbDataType.PROTOCOL_LEASER,
				BCnIfdbDataType.PROTOCOL_DEALER_ACCESS,
				BCnIfdbDataType.PROTOCOL_PROMO_CODE,
				BCnIfdbDataType.PROTOCOL_ACCOUNTING_DEFINITION,
				BCnIfdbDataType.CUSTOMER,
				BCnIfdbDataType.CUSTOMER_LEASER,
				BCnIfdbDataType.CAR_MODEL_VERSION,
				BCnIfdbDataType.FLEET_CODE);
	}

	@Override
	protected String getOutputPath() {
		return BCcExternalSdhConfiguration.getOutputPath();
	}

	@Override
	protected BCiCsvModifier resolveCsvModifier(BCnIfdbDataType aIfdbDataType) {
		if (BCnIfdbDataType.PROTOCOL_CAR_MODEL.equals(aIfdbDataType)) {
			return protocolCarModelCsvModifier;
		}
		return super.resolveCsvModifier(aIfdbDataType);
	}
}
