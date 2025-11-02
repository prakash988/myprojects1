package com.bcpraha.prj.psafs.bl.core.extsys.common;

import java.util.Collection;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalImportResult}
 * </p>
 * <p>
 * Description: External common import result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 1/22/2020 2:59 PM
 */
public interface BCiExternalImportResult<T extends BCiExternalImportResultContext> {

	/**
	 * @return external log id
	 */
	BCcDataId getExternalSystemLogId();

	/**
	 * Resolve result context
	 *
	 * @param aMarketId market id
	 * @param aMarketMandantId market mandant id
	 * @param aDataContextCode data context code
	 * @return result context
	 */
	T resolveResultContext(BCcDataId aMarketId, BCcDataId aMarketMandantId, String aDataContextCode);

	/**
	 * @return total result
	 */
	BCiExternalImportResultItem<T> getTotalResult();

	/**
	 * @param aIncludeTotal include total
	 * @return result list
	 */
	Collection<BCiExternalImportResultItem<T>> getResultList(boolean aIncludeTotal);

	/**
	 * @param aIncrement processed record count
	 */
	void incrementProcessedRecordCount(int aIncrement);

	/**
	 * @return processed record count
	 */
	int getProcessedRecordCount();

	/**
	 * Increments inserted record count
	 *
	 * @param aResultContext result context
	 */
	void incrementInsertedRecordCount(T aResultContext);

	/**
	 * Increments updated record count
	 *
	 * @param aResultContext result context
	 */
	void incrementUpdatedRecordCount(T aResultContext);

	/**
	 * Increments failed record count
	 *
	 * @param aResultContext result context
	 */
	void incrementFailedRecordCount(T aResultContext);

	/**
	 * @return violation collector
	 */
	StringBuilder getViolationCollector();

	/**
	 * Appends warning
	 *
	 * @param aResultContext context
	 * @param aMessage message
	 */
	void appendWarning(T aResultContext, String aMessage);

	/**
	 * @param aResultContext context
	 * @param aViolationLocation violation collector
	 * @param aMessage exception
	 */
	void appendViolation(T aResultContext, String aViolationLocation, String aMessage);

	/**
	 * @param aResultContext context
	 * @param aViolationLocation violation collector
	 * @param aException exception
	 */
	void appendError(T aResultContext, String aViolationLocation, Throwable aException);

}
