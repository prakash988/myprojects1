package com.bcpraha.prj.psafs.bl.facade.extsys;

import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiExternalSystemDataExportStatisticsOTO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;

/**
 * <p>
 * Title: {@link BCiExternalSystemTOResolver}
 * </p>
 * <p>
 * Description: External system TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.06.2022 10:13
 */
public interface BCiExternalSystemTOResolver {

	/**
	 * Resolves export statistics for customer
	 *
	 * @param aSessionUser session user
	 * @param aCustomerEO customer EO
	 * @return external system data statistics
	 */
	BCiExternalSystemDataExportStatisticsOTO resolveExternalSystemDataExportStatistics(
			BCiSessionUser aSessionUser,
			BCcCustomerEO aCustomerEO);

	/**
	 * Resolves export statistics for protocol
	 *
	 * @param aSessionUser session user
	 * @param aProtocolEO protocol EO
	 * @return external system data statistics
	 */
	BCiExternalSystemDataExportStatisticsOTO resolveExternalSystemDataExportStatistics(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO);

}
