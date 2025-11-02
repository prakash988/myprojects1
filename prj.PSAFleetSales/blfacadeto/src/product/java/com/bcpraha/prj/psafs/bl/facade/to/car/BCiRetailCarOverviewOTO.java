package com.bcpraha.prj.psafs.bl.facade.to.car;

import java.util.Date;

import javax.validation.Valid;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiRetailCarOverviewOTO}
 * </p>
 * <p>
 * Description: Retail car overview TO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.zakutny
 * @version $Rev: 730 $
 * @date 29.3.2013 15:02:29
 */
@PlTO
public interface BCiRetailCarOverviewOTO extends BCiOutputDataObject {

	/**
	 * @return overview type
	 */
	BCnRetailCarOverviewType getRetailCarOverviewType();

	/**
	 * @return <code>not null</code> if {@link #getRetailCarOverviewType()} is set to
	 * 		{@link BCnRetailCarOverviewType#DEALER}, otherwise <code>null</code>
	 */
	BCiKeyValueOTO<BCcDataId, String> getSelectedDealer();

	/**
	 * @return <code>not null</code> if {@link #getRetailCarOverviewType()} is set to
	 * 		{@link BCnRetailCarOverviewType#REGION}, otherwise <code>null</code>
	 */
	BCiKeyValueOTO<BCcDataId, String> getSelectedRegion();

	/**
	 * @return identifier of the mandant
	 */
	BCcDataId getMandantId();

	/**
	 * @return current year (2014, ...)
	 */
	Integer getCurrentYear();

	/**
	 * @return index of the current month (1-12)
	 */
	Integer getCurrentMonth();

	/**
	 * @return statistic for the currently running year
	 */
	@Valid
	BCiRetailCarPeriodStatisticOTO getCurrentYearStatistic();

	/**
	 * @return statistic for the currently running month
	 */
	@Valid
	BCiRetailCarPeriodStatisticOTO getCurrentMonthStatistic();

	/**
	 * @return the date, when the data was exported from the external system
	 */
	Date getImportDataReferenceDate();

}
