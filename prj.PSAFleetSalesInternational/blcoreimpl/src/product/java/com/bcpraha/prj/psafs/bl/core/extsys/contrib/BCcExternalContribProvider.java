package com.bcpraha.prj.psafs.bl.core.extsys.contrib;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.util.IOUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.async.BCcProcessTask;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.exception.BCxDataNotFoundException;
import com.bcpraha.lib.customer.psa.ws.common.BCcgdUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.common.BCigdUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCcgdContribResponsibilityStudyStatusTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCcgdContribResponsibilityStudyStatusUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCigdContribResponsibilityStudyStatusTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCigdContribResponsibilityStudyStatusUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.study.BCnProfitabilityStudySubmissionErrorCode;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCarModelEquipmentBasicData;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdProtocolBonusData;
import com.bcpraha.lib.customer.psa.ws.pms.BCcgdProtocolBonusIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelEquipmentBasicData;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCiProtocolBonusData;
import com.bcpraha.lib.customer.psa.ws.pms.BCiProtocolBonusIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolBonusLevel;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolBonusRecipient;
import com.bcpraha.lib.customer.psa.ws.pms.BCnProtocolBonusType;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCcgdPpasStudyCommonCarModelDiscountVersionDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCcgdPpasStudyCommonProtocolCarModelDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCcgdPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonProtocolCarModelDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCcgdPpasGetProfitabilityStudyDealSheetDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasGetProfitabilityStudyDealSheetDataErrorTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasGetProfitabilityStudyDealSheetDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasProfitabilityStudyDealSheetDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCigdPpasGetProfitabilityStudyDealSheetDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCcgdPpasStudyDeleteRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCiPpasStudyDeleteErrorTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCiPpasStudyDeleteRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCiPpasStudyDeleteResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCcgdPpasStudyInitiationDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCcgdPpasStudyInitiationRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationErrorTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationResponseTO;
import com.bcpraha.lib.ws.BCiWsStreamingData;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusExclusionConditionType;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusPerimeter;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusState;
import com.bcpraha.prj.psafs.bl.common.bonus.BCnBonusType;
import com.bcpraha.prj.psafs.bl.common.car.BCiCarModelAttributeCondition;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelDefinitionType;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarUtilizationType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemDataExportType;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.car.BCcCarModelHelper;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolRequestCarModelEffectiveData;
import com.bcpraha.prj.psafs.bl.core.resource.BCsResourceUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.cml.contrib.BCiContribCommunicationProvider;
import com.bcpraha.prj.psafs.cml.contrib.BCiContribTOResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusCarUtilizationExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExcludedCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusExclusionEO;
import com.bcpraha.prj.psafs.dal.eo.bonus.BCcBonusLevelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarLineEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcExternalContribProvider}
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
 * @date 16/07/2021 14:42
 */
@Service
public class BCcExternalContribProvider extends BCcExternalCommonProvider implements BCiExternalContribProvider, BCiContribTOResolver {

	private static final String MANUAL_STUDY_CREATION_REQUIRED_ERROR_CODE = "WS-IPS_005";

	private static final String INVALID_CAR_MODEL_VERSION_ERROR_CODE = "WS-FS08";

	private static final String OUTDATED_CAR_MODEL_VERSION_ERROR_CODE = "WS-FS19";

	private static final String INVALID_CAR_MODEL_OPTION_ERROR_CODE = "WS-FS07";

	@Autowired
	private BCiContribCommunicationProvider communicationProvider;

	@Autowired
	private BCcExternalContribProviderTOHelper externalContribProviderTOHelper;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCcCarModelHelper carModelHelper;

	@Override
	protected BCnExternalSystemType getExternalSystemType() {
		return BCnExternalSystemType.CONTRIB;
	}

	@Override
	public BCnExternalSystemDataExportType[] getSupportedDataExportTypes() {
		return new BCnExternalSystemDataExportType[0];
	}

	@Override
	public Set<BCnExternalSystemNotificationType> getSupportedNotificationTypeSet() {
		return Set.of(BCnExternalSystemNotificationType.PROFITABILITY_STUDY_ACTIVATION);
	}

	@Override
	public void importExternalData(BCiSessionUser aSessionUser, BCcProcessTask<BCcDataId> aProcessTask) {
		throw new UnsupportedOperationException("Method importExternalData not supported.");
	}

	@Override
	public void exportInternalData(BCiSessionUser aSessionUser, BCcDataId aMarketMandantId) {
		throw new UnsupportedOperationException("Method exportInternalData not supported.");
	}

	@Override
	public void notifyExternalSystem(BCnExternalSystemNotificationType aNotificationType, BCcDataId aDataId) {
		if (BCnExternalSystemNotificationType.PROFITABILITY_STUDY_ACTIVATION.equals(aNotificationType)) {
			notifyContrib(aDataId);
		}
		else {
			throw new IllegalArgumentException("Unsupported notification type [" + aNotificationType + "]");
		}
	}

	private void notifyContrib(BCcDataId aProfitabilityStudyId) {

		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {

			@Override
			public void afterCommit() {

				getTransactionalConcurrencyMediator().execute(
						() -> updateProfitabilityStudyStatus(aProfitabilityStudyId, BCnContribProfitabilityStudyState.APPLIED),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Notifying CONTRIB ");
			}
		});

	}

	@Override
	public void notifyProfitabilityStudyValidation(BCcDataId aProfitabilityStudyId) {
		updateProfitabilityStudyStatus(aProfitabilityStudyId, BCnContribProfitabilityStudyState.IN_PROCESS);
	}

	@Override
	public void notifyProfitabilityStudyError(
			BCnMandant aMandant,
			String aCustomerCode,
			String aProtocolCode,
			String aProfitabilityStudyCode,
			String aErrorCode) {

		updateProfitabilityStudyStatus(
				aMandant,
				aCustomerCode,
				aProtocolCode,
				aProfitabilityStudyCode,
				BCnContribProfitabilityStudyState.IGNORED,
				aErrorCode);
	}

