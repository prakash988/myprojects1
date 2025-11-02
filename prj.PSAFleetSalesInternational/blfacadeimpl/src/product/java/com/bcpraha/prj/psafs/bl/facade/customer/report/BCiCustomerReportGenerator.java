package com.bcpraha.prj.psafs.bl.facade.customer.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportPart;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerReportType;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcLanguageEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCiCustomerReportGenerator}
 * </p>
 * <p>
 * Description: Customer report generator
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 20.04.2020 10:39
 */
public interface BCiCustomerReportGenerator {

	/**
	 * Generates customer report
	 *
	 * @param aSessionUser session user
	 * @param aProcessTask the process task
	 * @param aCustomerEO the customer EO
	 * @param aCustomerReportType customer report type
	 * @param aLeaserCustomerEO leaser name
	 * @param aProtocolValidSince the valid since date for the protocol selection
	 * @param aProtocolValidUntil the valid until date for the protocol selection
	 * @param aIsProtocolValidityPeriodFilterUsedForCarModels is valid period user for models as well
	 * @param aProtocolList the protocol list
	 * @param aBonusValidSince the valid since date for the bonus selection
	 * @param aBonusValidUntil the valid until date for the bonus selection
	 * @param aLanguageEO language
	 * @param aBonusList the bonus list
	 * @param aCustomerReportPartList customer report part list
	 * @return generated report
	 */
	BCcDataId generateCustomerReport(
			BCiSessionUser aSessionUser,
			BCcProcessTask<BCcDataId> aProcessTask,
			BCcCustomerEO aCustomerEO,
			BCnCustomerReportType aCustomerReportType,
			BCcCustomerEO aLeaserCustomerEO,
			Date aProtocolValidSince,
			Date aProtocolValidUntil,
			boolean aIsProtocolValidityPeriodFilterUsedForCarModels,
			List<BCcProtocolEO> aProtocolList,
			Date aBonusValidSince,
			Date aBonusValidUntil,
			BCcLanguageEO aLanguageEO,
			List<BCcBonusEO> aBonusList,
			List<BCnCustomerReportPart> aCustomerReportPartList);

	/**
	 * @param aMarketEO market
	 * @param aCustomerReportType customer report type
	 * @param aCustomerReportPartList customer report part list
	 * @return language list
	 */
	List<BCcLanguageEO> getSupportedLanguages(
			BCcMarketEO aMarketEO,
			BCnCustomerReportType aCustomerReportType,
			List<BCnCustomerReportPart> aCustomerReportPartList);

}
