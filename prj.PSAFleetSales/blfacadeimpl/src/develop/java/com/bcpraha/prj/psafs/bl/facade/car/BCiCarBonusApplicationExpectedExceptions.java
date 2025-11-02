package com.bcpraha.prj.psafs.bl.facade.car;

import com.bcpraha.common.test.param.BCiExpectedExceptions;

/**
 * <p>
 * Title: {@link BCiCarBonusApplicationExpectedExceptions}
 * </p>
 * <p>
 * Description: Car facade expected exceptions
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 3. 3. 2014 13:34:40
 */
public interface BCiCarBonusApplicationExpectedExceptions extends BCiExpectedExceptions {

	/**
	 * @return expected report generation exception
	 */
	Class<?> getExpectedCarBonusApplicationReportGenerationException();

	/**
	 * @return expected global list viewing exception
	 */
	Class<?> getExpectedCarBonusApplicationGlobalBrowseViewException();

	/**
	 * @return expected car bonus application exception
	 */
	Class<?> getExpectedCarBonusApplicationPaymentListException();

	/**
	 * @return expected global list viewing exception
	 */
	Class<?> getExpectedCarBonusApplicationAdvertisingSubsidyGlobalBrowseViewException();

	/**
	 * @return expected list viewing exception
	 */
	Class<?> getExpectedCarBonusApplicationAdvertisingSubsidyBrowseViewException();

	/**
	 * @return expected list exporting exception
	 */
	Class<?> getExpectedCarBonusApplicationAdvertisingSubsidyBrowseExportException();

	/**
	 * @return expected list viewing exception
	 */
	Class<?> getExpectedExternalCarBrowseViewException();

	/**
	 * @return expected list exporting exception
	 */
	Class<?> getExpectedExternalCarBrowseExportException();

	/**
	 * @return expected car bonus application overview viewing exception
	 */
	Class<?> getExpectedCarBonusApplicationOverviewViewingException();

	/**
	 * @return expected car bonus applications update exception
	 */
	Class<?> getExpectedCarBonusApplicationsUpdateException();
}
