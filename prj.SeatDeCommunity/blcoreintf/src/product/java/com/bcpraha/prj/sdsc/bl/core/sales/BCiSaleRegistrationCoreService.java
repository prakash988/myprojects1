package com.bcpraha.prj.sdsc.bl.core.sales;

import java.util.Collection;
import java.util.function.Consumer;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnDepartment;
import com.bcpraha.prj.sdsc.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationCoreService}
 * </p>
 * <p>
 * Description: Sales core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 23.01.2019 14:13
 */
public interface BCiSaleRegistrationCoreService {

	/**
	 * Updates data for all relevant sale registrations
	 *
	 * @param aSessionUser session user
	 * @param aDepartment department
	 * @param aOnlyIncompleteSaleRegistrations only invalid sale registrations
	 * @param aUpdatedCarDataExist only if updated car data exist
	 * @param aSalesmanIdCollection the salesman id collection
	 */
	void updateAllSaleRegistrations(
			BCiSessionUser aSessionUser,
			BCnDepartment aDepartment,
			boolean aOnlyIncompleteSaleRegistrations,
			Boolean aUpdatedCarDataExist,
			Collection<BCcDataId> aSalesmanIdCollection);

	/**
	 * Updates sale registration
	 *
	 * @param aSessionUser session user
	 * @param aSaleRegistrationId the identifier of the sale registration
	 * @param aForceEvaluation force evaluation of trophies/lotteries
	 */
	void updateSaleRegistration(BCiSessionUser aSessionUser, BCcDataId aSaleRegistrationId, boolean aForceEvaluation);

	/**
	 * Validates new sale registration
	 *
	 * @param aSessionUser the session user
	 * @param aSalesmanId the salesman identifier
	 * @param aCommissionNumber commission number
	 * @param aCommissionYear commission year
	 * @param aInvalidRuleTypeConsumer invalid rule type consumer
	 * @return list of invalid rules
	 */
	boolean validateNewSaleRegistration(
			BCiSessionUser aSessionUser,
			BCcDataId aSalesmanId,
			String aCommissionNumber,
			Integer aCommissionYear,
			Consumer<BCnSaleRegistrationValidationRuleType> aInvalidRuleTypeConsumer);

}
