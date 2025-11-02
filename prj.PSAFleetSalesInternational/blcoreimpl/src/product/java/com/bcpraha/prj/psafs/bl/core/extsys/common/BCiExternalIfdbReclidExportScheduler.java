package com.bcpraha.prj.psafs.bl.core.extsys.common;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalIfdbReclidExportScheduler}
 * </p>
 * <p>
 * Description: External ifdb reclid export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 25.11.2020 11:11
 */
public interface BCiExternalIfdbReclidExportScheduler {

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
	 * @param aExternalCustomerId external customer id
	 */
	void scheduleExternalCustomerExport(BCcDataId aExternalCustomerId);

	/**
	 * Schedules protocol export
	 *
	 * @param aProtocolId protocol id
	 */
	void scheduleProtocolExport(BCcDataId aProtocolId);

	/**
	 * Schedules forced protocol export
	 *
	 * @param aProtocolId protocol id
	 */
	void scheduleForcedProtocolExport(BCcDataId aProtocolId);

	/**
	 * Schedules protocol update for confidential flag change
	 *
	 * @param aProtocolId protocol id
	 */
	void scheduleProtocolConfidentialFlagExport(BCcDataId aProtocolId);

	/**
	 * Schedules protocol leaser export
	 *
	 * @param aProtocolLeaserId protocol leaser id
	 */
	void scheduleProtocolLeaserExport(BCcDataId aProtocolLeaserId);

}
