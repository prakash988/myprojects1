package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalC1stExportScheduler}
 * </p>
 * <p>
 * Description: External c1st export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.09.2022 11:05
 */
public interface BCiExternalC1stExportScheduler {

	/**
	 * Schedules customer export
	 *
	 * @param aCustomerId customer id
	 */
	void scheduleCustomerExport(BCcDataId aCustomerId);

	/**
	 * Schedules customer rrdi export
	 *
	 * @param aCustomerRrdiNumberId customer rrdi number id
	 */
	void scheduleCustomerRrdiNumberExport(BCcDataId aCustomerRrdiNumberId);

	/**
	 * Schedules protocol export
	 *
	 * @param aProtocolId protocol id
	 */
	void scheduleProtocolExport(BCcDataId aProtocolId);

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
	 * Schedules protocol request export
	 *
	 * @param aProtocolRequestId protocol request id
	 */
	void scheduleProtocolRequestExport(BCcDataId aProtocolRequestId);

}
