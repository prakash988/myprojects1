package com.bcpraha.prj.psafs.bl.core.car;

import java.util.Collection;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiCarCoreService}
 * </p>
 * <p>
 * Description: Car core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 24. 3. 2014 11:34:01
 */
public interface BCiCarCoreService {

	/**
	 * Normalizes the bank product number of the car bonus application
	 *
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 */
	void normalizeCarBonusApplicationBankProductNumber(BCcDataId aCarBonusApplicationId);

	/**
	 * Updates the car bonus application data
	 *
	 * @param aCarBonusApplicationId Identifier of the car bonus application
	 * @return the result of the update
	 */
	String updateCarBonusApplicationData(BCcDataId aCarBonusApplicationId);

	/**
	 * Updates the car bonus application state
	 *
	 * @param aCarBonusApplicationId the identifier of the car bonus application
	 */
	void updateCarBonusApplicationState(BCcDataId aCarBonusApplicationId);

	/**
	 * Validates the external bank product
	 *
	 * @param aCarBonusApplicationId the identifier of the car bonus application
	 * @param aExternalBankProductId the identifier of the external bank product
	 * @param aCustomerContractUsageType the customer contract usage type
	 * @param aCheckInvoiceDate indicates whether the invoice date should be checked
	 * @return true if the external bank product is valid for the car bonus application context
	 */
	boolean validateCarBonusApplicationBankProduct(
			BCcDataId aCarBonusApplicationId,
			BCcDataId aExternalBankProductId,
			String aCustomerContractUsageType,
			boolean aCheckInvoiceDate);

	/**
	 * Finds the the appropriate car model for lcdv code.
	 *
	 * @param aCarModelIdCollection car model id collection
	 * @param aLcdvCode the lcdv code
	 * @return the identifier of the car model
	 */
	BCcDataId resolveCarModel(Collection<BCcDataId> aCarModelIdCollection, String aLcdvCode);

	/**
	 * Updates imported car model sets
	 *
	 * @param aSessionUser the session user
	 * @param aMandant the mandant
	 * @param aYear year
	 * @return id list of imported car model sets
	 */
	List<BCcDataId> updateImportedCarModelSets(BCiSessionUser aSessionUser, BCnMandant aMandant, Integer aYear);

	/**
	 * Validates car model set
	 *
	 * @param aCarModelIdList the car model id list
	 * @return the invalid car model id list
	 */
	List<BCcDataId> validateCarModelSet(List<BCcDataId> aCarModelIdList);

}
