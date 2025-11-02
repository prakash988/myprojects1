package com.bcpraha.prj.psafs.bl.core.customer;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractPeriodSplitStrategyType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiCustomerContractConditionCoreService}
 * </p>
 * <p>
 * Description: Customer contract condition service.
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
 * @date Jul 18, 2014 10:48:22 AM
 */
public interface BCiCustomerContractConditionCoreService {

	/**
	 * Verifies a file containing customer contract conditions and returns a XLS file that summarizes
	 * differences between current state and requested input conditions
	 *
	 * @param aMandant mandant
	 * @param aValidSince date to consider new conditions since
	 * @param aValidUntil date to consider new conditions up to
	 * @param aDocumentId document containing a XLS input file with new conditions
	 * @return a XLS document with differences
	 */
	BCcDataId verifyCustomerContractConditions(BCnMandant aMandant, Date aValidSince, Date aValidUntil, BCcDataId aDocumentId);

	/**
	 * Imports new customer contract conditions
	 *
	 * @param aMandant mandant
	 * @param aValidSince date to consider new conditions since
	 * @param aValidUntil date to consider new conditions up to
	 * @param aDocumentId document containing a XLS input file with new conditions
	 */
	void importCustomerContractConditions(BCnMandant aMandant, Date aValidSince, Date aValidUntil, BCcDataId aDocumentId);

	/**
	 * Splits customer contract period in case of more customer contract conditions within the period
	 *
	 * @param aCustomerContractPeriodId The identifier of the customer contract period
	 * @param aCustomerContractPeriodSplitStrategyType customer contract period split strategy type
	 * @param aCarModelMapping car model mapping
	 */
	void splitCustomerContractPeriod(
			BCcDataId aCustomerContractPeriodId,
			BCnCustomerContractPeriodSplitStrategyType aCustomerContractPeriodSplitStrategyType,
			String aCarModelMapping);

	/**
	 * Updates the volume bonus for the customer contract period
	 *
	 * @param aCustomerContractPeriodId The identifier of the customer contract period
	 */
	void updateCustomerContractPeriodVolumeBonus(BCcDataId aCustomerContractPeriodId);

	/**
	 * Updates the customer contract condition car models
	 *
	 * @param aMandant the mandant
	 * @param aCarModelSetId the identifier of the car model set
	 */
	void updateCustomerContractConditionCarModels(BCnMandant aMandant, BCcDataId aCarModelSetId);

	/**
	 * Duplicates the customer contract car model bonuses (for the "similar" car models) in the particular customer contract period
	 *
	 * @param aCustomerContractPeriodId The identifier of the customer contract period
	 * @param aSimilarCarModelIdList the list of "similar" car models that should be duplicated in the contract
	 * @return the list of messages
	 */
	List<String> duplicateCustomerContractCarModelBonuses(BCcDataId aCustomerContractPeriodId, List<BCcDataId> aSimilarCarModelIdList);

}
