package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalIfdbReclidExportScheduler;

/**
 * <p>
 * Title: {@link BCiExternalIfdbExportScheduler}
 * </p>
 * <p>
 * Description: External ifdb export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.11.2020 13:02
 */
public interface BCiExternalIfdbExportScheduler extends BCiExternalIfdbReclidExportScheduler {

	/**
	 * Schedules protocol car model export
	 *
	 * @param aProtocolCarModelId protocol car model id
	 */
	void scheduleProtocolCarModelExport(BCcDataId aProtocolCarModelId);

	/**
	 * Schedules protocol promo code export
	 *
	 * @param aProtocolPromoCodeId protocol promo code id
	 */
	void scheduleProtocolPromoCodeExport(BCcDataId aProtocolPromoCodeId);

	/**
	 * Schedules protocol dealer access export
	 *
	 * @param aProtocolDealerAccessId protocol dealer access id
	 */
	void scheduleProtocolDealerAccessExport(BCcDataId aProtocolDealerAccessId);

	/**
	 * Schedule protocol base condition.
	 *
	 * @param aProtocolBaseConditionId the a protocol base condition id
	 */
	void scheduleProtocolBaseConditionExport(BCcDataId aProtocolBaseConditionId);

	/**
	 * Schedule car model version export.
	 *
	 * @param aCarModelVersionId car model version id
	 */
	void scheduleCarModelVersionExport(BCcDataId aCarModelVersionId);

	/**
	 * Schedule car model export.
	 *
	 * @param aCarModelId the car model id
	 */
	void scheduleCarModelExport(BCcDataId aCarModelId);

	/**
	 * Schedule bonus export
	 *
	 * @param aBonusId the identifier of the bonus
	 */
	void scheduleBonusExport(BCcDataId aBonusId);

	/**
	 * Schedule bonus car model export
	 *
	 * @param aBonusCarModelId bonus car model id
	 */
	void scheduleBonusCarModelExport(BCcDataId aBonusCarModelId);

	/**
	 * Schedule bonus excluded car model export
	 *
	 * @param aBonusExcludedCarModelId bonus excluded car model id
	 */
	void scheduleBonusExcludedCarModelExport(BCcDataId aBonusExcludedCarModelId);

	/**
	 * Schedule bonus excluded customer export
	 *
	 * @param aBonusExcludedCustomerId bonus excluded customer id
	 */
	void scheduleBonusExcludedCustomerExport(BCcDataId aBonusExcludedCustomerId);

}
