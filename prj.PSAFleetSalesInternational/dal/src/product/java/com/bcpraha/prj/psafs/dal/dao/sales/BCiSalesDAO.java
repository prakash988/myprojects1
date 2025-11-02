package com.bcpraha.prj.psafs.dal.dao.sales;

import java.util.List;
import java.util.Set;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.prj.psafs.bl.common.system.BCiMarketMandantCondition;
import com.bcpraha.prj.psafs.bl.common.to.sales.BCiSalesAnalysisItemOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.sales.BCcSaleEO;

/**
 * <p>
 * Title: {@link BCiSalesDAO}
 * </p>
 * <p>
 * Description: sales DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2 /23/2021 12:25 PM
 */
public interface BCiSalesDAO extends BCiCommonDAO {

	/* SALE */

	/**
	 * Find sale.
	 *
	 * @param aMarketMandantId the market mandant id
	 * @param aOrderNumber the order number
	 * @param aLockMode lock mode
	 * @return the sale
	 */
	BCcSaleEO findSale(BCcDataId aMarketMandantId, String aOrderNumber, LockMode aLockMode);

	/**
	 * Gets sale.
	 *
	 * @param aSaleId the sale id
	 * @param aLockMode the lock mode
	 * @return the sale
	 */
	BCcSaleEO getSale(BCcDataId aSaleId, LockMode aLockMode);

	/**
	 * Insert sale.
	 *
	 * @param aSaleEO the sale eo
	 * @return the sale eo
	 */
	BCcSaleEO insertSale(BCcSaleEO aSaleEO);

	/**
	 * Gets sale id list
	 *
	 * @param aOrderDateIsNull order date is null
	 * @param aMinimalSaleId minimal sale id
	 * @param aRecordCount record count
	 * @return sale id list
	 */
	List<BCcDataId> getSaleIdList(Boolean aOrderDateIsNull, BCcDataId aMinimalSaleId, Integer aRecordCount);

	/**
	 * Gets sale list
	 *
	 * @param aMarketMandantId the identifier of the market mandant
	 * @param aOrderDateIsNull order date is null
	 * @param aEffectiveDeliveryDateNull announced delivery date null
	 * @param aOrderDateRange order date range
	 * @param aEffectiveDeliveryDateRange expected delivery date range
	 * @param aRegistrationDateRange registration date range
	 * @param aProtocolIdSet protocol id set
	 * @param aMinimalSaleId minimal sale id
	 * @param aRecordCount record count
	 * @return the sale list
	 */
	List<BCcSaleEO> getSaleList(
			BCcDataId aMarketMandantId,
			Boolean aOrderDateIsNull,
			Boolean aEffectiveDeliveryDateNull,
			BCcDateRange aOrderDateRange,
			BCcDateRange aEffectiveDeliveryDateRange,
			BCcDateRange aRegistrationDateRange,
			Set<BCcDataId> aProtocolIdSet,
			BCcDataId aMinimalSaleId,
			Integer aRecordCount);

	/* SALE CAR MODEL OPTION */

	/**
	 * Inserts sale car model option
	 *
	 * @param aSaleCarModelOptionEO sale car model option EO to insert
	 * @return reloaded sale car model option
	 */
	BCcSaleCarModelOptionEO insertSaleCarModelOption(BCcSaleCarModelOptionEO aSaleCarModelOptionEO);

	/**
	 * Deletes sale car model option
	 *
	 * @param aSaleCarModelOptionEO sale car model option EO to delete
	 */
	void deleteSaleCarModelOption(BCcSaleCarModelOptionEO aSaleCarModelOptionEO);

	/* SALE ANALYSIS */

	/**
	 * Get list of currently filtered sales analysis
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aDataFilter the data filter
	 * @return the sales analysis list
	 */
	List<BCiSalesAnalysisItemOTO> getSalesAnalysisItemList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get total count of available sales analysis
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aDataFilter the data filter
	 * @return total count
	 */
	Long getSalesAnalysisItemCount(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);

	/**
	 * Get list of currently filtered sales analysis ids
	 *
	 * @param aMarketMandantCondition the market mandant condition
	 * @param aDataFilter the data filter
	 * @return the sales analysis id list
	 */
	List<BCcDataId> getSalesAnalysisIdList(
			BCiMarketMandantCondition aMarketMandantCondition,
			BCiDataFilterITO<?> aDataFilter);
}