	private void updateProfitabilityStudyStatus(
			BCcDataId aProfitabilityStudyId,
			BCnContribProfitabilityStudyState aProfitabilityStudyState) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);
		BCcProtocolEO protocolEO = profitabilityStudyEO.getProtocol();
		BCcCustomerEO customerEO = protocolEO.getCustomer();

		BCcProtocolTypeEO protocolType = protocolEO.getProtocolBaseCondition().getProtocolType();

		updateProfitabilityStudyStatus(
				protocolType.getMandant().getMandant(),
				customerEO.getCustomerCode(),
				protocolEO.getProtocolCode(),
				profitabilityStudyEO.getProfitabilityStudyCode(),
				aProfitabilityStudyState,
				null);
	}

	private void updateProfitabilityStudyStatus(
			BCnMandant aMandant,
			String aCustomerCode,
			String aProtocolCode,
			String aProfitabilityStudyCode,
			BCnContribProfitabilityStudyState aProfitabilityStudyState,
			String aErrorCode) {

		BCnMandant mandant = resolveExternalMandant(aMandant);

		BCnProfitabilityStudySubmissionErrorCode errorCode = null;
		if (StringUtils.isNotEmpty(aErrorCode)) {
			try {
				errorCode = BCnProfitabilityStudySubmissionErrorCode.valueOf(aErrorCode);
			}
			catch (Throwable aException) {
				getLogger().error("Invalid error code [" + aErrorCode + "]!");
				errorCode = BCnProfitabilityStudySubmissionErrorCode.TECHNICAL_ERROR;

			}
		}

		BCnStellantisBrand stellantisBrand = resolveBrandSystem(mandant);

		BCigdContribResponsibilityStudyStatusTO statusTO = new BCcgdContribResponsibilityStudyStatusTO();
		statusTO.setProtocolId(aProtocolCode);
		statusTO.setProfitabilityStudyId(aProfitabilityStudyCode);
		statusTO.setProfitabilityStudyStatus(aProfitabilityStudyState.getExternalCode());

		BCigdContribResponsibilityStudyStatusUpdateRequestTO requestTO = new BCcgdContribResponsibilityStudyStatusUpdateRequestTO();
		requestTO.setBrand(stellantisBrand);
		requestTO.setCustomerCode(aCustomerCode);
		requestTO.setNewProfitabilityStudyStatus(statusTO);
		requestTO.setErrorCode(errorCode);

		communicationProvider.updateProfitabilityStudyStatus(requestTO);
	}

	@Override
	public BCiExternalProfitabilityStudyCreationResult createExternalProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId,
			boolean aIsManualCreation) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);

		if (!BCnProfitabilityStudyState.CREATED.equals(profitabilityStudyEO.getState())) {
			throw new IllegalArgumentException(
					"The invalid profitability study [" + aProfitabilityStudyId + "], state [" + profitabilityStudyEO.getState() + "]!");
		}

		BCiUserBrandMarketContextTO contextTO = createContext(aSessionUser, profitabilityStudyEO.getProtocol());

		Map<String, String> carModelVersionCodeMap = new HashMap<>();
		List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> studyInitiationProtocolCarModelDataList = resolveStudyInitiationProtocolCarModelDataList(
				profitabilityStudyEO, carModelVersionCodeMap);

		List<BCiPpasStudyInitiationDataTO> studyStatusInitiationList = List.of(externalContribProviderTOHelper.fillStudyInitiationDataTO(
				new BCcgdPpasStudyInitiationDataTO(),
				profitabilityStudyEO,
				studyInitiationProtocolCarModelDataList));

		BCiPpasStudyInitiationRequestTO studyInitiationRequestTO = externalContribProviderTOHelper.fillStudyInitiationRequestTO(
				new BCcgdPpasStudyInitiationRequestTO(),
				profitabilityStudyEO,
				studyStatusInitiationList);

		BCiPpasStudyInitiationResponseTO studyInitiationResponseTO = communicationProvider.initiateStudy(contextTO, studyInitiationRequestTO);

		if (getLogger().isDebugEnabled()) {
			getLogger().debug(studyInitiationResponseTO.toString());
		}

		List<BCiExternalProfitabilityStudyCreationError> externalProfitabilityStudyCreationErrorList = resolveProfitabilityStudyCreationErrorList(
				studyInitiationResponseTO,
				profitabilityStudyEO,
				carModelVersionCodeMap);

		BCcExternalProfitabilityStudyCreationResult externalProfitabilityStudyCreationResult;
		List<BCiPpasStudyIdentificationTO> studyInitiationSuccessIdentifications = studyInitiationResponseTO.getStudyInitiationSuccessIdentifications();
		if (studyInitiationSuccessIdentifications != null && !studyInitiationSuccessIdentifications.isEmpty()) {
			if (studyInitiationSuccessIdentifications.size() > 1) {
				throw new IllegalStateException("Study initiation response contains more study identifications");
			}
			String protocolCode = profitabilityStudyEO.getProtocol().getProtocolCode();
			// there should be only one success identification because in the request we pass request for only one study
			BCiPpasStudyIdentificationTO studyIdentificationTO = studyInitiationSuccessIdentifications.get(0);
			if (!BCsObjectUtils.objectsEqual(studyIdentificationTO.getProtocolId(), protocolCode)) {
				throw new IllegalStateException("Study initiation response contains a protocol code [" + studyIdentificationTO.getProtocolId()
						+ "] incompatible with the Study initiation request [" + protocolCode + "]");
			}
			externalProfitabilityStudyCreationResult = new BCcExternalProfitabilityStudyCreationResult(
					true,
					aProfitabilityStudyId,
					studyIdentificationTO.getStudyId(),
					externalProfitabilityStudyCreationErrorList);
		}
		else if (!externalProfitabilityStudyCreationErrorList.isEmpty()) {
			externalProfitabilityStudyCreationResult = new BCcExternalProfitabilityStudyCreationResult(
					false,
					aProfitabilityStudyId,
					null,
					externalProfitabilityStudyCreationErrorList);
		}
		else {
			throw new IllegalStateException("Invalid response. No valid data!");
		}

		return externalProfitabilityStudyCreationResult;
	}

	private List<BCiExternalProfitabilityStudyCreationError> resolveProfitabilityStudyCreationErrorList(
			BCiPpasStudyInitiationResponseTO aStudyInitiationResponseTO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			Map<String, String> aCarModelVersionCodeMap) {

		if (aStudyInitiationResponseTO == null || aStudyInitiationResponseTO.getStudyInitiationFailures() == null
				|| aStudyInitiationResponseTO.getStudyInitiationFailures().isEmpty()) {
			return Collections.emptyList();
		}

		String protocolCode = aProfitabilityStudyEO.getProtocol().getProtocolCode();

		Map<BCnProfitabilityCreationErrorType, BCcExternalProfitabilityStudyCreationError> errorMap = new HashMap<>();
		List<BCiPpasStudyInitiationErrorTO> studyInitiationFailures = aStudyInitiationResponseTO.getStudyInitiationFailures();
		for (BCiPpasStudyInitiationErrorTO studyInitiationFailureTO : studyInitiationFailures) {
			BCiPpasStudyIdentificationTO studyIdentificationTO = studyInitiationFailureTO.getStudyIdentification();
			String errorCode = studyInitiationFailureTO.getCode();
			String errorMessage = studyInitiationFailureTO.getDescription();
			if (!BCsObjectUtils.objectsEqual(studyIdentificationTO.getProtocolId(), protocolCode)) {
				getLogger().error(
						"Study initiation response contains error for unexpected protocol [" + studyIdentificationTO.getProtocolId()
								+ "]. Expected code: [" + protocolCode + "]",
						errorCode + " " + errorMessage);
				continue;
			}

			BCnProfitabilityCreationErrorType errorType;
			String errorDetail = null;
			if (MANUAL_STUDY_CREATION_REQUIRED_ERROR_CODE.equals(errorCode)) {
				errorType = BCnProfitabilityCreationErrorType.MANUAL_PROFITABILITY_STUDY_CREATION_REQUIRED;
			}
			else if (INVALID_CAR_MODEL_VERSION_ERROR_CODE.equals(errorCode) || OUTDATED_CAR_MODEL_VERSION_ERROR_CODE.equals(errorCode)) {
				if (errorMessage != null
						&& errorMessage.length() >= BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH) {
					errorDetail = StringUtils.substring(
							errorMessage,
							0,
							BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH);

					String carModelCode = aCarModelVersionCodeMap.get(errorDetail);
					if (StringUtils.isNotEmpty(carModelCode)) {
						errorDetail += " (" + carModelCode + ")";
					}
				}
				errorType = INVALID_CAR_MODEL_VERSION_ERROR_CODE.equals(errorCode)
						? BCnProfitabilityCreationErrorType.INVALID_CAR_MODEL_VERSION
						: BCnProfitabilityCreationErrorType.OUTDATED_CAR_MODEL_VERSION;
			}
			else if (INVALID_CAR_MODEL_OPTION_ERROR_CODE.equals(errorCode)) {
				int totalLength =
						BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH + 4 + 2; // option code + brackets
				if (errorMessage != null && errorMessage.length() >= totalLength) {
					String carModelVersionCode = StringUtils.substring(
							errorMessage,
							0,
							BCcgMetadata.ECA_EXTERNAL_CAR_MODEL_VERSION_ENTITY.CAR_MODEL_VERSION_CODE_LENGTH);
					errorDetail = StringUtils.substringBetween(errorMessage, "(", ")");

					String carModelCode = aCarModelVersionCodeMap.get(carModelVersionCode);
					if (StringUtils.isNotEmpty(carModelCode)) {
						errorDetail += " (" + carModelCode + ")";
					}
				}
				errorType = BCnProfitabilityCreationErrorType.INVALID_CAR_MODEL_OPTION;
			}
			else {
				errorType = BCnProfitabilityCreationErrorType.GENERAL;
			}

			BCcExternalProfitabilityStudyCreationError externalProfitabilityStudyCreationError = errorMap.computeIfAbsent(
					errorType,
					BCcExternalProfitabilityStudyCreationError::new);

			externalProfitabilityStudyCreationError.appendExternalErrorMessage(BCsCommonUtils.concatenateValues(
					" : ",
					studyInitiationFailureTO.getCode(),
					errorMessage));
			if (errorDetail != null) {
				externalProfitabilityStudyCreationError.appendErrorDetail(errorDetail);
			}

		}

		List<BCiExternalProfitabilityStudyCreationError> errorList = new ArrayList<>(errorMap.values());
		return errorList;
	}

	private List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> resolveStudyInitiationProtocolCarModelDataList(
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			Map<String, String> aCarModelVersionCodeMap) {

		BCcProtocolEO protocolEO = aProfitabilityStudyEO.getProtocol();
		BCcProtocolRequestEO protocolRequestEO = aProfitabilityStudyEO.getProtocolRequest();

		List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> carModelDataList = new ArrayList<>();

		if (protocolRequestEO == null) {

			Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> protocolBonusDataMap = resolveProtocolBonusDataMap(protocolEO);

			Collection<BCcProtocolCarModelEO> protocolCarModelCollection = protocolEO.getProtocolCarModelCollection();
			for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelCollection) {

				if (protocolCarModelEO.isDeleted()) {
					continue;
				}

				BCiPpasStudyCommonProtocolCarModelDetailDataTO carModelDetailDataTO = resolveStudyInitiationProtocolCarModelDataTO(
						protocolCarModelEO,
						protocolBonusDataMap,
						version -> aCarModelVersionCodeMap.put(
								version.getExternalCarModelVersion().getCarModelVersionCode(),
								version.getCarModel().getCarModelCode()),
						null);
				carModelDataList.add(carModelDetailDataTO);
			}
		}
		else {

			Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> protocolBonusDataMap = resolveProtocolRequestBonusDataMap(
					protocolRequestEO);

			Collection<BCcProtocolRequestCarModelEO> protocolRequestCarModelCollection = protocolRequestEO.getProtocolRequestCarModelCollection();
			for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : protocolRequestCarModelCollection) {
				BCiPpasStudyCommonProtocolCarModelDetailDataTO carModelDetailDataTO = resolveStudyInitiationProtocolCarModelDataTO(
						protocolRequestCarModelEO,
						protocolBonusDataMap,
						version -> aCarModelVersionCodeMap.put(
								version.getExternalCarModelVersion().getCarModelVersionCode(),
								version.getCarModel().getCarModelCode()),
						null);
				carModelDataList.add(carModelDetailDataTO);
			}
		}

		return carModelDataList;
	}

	private BCiPpasStudyCommonProtocolCarModelDetailDataTO resolveStudyInitiationProtocolCarModelDataTO(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> aProtocolBonusDataMap,
			Consumer<BCcCarModelVersionEO> aCarModelVersionConsumer,
			List<BCcCarModelVersionEO> aCarModelVersionList) {

		BCcCarModelEO carModelEO = aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel();
		BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(carModelEO);
		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = aProtocolCarModelEO.getProfitabilityStudyCarModel();

		List<BCiCarModelOptionalEquipmentDiscount> protocolCarModelOptionDataList = new ArrayList<>();
		for (BCcProtocolCarModelOptionEO protocolCarModelOptionEO : aProtocolCarModelEO.getProtocolCarModelOptionCollection()) {

			if (!Boolean.TRUE.equals(protocolCarModelOptionEO.getSelected())) {
				continue;
			}

			BCiCarModelOptionalEquipmentDiscount protocolCarModelOptionData = externalContribProviderTOHelper.fillCarModelOptionalEquipmentDiscount(
					new BCcgdCarModelOptionalEquipmentDiscount(),
					protocolCarModelOptionEO);

			protocolCarModelOptionDataList.add(protocolCarModelOptionData);
		}

		List<BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO> studyInitiationProtocolCarModelVersionDataList = new ArrayList<>();
		if (aCarModelVersionList == null) {
			for (BCcProtocolCarModelVersionEO protocolCarModelVersionEO : aProtocolCarModelEO.getProtocolCarModelVersionCollection()) {

				BCcCarModelVersionEO carModelVersionEO = protocolCarModelVersionEO.getCarModelVersion();
				BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelVersionEO.getExternalCarModelVersion();

				if (aCarModelVersionConsumer != null) {
					aCarModelVersionConsumer.accept(carModelVersionEO);
				}

				List<BCiCarModelEquipmentBasicData> profitabilityStudyCarModelVersionOptionDataList = resolveProfitabilityStudyCarModelVersionOptionDataList(
						profitabilityStudyCarModelEO,
						externalCarModelVersionEO.getCarModelVersionCode());

				BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO studyInitiationProtocolCarModelVersionDataTO = externalContribProviderTOHelper.fillStudyInitiationCarModelDiscountVersionDataTO(
						new BCcgdPpasStudyCommonCarModelDiscountVersionDetailDataTO(),
						protocolCarModelVersionEO,
						profitabilityStudyCarModelVersionOptionDataList,
						aProtocolBonusDataMap.get(externalCarModelVersionEO));

				studyInitiationProtocolCarModelVersionDataList.add(studyInitiationProtocolCarModelVersionDataTO);
			}
		}
		else {
			for (BCcCarModelVersionEO carModelVersionEO : aCarModelVersionList) {

				if (aCarModelVersionConsumer != null) {
					aCarModelVersionConsumer.accept(carModelVersionEO);
				}

				BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO studyInitiationProtocolCarModelVersionDataTO = resolveStudyInitiationProtocolCarModelVersionDataTO(
						carModelVersionEO,
						profitabilityStudyCarModelEO,
						aProtocolBonusDataMap);

				studyInitiationProtocolCarModelVersionDataList.add(studyInitiationProtocolCarModelVersionDataTO);
			}
		}

		BCiPpasStudyCommonProtocolCarModelDetailDataTO studyInitiationProtocolCarModelDataTO = externalContribProviderTOHelper.fillStudyInitiationProtocolCarModelDataTO(
				new BCcgdPpasStudyCommonProtocolCarModelDetailDataTO(),
				aProtocolCarModelEO,
				carModelEO,
				externalCarLineEO,
				protocolCarModelOptionDataList,
				studyInitiationProtocolCarModelVersionDataList);
		return studyInitiationProtocolCarModelDataTO;
	}

	private BCiPpasStudyCommonProtocolCarModelDetailDataTO resolveStudyInitiationProtocolCarModelDataTO(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> aProtocolBonusDataMap,
			Consumer<BCcCarModelVersionEO> aCarModelVersionConsumer,
			List<BCcCarModelVersionEO> aCarModelVersionList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelEO.getProtocolRequestCarModelId());
		BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);
		BCiProtocolRequestCarModelEffectiveData protocolRequestCarModelEffectiveData = protocolCoreService.resolveProtocolRequestCarModelEffectiveData(
				aProtocolRequestCarModelEO.getProtocolRequestCarModelId());

		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = aProtocolRequestCarModelEO.getProfitabilityStudyCarModel();
		if (profitabilityStudyCarModelEO == null || !BCsCommonDaoUtils.resolveIsSameCarModel(
				profitabilityStudyCarModelEO.getCarModel(),
				carModelEO)) {
			if (aProtocolRequestCarModelEO.getProtocolCarModel() != null) {
				profitabilityStudyCarModelEO = aProtocolRequestCarModelEO.getProtocolCarModel().getProfitabilityStudyCarModel();
				if (profitabilityStudyCarModelEO != null && !BCsCommonDaoUtils.resolveIsSameCarModel(
						profitabilityStudyCarModelEO.getCarModel(),
						carModelEO)) {
					profitabilityStudyCarModelEO = null;
				}
			}
		}

		BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(carModelEO);

		List<BCiCarModelOptionalEquipmentDiscount> protocolCarModelOptionDataList = new ArrayList<>();
		for (BCcProtocolRequestCarModelOptionEO protocolRequestCarModelOptionEO : aProtocolRequestCarModelEO.getProtocolRequestCarModelOptionCollection()) {

			if (Boolean.TRUE.equals(protocolRequestCarModelOptionEO.getDeleted())
					|| !Boolean.TRUE.equals(protocolRequestCarModelOptionEO.getSelected())) {
				continue;
			}

			BCiCarModelOptionalEquipmentDiscount protocolCarModelOptionData = externalContribProviderTOHelper.fillCarModelOptionalEquipmentDiscount(
					new BCcgdCarModelOptionalEquipmentDiscount(),
					protocolRequestCarModelOptionEO);

			protocolCarModelOptionDataList.add(protocolCarModelOptionData);
		}

		List<BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO> studyInitiationProtocolCarModelVersionDataList = new ArrayList<>();
		if (aCarModelVersionList == null) {
			for (BCcProtocolRequestCarModelVersionEO protocolRequestCarModelVersionEO : aProtocolRequestCarModelEO.getProtocolRequestCarModelVersionCollection()) {

				if (Boolean.TRUE.equals(protocolRequestCarModelVersionEO.getDeleted())) {
					continue;
				}

				BCcCarModelVersionEO carModelVersionEO = protocolRequestCarModelVersionEO.getCarModelVersion();
				BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelVersionEO.getExternalCarModelVersion();

				if (aCarModelVersionConsumer != null) {
					aCarModelVersionConsumer.accept(carModelVersionEO);
				}

				List<BCiCarModelEquipmentBasicData> profitabilityStudyCarModelVersionOptionDataList = resolveProfitabilityStudyCarModelVersionOptionDataList(
						profitabilityStudyCarModelEO,
						externalCarModelVersionEO.getCarModelVersionCode());

				BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO studyInitiationProtocolCarModelVersionDataTO = externalContribProviderTOHelper.fillStudyInitiationCarModelDiscountVersionDataTO(
						new BCcgdPpasStudyCommonCarModelDiscountVersionDetailDataTO(),
						protocolRequestCarModelVersionEO,
						profitabilityStudyCarModelVersionOptionDataList,
						aProtocolBonusDataMap.get(externalCarModelVersionEO));

				studyInitiationProtocolCarModelVersionDataList.add(studyInitiationProtocolCarModelVersionDataTO);
			}
		}
		else {

			for (BCcCarModelVersionEO carModelVersionEO : aCarModelVersionList) {
				if (aCarModelVersionConsumer != null) {
					aCarModelVersionConsumer.accept(carModelVersionEO);
				}

				BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO studyInitiationProtocolCarModelVersionDataTO = resolveStudyInitiationProtocolCarModelVersionDataTO(
						carModelVersionEO,
						profitabilityStudyCarModelEO,
						aProtocolBonusDataMap);

				studyInitiationProtocolCarModelVersionDataList.add(studyInitiationProtocolCarModelVersionDataTO);
			}
		}

		BCiPpasStudyCommonProtocolCarModelDetailDataTO studyInitiationProtocolCarModelDataTO = externalContribProviderTOHelper.fillStudyInitiationProtocolCarModelDataTO(
				new BCcgdPpasStudyCommonProtocolCarModelDetailDataTO(),
				aProtocolRequestCarModelEO,
				carModelEO,
				externalCarLineEO,
				profitabilityStudyCarModelEO,
				protocolRequestCarModelEffectiveData,
				protocolCarModelOptionDataList,
				studyInitiationProtocolCarModelVersionDataList);
		return studyInitiationProtocolCarModelDataTO;
	}

	private BCiPpasStudyCommonProtocolCarModelDetailDataTO resolveStudyInitiationProtocolCarModelDataTO(
			BCcCarModelEO aCarModelEO,
			BCcCurrencyEO aCurrencyEO,
			Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> aProtocolBonusDataMap,
			List<BCcCarModelVersionEO> aCarModelVersionList) {

		BCcExternalCarLineEO externalCarLineEO = resolveExternalCarLine(aCarModelEO);

		List<BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO> studyInitiationProtocolCarModelVersionDataList = aCarModelVersionList.stream()
				.map(carModelVersionEO -> resolveStudyInitiationProtocolCarModelVersionDataTO(
						carModelVersionEO,
						null,
						aProtocolBonusDataMap))
				.collect(Collectors.toList());

		BCiPpasStudyCommonProtocolCarModelDetailDataTO studyInitiationProtocolCarModelDataTO = externalContribProviderTOHelper.fillStudyInitiationProtocolCarModelDataTO(
				new BCcgdPpasStudyCommonProtocolCarModelDetailDataTO(),
				aCurrencyEO,
				aCarModelEO,
				externalCarLineEO,
				studyInitiationProtocolCarModelVersionDataList);
		return studyInitiationProtocolCarModelDataTO;
	}

	private BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO resolveStudyInitiationProtocolCarModelVersionDataTO(
			BCcCarModelVersionEO aCarModelVersionEO,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> aProtocolBonusDataMap) {

		BCcExternalCarModelVersionEO externalCarModelVersionEO = aCarModelVersionEO.getExternalCarModelVersion();

		List<BCiCarModelEquipmentBasicData> profitabilityStudyCarModelVersionOptionDataList = resolveProfitabilityStudyCarModelVersionOptionDataList(
				aProfitabilityStudyCarModelEO,
				externalCarModelVersionEO.getCarModelVersionCode());

		BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO studyInitiationProtocolCarModelVersionDataTO = externalContribProviderTOHelper.fillStudyInitiationCarModelDiscountVersionDataTO(
				new BCcgdPpasStudyCommonCarModelDiscountVersionDetailDataTO(),
				aCarModelVersionEO,
				profitabilityStudyCarModelVersionOptionDataList,
				aProtocolBonusDataMap.get(externalCarModelVersionEO));

		return studyInitiationProtocolCarModelVersionDataTO;
	}

	private BigDecimal resolveDefaultOptionDiscount(BCnDiscountType aDiscountType, BigDecimal aDiscount) {
		BigDecimal defaultDiscount = BCnDiscountType.DISCOUNT_WITH_OPTIONS.equals(aDiscountType)
				? aDiscount
				: BigDecimal.ZERO;
		return defaultDiscount;
	}

	private List<BCiCarModelEquipmentBasicData> resolveProfitabilityStudyCarModelVersionOptionDataList(
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			String aCarModelVersionCode) {

		if (aProfitabilityStudyCarModelEO == null) {
			return Collections.emptyList();
		}

		Optional<BCcProfitabilityStudyCarModelVersionEO> profitabilityStudyCarModelVersionOptional = aProfitabilityStudyCarModelEO.getProfitabilityStudyCarModelVersionCollection().stream()
				.filter(pscmv -> {
					if (pscmv.getExternalCarModelVersion() != null) {
						return aCarModelVersionCode.equals(pscmv.getExternalCarModelVersion().getCarModelVersionCode());
					}
					else {
						return aCarModelVersionCode.equals(pscmv.getCarModelVersionCode());
					}
				})
				.findAny();

		if (profitabilityStudyCarModelVersionOptional.isEmpty()) {
			return Collections.emptyList();
		}

		List<BCiCarModelEquipmentBasicData> profitabilityStudyCarModelVersionOptionDataList = new ArrayList<>();
		for (BCcProfitabilityStudyCarModelVersionOptionEO profitabilityStudyCarModelVersionOptionEO : profitabilityStudyCarModelVersionOptional.get().getProfitabilityStudyCarModelVersionOptionCollection()) {

			String carModelOptionCode;
			String carModelOptionName;
			if (profitabilityStudyCarModelVersionOptionEO.getExternalCarModelOption() != null) {
				carModelOptionCode = profitabilityStudyCarModelVersionOptionEO.getExternalCarModelOption().getCarModelOptionCode();
				carModelOptionName = profitabilityStudyCarModelVersionOptionEO.getExternalCarModelOption().getCarModelOptionName();
			}
			else {
				carModelOptionCode = profitabilityStudyCarModelVersionOptionEO.getCarModelOptionCode();
				carModelOptionName = null;
			}

			BCiCarModelEquipmentBasicData carModelOptionData = externalContribProviderTOHelper.fillCarModelEquipmentBasicData(
					new BCcgdCarModelEquipmentBasicData(),
					carModelOptionCode,
					carModelOptionName);

			profitabilityStudyCarModelVersionOptionDataList.add(carModelOptionData);
		}

		return profitabilityStudyCarModelVersionOptionDataList;
	}

	private BCcExternalCarLineEO resolveExternalCarLine(BCcCarModelEO aCarModelEO) {
		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		Map<BCnCarModelAttributeType, BCiCarModelAttributeCondition> carModelAttributeConditionMap = carModelHelper.resolveCarModelAttributeConditionMap(
				aCarModelEO);
		String carLineCode = carModelHelper.resolveCarModelAttributeValue(carModelAttributeConditionMap, BCnCarModelAttributeType.CAR_LINE);

		BCcExternalCarLineEO externalCarLineEO =
				carLineCode == null ? null : carModelDAO.findExternalCarLine(aCarModelEO.getMarketMandantId(), carLineCode);
		return externalCarLineEO;
	}

	private Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> resolveProtocolBonusDataMap(BCcProtocolEO aProtocolEO) {
		List<BCcExternalCarModelVersionPeriod> externalCarModelVersionPeriodList = resolveExternalCarModelVersionPeriodList(aProtocolEO);
		return resolveBonusDataMap(aProtocolEO, externalCarModelVersionPeriodList);
	}

	private Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> resolveProtocolBonusDataMap(
			BCcProtocolEO aProtocolEO,
			Map<BCcProtocolCarModelEO, List<BCcCarModelVersionEO>> aProtocolCarModelVersionMap,
			List<BCcCarModelVersionEO> aCarModelVersionList) {

		List<BCcExternalCarModelVersionPeriod> externalCarModelVersionPeriodList = resolveExternalCarModelVersionPeriodList(
				aProtocolEO,
				aProtocolCarModelVersionMap,
				aCarModelVersionList);
		return resolveBonusDataMap(aProtocolEO, externalCarModelVersionPeriodList);
	}

	private Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> resolveProtocolRequestBonusDataMap(BCcProtocolRequestEO aProtocolRequestEO) {
		List<BCcExternalCarModelVersionPeriod> externalCarModelVersionPeriodList = resolveExternalCarModelVersionPeriodList(aProtocolRequestEO);
		return resolveBonusDataMap(aProtocolRequestEO.getProtocol(), externalCarModelVersionPeriodList);
	}

	private Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> resolveProtocolRequestBonusDataMap(
			BCcProtocolRequestEO aProtocolRequestEO,
			Map<BCcProtocolRequestCarModelEO, List<BCcCarModelVersionEO>> aProtocolRequestCarModelMap,
			List<BCcCarModelVersionEO> aCarModelVersionList) {

		List<BCcExternalCarModelVersionPeriod> externalCarModelVersionPeriodList = resolveExternalCarModelVersionPeriodList(
				aProtocolRequestEO,
				aProtocolRequestCarModelMap,
				aCarModelVersionList);
		return resolveBonusDataMap(aProtocolRequestEO.getProtocol(), externalCarModelVersionPeriodList);
	}

	private Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> resolveBonusDataMap(
			BCcProtocolEO aProtocolEO,
			List<BCcExternalCarModelVersionPeriod> aExternalCarModelVersionPeriodList) {

		BCcCurrencyEO currencyEO = aProtocolEO.getMarket().getCurrency();
		List<BCcBonusEO> bonusList = resolveBonusList(aProtocolEO);

		Map<BCcBonusEO, BCcBonusValue> bonusValueMap = bonusList.stream()
				.collect(Collectors.toMap(
						Function.identity(),
						this::resolveWorstCaseBonusValue));

		List<BCcBonusPeriod> bonusPeriodList = resolveBonusPeriodList(
				aProtocolEO,
				bonusList);

		Map<BCcBonusEO, Set<BCcExternalCarModelVersionEO>> includedCarModelVersionMap = resolveIncludedCarModelVersionSetMap(bonusList);

		Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> maxBonusDataMap = new HashMap<>();
		Map<BCcExternalCarModelVersionEO, BigDecimal> maxBonusValueMap = new HashMap<>();

		for (BCcExternalCarModelVersionPeriod externalCarModelVersionPeriod : aExternalCarModelVersionPeriodList) {
			BCcExternalCarModelVersionEO externalCarModelVersionEO = externalCarModelVersionPeriod.getExternalCarModelVersion();

			BigDecimal maxBonusValue = BigDecimal.ZERO;
			List<BCcBonusValue> maxBonusValueList = null;

			boolean protocolCarModelPeriodReached = false;
			for (BCcBonusPeriod bonusPeriod : bonusPeriodList) {
				BigDecimal bonusValueSum = BigDecimal.ZERO;
				List<BCcBonusValue> bonusValueList = new ArrayList<>();

				if (protocolCarModelPeriodReached) {
					if (bonusPeriod.getValidSince().after(externalCarModelVersionPeriod.getValidUntil())) {
						break;
					}
				}
				else {
					if (bonusPeriod.getValidUntil().before(externalCarModelVersionPeriod.getValidSince())) {
						continue;
					}
					protocolCarModelPeriodReached = true;
				}

				for (Map.Entry<BCcBonusEO, BCcBonusExclusion> entry : bonusPeriod.getBonusExclusionMap().entrySet()) {
					BCcBonusEO bonusEO = entry.getKey();
					BCcBonusExclusion bonusExclusion = entry.getValue();

					BCnCarUtilizationType carUtilizationType = BCsCommonDaoUtils.resolveCarUtilizationType(
							externalCarModelVersionEO.getCarUtilizationCode(),
							BCnCarModelDefinitionType.resolveCarModelDefinitionType(bonusEO.getMarketMandant().getMandant().getMandant()));

					boolean isIncluded =
							carUtilizationType == null || !bonusExclusion.getExcludedCarUtilizationTypeSet().contains(carUtilizationType);
					if (BCnBonusType.VOLUME.equals(bonusEO.getBonusType())) {
						isIncluded = isIncluded && !bonusExclusion.getExcludedExternalCarModelVersionSet().contains(externalCarModelVersionEO);
					}
					else {
						isIncluded = isIncluded && includedCarModelVersionMap.get(bonusEO).contains(externalCarModelVersionEO);
					}

					if (isIncluded) {
						BCcBonusValue bonusValue = bonusValueMap.get(bonusEO);
						bonusValueSum = bonusValueSum.add(bonusValue.getBonusValueAmount());
						bonusValueList.add(bonusValue);
					}

				}
				if (bonusValueSum.compareTo(maxBonusValue) > 0) {
					maxBonusValue = bonusValueSum;
					maxBonusValueList = bonusValueList;
				}

			}

			List<BCiProtocolBonusData> bonusDataList = new ArrayList<>();
			if (maxBonusValueList != null) {
				Map<BCnBonusType, List<BCcBonusValue>> bonusTypeMap = maxBonusValueList.stream()
						.collect(Collectors.groupingBy(BCcBonusValue::getBonusType));

				bonusTypeMap.forEach((bonusType, bonusValueList) -> {
					BigDecimal bonusValueRate = null;
					BigDecimal bonusValueAmount = null;
					BCnProtocolBonusLevel protocolBonusLevel = null;

					for (BCcBonusValue bonusValue : bonusValueList) {

						if (bonusValue.getBonusValueRate() != null && !BCsCommonUtils.bigDecimalsEqual(
								bonusValue.getBonusValueRate(),
								BigDecimal.ZERO)) {
							bonusValueRate = BCsCommonUtils.sumBigDecimals(bonusValueRate, bonusValue.getBonusValueRate());
						}
						else if (bonusValue.getBonusValueAmount() != null && !BCsCommonUtils.bigDecimalsEqual(
								bonusValue.getBonusValueAmount(),
								BigDecimal.ZERO)) {
							bonusValueAmount = BCsCommonUtils.sumBigDecimals(bonusValueAmount, bonusValue.getBonusValueAmount());
						}

						if (protocolBonusLevel == null) {
							/* HPTASK vojtech.foret 09.03.2022 14:36 all bonuses of a protocol should have the same bonus level. Should we check it? */
							protocolBonusLevel = resolveProtocolBonusLevel(bonusValue.getBonusPerimeter());
						}

					}
					if (bonusValueRate != null || bonusValueAmount != null) {

						BCiProtocolBonusIdentification bonusIdentification = externalContribProviderTOHelper.fillProtocolBonusIdentification(
								new BCcgdProtocolBonusIdentification(),
								protocolBonusLevel,
								BCnProtocolBonusRecipient.CLIENT, /* HPTASK vojtech.foret 09.03.2022 11:17 currently only customer = client */
								resolveBonusType(bonusType));

						BCiProtocolBonusData protocolBonusData = externalContribProviderTOHelper.fillProtocolBonusData(
								new BCcgdProtocolBonusData(),
								bonusIdentification,
								bonusValueAmount,
								currencyEO,
								bonusValueRate);
						bonusDataList.add(protocolBonusData);
					}

				});
			}
			BigDecimal externalCarModelVersionMaxBonusValue = maxBonusValueMap.get(externalCarModelVersionEO);
			if (externalCarModelVersionMaxBonusValue == null || maxBonusValue.compareTo(externalCarModelVersionMaxBonusValue) > 0) {
				maxBonusDataMap.put(externalCarModelVersionEO, bonusDataList);
				maxBonusValueMap.put(externalCarModelVersionEO, maxBonusValue);
			}

		}

		return maxBonusDataMap;
	}

	private BCnProtocolBonusLevel resolveProtocolBonusLevel(BCnBonusPerimeter aBonusPerimeter) {
		switch (aBonusPerimeter) {
		case LOCAL:
		case NATIONAL:
			return BCnProtocolBonusLevel.NATIONAL;
		case INTERNATIONAL:
			return BCnProtocolBonusLevel.INTERNATIONAL;
		default:
			throw new IllegalStateException("Unknown bonus perimeter: " + aBonusPerimeter);
		}
	}

	private BCnProtocolBonusType resolveBonusType(BCnBonusType aBonusType) {
		switch (aBonusType) {
		case VOLUME:
			return BCnProtocolBonusType.VOLUME;
		case RANGE:
			return BCnProtocolBonusType.RANGE;
		case LUMP:
			return BCnProtocolBonusType.LUMP;
		default:
			throw new IllegalStateException("Unknown bonus type: " + aBonusType);
		}
	}

	private List<BCcExternalCarModelVersionPeriod> resolveExternalCarModelVersionPeriodList(BCcProtocolEO aProtocolEO) {

		List<BCcExternalCarModelVersionPeriod> externalCarModelVersionPeriodList = new ArrayList<>();
		appendExternalCarModelVersions(aProtocolEO, null, externalCarModelVersionPeriodList);
		return externalCarModelVersionPeriodList;
	}

	private List<BCcExternalCarModelVersionPeriod> resolveExternalCarModelVersionPeriodList(
			BCcProtocolEO aProtocolEO,
			Map<BCcProtocolCarModelEO, List<BCcCarModelVersionEO>> aProtocolCarModelVersionMap,
			List<BCcCarModelVersionEO> aCarModelVersionList) {

		List<BCcExternalCarModelVersionPeriod> externalCarModelVersionPeriodList = new ArrayList<>();
//	appendExternalCarModelVersions(aProtocolEO, null, externalCarModelVersionPeriodList);
		aProtocolCarModelVersionMap.forEach((protocolCarModelEO, carModelVersionList) -> appendExternalCarModelVersions(
				carModelVersionList,
				protocolCarModelEO.getValidSince(),
				protocolCarModelEO.getValidUntil(),
				externalCarModelVersionPeriodList));
		appendExternalCarModelVersions(
				aCarModelVersionList,
				aProtocolEO.getValidSince(),
				aProtocolEO.getValidUntil(),
				externalCarModelVersionPeriodList);
		return externalCarModelVersionPeriodList;
	}

	private void appendExternalCarModelVersions(
			BCcProtocolEO aProtocolEO,
			Set<BCcProtocolCarModelEO> aExcludedProtocolCarModelSet,
			List<BCcExternalCarModelVersionPeriod> aExternalCarModelVersionPeriodList) {

		for (BCcProtocolCarModelEO protocolCarModelEO : aProtocolEO.getProtocolCarModelCollection()) {

			if (protocolCarModelEO.isDeleted()) {
				continue;
			}
			if (aExcludedProtocolCarModelSet != null && aExcludedProtocolCarModelSet.contains(protocolCarModelEO)) {
				continue;
			}

			for (BCcProtocolCarModelVersionEO protocolCarModelVersionEO : protocolCarModelEO.getProtocolCarModelVersionCollection()) {
				if (!Boolean.TRUE.equals(protocolCarModelVersionEO.getSelected())) {
					continue;
				}
				BCcExternalCarModelVersionPeriod externalCarModelVersionPeriod = new BCcExternalCarModelVersionPeriod(
						protocolCarModelVersionEO.getCarModelVersion().getExternalCarModelVersion(),
						protocolCarModelEO.getValidSince(),
						protocolCarModelEO.getValidUntil());

				aExternalCarModelVersionPeriodList.add(externalCarModelVersionPeriod);
			}
		}
	}

	private void appendExternalCarModelVersions(
			List<BCcCarModelVersionEO> aCarModelVersionList,
			Date aValidSince,
			Date aValidUntil,
			List<BCcExternalCarModelVersionPeriod> aExternalCarModelVersionPeriodList) {

		for (BCcCarModelVersionEO carModelVersionEO : aCarModelVersionList) {
			BCcExternalCarModelVersionPeriod externalCarModelVersionPeriod = new BCcExternalCarModelVersionPeriod(
					carModelVersionEO.getExternalCarModelVersion(),
					aValidSince,
					aValidUntil);

			aExternalCarModelVersionPeriodList.add(externalCarModelVersionPeriod);
		}
	}

	private List<BCcExternalCarModelVersionPeriod> resolveExternalCarModelVersionPeriodList(
			BCcProtocolRequestEO aProtocolRequestEO,
			Map<BCcProtocolRequestCarModelEO, List<BCcCarModelVersionEO>> aProtocolRequestCarModelMap,
			List<BCcCarModelVersionEO> aCarModelVersionList) {

		List<BCcExternalCarModelVersionPeriod> externalCarModelVersionPeriodList = new ArrayList<>();
		//resolveExternalCarModelVersionPeriodList(aProtocolRequestEO);
		aProtocolRequestCarModelMap.forEach((protocolRequestCarModelEO, carModelVersionList) -> appendExternalCarModelVersions(
				carModelVersionList,
				protocolRequestCarModelEO.getValidSince(),
				protocolRequestCarModelEO.getValidUntil(),
				externalCarModelVersionPeriodList));
		appendExternalCarModelVersions(
				aCarModelVersionList,
				aProtocolRequestEO.getValidSince(),
				aProtocolRequestEO.getValidUntil(),
				externalCarModelVersionPeriodList);
		return externalCarModelVersionPeriodList;
	}

	private List<BCcExternalCarModelVersionPeriod> resolveExternalCarModelVersionPeriodList(BCcProtocolRequestEO aProtocolRequestEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Set<BCcProtocolCarModelEO> protocolCarModelSet = new HashSet<>();
		List<BCcExternalCarModelVersionPeriod> externalCarModelVersionPeriodList = new ArrayList<>();
		for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : aProtocolRequestEO.getProtocolRequestCarModelCollection()) {

			for (BCcProtocolRequestCarModelVersionEO protocolRequestCarModelVersionEO : protocolRequestCarModelEO.getProtocolRequestCarModelVersionCollection()) {
				if (protocolRequestCarModelVersionEO.getSelected() != null && !protocolRequestCarModelVersionEO.getSelected()) {
					continue;
				}
				Date validSince = BCsCommonUtils.coalesce(protocolRequestCarModelEO.getValidSince(), aProtocolRequestEO.getValidSince());
				Date validUntil = BCsCommonUtils.coalesce(protocolRequestCarModelEO.getValidUntil(), aProtocolRequestEO.getValidUntil());

				BCcExternalCarModelVersionPeriod externalCarModelVersionPeriod = new BCcExternalCarModelVersionPeriod(
						protocolRequestCarModelVersionEO.getCarModelVersion().getExternalCarModelVersion(),
						validSince,
						validUntil);
				externalCarModelVersionPeriodList.add(externalCarModelVersionPeriod);

				BCcProtocolCarModelEO originalProtocolCarModelEO = protocolRequestCarModelEO.getProtocolCarModel();
				if (originalProtocolCarModelEO != null) {
					protocolCarModelSet.add(originalProtocolCarModelEO);
					originalProtocolCarModelEO.getProtocolCarModelVersionCollection().stream()
							.filter(e -> Boolean.TRUE.equals(e.getSelected()))
							.forEach(e -> externalCarModelVersionPeriodList.add(
									new BCcExternalCarModelVersionPeriod(
											e.getCarModelVersion().getExternalCarModelVersion(),
											originalProtocolCarModelEO.getValidSince(),
											BCsCommonUtils.normalizeValidUntil(validSince, -1))));
				}

				/* Add overlapping protocol car models */
				BCiProtocolCoreService.BCiProtocolRequestCarModelValidationResult protocolRequestCarModelValidationResult = protocolCoreService.validateProtocolRequestCarModel(
						protocolRequestCarModelEO.getProtocolRequestCarModelId());
				List<BCcDataId> protocolCarModelIdList = protocolRequestCarModelValidationResult.getOverlappingProtocolCarModelIdList();
				for (BCcDataId protocolCarModelId : protocolCarModelIdList) {
					BCcProtocolCarModelEO protocolCarModelEO = protocolDAO.getProtocolCarModel(protocolCarModelId, LockMode.NONE);
					if (protocolCarModelEO.getValidSince().compareTo(validUntil) > 0) {
						continue;
					}
					if (protocolCarModelEO.getValidSince().compareTo(validSince) >= 0) {
						protocolCarModelSet.add(protocolCarModelEO);
					}
					else if (protocolCarModelEO.getValidSince().compareTo(validSince) <= 0) {
						protocolCarModelSet.add(protocolCarModelEO);
						Date newValidUntil = BCsCommonUtils.normalizeValidUntil(validSince, -1);

						protocolCarModelEO.getProtocolCarModelVersionCollection().stream()
								.filter(e -> Boolean.TRUE.equals(e.getSelected()))
								.forEach(e -> externalCarModelVersionPeriodList.add(
										new BCcExternalCarModelVersionPeriod(
												e.getCarModelVersion().getExternalCarModelVersion(),
												protocolCarModelEO.getValidSince(),
												newValidUntil)));
					}
				}
			}
		}
		/* Append other protocol models */
		appendExternalCarModelVersions(aProtocolRequestEO.getProtocol(), protocolCarModelSet, externalCarModelVersionPeriodList);
		return externalCarModelVersionPeriodList;
	}

	private List<BCcBonusEO> resolveBonusList(BCcProtocolEO aProtocolEO) {

		BCiBonusDAO bonusDAO = getDaoManager().getBonusDAO();
		List<BCcBonusEO> bonusList = bonusDAO.getBonusList(
				null,
				null,
				null,
				aProtocolEO.getProtocolId(),
				true,
				BCcDateRange.of(null, aProtocolEO.getValidUntil()),
				BCcDateRange.of(aProtocolEO.getValidSince(), null),
				new BCnBonusState[] { BCnBonusState.ACTIVE, BCnBonusState.RELEASED, BCnBonusState.EXPIRED },
				null,
				null,
				null);

		return bonusList;
	}

	private BCcBonusValue resolveWorstCaseBonusValue(BCcBonusEO aBonusEO) {

		switch (aBonusEO.getBonusCalculationType()) {
		case AMOUNT_PER_CAR:
			BigDecimal worstCaseBonusLevelValue = resolveHighestBonusLevelValue(aBonusEO);
			return new BCcBonusValue(
					null,
					worstCaseBonusLevelValue,
					aBonusEO.getBonusType(),
					aBonusEO.getBonusPerimeter());
		case AMOUNT_PER_THRESHOLD:
			Integer totalTargetVolume = aBonusEO.getTotalTargetVolume();
			BigDecimal bonusLevelValuePerCar = aBonusEO.getBonusLevelCollection().stream()
					.filter(e -> e.getVolumeFrom().compareTo(totalTargetVolume) <= 0)
					.filter(e -> e.getVolumeTo().compareTo(totalTargetVolume) >= 0)
					.findAny()
					.map(BCcBonusLevelEO::getBonusValue)
					.map(e -> e.divide(BigDecimal.valueOf(totalTargetVolume), RoundingMode.HALF_UP))
					.orElse(BigDecimal.ZERO);
			return new BCcBonusValue(
					null,
					bonusLevelValuePerCar,
					aBonusEO.getBonusType(),
					aBonusEO.getBonusPerimeter());
		case PRICE_PERCENTAGE:
		case SOLD_PRICE_PERCENTAGE:
			BigDecimal worstCaseBonusLevelRate = resolveHighestBonusLevelValue(aBonusEO);
			BigDecimal worstCaseBonusLevelValuePerCar = BCsCommonUtils.multiplyBigDecimals(
					aBonusEO.getPricePerCar(),
					worstCaseBonusLevelRate,
					2,
					true);
			return new BCcBonusValue(
					worstCaseBonusLevelRate,
					worstCaseBonusLevelValuePerCar,
					aBonusEO.getBonusType(),
					aBonusEO.getBonusPerimeter());
		default:
			throw new IllegalStateException("Unknown bonus calculation type: " + aBonusEO.getBonusCalculationType());
		}
	}

	private BigDecimal resolveHighestBonusLevelValue(BCcBonusEO aBonusEO) {
		return aBonusEO.getBonusLevelCollection().stream()
				.map(BCcBonusLevelEO::getBonusValue)
				.filter(Objects::nonNull)
				.max(BigDecimal::compareTo)
				.orElse(BigDecimal.ZERO);
	}

	private Map<BCcBonusEO, Set<BCcExternalCarModelVersionEO>> resolveIncludedCarModelVersionSetMap(List<BCcBonusEO> aBonusList) {

		Map<BCcBonusEO, Set<BCcExternalCarModelVersionEO>> relevantCarModelVersionSetMap = new HashMap<>();

		for (BCcBonusEO bonusEO : aBonusList) {

			if (BCnBonusType.LUMP.equals(bonusEO.getBonusType()) || BCnBonusType.RANGE.equals(bonusEO.getBonusType())) {

				Set<BCcExternalCarModelVersionEO> externalCarModelVersionSet = bonusEO.getBonusCarModelCollection().stream()
						.map(BCcBonusCarModelEO::getCarModel)
						.flatMap(cm -> cm.getCarModelVersionCollection().stream())
						.map(BCcCarModelVersionEO::getExternalCarModelVersion)
						.collect(Collectors.toSet());
				relevantCarModelVersionSetMap.put(bonusEO, externalCarModelVersionSet);
			}
		}

		return relevantCarModelVersionSetMap;
	}

	private List<BCcBonusPeriod> resolveBonusPeriodList(
			BCcProtocolEO aProtocolEO,
			List<BCcBonusEO> aBonusList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiBonusDAO bonusDAO = daoManager.getBonusDAO();

		BCcDateRange protocolDateRange = BCcDateRange.of(aProtocolEO.getValidSince(), aProtocolEO.getValidUntil());

		List<BCcBonusPeriod> existingPeriodList = aBonusList.stream()
				.flatMap(bonus -> {

					BCcDateRange bonusDateRange = BCcDateRange.of(bonus.getValidSince(), bonus.getValidUntil());

					BCcDateRange effectiveBonusDateRange = BCsCommonUtils.resolveIntersection(protocolDateRange, bonusDateRange);
					if (effectiveBonusDateRange == null) {
						return Stream.empty();
					}

					List<BCcBonusPeriod> bonusPeriodList = new ArrayList<>();
					Map<BCcBonusEO, BCcBonusExclusion> bonusExclusionMap = new HashMap<>();
					bonusExclusionMap.put(bonus, new BCcBonusExclusion(new HashSet<>(), new HashSet<>()));

					BCcBonusPeriod bonusPeriod = new BCcBonusPeriod(
							effectiveBonusDateRange,
							bonusExclusionMap);
					bonusPeriodList.add(bonusPeriod);

					Set<BCcExternalCarModelVersionEO> excludedExternalCarModelVersionSet = new HashSet<>();
					Set<BCnCarUtilizationType> excludedCarUtilizationTypeSet = new HashSet<>();
					for (BCcBonusExclusionEO bonusExclusionEO : bonus.getBonusExclusionCollection()) {

						if (BCnBonusExclusionConditionType.UTILIZATION.equals(bonusExclusionEO.getBonusExclusionConditionType())) {
							BCcBonusCarUtilizationExclusionEO bonusCarUtilizationExclusion = bonusDAO.getBonusCarUtilizationExclusion(
									bonusExclusionEO.getBonusExclusionId(),
									LockMode.NONE);

							excludedCarUtilizationTypeSet = Stream.of(bonusCarUtilizationExclusion.getCarUtilizationType()).collect(Collectors.toSet());
						}
						else if (BCnBonusType.VOLUME.equals(bonus.getBonusType())
								&& BCnBonusExclusionConditionType.CAR_MODEL.equals(bonusExclusionEO.getBonusExclusionConditionType())) {

							excludedExternalCarModelVersionSet = bonusExclusionEO.getBonusExcludedCarModelCollection().stream()
									.map(BCcBonusExcludedCarModelEO::getCarModel)
									.flatMap(carModel -> carModel.getCarModelVersionCollection().stream())
									.filter(cmv -> !cmv.isDeleted())
									.map(BCcCarModelVersionEO::getExternalCarModelVersion)
									.collect(Collectors.toSet());
						}

						if (!excludedExternalCarModelVersionSet.isEmpty() || !excludedCarUtilizationTypeSet.isEmpty()) {

							BCcDateRange bonusExclusionDateRange = BCcDateRange.of(bonusExclusionEO.getValidSince(), bonusExclusionEO.getValidUntil());
							BCcDateRange effectiveBonusExclusionDateRange = BCsCommonUtils.resolveIntersection(
									bonusExclusionDateRange,
									protocolDateRange);
							if (effectiveBonusExclusionDateRange == null) {
								continue;
							}

							BCcBonusExclusion bonusExclusion = new BCcBonusExclusion(excludedExternalCarModelVersionSet, excludedCarUtilizationTypeSet);
							Map<BCcBonusEO, BCcBonusExclusion> locBonusExclusionMap = new HashMap<>();
							locBonusExclusionMap.put(bonus, bonusExclusion);

							BCcBonusPeriod bonusExclusionPeriod = new BCcBonusPeriod(
									effectiveBonusExclusionDateRange,
									locBonusExclusionMap);

							bonusPeriodList.add(bonusExclusionPeriod);
						}
					}

					return bonusPeriodList.stream();
				})
				.sorted(Comparator.comparing(BCcBonusPeriod::getValidSince))
				.collect(Collectors.toList());

		List<BCcBonusPeriod> finalBonusPeriodList = processBonusPeriodList(existingPeriodList);
		return finalBonusPeriodList;
	}

	/**
	 * Processes bonus period list so that the periods do not overlap
	 * and each period has the same active bonuses and exclusions for its whole duration
	 *
	 * @param aExistingPeriodList bonus period list sorted by valid since
	 * @return processed bonus period list
	 */
	private List<BCcBonusPeriod> processBonusPeriodList(List<BCcBonusPeriod> aExistingPeriodList) {

		Set<BCcBonusPeriod> currentPeriodSet = new HashSet<>(); // set of currently processed periods that start at the same time
		Date currentValidSince = null; // the time when the currently processed periods start
		List<BCcBonusPeriod> processedPeriodList = new ArrayList<>();

		for (BCcBonusPeriod bonusPeriod : aExistingPeriodList) {

			if (currentValidSince == null || currentValidSince.equals(bonusPeriod.getValidSince())) {
				// current period starts at the same time as all the currently processed periods, so we add it to them

				currentPeriodSet.add(bonusPeriod);
				if (currentValidSince == null) {
					currentValidSince = bonusPeriod.getValidSince();
				}
			}
			else {
				// current period starts after all the currently processed periods

				// we need process previous periods, close/merge periods that are no longer part of the current periods
				mergePeriods(currentPeriodSet, currentValidSince, bonusPeriod.getValidSince(), processedPeriodList);
				currentPeriodSet.add(bonusPeriod);
				currentValidSince = bonusPeriod.getValidSince();
			}

		}

		mergePeriods(currentPeriodSet, currentValidSince, null, processedPeriodList);

		return processedPeriodList;
	}

	private void mergePeriods(
			Collection<BCcBonusPeriod> aCurrentPeriodSet,
			Date aValidSince,
			Date aNextPeriodStartDate,
			List<BCcBonusPeriod> aProcessedBonusPeriodList) {

		if (aCurrentPeriodSet.isEmpty()) {
			return;
		}

		/* all periods should have the same start time, so we care only for the valid until */
		Queue<BCcBonusPeriod> bonusPeriodQueue = new PriorityQueue<>(
				aCurrentPeriodSet.size(),
				Comparator.comparing(BCcBonusPeriod::getValidUntil));
		bonusPeriodQueue.addAll(aCurrentPeriodSet);

		Set<BCcBonusPeriod> skippBonusPeriodSet = new HashSet<>();
		Date currentValidSince = aValidSince;

		/* we want to merge overlapping periods. + mark periods as processed if they are no longer relevant for current periods */
		while (!bonusPeriodQueue.isEmpty()) {
			BCcBonusPeriod currentBonusPeriod = bonusPeriodQueue.poll();
			Date currentValidUntil = currentBonusPeriod.getValidUntil();

			if (skippBonusPeriodSet.contains(currentBonusPeriod)) {
				continue;
			}

			if (aNextPeriodStartDate != null && !aNextPeriodStartDate.after(currentValidUntil)) {
				break;
			}
			currentValidSince = BCsCommonUtils.normalizeValidSince(currentValidUntil, 1);

			for (BCcBonusPeriod bonusPeriod : bonusPeriodQueue) {
				if (skippBonusPeriodSet.contains(bonusPeriod)) {
					continue;
				}
				if (bonusPeriod.getValidUntil().compareTo(currentValidUntil) == 0) {
					skippBonusPeriodSet.add(bonusPeriod);
					aCurrentPeriodSet.remove(currentBonusPeriod);
				}
				else {
					bonusPeriod.setValidSince(currentValidSince);
				}
				mergeBonusExclusions(currentBonusPeriod.getBonusExclusionMap(), List.of(bonusPeriod));
			}

			aCurrentPeriodSet.remove(currentBonusPeriod);
			aProcessedBonusPeriodList.add(currentBonusPeriod);
		}

		if (aNextPeriodStartDate != null) {
			if (currentValidSince.compareTo(aNextPeriodStartDate) < 0) {
				Map<BCcBonusEO, BCcBonusExclusion> bonusExclusionMap = new HashMap<>();
				mergeBonusExclusions(bonusExclusionMap, aCurrentPeriodSet);
				aProcessedBonusPeriodList.add(new BCcBonusPeriod(
						currentValidSince,
						BCsCommonUtils.normalizeValidUntil(aNextPeriodStartDate, -1),
						bonusExclusionMap));
			}

			aCurrentPeriodSet.forEach(e -> e.setValidSince(aNextPeriodStartDate));
		}

	}

	/* HPTASK simon.kohout 17.05.2022 13:38 alternative implementation */
