package com.bcpraha.prj.sdbp.bl.core.system;

import java.math.BigDecimal;
import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiSystemCoreService}
 * </p>
 * <p>
 * Description: System core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 24 $
 * @date 16.3.2013 20:58:52
 */
public interface BCiSystemCoreService {

	/**
	 * @param aVatReferenceDate the VAT reference date
	 * @return the vatRate according to the reference date
	 */
	BigDecimal getVatRate(Date aVatReferenceDate);

	/**
	 * Cleans temporary files from the database
	 *
	 * @param aTemporaryDataMaxAge Max age in hours when the temporary data are stored in the database
	 */
	void cleanDatabase(int aTemporaryDataMaxAge);

	/**
	 * Encodes the transaction code
	 *
	 * @param aTransactionContext the transaction context
	 * @param aDataId the identifier of the data
	 * @return the transaction code
	 */
	String generateTransactionCode(BCnTransactionContext aTransactionContext, BCcDataId aDataId);

	/**
	 * Validates the transaction code
	 *
	 * @param aTransactionCode the transaction code
	 * @param aTransactionContext the transaction context
	 * @param aDataId the identifier of the data
	 */
	void validateTransactionCode(String aTransactionCode, BCnTransactionContext aTransactionContext, BCcDataId aDataId);

}
