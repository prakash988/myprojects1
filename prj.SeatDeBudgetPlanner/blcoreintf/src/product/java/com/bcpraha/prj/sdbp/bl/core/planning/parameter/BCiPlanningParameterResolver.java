package com.bcpraha.prj.sdbp.bl.core.planning.parameter;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiPlanningParameterResolver}
 * </p>
 * <p>
 * Description: Planning parameter resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.09.2021 12:19
 */
public interface BCiPlanningParameterResolver {

	/**
	 * Resolves the planning parameter
	 *
	 * @param aCarBrand The car brand
	 * @param aCarLineCode The code of the car model (car line)
	 * @param aCarModelCode the car model code
	 * @param aCarModelExtensionCode the car model extension code
	 * @param aCustomerCategoryCode The code of the customer category
	 * @param aTransshipPointId The transship point id
	 * @param aPrCodeList The PR code list
	 * @param aNadinActionList the nadin action list
	 * @param aRelevantDate The relevant date for the evaluation
	 * @return the planning parameter
	 */
	BCiPlanningParameter resolvePlanningParameter(
			BCnCarBrand aCarBrand,
			String aCarLineCode,
			String aCarModelCode,
			String aCarModelExtensionCode,
			String aCustomerCategoryCode,
			BCcDataId aTransshipPointId,
			List<String> aPrCodeList,
			List<String> aNadinActionList,
			Date aRelevantDate);

	/**
	 * Resolves the planning parameter
	 *
	 * @param aCarModelId The identifier of the car model
	 * @param aCarModelCode the car model code
	 * @param aCarModelExtensionCode the car model extension code
	 * @param aCustomerCategoryId The identifier of the customer category
	 * @param aTransshipPointId The transship point id
	 * @param aPrCodeList The PR code list
	 * @param aNadinActionList the nadin action list
	 * @param aRelevantDate The relevant date for the evaluation
	 * @return the planning parameter
	 */
	BCiPlanningParameter resolvePlanningParameter(
			BCcDataId aCarModelId,
			String aCarModelCode,
			String aCarModelExtensionCode,
			BCcDataId aCustomerCategoryId,
			BCcDataId aTransshipPointId,
			List<String> aPrCodeList,
			List<String> aNadinActionList,
			Date aRelevantDate);
}