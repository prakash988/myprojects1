package com.bcpraha.prj.psafs.bl.core.sales;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSalesCoreService}
 * </p>
 * <p>
 * Description: Sales core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.03.2021 16:36
 */
public interface BCiSalesCoreService {

	/**
	 * Update sale.
	 *
	 * @param aSaleId the sale id
	 * @param aForceBonusEvaluation Indicates whether the bonus is always evaluated
	 */
	void updateSale(BCcDataId aSaleId, boolean aForceBonusEvaluation);

	/**
	 * Updates the sale records
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aOrderDateIsNull the order date condition
	 * @param aForceBonusEvaluation Indicates forced bonus evaluation
	 * @param aLastSaleId the identifier of the last sale
	 * @param aRecordCount teh number of records
	 * @param aViolationCollector the violation collector
	 * @return the last processed sale record
	 */
	BCcDataId updateSales(
			BCcDataId aMarketMandantId,
			Boolean aOrderDateIsNull,
			boolean aForceBonusEvaluation,
			BCcDataId aLastSaleId,
			Integer aRecordCount,
			StringBuilder aViolationCollector);

	/**
	 * Update sale.
	 *
	 * @param aCronosCf1xId the cronos cf1x id
	 * @param aExternalSystemLogId the external system log id
	 */
	void updateSale(BCcDataId aCronosCf1xId, BCcDataId aExternalSystemLogId);

	/**
	 * Updates the sales records from the given external system log
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aExternalSystemLogIdCollection the identifier of the external system log
	 * @param aLastCronosCf1xId the identifier of the last processed cronos CF1X record
	 * @param aRecordCount the number of record
	 * @param aViolationCollector the violation collector
	 * @return the last processed cronos CF1X record
	 */
	BCcDataId updateSales(
			BCcDataId aMarketMandantId,
			Collection<BCcDataId> aExternalSystemLogIdCollection,
			BCcDataId aLastCronosCf1xId,
			Integer aRecordCount,
			StringBuilder aViolationCollector);

}