//	private List<BCcBonusPeriod> processBonusPeriodList(List<BCcBonusPeriod> aExistingPeriodList) {
//
//		PriorityQueue<BCcBonusPeriod> queue = new PriorityQueue<>(
//				aExistingPeriodList.size(),
//				Comparator.comparing(BCcBonusPeriod::getValidSince).thenComparing(BCcBonusPeriod::getValidUntil));
//		queue.addAll(aExistingPeriodList);
//
//		List<BCcBonusPeriod> finalPeriodList = new ArrayList<>();
//		while (!queue.isEmpty()) {
//			BCcBonusPeriod currentBonusPeriod = queue.poll();
//			Map<BCcBonusEO, BCcBonusExclusion> bonusExclusionMap = currentBonusPeriod.getBonusExclusionMap();
//
//			List<BCcBonusPeriod> newBonusPeriodList = new ArrayList<>();
//
//			while (overlappingPeriodExist(queue, currentBonusPeriod)) {
//				BCcBonusPeriod bonusPeriod = queue.poll();
//				if (bonusPeriod == null) {
//					break;
//				}
//
//				if (bonusPeriod.getValidSince().compareTo(currentBonusPeriod.getValidSince()) < 0) {
//					throw new IllegalStateException();
//				}
//
//				if (bonusPeriod.getValidSince().compareTo(currentBonusPeriod.getValidSince()) == 0) {
//					if (bonusPeriod.getValidUntil().compareTo(currentBonusPeriod.getValidUntil()) < 0) {
//						throw new IllegalStateException();
//					}
//
//					mergeBonusExclusions(bonusExclusionMap, List.of(bonusPeriod));
//
//					if (bonusPeriod.getValidUntil().compareTo(currentBonusPeriod.getValidUntil()) > 0) {
//						bonusPeriod.setValidSince(BCsCommonUtils.normalizeValidSince(currentBonusPeriod.getValidUntil(), 1));
//						newBonusPeriodList.add(bonusPeriod);
//					}
//				}
//				else {
//					Date newValidUntil = BCsCommonUtils.normalizeValidUntil(bonusPeriod.getValidSince(), -1);
//
//					if (bonusPeriod.getValidUntil().compareTo(currentBonusPeriod.getValidUntil()) == 0) {
//						mergeBonusExclusions(bonusPeriod.getBonusExclusionMap(), List.of(currentBonusPeriod));
//
//						newBonusPeriodList.add(bonusPeriod);
//					}
//					else if (bonusPeriod.getValidUntil().compareTo(currentBonusPeriod.getValidUntil()) < 0) {
//						mergeBonusExclusions(bonusPeriod.getBonusExclusionMap(), List.of(currentBonusPeriod));
//						newBonusPeriodList.add(bonusPeriod);
//
//						Map<BCcBonusEO, BCcBonusExclusion> newBonusExclusionMap = new HashMap<>();
//						mergeBonusExclusions(newBonusExclusionMap, List.of(currentBonusPeriod));
//
//						BCcBonusPeriod newBonusPeriod = new BCcBonusPeriod(
//								BCsCommonUtils.normalizeValidSince(bonusPeriod.getValidUntil(), 1),
//								currentBonusPeriod.getValidUntil(),
//								newBonusExclusionMap);
//
//						newBonusPeriodList.add(newBonusPeriod);
//					}
//					else {
//						Map<BCcBonusEO, BCcBonusExclusion> newBonusExclusionMap = new HashMap<>();
//						mergeBonusExclusions(newBonusExclusionMap, List.of(currentBonusPeriod, bonusPeriod));
//
//						BCcBonusPeriod newBonusPeriod = new BCcBonusPeriod(
//								bonusPeriod.getValidSince(),
//								currentBonusPeriod.getValidUntil(),
//								newBonusExclusionMap);
//						newBonusPeriodList.add(newBonusPeriod);
//
//						bonusPeriod.setValidSince(BCsCommonUtils.normalizeValidSince(currentBonusPeriod.getValidUntil(), 1));
//						newBonusPeriodList.add(bonusPeriod);
//					}
//
//					currentBonusPeriod.setValidUntil(newValidUntil);
//				}
//			}
//
//			queue.addAll(newBonusPeriodList);
//			finalPeriodList.add(currentBonusPeriod);
//		}
//		return finalPeriodList;
//	}
//
//	private boolean overlappingPeriodExist(Queue<BCcBonusPeriod> aQueue, BCcBonusPeriod aBonusPeriod) {
//		if (aQueue.isEmpty()) {
//			return false;
//		}
//
//		BCcBonusPeriod bonusPeriod = aQueue.peek();
//		return BCsCommonUtils.resolveIntersection(
//				BCcDateRange.of(bonusPeriod.getValidSince(), bonusPeriod.getValidUntil()),
//				BCcDateRange.of(aBonusPeriod.getValidSince(), aBonusPeriod.getValidUntil())) != null;
//	}

	private void mergeBonusExclusions(
			Map<BCcBonusEO, BCcBonusExclusion> aBonusExclusionMap,
			Collection<BCcBonusPeriod> aBonusPeriodCollection) {

		for (BCcBonusPeriod bonusPeriod : aBonusPeriodCollection) {
			bonusPeriod.getBonusExclusionMap()
					.forEach((bonus, bonusExclusion) -> aBonusExclusionMap.compute(bonus, (key, oldVal) -> {
						if (oldVal == null) {
							return new BCcBonusExclusion(
									new HashSet<>(bonusExclusion.getExcludedExternalCarModelVersionSet()),
									new HashSet<>(bonusExclusion.getExcludedCarUtilizationTypeSet()));
						}
						oldVal.getExcludedExternalCarModelVersionSet().addAll(bonusExclusion.getExcludedExternalCarModelVersionSet());
						oldVal.getExcludedCarUtilizationTypeSet().addAll(bonusExclusion.getExcludedCarUtilizationTypeSet());
						return oldVal;
					}));
		}

	}

	@Override
	public void deleteExternalProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCcDataId aProfitabilityStudyId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);

		if (StringUtils.isEmpty(profitabilityStudyEO.getProfitabilityStudyCode())) {
			return;
		}

		BCiUserBrandMarketContextTO contextTO = createContext(aSessionUser, profitabilityStudyEO.getProtocol());

		BCiPpasStudyIdentificationTO studyIdentificationTO = externalContribProviderTOHelper.fillStudyIdentificationTO(
				new BCcgdPpasStudyIdentificationTO(),
				profitabilityStudyEO);

		BCiPpasStudyDeleteRequestTO deleteRequestTO = externalContribProviderTOHelper.fillStudyDeleteRequestTO(
				new BCcgdPpasStudyDeleteRequestTO(),
				List.of(studyIdentificationTO));

		BCiPpasStudyDeleteResponseTO studyDeleteResponseTO = communicationProvider.deleteStudy(contextTO, deleteRequestTO);
		List<BCiPpasStudyDeleteErrorTO> studyDeleteFailureList = studyDeleteResponseTO.getStudyDeleteFailures();
		if (studyDeleteFailureList != null && !studyDeleteFailureList.isEmpty()) {
			String messages = studyDeleteFailureList.stream().map(e -> e.getCode() + " "
					+ e.getDescription()).collect(Collectors.joining(", "));

			getLogger().error("Deletion of the study [" + profitabilityStudyEO.getProfitabilityStudyCode() + "] failed! [" + messages + "]");
		}
	}

	@Override
	public String getExternalProfitabilityStudyUrl(BCcDataId aProfitabilityStudyId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);

		if (profitabilityStudyEO.getProfitabilityStudyCode() == null) {
			return null;
		}

		BCcProtocolEO protocolEO = profitabilityStudyEO.getProtocol();
		String url = buildExternalUrl(protocolEO, profitabilityStudyEO);
		return url;
	}

	@Override
	public String getExternalProfitabilityStudyCreationUrl(BCcDataId aProtocolId) {
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		String externalProfitabilityStudyCreationUrl = buildExternalUrl(protocolEO, null);
		return externalProfitabilityStudyCreationUrl;
	}

	private String buildExternalUrl(
			BCcProtocolEO aProtocolEO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO) {
		BCiDaoManager daoManager = getDaoManager();
		BCiExternalSystemDAO externalSystemDAO = daoManager.getExternalSystemDAO();

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		BCcExternalSystemConfigurationEO externalSystemConfigurationEO = externalSystemDAO.findExternalSystemConfiguration(
				getExternalSystemId(),
				protocolTypeEO.getMarketMandantId());

		if (externalSystemConfigurationEO == null) {
			throw new BCxDataNotFoundException("There is no configuration for the given external system [" + getExternalSystemId() + "].");
		}

		String contribUrl = BCcExternalContribConfiguration.getContribUrl();
		String mandantCode = externalSystemConfigurationEO.getExternalMandantCode();
		String customerCode = aProtocolEO.getCustomer().getCustomerCode();
		String protocolCode = aProtocolEO.getProtocolCode();

		String mandantName = protocolTypeEO.getMandant().getMandantName();
		String externalMandantSubsidiaryCode = externalSystemConfigurationEO.getExternalMandantSubsidiaryCode();
		if (StringUtils.isNotEmpty(externalMandantSubsidiaryCode)) {
			contribUrl = String.format(contribUrl, externalMandantSubsidiaryCode);
		}
		else {
			contribUrl = String.format(contribUrl, StringUtils.lowerCase(mandantName));
		}

		String resultUrl = StringUtils.join(contribUrl, "?IdMarque=", mandantCode, "&IdCompte=", customerCode, "&IdOpportunity=", protocolCode);

		if (aProfitabilityStudyEO != null) {
			resultUrl = StringUtils.join(resultUrl, "&IdER=", aProfitabilityStudyEO.getProfitabilityStudyCode());
		}
		return resultUrl;
	}

	@Override
	public void downloadProfitabilityStudyDealSheet(BCiSessionUser aSessionUser, BCcDataId aProfitabilityStudyId) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);

		if (StringUtils.isEmpty(profitabilityStudyEO.getProfitabilityStudyCode())) {
			return;
		}

		BCcProtocolEO protocolEO = profitabilityStudyEO.getProtocol();
		BCiUserBrandMarketContextTO contextTO = createContext(aSessionUser, protocolEO);

		BCiPpasStudyIdentificationTO studyIdentificationTO = externalContribProviderTOHelper.fillStudyIdentificationTO(
				new BCcgdPpasStudyIdentificationTO(),
				profitabilityStudyEO);

		BCigdPpasGetProfitabilityStudyDealSheetDataRequestTO getProfitabilityStudyDealSheetDataRequestTO = externalContribProviderTOHelper.fillGetProfitabilityStudyDealSheetDataRequestTO(
				new BCcgdPpasGetProfitabilityStudyDealSheetDataRequestTO(),
				List.of(studyIdentificationTO));

		BCiPpasGetProfitabilityStudyDealSheetDataResponseTO profitabilityStudyDealSheetDataResponseTO = communicationProvider.getProfitabilityStudyDealSheetData(
				contextTO,
				getProfitabilityStudyDealSheetDataRequestTO);

		for (BCiPpasGetProfitabilityStudyDealSheetDataErrorTO studyDealSheetDataFailureTO : profitabilityStudyDealSheetDataResponseTO.getStudyDealSheetDataFailures()) {
			BCiPpasStudyIdentificationTO studyIdentification = studyDealSheetDataFailureTO.getStudyIdentification();
			getLogger().error(
					"Dealsheet download error [" + studyIdentification.getProtocolId() + "/" + studyIdentification.getProtocolId() + "]."
							+ " Error code [" + studyDealSheetDataFailureTO.getCode() + "] description [" + studyDealSheetDataFailureTO.getDescription()
							+ "]!");
		}

		BCiPpasProfitabilityStudyDealSheetDataTO profitabilityStudyDealSheetDataTO = profitabilityStudyDealSheetDataResponseTO.getStudyDealSheetDataSuccesses().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getStudyIdentification().getProtocolId(), protocolEO.getProtocolCode()))
				.findFirst()
				.orElse(null);

		if (profitabilityStudyDealSheetDataTO == null) {
			throw new IllegalStateException("Unexpected exception during communication with Contrib. No deal sheet data returned");
		}

		BCiWsStreamingData dealSheetDataContent = profitabilityStudyDealSheetDataTO.getDealSheetDataContent();
		byte[] data;
		try {
			InputStream dealSheetInputStream = dealSheetDataContent.getStreamingDataInputSupplier().get();
			data = IOUtils.toByteArray(dealSheetInputStream);
		}
		catch (IOException aE) {
			throw new IllegalStateException("Unexpected exception during communication with Contrib. Failed to read the streamed document");
		}
		finally {
			dealSheetDataContent.releaseStreamingData();
		}

		String fileName;
		if (StringUtils.isNotEmpty(profitabilityStudyEO.getProfitabilityStudyCode())) {
			fileName = profitabilityStudyEO.getProfitabilityStudyCode();
		}
		else if (StringUtils.isNotEmpty(profitabilityStudyDealSheetDataTO.getStudyIdentification().getStudyId())) {
			fileName = profitabilityStudyDealSheetDataTO.getStudyIdentification().getStudyId();
		}
		else {
			fileName = protocolEO.getProtocolCode();
		}

		BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
		documentOTO.setDocumentData(data);
		documentOTO.setDocumentExtension("xlsx");
		documentOTO.setDocumentName(fileName);

		final BCiDocumentITO documentForInsert = BCsFileUtils.createDocumentForInsert(documentOTO);
		BCcDocumentEO documentEO = BCsResourceUtils.insertDocument(daoManager, documentForInsert, false);

		profitabilityStudyEO.setDealSheetDocument(documentEO);
	}

	@Override
	public BCnMandant resolveExternalMandant(BCnMandant aMandant) {
		if (BCnMandant.DS.equals(aMandant)) {
			return BCnMandant.CITROEN;
		}

		return aMandant;
	}

	private BCiUserBrandMarketContextTO createContext(BCiSessionUser aSessionUser, BCiMarketMandantDependentEO aMarketMandantDependentEO) {

		BCigdUserBrandMarketContextTO contextTO = externalContribProviderTOHelper.fillUserBrandMarketContextTO(
				new BCcgdUserBrandMarketContextTO(),
				aMarketMandantDependentEO.getMarketMandant(),
				aSessionUser.getUserIdent());

		return contextTO;
	}

	private BCnStellantisBrand resolveBrandSystem(BCnMandant aMandant) {

		if (BCnMandant.PEUGEOT.equals(aMandant)) {
			return BCnStellantisBrand.PEUGEOT;
		}
		if (BCnMandant.CITROEN.equals(aMandant) || BCnMandant.DS.equals(aMandant)) {
			return BCnStellantisBrand.CITROEN;
		}
		if (BCnMandant.OPEL.equals(aMandant) || BCnMandant.VAUXHALL.equals(aMandant)) {
			return BCnStellantisBrand.OPEL_VAUXHALL;
		}

		return null;
	}

	@Override
	public BCiProtocolCarModelVersionDetailsResult resolveProtocolCarModelVersionDetails(
			BCcDataId aProfitabilityStudyId,
			List<String> aCarModelVersionCodeList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);
		BCcProtocolEO protocolEO = profitabilityStudyEO.getProtocol();
		BCcProtocolRequestEO protocolRequestEO = profitabilityStudyEO.getProtocolRequest();

		List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> protocolCarModelDetailDataList = new ArrayList<>();
		List<String> missingCarModelVersionCodeList = new ArrayList<>();

		Map<BCcProtocolRequestCarModelEO, List<BCcCarModelVersionEO>> protocolRequestCarModelMap = new HashMap<>();
		Map<BCcProtocolCarModelEO, List<BCcCarModelVersionEO>> protocolCarModelMap = new HashMap<>();
		Map<BCcCarModelEO, List<BCcCarModelVersionEO>> carModelMap = new HashMap<>();

		for (String lcdv16Code : aCarModelVersionCodeList) {

			BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.findExternalCarModelVersion(
					protocolEO.getMarketMandantId(),
					lcdv16Code);

			if (externalCarModelVersionEO == null) {
				missingCarModelVersionCodeList.add(lcdv16Code);
				continue;
			}

			boolean protocolCarModelFound = false;
			BCcProtocolBaseConditionEO protocolBaseConditionEO;
			if (protocolRequestEO == null) {
				protocolBaseConditionEO = protocolEO.getProtocolBaseCondition();
				List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
						protocolEO.getProtocolId(),
						null,
						null,
						null,
						null,
						null,
						null,
						lcdv16Code,
						null,
						false);

				if (!protocolCarModelList.isEmpty()) {
					protocolCarModelFound = true;
					for (BCcProtocolCarModelEO protocolCarModelEO : protocolCarModelList) {
						List<BCcCarModelVersionEO> carModelVersionList = protocolCarModelMap.computeIfAbsent(
								protocolCarModelEO,
								pcm -> new ArrayList<>());

						BCcCarModelVersionEO carModelVersionEO = carModelDAO.findCarModelVersion(
								protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel().getCarModelId(),
								externalCarModelVersionEO.getExternalCarModelVersionId());
						carModelVersionList.add(carModelVersionEO);
					}
				}
			}
			else {
				protocolBaseConditionEO = protocolRequestEO.getProtocolBaseCondition();
				List<BCcProtocolRequestCarModelEO> protocolRequestCarModelList = protocolDAO.getProtocolRequestCarModelList(
						protocolRequestEO.getProtocolRequestId(),
						null,
						lcdv16Code);

				if (!protocolRequestCarModelList.isEmpty()) {
					protocolCarModelFound = true;
					for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : protocolRequestCarModelList) {
						List<BCcCarModelVersionEO> carModelVersionList = protocolRequestCarModelMap.computeIfAbsent(
								protocolRequestCarModelEO,
								pcm -> new ArrayList<>());
						BCcCarModelVersionEO carModelVersionEO = carModelDAO.findCarModelVersion(
								protocolRequestCarModelEO.getProtocolBaseConditionCarModel().getCarModel().getCarModelId(),
								externalCarModelVersionEO.getExternalCarModelVersionId());
						carModelVersionList.add(carModelVersionEO);
					}
				}
			}

			if (!protocolCarModelFound) {

				List<BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelList = protocolDAO.getProtocolBaseConditionCarModelList(
						null,
						null, List.of(protocolBaseConditionEO.getProtocolBaseConditionId()),
						null,
						null,
						List.of(protocolEO.getProtocolId()),
						null,
						null,
						null,
						null,
						lcdv16Code,
						null,
						null,
						null,
						false, null);

				if (!protocolBaseConditionCarModelList.isEmpty()) {
					for (BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO : protocolBaseConditionCarModelList) {
						BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();
						List<BCcCarModelVersionEO> carModelVersionList = carModelMap.computeIfAbsent(
								carModelEO,
								pcm -> new ArrayList<>());
						BCcCarModelVersionEO carModelVersionEO = carModelDAO.findCarModelVersion(
								carModelEO.getCarModelId(),
								externalCarModelVersionEO.getExternalCarModelVersionId());
						carModelVersionList.add(carModelVersionEO);
					}
				}
				else {
					missingCarModelVersionCodeList.add(lcdv16Code);
				}

			}
		}

		Map<BCcExternalCarModelVersionEO, List<BCiProtocolBonusData>> bonusDataMap;
		if (protocolRequestEO == null) {

			bonusDataMap = resolveProtocolBonusDataMap(
					protocolEO,
					protocolCarModelMap,
					carModelMap.values().stream().flatMap(Collection::stream).collect(Collectors.toList()));

			protocolCarModelMap.forEach((protocolCarModelEO, carModelVersionList) -> {

				BCiPpasStudyCommonProtocolCarModelDetailDataTO protocolCarModelDetailDataTO = resolveStudyInitiationProtocolCarModelDataTO(
						protocolCarModelEO,
						bonusDataMap,
						null,
						carModelVersionList);
				protocolCarModelDetailDataList.add(protocolCarModelDetailDataTO);
			});
		}
		else {

			bonusDataMap = resolveProtocolRequestBonusDataMap(
					protocolRequestEO,
					protocolRequestCarModelMap,
					carModelMap.values().stream().flatMap(Collection::stream).collect(Collectors.toList()));

			protocolRequestCarModelMap.forEach((protocolRequestCarModelEO, carModelVersionList) -> {

				BCiPpasStudyCommonProtocolCarModelDetailDataTO protocolCarModelDetailDataTO = resolveStudyInitiationProtocolCarModelDataTO(
						protocolRequestCarModelEO,
						bonusDataMap,
						null,
						carModelVersionList);
				protocolCarModelDetailDataList.add(protocolCarModelDetailDataTO);
			});
		}

		carModelMap.forEach((carModelEO, carModelVersionList) -> {

			BCiPpasStudyCommonProtocolCarModelDetailDataTO protocolCarModelDetailDataTO = resolveStudyInitiationProtocolCarModelDataTO(
					carModelEO,
					protocolEO.getMarket().getCurrency(),
					bonusDataMap,
					carModelVersionList);
			protocolCarModelDetailDataList.add(protocolCarModelDetailDataTO);
		});

		return new BCcProtocolCarModelVersionDetailsResult(
				protocolCarModelDetailDataList,
				missingCarModelVersionCodeList);
	}

	private enum BCnContribProfitabilityStudyState {
		IGNORED("EN"),
		IN_PROCESS("EI"),
		APPLIED("EV");

		private final String externalCode;

		BCnContribProfitabilityStudyState(String aExternalCode) {
			externalCode = aExternalCode;
		}

		/**
		 * @return external code
		 */
		public String getExternalCode() {
			return externalCode;
		}
	}

	private static final class BCcExternalProfitabilityStudyCreationResult
			implements BCiExternalProfitabilityStudyCreationResult {

		private final boolean isSuccess;

		private final BCcDataId profitabilityStudyId;

		private final String profitabilityStudyCode;

		private final List<BCiExternalProfitabilityStudyCreationError> errorList;

		BCcExternalProfitabilityStudyCreationResult(
				boolean aIsSuccess,
				BCcDataId aProfitabilityStudyId,
				String aProfitabilityStudyCode,
				List<BCiExternalProfitabilityStudyCreationError> aErrorList) {
			isSuccess = aIsSuccess;
			profitabilityStudyId = aProfitabilityStudyId;
			profitabilityStudyCode = aProfitabilityStudyCode;
			errorList = aErrorList;
		}

		@Override
		public boolean isSuccess() {
			return isSuccess;
		}

		@Override
		public BCcDataId getProfitabilityStudyId() {
			return profitabilityStudyId;
		}

		@Override
		public String getProfitabilityStudyCode() {
			return profitabilityStudyCode;
		}

		@Override
		public List<BCiExternalProfitabilityStudyCreationError> getErrorList() {
			return errorList;
		}
	}

	private static final class BCcExternalProfitabilityStudyCreationError implements BCiExternalProfitabilityStudyCreationError {

		private final BCnProfitabilityCreationErrorType errorType;

		private String errorDetail;

		private String externalErrorMessage;

		private BCcExternalProfitabilityStudyCreationError(
				BCnProfitabilityCreationErrorType aErrorType) {
			errorType = aErrorType;

		}

		@Override
		public BCnProfitabilityCreationErrorType getErrorType() {
			return errorType;
		}

		@Override
		public String getErrorDetail() {
			return errorDetail;
		}

		public void appendErrorDetail(String aErrorDetail) {
			if (this.errorDetail == null) {
				this.errorDetail = aErrorDetail;
			}
			else {
				errorDetail += "<br>" + aErrorDetail;
			}
		}

		@Override
		public String getExternalErrorMessage() {
			return externalErrorMessage;
		}

		public void appendExternalErrorMessage(String aExternalErrorMessage) {
			if (this.externalErrorMessage == null) {
				this.externalErrorMessage = aExternalErrorMessage;
			}
			else {
				externalErrorMessage += "<br>" + aExternalErrorMessage;
			}
		}

	}

	private static final class BCcBonusValue {

		private BigDecimal bonusValueRate;

		private BigDecimal bonusValueAmount;

		private BCnBonusType bonusType;

		private BCnBonusPerimeter bonusPerimeter;

		BCcBonusValue(
				BigDecimal aBonusValueRate,
				BigDecimal aBonusValueAmount,
				BCnBonusType aBonusType,
				BCnBonusPerimeter aBonusPerimeter) {
			bonusValueRate = aBonusValueRate;
			bonusValueAmount = aBonusValueAmount;
			bonusType = aBonusType;
			bonusPerimeter = aBonusPerimeter;
		}

		public BigDecimal getBonusValueRate() {
			return bonusValueRate;
		}

		public void setBonusValueRate(BigDecimal aBonusValueRate) {
			bonusValueRate = aBonusValueRate;
		}

		public BigDecimal getBonusValueAmount() {
			return bonusValueAmount;
		}

		public void setBonusValueAmount(BigDecimal aBonusValueAmount) {
			bonusValueAmount = aBonusValueAmount;
		}

		public BCnBonusType getBonusType() {
			return bonusType;
		}

		public void setBonusType(BCnBonusType aBonusType) {
			bonusType = aBonusType;
		}

		public BCnBonusPerimeter getBonusPerimeter() {
			return bonusPerimeter;
		}

		public void setBonusType(BCnBonusPerimeter aBonusPerimeter) {
			bonusPerimeter = aBonusPerimeter;
		}
	}

	private static final class BCcBonusPeriod {

		private Date validSince;

		private Date validUntil;

		private Map<BCcBonusEO, BCcBonusExclusion> bonusExclusionMap;

		BCcBonusPeriod(BCcDateRange aDateRange, Map<BCcBonusEO, BCcBonusExclusion> aBonusExclusionMap) {
			validSince = aDateRange.getStartDate();
			validUntil = aDateRange.getEndDate();
			bonusExclusionMap = aBonusExclusionMap;
		}

		BCcBonusPeriod(
				Date aValidSince,
				Date aValidUntil,
				Map<BCcBonusEO, BCcBonusExclusion> aBonusExclusionMap) {
			validSince = aValidSince;
			validUntil = aValidUntil;
			bonusExclusionMap = aBonusExclusionMap;
		}

		public Date getValidSince() {
			return validSince;
		}

		public void setValidSince(Date aValidSince) {
			validSince = aValidSince;
		}

		public Date getValidUntil() {
			return validUntil;
		}

		public void setValidUntil(Date aValidUntil) {
			validUntil = aValidUntil;
		}

		public Map<BCcBonusEO, BCcBonusExclusion> getBonusExclusionMap() {
			return bonusExclusionMap;
		}

		public void setBonusExclusionMap(Map<BCcBonusEO, BCcBonusExclusion> aBonusExclusionMap) {
			bonusExclusionMap = aBonusExclusionMap;
		}
	}

	private static final class BCcBonusExclusion {

		private Set<BCcExternalCarModelVersionEO> excludedExternalCarModelVersionSet;

		private Set<BCnCarUtilizationType> excludedCarUtilizationTypeSet;

		BCcBonusExclusion(
				Set<BCcExternalCarModelVersionEO> aExcludedExternalCarModelVersionSet,
				Set<BCnCarUtilizationType> aExcludedCarUtilizationTypeSet) {
			excludedExternalCarModelVersionSet = aExcludedExternalCarModelVersionSet;
			excludedCarUtilizationTypeSet = aExcludedCarUtilizationTypeSet;
		}

		public Set<BCcExternalCarModelVersionEO> getExcludedExternalCarModelVersionSet() {
			return excludedExternalCarModelVersionSet;
		}

		public void setExcludedExternalCarModelVersionSet(Set<BCcExternalCarModelVersionEO> aExcludedExternalCarModelVersionSet) {
			excludedExternalCarModelVersionSet = aExcludedExternalCarModelVersionSet;
		}

		public Set<BCnCarUtilizationType> getExcludedCarUtilizationTypeSet() {
			return excludedCarUtilizationTypeSet;
		}

		public void setExcludedCarUtilizationTypeSet(Set<BCnCarUtilizationType> aExcludedCarUtilizationTypeSet) {
			excludedCarUtilizationTypeSet = aExcludedCarUtilizationTypeSet;
		}
	}

	private static final class BCcExternalCarModelVersionPeriod {

		private final BCcExternalCarModelVersionEO externalCarModelVersionEO;

		private final Date validSince;

		private final Date validUntil;

		BCcExternalCarModelVersionPeriod(
				BCcExternalCarModelVersionEO aExternalCarModelVersionEO,
				Date aValidSince,
				Date aValidUntil) {
			externalCarModelVersionEO = aExternalCarModelVersionEO;
			validSince = aValidSince;
			validUntil = aValidUntil;
		}

		public BCcExternalCarModelVersionEO getExternalCarModelVersion() {
			return externalCarModelVersionEO;
		}

		public Date getValidSince() {
			return validSince;
		}

		public Date getValidUntil() {
			return validUntil;
		}
	}

	private static final class BCcProtocolCarModelVersionDetailsResult implements BCiProtocolCarModelVersionDetailsResult {

		private final List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> successList;

		private final List<String> errorList;

		private BCcProtocolCarModelVersionDetailsResult(
				List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> aSuccessList,
				List<String> aErrorList) {
			successList = aSuccessList;
			errorList = aErrorList;
		}

		@Override
		public List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> getSuccessList() {
			return successList;
		}

		@Override
		public List<String> getErrorList() {
			return errorList;
		}
	}

}
