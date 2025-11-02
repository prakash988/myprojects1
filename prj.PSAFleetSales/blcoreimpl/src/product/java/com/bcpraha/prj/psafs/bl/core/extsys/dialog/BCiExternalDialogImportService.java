package com.bcpraha.prj.psafs.bl.core.extsys.dialog;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.bcpraha.common.common.datamng.BCcDataId;

/**
 * <p>
 * Title: {@link BCiExternalDialogImportService}
 * </p>
 * <p>
 * Description: The external DIALOG import service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 29.06.2019 21:11
 */
public interface BCiExternalDialogImportService {

	/**
	 * Gets the start/end change dates and contract period valid since dates for external car model version update
	 *
	 * @param aMandantId the identifier of the mandant
	 * @return range of change dates and valid since dates
	 */
	BCiCustomerContractCarModelBonusesDuplicationSettings getCustomerContractCarModelBonusesDuplicationSettings(BCcDataId aMandantId);

	/**
	 * Updates the external car model version / LCDV codes
	 *
	 * @param aMandantId the identifier of the mandant
	 * @param aStartChangeDate the start change date
	 * @param aEndChangeDate the end change date
	 * @param aMessageList message list
	 * @return the map with external car model version names and associated car model set with car models
	 */
	Map<String, Map<BCcDataId, List<BCcDataId>>> updateExternalCarModelVersionLcdvCodes(
			BCcDataId aMandantId,
			Date aStartChangeDate,
			Date aEndChangeDate,
			List<String> aMessageList);

	/**
	 * Duplicates the customer contract car model bonuses according to the changes in the external car model version / lcdv code mapping
	 *
	 * @param aMandantId the identifier of the mandant
	 * @param aContractPeriodValidSinceStartDate contract period valid since start date
	 * @param aContractPeriodValidSinceEndDate contract period valid since end date
	 * @param aExternalCarModelVersionCarModelIdMap the map with external car model version names and associated car model set with car models
	 * @param aMessageList message list
	 * @return the map with already processed customer contract periods
	 */
	Map<String, Set<BCcDataId>> duplicateCustomerContractCarModelBonusesByExternalCarModelVersionChanges(
			BCcDataId aMandantId,
			Date aContractPeriodValidSinceStartDate,
			Date aContractPeriodValidSinceEndDate,
			Map<String, Map<BCcDataId, List<BCcDataId>>> aExternalCarModelVersionCarModelIdMap,
			List<String> aMessageList);

	/**
	 * Duplicates the customer contract car model bonuses according to the changes in the customer contract periods
	 *
	 * @param aMandantId the identifier of the mandant
	 * @param aContractPeriodValidSinceStartDate contract period valid since start date
	 * @param aContractPeriodValidSinceEndDate contract period valid since end date
	 * @param aStartChangeDate the start change date
	 * @param aEndChangeDate the end change date
	 * @param aProcessedCustomerContractPeriodIdMap the map with already processed customer contract periods
	 * @param aMessageList message list
	 */
	void duplicateCustomerContractCarModelBonusesByCustomerContractPeriodChanges(
			BCcDataId aMandantId,
			Date aContractPeriodValidSinceStartDate,
			Date aContractPeriodValidSinceEndDate,
			Date aStartChangeDate,
			Date aEndChangeDate,
			Map<String, Set<BCcDataId>> aProcessedCustomerContractPeriodIdMap,
			List<String> aMessageList);

	interface BCiCustomerContractCarModelBonusesDuplicationSettings {

		/**
		 * Gets ContractPeriodValidSinceStartDate
		 *
		 * @return ContractPeriodValidSinceStartDate
		 */
		Date getContractPeriodValidSinceStartDate();

		/**
		 * Gets ContractPeriodValidSinceEndDate
		 *
		 * @return ContractPeriodValidSinceEndDate
		 */
		Date getContractPeriodValidSinceEndDate();

		/**
		 * Gets StartChangeDate
		 *
		 * @return StartChangeDate
		 */
		Date getStartChangeDate();

		/**
		 * Gets EndChangeDate
		 *
		 * @return EndChangeDate
		 */
		Date getEndChangeDate();
	}
}
