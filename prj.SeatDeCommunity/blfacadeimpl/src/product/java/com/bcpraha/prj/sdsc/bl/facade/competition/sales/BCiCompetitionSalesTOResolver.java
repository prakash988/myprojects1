package com.bcpraha.prj.sdsc.bl.facade.competition.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report.BCiInvalidSaleRegistrationReportDataOTO;

/**
 * <p>
 * Title: {@link BCiCompetitionSalesTOResolver}
 * </p>
 * <p>
 * Description: Competition Sales TO Resolver.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 2/5/2019 12:20 PM
 */
public interface BCiCompetitionSalesTOResolver {

	/**
	 * Resolve the Invalid Sale Registration Report Data.
	 *
	 * @param aCompetitionId competition id.
	 * @return the invalid sale registration report data.
	 */
	BCiInvalidSaleRegistrationReportDataOTO resolveInvalidSaleRegistrationReportData(
			BCcDataId aCompetitionId);

}
