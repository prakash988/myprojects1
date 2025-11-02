package com.bcpraha.prj.psafs.bl.core.extsys.fpc;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;

/**
 * <p>
 * Title: {@link BCiExternalFpcAfterImportConfiguration}
 * </p>
 * <p>
 * Description: External FPC after import configuration
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.04.2023 12:27
 */
public interface BCiExternalFpcAfterImportConfiguration {

	/**
	 * @return market mandant id
	 */
	BCcDataId getMarketMandantId();

	/**
	 * @return fpc data market mandant id
	 */
	BCcDataId getFpcMarketMandantId();

	/**
	 * @return car utilization type
	 */
	BCnCarUtilizationType getCarUtilizationType();

	/**
	 * @return fpc car utilization code
	 */
	default String getVehicleTypeCode() {
		BCnCarUtilizationType carUtilizationType = getCarUtilizationType();
		if (carUtilizationType == null) {
			return null;
		}

		switch (carUtilizationType) {
		case PASSENGER_CAR:
			return BCsCommonDaoConsts.PRIVATE_CAR_MODEL_FCA_UTILIZATION_CODE;
		case COMMERCIAL_CAR:
			return BCsCommonDaoConsts.BUSINESS_CAR_MODEL_FCA_UTILIZATION_CODE;
		default:
			return null;
		}
	}
}
