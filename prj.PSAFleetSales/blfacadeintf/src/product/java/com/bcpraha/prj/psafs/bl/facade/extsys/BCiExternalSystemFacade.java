package com.bcpraha.prj.psafs.bl.facade.extsys;

import java.util.Date;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.extsys.BCiOpvRequestValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.extsys.BCiOpvWorkflowDataOTO;

/**
 * <p>
 * Title: {@link BCiExternalSystemFacade}
 * </p>
 * <p>
 * Description: External system facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 715 $
 * @date 17.3.2014 16:19:18
 */
@Validated
public interface BCiExternalSystemFacade {

	/**
	 * Gets the OPV work flow data
	 *
	 * @param aOpvCustomerIdent The identification of the OPV customer
	 * @param aBusinessCustomerNumber Business customer number
	 * @param aCustomerName The name of the customer in the OPV
	 * @param aStreetAndNumber Street and street number
	 * @param aCity City
	 * @param aZip Zip code
	 * @param aPreferredBusinessCustomerNumber Preferred business customer number
	 * @param aOrderNumber Order number of the car
	 * @param aCarLcdvCode LCDV code of the car
	 * @param aCustomerContractUsageType usage type
	 * @param aSalesContractDate The date of the sales contract
	 * @return OPV work flow data
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiOpvWorkflowDataOTO getOpvWorkflowData(
			@NotNull String aOpvCustomerIdent,
			String aBusinessCustomerNumber,
			@NotNull String aCustomerName,
			String aStreetAndNumber,
			String aCity,
			String aZip,
			String aPreferredBusinessCustomerNumber,
			String aOrderNumber,
			String aCarLcdvCode,
			String aCustomerContractUsageType,
			Date aSalesContractDate);

	/**
	 * Links the OPV and the internal customers
	 *
	 * @param aCustomerId Identifier of the customer
	 * @param aOpvCustomerIdent The identification of the OPV customer
	 */
	void linkOpvCustomer(@NotNull BCcDataId aCustomerId, @NotNull String aOpvCustomerIdent);

	/**
	 * Validates the OPV request
	 *
	 * @param aMandant the mandant
	 * @param aDealerNumber the dealer number
	 * @param aExternalUserIdent the identification of the external user
	 * @return the validation result
	 */
	@NotNull
	@Valid
	@ValidTO
	BCiOpvRequestValidationResultOTO validateOpvRequest(
			@NotNull BCnMandant aMandant,
			@NotNull String aDealerNumber,
			@NotNull String aExternalUserIdent);

	/**
	 * Gets mandant for given dealer number
	 *
	 * @param aDealerNumber the dealer number
	 * @param aDefaultMandant the default mandant
	 * @param aAvailableMandants the array of available mandants
	 * @return the resolved mandant or default mandant if the dealer was not found
	 */
	@NotNull
	BCnMandant getOpvMandant(
			@NotNull String aDealerNumber,
			@NotNull BCnMandant aDefaultMandant,
			@NotNull BCnMandant... aAvailableMandants);

	/**
	 * Import external arcad data
	 */
	void importExternalArcadData();

	/**
	 * Imports external essor data
	 */
	void importExternalDialogData();

	/**
	 * Imports external essor data
	 */
	void importExternalEssorData();

	/**
	 * Imports external psa sso data
	 */
	void importExternalPsaSsoData();

	/**
	 * Imports external psa bank data
	 */
	void importExternalPsaBankData();

	/**
	 * Exports external profleets data
	 */
	void exportExternalProfleetsData();

	/**
	 * Import external aoi data
	 */
	void importExternalAOData();

	/**
	 * Check external import data reception
	 */
	void checkExternalImportDataReception();

	/**
	 * Import external Pv data
	 */
	void importExternalPvData();
}
