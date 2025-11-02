package com.bcpraha.prj.psafs.bl.core.extsys.contrib;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;

/**
 * <p>
 * Title: {@link BCiExternalContribProvider}
 * </p>
 * <p>
 * Description: External contrib provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 15/07/2021 11:45
 */
public interface BCiExternalContribProvider extends BCiExternalCommonProvider {

	/**
	 * @param aProfitabilityStudyId profitability study id
	 */
	void notifyProfitabilityStudyValidation(BCcDataId aProfitabilityStudyId);

	/**
	 * Error notification
	 *
	 * @param aMandant mandant
	 * @param aCustomerCode customer code
	 * @param aProtocolCode protocol code
	 * @param aProfitabilityStudyCode profitability study code
	 * @param aErrorCode error code
	 */
	void notifyProfitabilityStudyError(
			BCnMandant aMandant,
			String aCustomerCode,
			String aProtocolCode,
			String aProfitabilityStudyCode,
			String aErrorCode);

	/**
	 * Creates the external profitability study
	 *
	 * @param aSessionUser the session user
	 * @param aProfitabilityStudyId profitability study id
	 * @param aIsManualCreation is manual creation
	 * @return result
	 */
	BCiExternalProfitabilityStudyCreationResult createExternalProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId,
			boolean aIsManualCreation);

	/**
	 * @param aSessionUser the session user
	 * @param aProfitabilityStudyId profitability study id
	 */
	void deleteExternalProfitabilityStudy(BCiSessionUser aSessionUser, BCcDataId aProfitabilityStudyId);

	/**
	 * Get external profitability study URL.
	 *
	 * @param aProfitabilityStudyId profitability study id
	 * @return external profitability study URL string
	 */
	String getExternalProfitabilityStudyUrl(BCcDataId aProfitabilityStudyId);

	/**
	 * Get external profitability study creation URL.
	 *
	 * @param aProtocolId protocol id
	 * @return external profitability study creation URL string
	 */
	String getExternalProfitabilityStudyCreationUrl(BCcDataId aProtocolId);

	/**
	 * Downloads profitability study deal sheet
	 *
	 * @param aSessionUser session user
	 * @param aProfitabilityStudyId profitability study id
	 */
	void downloadProfitabilityStudyDealSheet(BCiSessionUser aSessionUser, BCcDataId aProfitabilityStudyId);

	/**
	 * @param aMandant mandant
	 * @return external contrib mandant
	 */
	BCnMandant resolveExternalMandant(BCnMandant aMandant);

	interface BCiExternalProfitabilityStudyCreationResult {

		/**
		 * @return is success
		 */
		boolean isSuccess();

		/**
		 * @return profitability study id
		 */
		BCcDataId getProfitabilityStudyId();

		/**
		 * @return profitability study code
		 */
		String getProfitabilityStudyCode();

		/**
		 * @return error list
		 */
		List<BCiExternalProfitabilityStudyCreationError> getErrorList();

	}

	interface BCiExternalProfitabilityStudyCreationError {

		/**
		 * @return error type
		 */
		BCnProfitabilityCreationErrorType getErrorType();

		/**
		 * @return error detail
		 */
		String getErrorDetail();

		/**
		 * @return external error message
		 */
		String getExternalErrorMessage();
	}

	enum BCnProfitabilityCreationErrorType {
		GENERAL,
		MANUAL_PROFITABILITY_STUDY_CREATION_REQUIRED,
		INVALID_CAR_MODEL_VERSION,
		OUTDATED_CAR_MODEL_VERSION,
		INVALID_CAR_MODEL_OPTION
	}

}
