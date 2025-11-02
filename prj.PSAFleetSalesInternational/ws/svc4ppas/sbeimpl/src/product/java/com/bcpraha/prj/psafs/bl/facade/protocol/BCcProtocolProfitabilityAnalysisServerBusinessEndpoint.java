package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.async.BCiCommonAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.lib.customer.psa.ws.common.BCcPercentOrMoneyAmountData;
import com.bcpraha.lib.customer.psa.ws.common.BCcgdLcdv16ErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelEquipmentIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelOptionalEquipmentDiscount;
import com.bcpraha.lib.customer.psa.ws.pms.BCnCarModelDiscountType;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasProfitabilityServerBusinessEndpoint;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyVariedPriceTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasGetCarModelVersionDetailsResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasStudySubmissionErrorTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCcgdPpasStudySubmissionResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasGetCarModelVersionDetailsRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasGetCarModelVersionDetailsResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudyRentabilityTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionBuybackDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionCarModelDiscountVersionDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionCarModelMiscellaneousDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionErrorTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionProtocolCarModelDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCiPpasStudySubmissionResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.study.BCigdPpasStudySubmissionErrorTO;
import com.bcpraha.lib.ws.to.common.BCcMoneyAmount;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelOptionData;
import com.bcpraha.prj.psafs.bl.common.protocol.BCiProtocolRequestCarModelVersionData;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.extsys.contrib.BCiExternalContribProvider;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcBcDefServerBusinessEndpoint;
import com.bcpraha.prj.psafs.cml.contrib.BCiContribTOResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageParameterEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolProfitabilityAnalysisServerBusinessEndpoint}
 * </p>
 * <p>
 * Description: Protocol Solicitation Facade Wrapper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 09.12.2021 8:55
 */
@Service
@Validated
public class BCcProtocolProfitabilityAnalysisServerBusinessEndpoint extends BCcBcDefServerBusinessEndpoint implements
		BCiPpasProfitabilityServerBusinessEndpoint {

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiContribTOResolver contribTOResolver;

	@Autowired
	private BCcProtocolProfitabilityAnalysisTOHelper protocolProfitabilityAnalysisTOHelper;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	@Override
	@Valid
	@ValidTO
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROFITABILITY_STUDY)
	public BCiPpasGetCarModelVersionDetailsResponseTO getCarModelVersionDetails(
			BCiUserBrandMarketContextTO aBfwContext,
			BCiPpasGetCarModelVersionDetailsRequestTO aRequest) {

		Pair<BCcDataId, BCnMandant> marketMandantPair = resolveMarketMandantPair(aBfwContext);

		BCiPpasGetCarModelVersionDetailsResponseTO responseTO;
		try {
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> errorCodeMap = new HashMap<>();
			BCcProfitabilityStudyEO profitabilityStudyEO = resolveProfitabilityStudy(
					marketMandantPair.getKey(),
					aRequest.getStudyIdentification(),
					errorCodeMap,
					LockMode.NONE);

			BCiContribTOResolver.BCiProtocolCarModelVersionDetailsResult result = contribTOResolver.resolveProtocolCarModelVersionDetails(
					profitabilityStudyEO.getProfitabilityStudyId(),
					aRequest.getLcdv16Codes());

			responseTO = protocolProfitabilityAnalysisTOHelper.fillPpasGetCarModelVersionDetailsResponseTO(
					new BCcgdPpasGetCarModelVersionDetailsResponseTO(),
					aRequest.getStudyIdentification(),
					result.getSuccessList(),
					result.getErrorList().stream()
							.map(e -> protocolProfitabilityAnalysisTOHelper.fillLcdv16ErrorTO(
									new BCcgdLcdv16ErrorTO(),
									e,
									BCnPpasStudySubmissionErrorType.ADDITIONAL_LCDV_VERSIONS.value(),
									"The requested LCDV-Version is not available for this protocol."))
							.collect(Collectors.toList()));
		}
		catch (BCxStudySubmissionException e) {

			BCnPpasStudySubmissionErrorType errorType = e.getErrorCodeMap().keySet().stream().findFirst().orElseThrow();

			responseTO = protocolProfitabilityAnalysisTOHelper.fillPpasGetCarModelVersionDetailsResponseTO(
					new BCcgdPpasGetCarModelVersionDetailsResponseTO(),
					aRequest.getStudyIdentification(),
					List.of(),
					aRequest.getLcdv16Codes().stream()
							.map(lcdv -> protocolProfitabilityAnalysisTOHelper.fillLcdv16ErrorTO(
									new BCcgdLcdv16ErrorTO(),
									lcdv,
									errorType.value(),
									errorType.getDefaultMessage()))
							.collect(Collectors.toList()));
		}
		catch (Throwable ex) {
			getLog().error("Processing LCDV codes failed!", ex);

			responseTO = protocolProfitabilityAnalysisTOHelper.fillPpasGetCarModelVersionDetailsResponseTO(
					new BCcgdPpasGetCarModelVersionDetailsResponseTO(),
					aRequest.getStudyIdentification(),
					List.of(),
					aRequest.getLcdv16Codes().stream()
							.map(lcdv -> protocolProfitabilityAnalysisTOHelper.fillLcdv16ErrorTO(
									new BCcgdLcdv16ErrorTO(),
									lcdv,
									BCnPpasStudySubmissionErrorType.TECHNICAL_ERROR.value(),
									BCnPpasStudySubmissionErrorType.TECHNICAL_ERROR.getDefaultMessage()))
							.collect(Collectors.toList()));
		}

		return responseTO;
	}

	@Override
	@Valid
	@ValidTO
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.MODIFY_PROFITABILITY_STUDY)
	public BCiPpasStudySubmissionResponseTO submitProfitabilityStudy(
			BCiUserBrandMarketContextTO aBfwContext,
			BCiPpasStudySubmissionRequestTO aRequest) {

		BCiSessionUser sessionUser = getSessionUser();

		// TODO psa.ws validate somehow the user from the aBfwContext

		Pair<BCcDataId, BCnMandant> marketMandantPair = resolveMarketMandantPair(aBfwContext);

		List<BCcProfitabilityStudyStatusUpdateData> profitabilityStudyStatusUpdateDataList = new ArrayList<>();

		List<BCiPpasStudyIdentificationTO> protocolStudySubmissionSuccessList = new ArrayList<>();
		List<BCiPpasStudySubmissionErrorTO> protocolStudySubmissionErrorList = new ArrayList<>();
		for (BCiPpasStudySubmissionDataTO studySubmissionDataTO : aRequest.getStudySubmissionList()) {

			try {

				BCcDataId profitabilityStudyId = transactionalConcurrencyMediator.execute(
						() -> processStudySubmissionData(
								studySubmissionDataTO,
								marketMandantPair == null ? null : marketMandantPair.getKey()),
						BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
						"Processing study submission datafor a single study");

				profitabilityStudyStatusUpdateDataList.add(new BCcProfitabilityStudyStatusUpdateData(
						profitabilityStudyId,
						studySubmissionDataTO.getStudyIdentification() == null ? null : studySubmissionDataTO.getStudyIdentification().getStudyId(),
						studySubmissionDataTO.getStudyIdentification() == null ? null : studySubmissionDataTO.getStudyIdentification().getProtocolId(),
						Map.of()));

				protocolStudySubmissionSuccessList.add(studySubmissionDataTO.getStudyIdentification());
			}
			catch (BCxStudySubmissionException e) {

				profitabilityStudyStatusUpdateDataList.add(new BCcProfitabilityStudyStatusUpdateData(
						e.getProfitabilityStudyId(),
						studySubmissionDataTO.getStudyIdentification() == null ? null : studySubmissionDataTO.getStudyIdentification().getStudyId(),
						studySubmissionDataTO.getStudyIdentification() == null ? null : studySubmissionDataTO.getStudyIdentification().getProtocolId(),
						e.getErrorCodeMap()));

				protocolStudySubmissionErrorList.add(resolveStudyErrorTO(
						studySubmissionDataTO.getStudyIdentification(),
						e.getErrorCodeMap().keySet().stream().findFirst().orElseThrow()));
			}
			catch (DataIntegrityViolationException e) {
				String message = ExceptionUtils.getRootCauseMessage(e);
				Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> errorCodeMap = Map.of(
						BCnPpasStudySubmissionErrorType.INCONSISTENT_DATA,
						Set.of(new BCcProfitabilityErrorMessage(
								message,
								BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_INCONSISTENTDATA,
								List.of(message))));
				profitabilityStudyStatusUpdateDataList.add(new BCcProfitabilityStudyStatusUpdateData(
						null,
						studySubmissionDataTO.getStudyIdentification() == null ? null : studySubmissionDataTO.getStudyIdentification().getStudyId(),
						studySubmissionDataTO.getStudyIdentification() == null ? null : studySubmissionDataTO.getStudyIdentification().getProtocolId(),
						errorCodeMap));
				protocolStudySubmissionErrorList.add(resolveStudyErrorTO(
						studySubmissionDataTO.getStudyIdentification(),
						BCnPpasStudySubmissionErrorType.INCONSISTENT_DATA));
			}
			catch (Throwable ex) {
				getLog().error("Processing of the study submission failed!", ex);

				Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> errorCodeMap = Map.of(
						BCnPpasStudySubmissionErrorType.TECHNICAL_ERROR,
						Set.of(new BCcProfitabilityErrorMessage(
								ex.getMessage(),
								BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_TECHNICALERROR,
								null)));
				profitabilityStudyStatusUpdateDataList.add(new BCcProfitabilityStudyStatusUpdateData(
						null,
						studySubmissionDataTO.getStudyIdentification() == null ? null : studySubmissionDataTO.getStudyIdentification().getStudyId(),
						studySubmissionDataTO.getStudyIdentification() == null ? null : studySubmissionDataTO.getStudyIdentification().getProtocolId(),
						errorCodeMap));

				protocolStudySubmissionErrorList.add(resolveStudyErrorTO(
						studySubmissionDataTO.getStudyIdentification(),
						BCnPpasStudySubmissionErrorType.TECHNICAL_ERROR));
			}
		}

		scheduleProfitabilityStudyListStatusUpdate(
				sessionUser,
				marketMandantPair,
				profitabilityStudyStatusUpdateDataList);

		BCiPpasStudySubmissionResponseTO studySubmissionResponseTO = protocolProfitabilityAnalysisTOHelper.fillPpasStudySubmissionResponseTO(
				new BCcgdPpasStudySubmissionResponseTO(),
				protocolStudySubmissionSuccessList,
				protocolStudySubmissionErrorList);

		return studySubmissionResponseTO;
	}

	private Pair<BCcDataId, BCnMandant> resolveMarketMandantPair(BCiUserBrandMarketContextTO aBfwContext) {
		Pair<BCcDataId, BCnMandant> marketMandantPair = transactionalConcurrencyMediator.execute(
				() -> {

					BCcMarketMandantEO marketMandantEO = resolveMarketMandant(
							aBfwContext.getMarketCode(),
							aBfwContext.getBrand());
					if (marketMandantEO == null) {
						return null;
					}
					return Pair.of(marketMandantEO.getMarketMandantId(), marketMandantEO.getMandant().getMandant());
				},
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Market mandant context loading");

		return marketMandantPair;
	}

	private BCcDataId processStudySubmissionData(
			BCiPpasStudySubmissionDataTO aStudySubmissionDataTO,
			BCcDataId aMarketMandantId) throws BCxStudySubmissionException {

		BCiSessionUser sessionUser = getSessionUser();

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> errorCodeMap = new HashMap<>();

		BCiPpasStudyIdentificationTO studyIdentificationTO = aStudySubmissionDataTO.getStudyIdentification();

		BCcProfitabilityStudyEO profitabilityStudyEO = resolveProfitabilityStudy(
				aMarketMandantId,
				studyIdentificationTO,
				errorCodeMap,
				LockMode.PESSIMISTIC_WRITE);

		BCiPpasStudyRentabilityTO protocolDealRentabilityTO = aStudySubmissionDataTO.getProtocolDealRentability();
		BCcPercentOrMoneyAmountData protocolDealBuybackProvision = aStudySubmissionDataTO.getProtocolDealBuybackProvision();

		BCcProtocolEO protocolEO = profitabilityStudyEO.getProtocol();
		BCcProtocolRequestEO protocolRequestEO = profitabilityStudyEO.getProtocolRequest();

		deleteProfitabilityStudyMessages(profitabilityStudyEO);

		if (isProtocolLevelDataSufficient(aStudySubmissionDataTO)) {
			BCcMoneyAmount estimatedRbcvAmount = protocolDealRentabilityTO.getEstimatedRbcvAmount();
			BCcMoneyAmount targetedRbcvAmount = protocolDealRentabilityTO.getTargetedRbcvAmount();
			BCcCurrencyEO currencyEO;
			if (estimatedRbcvAmount.getIso3CurrencyCode() != null) {
				currencyEO = systemDAO.findCurrencyByIso3Code(estimatedRbcvAmount.getIso3CurrencyCode().value());
			}
			else if (targetedRbcvAmount.getIso3CurrencyCode() != null) {
				currencyEO = systemDAO.findCurrencyByIso3Code(targetedRbcvAmount.getIso3CurrencyCode().value());
			}
			else {
				currencyEO = systemDAO.findCurrencyByIso3Code(BCsCommonDaoConsts.DEFAULT_FINANCIAL_APPROVAL_CURRENCY_ISO3_CODE);
			}

			if (currencyEO == null) {
				currencyEO = profitabilityStudyEO.getProtocol().getMarket().getCurrency();
			}

			profitabilityStudyEO.setProfitabilityStudyCode(studyIdentificationTO.getStudyId());
			profitabilityStudyEO.setState(BCnProfitabilityStudyState.VALIDATED);
			profitabilityStudyEO.setCurrency(currencyEO);

			Date validSince = protocolRequestEO != null ? protocolRequestEO.getValidSince() : BCsDateTimeUtils.createCurrentDate();
			Date validUntil = protocolRequestEO != null ? protocolRequestEO.getEffectiveProtocolValidUntil() : protocolEO.getValidUntil();

			profitabilityStudyEO.setValidSince(normalizeValidSince(validSince));
			profitabilityStudyEO.setValidUntil(normalizeValidUntil(validUntil));
			profitabilityStudyEO.setAnnualPotentialCarCount(aStudySubmissionDataTO.getProtocolEstimatedPotentialAnnualCarVolume());

			profitabilityStudyEO.setEstimatedRbcvPercentage(protocolDealRentabilityTO.getEstimatedRbcvPercent());
			profitabilityStudyEO.setEstimatedRbcvPerCarAmount(estimatedRbcvAmount.getValue());
			profitabilityStudyEO.setTargetedRbcvAmount(targetedRbcvAmount.getValue());
			/* HPTASK simon.kohout 05.02.2022 0:07 set financing type */
			if (protocolDealBuybackProvision == null) {
				profitabilityStudyEO.setBuybackProvisionPercentage(null);
				profitabilityStudyEO.setBuybackProvisionAmount(null);
			}
			else {
				profitabilityStudyEO.setBuybackProvisionPercentage(protocolDealBuybackProvision.getPercent());
				profitabilityStudyEO.setBuybackProvisionAmount(resolveAmountValue(protocolDealBuybackProvision.getMoneyAmount()));
			}

			profitabilityStudyEO.setExchangeRate(null);
			profitabilityStudyEO.setExpiredAt(null);

			BCcUserEO userEO = systemDAO.getUser(sessionUser.getUserId(), LockMode.NONE);
			profitabilityStudyEO.setChangedBy(userEO);
			profitabilityStudyEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());
		}
		else {
			appendError(
					errorCodeMap,
					BCnPpasStudySubmissionErrorType.INSUFFICIENT_PROTOCOL_MANDATORY_DATA,
					"Insufficient protocol level mandatory data",
					null,
					BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_INSUFFICIENTPROTOCOLMANDA,
					List.of());
		}

		List<BCcProfitabilityStudyCarModelEO> profitabilityStudyCarModelList = new ArrayList<>(profitabilityStudyEO.getProfitabilityStudyCarModelCollection());
		profitabilityStudyCarModelList.forEach(protocolDAO::deleteProfitabilityStudyCarModel);
		protocolDAO.flush();

		if (protocolRequestEO == null) {
			updateProtocolCarModels(
					profitabilityStudyEO,
					protocolEO,
					aStudySubmissionDataTO.getStudySubmissionCarModelDiscountDataList(),
					errorCodeMap);
		}
		else {
			updateProtocolRequestCarModels(
					profitabilityStudyEO,
					protocolRequestEO,
					aStudySubmissionDataTO.getStudySubmissionCarModelDiscountDataList(),
					errorCodeMap);
		}

		if (!errorCodeMap.isEmpty()) {
			throw new BCxStudySubmissionException(errorCodeMap, profitabilityStudyEO.getProfitabilityStudyId());
		}

		return profitabilityStudyEO.getProfitabilityStudyId();
	}

	private boolean isProtocolLevelDataSufficient(BCiPpasStudySubmissionDataTO aStudySubmissionDataTO) {
		return aStudySubmissionDataTO.getProtocolEstimatedPotentialAnnualCarVolume() != null
				&& aStudySubmissionDataTO.getProtocolDealRentability() != null
				&& aStudySubmissionDataTO.getProtocolDealRentability().getEstimatedRbcvAmount() != null
				&& aStudySubmissionDataTO.getProtocolDealRentability().getEstimatedRbcvPercent() != null
				&& aStudySubmissionDataTO.getProtocolDealRentability().getTargetedRbcvAmount() != null;
	}

	private boolean isCarModelDataSufficient(BCiPpasStudySubmissionProtocolCarModelDataTO aStudySubmissionProtocolCarModelDataTO) {
		return aStudySubmissionProtocolCarModelDataTO.getDiscountType() != null
				&& aStudySubmissionProtocolCarModelDataTO.getDiscount() != null
				&& aStudySubmissionProtocolCarModelDataTO.getDiscount().getPercent() != null
				&& aStudySubmissionProtocolCarModelDataTO.getCarModelEstimatedPotentialAnnualCarVolume() != null
				&& aStudySubmissionProtocolCarModelDataTO.getVersions() != null
				&& aStudySubmissionProtocolCarModelDataTO.getOptionalEquipmentDiscounts() != null;
	}

	private BCcProfitabilityStudyEO resolveProfitabilityStudy(
			BCcDataId aMarketMandantId,
			BCiPpasStudyIdentificationTO aStudyIdentificationTO,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap,
			LockMode aLockMode) throws BCxStudySubmissionException {

		if (aStudyIdentificationTO == null) {
			appendError(
					aErrorCodeMap,
					BCnPpasStudySubmissionErrorType.TECHNICAL_ERROR,
					"Study identification missing",
					null,
					BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_TECHNICALERROR,
					null);
			throw new BCxStudySubmissionException(aErrorCodeMap, null);
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		if (aMarketMandantId == null) {
			appendError(
					aErrorCodeMap,
					BCnPpasStudySubmissionErrorType.TECHNICAL_ERROR,
					"Market mandant not found",
					null,
					BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_TECHNICALERROR,
					null);

			throw new BCxStudySubmissionException(aErrorCodeMap, null);
		}

		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		BCcProtocolEO protocolEO = protocolDAO.findProtocol(
				marketMandantEO.getMarketMandantId(),
				aStudyIdentificationTO.getProtocolId());
		if (protocolEO == null) {
			if (BCnMandant.CITROEN.equals(marketMandantEO.getMandant().getMandant())) {

				BCcMarketMandantEO dsMarketMandantEO = systemDAO.findMarketMandant(marketMandantEO.getMarketId(), BCnMandant.DS);
				if (dsMarketMandantEO != null) {

					protocolEO = protocolDAO.findProtocol(
							dsMarketMandantEO.getMarketMandantId(),
							aStudyIdentificationTO.getProtocolId());
				}
			}

			if (protocolEO == null) {
				appendError(
						aErrorCodeMap,
						BCnPpasStudySubmissionErrorType.UNKNOWN_PROTOCOL_CODE,
						"Unknown protocol code",
						null,
						BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_UNKNOWNPROTOCOLCODE,
						List.of());
				throw new BCxStudySubmissionException(aErrorCodeMap, null);
			}
		}

		BCnProtocolState protocolState = protocolEO.getProtocolState();
		if (!protocolState.isValid()) {
			appendError(
					aErrorCodeMap,
					BCnPpasStudySubmissionErrorType.INVALID_PROTOCOL_STATUS,
					"Invalid protocol status",
					null,
					BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_INVALIDPROTOCOLSTATE,
					List.of(BCsLocalizator.getText(protocolState.getLocalizationKey())));
			throw new BCxStudySubmissionException(aErrorCodeMap, null);
		}

		/* The protocol requests need to be analysed first (before the protocol) */

		List<BCcProtocolRequestEO> protocolRequestList = protocolDAO.getProtocolRequestList(
				null,
				protocolEO.getProtocolId(),
				null,
				null,
				null,
				null,
				List.of(
						BCnProtocolRequestState.CREATED,
						BCnProtocolRequestState.WAITING,
						BCnProtocolRequestState.WAITING_FOR_FINANCE,
						BCnProtocolRequestState.APPROVED_BY_FINANCE,
						BCnProtocolRequestState.DENIED_BY_FINANCE),
				null,
				null,
				null,
				null);

		List<BCcProfitabilityStudyEO> profitabilityStudyList = protocolRequestList.stream()
				.map(BCcProtocolRequestEO::getCurrentProfitabilityStudy)
				.filter(Objects::nonNull)
				.collect(Collectors.toList());
		if (protocolState.isReleased()) {

			if (protocolRequestList.isEmpty()) {
				appendError(
						aErrorCodeMap,
						BCnPpasStudySubmissionErrorType.OPEN_CHANGE_REQUEST_MISSING,
						"Open change request missing",
						null,
						BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_OPENCHANGEREQUESTMISSING,
						List.of());
				throw new BCxStudySubmissionException(aErrorCodeMap, null);
			}
		}
		else if (protocolEO.getCurrentProfitabilityStudy() != null) {
			profitabilityStudyList.add(protocolEO.getCurrentProfitabilityStudy());
		}

		BCcProfitabilityStudyEO profitabilityStudyEO;
		if (profitabilityStudyList.size() == 1) {
			profitabilityStudyEO = profitabilityStudyList.get(0);

			if (profitabilityStudyEO.getProfitabilityStudyCode() != null
					&& !BCsObjectUtils.objectsEqual(profitabilityStudyEO.getProfitabilityStudyCode(), aStudyIdentificationTO.getStudyId())) {
				appendError(
						aErrorCodeMap,
						BCnPpasStudySubmissionErrorType.TECHNICAL_ERROR,
						"Invalid study code [" + aStudyIdentificationTO.getStudyId() + "]. Expected study is ["
								+ profitabilityStudyEO.getProfitabilityStudyCode() + "]",
						null,
						BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_TECHNICALERROR,
						null);
				throw new BCxStudySubmissionException(aErrorCodeMap, profitabilityStudyEO.getProfitabilityStudyId());
			}

		}
		else {
			profitabilityStudyEO = profitabilityStudyList.stream()
					.filter(e -> e.getProfitabilityStudyCode() != null)
					.filter(e -> e.getProfitabilityStudyCode().equals(aStudyIdentificationTO.getStudyId()))
					.findAny()
					.orElse(null);
		}

		boolean isValidProfitabilityStudyState = validateProfitabilityStudyState(profitabilityStudyEO);
		if (!isValidProfitabilityStudyState) {
			appendError(
					aErrorCodeMap,
					BCnPpasStudySubmissionErrorType.STUDY_CODE_ALREADY_EXISTS,
					"Invalid profitability study state",
					null,
					BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_STUDYCODEALREADYEXISTS,
					List.of());
			throw new BCxStudySubmissionException(
					aErrorCodeMap,
					profitabilityStudyEO == null ? null : profitabilityStudyEO.getProfitabilityStudyId());
		}

		if (protocolState.isReleased()) {
			BCcProtocolRequestEO protocolRequestEO = profitabilityStudyEO.getProtocolRequest();
			if (protocolRequestEO == null) {
				appendError(
						aErrorCodeMap,
						BCnPpasStudySubmissionErrorType.OPEN_CHANGE_REQUEST_MISSING,
						"Open change request missing",
						null,
						BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_OPENCHANGEREQUESTMISSING,
						List.of());
				throw new BCxStudySubmissionException(aErrorCodeMap, null);
			}
		}

		if (aLockMode != null && !LockMode.NONE.equals(aLockMode)) {
			BCcDataId profitabilityStudyId = profitabilityStudyEO.getProfitabilityStudyId();
			protocolDAO.evict(profitabilityStudyEO);

			BCcProfitabilityStudyEO reloadedProfitabilityStudyEO = protocolDAO.getProfitabilityStudy(profitabilityStudyId, aLockMode);
			return reloadedProfitabilityStudyEO;
		}
		else {
			return profitabilityStudyEO;
		}
	}

	private boolean validateProfitabilityStudyState(BCcProfitabilityStudyEO aProfitabilityStudyEO) {
		if (aProfitabilityStudyEO == null || (!BCnProfitabilityStudyState.CREATED.equals(aProfitabilityStudyEO.getState())
				&& !BCnProfitabilityStudyState.IN_PROCESS.equals(aProfitabilityStudyEO.getState()))) {
			return false;
		}
		return true;
	}

	private void updateProtocolCarModels(
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			BCcProtocolEO aProtocolEO,
			List<BCiPpasStudySubmissionProtocolCarModelDataTO> aProtocolCarModelDataList,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap)
			throws BCxStudySubmissionException {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolEO.getProtocolBaseCondition();
		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(aProtocolEO.getProtocolId(), null, false);
		Map<BCcDataId, BCcProtocolCarModelEO> protocolCarModelMap = protocolCarModelList.stream()
				.collect(Collectors.toMap(
						e -> e.getProtocolBaseConditionCarModel().getProtocolBaseConditionCarModelId(),
						e -> e));

		for (BCiPpasStudySubmissionProtocolCarModelDataTO protocolCarModelDataTO : aProtocolCarModelDataList) {

			if (!isCarModelDataSufficient(protocolCarModelDataTO)) {
				appendError(
						aErrorCodeMap,
						BCnPpasStudySubmissionErrorType.INSUFFICIENT_CAR_MODEL_MANDATORY_DATA,
						"Insufficient car model mandatory data",
						null,
						BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_INSUFFICIENTCARMODELDATA,
						List.of(protocolCarModelDataTO.getCarModelCode()));
				continue;
			}

			String carModelCode = protocolCarModelDataTO.getCarModelCode();
			BCcDataId protocolBaseConditionCarModelId = protocolCoreService.findProtocolBaseConditionCarModel(
					protocolBaseConditionEO.getProtocolBaseConditionId(),
					carModelCode,
					aProtocolEO.getProtocolId());

			if (protocolBaseConditionCarModelId == null) {
				getLog().debug("Car model not found : baseConditionId: [" + protocolBaseConditionEO.getProtocolBaseConditionId() + "] protocolId :["
						+ aProtocolEO.getProtocolId() + "] carModelCode: [" + carModelCode + "]");
				appendCarModelNotExistError(carModelCode, aErrorCodeMap);
				continue;
			}

			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelId,
					LockMode.NONE);
			BCcProtocolCarModelEO protocolCarModelEO = protocolCarModelMap.remove(protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());

			if (protocolCarModelEO == null) {
				String protocolCarModelCode = protocolCoreService.generateProtocolCarModelCode(aProtocolEO.getProtocolId());

				protocolCarModelEO = new BCcProtocolCarModelEO();
				protocolCarModelEO.setProtocol(aProtocolEO);
				protocolCarModelEO.setProtocolBaseConditionCarModel(protocolBaseConditionCarModelEO);
				protocolCarModelEO.setProtocolCarModelCode(protocolCarModelCode);
				protocolCarModelEO.setFleetSalesInconsistency(false);
				protocolCarModelEO.setProfleetsInconsistency(false);
				protocolCarModelEO.setDeleted(false);
				protocolCarModelEO.setDeletedInProtocolRequest(null);
				protocolCarModelEO.setProtocolBaseConditionReferenceDate(aProtocolEO.getValidSince());
				protocolCarModelEO.setValidSince(aProtocolEO.getValidSince());
				protocolCarModelEO.setValidUntil(aProtocolEO.getValidUntil());
				protocolCarModelEO.setCarModelComment(null);
				protocolCarModelEO.setPremiumComment(null);
			}

			protocolCarModelEO.setCarCount(protocolCarModelDataTO.getCarModelEstimatedPotentialAnnualCarVolume().intValue());
			protocolCarModelEO.setDiscount(protocolCarModelDataTO.getDiscount().getPercent());
			protocolCarModelEO.setDiscountType(convertDiscountType(protocolCarModelDataTO.getDiscountType()));

			BCcPercentOrMoneyAmountData dealerRestMargin = protocolCarModelDataTO.getRestMargin();
			if (dealerRestMargin == null) {
				protocolCarModelEO.setDealerRestMargin(null);
				protocolCarModelEO.setDealerRestMarginAmount(null);
			}
			else {
				protocolCarModelEO.setDealerRestMargin(dealerRestMargin.getPercent());
				protocolCarModelEO.setDealerRestMarginAmount(dealerRestMargin.getMoneyAmount() == null
						? null : dealerRestMargin.getMoneyAmount().getValue());
			}

			if (protocolCarModelEO.getProtocolCarModelId() == null) {
				protocolDAO.insertProtocolCarModel(protocolCarModelEO);
			}

			BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = createProfitabilityStudyCarModel(
					protocolCarModelDataTO,
					aProfitabilityStudyEO,
					protocolBaseConditionCarModelEO.getCarModel());
			protocolCarModelEO.setProfitabilityStudyCarModel(profitabilityStudyCarModelEO);

			updateProtocolCarModelOptions(protocolCarModelEO, protocolCarModelDataTO.getOptionalEquipmentDiscounts(), aErrorCodeMap);
			updateProtocolCarModelVersions(protocolCarModelEO, protocolCarModelDataTO.getVersions(), aErrorCodeMap);
		}

		if (!protocolCarModelMap.isEmpty()) {
			String carModels = protocolCarModelMap.values().stream()
					.map(BCcProtocolCarModelEO::getProtocolBaseConditionCarModel)
					.map(BCcProtocolBaseConditionCarModelEO::getCarModel)
					.map(BCcCarModelEO::getCarModelCode)
					.collect(Collectors.joining(","));
			appendMissingCarModelError(carModels, aErrorCodeMap);
		}

		protocolDAO.flush();

		try {
			protocolCoreService.validateProtocolCarModels(aProtocolEO.getProtocolId());
		}
		catch (Throwable aThrowable) {
			String message = ExceptionUtils.getRootCauseMessage(aThrowable);
			appendError(
					aErrorCodeMap,
					BCnPpasStudySubmissionErrorType.INCONSISTENT_DATA,
					"Protocol is invalid! [" + message + "]",
					aThrowable,
					BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_PROTOCOLISINVALID,
					Collections.singletonList(aThrowable.getMessage()));
		}
	}

	private void updateProtocolCarModelOptions(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			List<BCiCarModelOptionalEquipmentDiscount> aOptionDataList,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Map<String, BCcProtocolCarModelOptionEO> protocolCarModelOptionMap = aProtocolCarModelEO.getProtocolCarModelOptionCollection().stream()
				.collect(Collectors.toMap(
						e -> e.getCarModelOption().getExternalCarModelOption().getCarModelOptionCode(),
						e -> e));

		for (BCiCarModelOptionalEquipmentDiscount optionData : aOptionDataList) {

			BCcProtocolCarModelOptionEO protocolCarModelOptionEO = protocolCarModelOptionMap.remove(optionData.getCode());

			if (protocolCarModelOptionEO == null) {
				BCcExternalCarModelOptionEO externalCarModelOptionEO = carModelDAO.findExternalCarModelOption(
						aProtocolCarModelEO.getProtocol().getMarketMandantId(),
						optionData.getCode());

				if (externalCarModelOptionEO == null) {
					appendError(
							aErrorCodeMap,
							BCnPpasStudySubmissionErrorType.INCONSISTENT_DATA,
							"External protocol car model option not found",
							null,
							BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_EXTERNALCARMODELOPTIONMIS,
							List.of(optionData.getCode()));
					continue;
				}

				BCcCarModelOptionEO carModelOptionEO = carModelDAO.findCarModelOption(
						aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel().getCarModelId(),
						externalCarModelOptionEO.getExternalCarModelOptionId());

				if (carModelOptionEO == null) {
					appendError(
							aErrorCodeMap,
							BCnPpasStudySubmissionErrorType.INCONSISTENT_DATA,
							"Car model option not found",
							null,
							BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_CARMODELOPTIONMISSING,
							List.of(aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel().getCarModelCode(), optionData.getCode()));
					continue;
				}

				protocolCarModelOptionEO = new BCcProtocolCarModelOptionEO();
				protocolCarModelOptionEO.setCarModelOption(carModelOptionEO);
				protocolCarModelOptionEO.setProtocolCarModel(aProtocolCarModelEO);
			}

			BCcPercentOrMoneyAmountData discount = optionData.getDiscount();

			protocolCarModelOptionEO.setSelected(true);
			protocolCarModelOptionEO.setDiscountAmount(resolveAmountValue(discount.getMoneyAmount()));
			protocolCarModelOptionEO.setDiscount(discount.getPercent());

			if (protocolCarModelOptionEO.getProtocolCarModelOptionId() == null) {
				protocolDAO.insertProtocolCarModelOption(protocolCarModelOptionEO);
			}
		}

		protocolCarModelOptionMap.values().forEach(protocolDAO::deleteProtocolCarModelOption);

	}

	private void updateProtocolCarModelVersions(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			List<BCiPpasStudySubmissionCarModelDiscountVersionDataTO> aVersionDataList,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<String, BCcProtocolCarModelVersionEO> protocolCarModelVersionMap = aProtocolCarModelEO.getProtocolCarModelVersionCollection().stream()
				.collect(Collectors.toMap(
						e -> e.getCarModelVersion().getExternalCarModelVersion().getCarModelVersionCode(),
						e -> e));

		for (BCiPpasStudySubmissionCarModelDiscountVersionDataTO versionDataTO : aVersionDataList) {

			BCcProtocolCarModelVersionEO protocolCarModelVersionEO = protocolCarModelVersionMap.remove(versionDataTO.getLcdv16Code());

			BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.findExternalCarModelVersion(
					aProtocolCarModelEO.getProtocol().getMarketMandantId(),
					versionDataTO.getLcdv16Code());

			if (protocolCarModelVersionEO == null) {

				if (externalCarModelVersionEO == null) {
					appendError(
							aErrorCodeMap,
							BCnPpasStudySubmissionErrorType.ADDITIONAL_LCDV_VERSIONS,
							"Additional LCDV version",
							null,
							BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_ADDITIONALLCDVVERSION,
							List.of(versionDataTO.getLcdv16Code()));
					continue;
				}

				BCcCarModelVersionEO carModelVersionEO = carModelDAO.findCarModelVersion(
						aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel().getCarModelId(),
						externalCarModelVersionEO.getExternalCarModelVersionId());

				if (carModelVersionEO == null) {
					/* HPTASK vojtech.foret 22.02.2022 15:29 there will probably be new error code for this */
					appendError(
							aErrorCodeMap,
							BCnPpasStudySubmissionErrorType.ADDITIONAL_LCDV_VERSIONS,
							"Additional LCDV version",
							null,
							BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_ADDITIONALLCDVVERSION1,
							List.of(
									aProtocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel().getCarModelCode(),
									versionDataTO.getLcdv16Code()));
					continue;
				}

				protocolCarModelVersionEO = new BCcProtocolCarModelVersionEO();
				protocolCarModelVersionEO.setCarModelVersion(carModelVersionEO);
				protocolCarModelVersionEO.setProtocolCarModel(aProtocolCarModelEO);
			}

			protocolCarModelVersionEO.setSelected(versionDataTO.isSelectedForStudy());
			protocolCarModelVersionEO.setCarCount(versionDataTO.getVersionEstimatedPotentialAnnualCarVolume().intValue());

			if (protocolCarModelVersionEO.getProtocolCarModelVersionId() == null) {
				protocolDAO.insertProtocolCarModelVersion(protocolCarModelVersionEO);
			}

			updateVersionOptions(versionDataTO, aProtocolCarModelEO.getProfitabilityStudyCarModel(), externalCarModelVersionEO);
		}

		protocolCarModelVersionMap.values().forEach(protocolDAO::deleteProtocolCarModelVersion);
	}

	private void updateProtocolRequestCarModels(
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			BCcProtocolRequestEO aProtocolRequestEO,
			List<BCiPpasStudySubmissionProtocolCarModelDataTO> aProtocolCarModelDataList,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) throws BCxStudySubmissionException {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Map<BCcDataId, BCiPpasStudySubmissionProtocolCarModelDataTO> protocolCarModelDataMap = new HashMap<>();
		for (BCiPpasStudySubmissionProtocolCarModelDataTO protocolCarModelDataTO : aProtocolCarModelDataList) {
			BCcDataId protocolRequestCarModelId = protocolCoreService.findProtocolRequestCarModel(
					aProtocolRequestEO.getProtocolRequestId(),
					protocolCarModelDataTO.getCarModelCode());

			if (protocolRequestCarModelId == null) {
				BCcDataId protocolBaseConditionCarModelId = protocolCoreService.findProtocolBaseConditionCarModel(
						aProtocolRequestEO.getProtocolBaseCondition().getProtocolBaseConditionId(),
						protocolCarModelDataTO.getCarModelCode(),
						aProtocolRequestEO.getProtocol().getProtocolId());

				if (protocolBaseConditionCarModelId == null) {
					appendCarModelNotExistError(protocolCarModelDataTO.getCarModelCode(), aErrorCodeMap);
					continue;
				}

				if (!isCarModelDataSufficient(protocolCarModelDataTO)) {
					appendError(
							aErrorCodeMap,
							BCnPpasStudySubmissionErrorType.INSUFFICIENT_CAR_MODEL_MANDATORY_DATA,
							"Insufficient car model mandatory data",
							null,
							BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_INSUFFICIENTCARMODELDATA,
							List.of(protocolCarModelDataTO.getCarModelCode()));
					continue;
				}

				protocolRequestCarModelId = protocolCoreService.addProtocolRequestCarModel(
						aProtocolRequestEO.getProtocolRequestId(),
						protocolBaseConditionCarModelId);
			}

			protocolCarModelDataMap.put(protocolRequestCarModelId, protocolCarModelDataTO);
		}

		Map<String, BCcExternalCarModelVersionEO> externalCarModelVersionCache = new HashMap<>();

		protocolCoreService.updateProtocolRequestCarModels(
				aProtocolRequestEO.getProtocolRequestId(),
				aProtocolRequestCarModelRequestedData -> {

					BCiPpasStudySubmissionProtocolCarModelDataTO protocolCarModelDataTO = protocolCarModelDataMap.get(
							aProtocolRequestCarModelRequestedData.getProtocolRequestCarModelId());

					if (protocolCarModelDataTO == null) {
						BCcDataId protocolRequestCarModelId = aProtocolRequestCarModelRequestedData.getProtocolRequestCarModelId();
						BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(protocolRequestCarModelId);
						BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);
						appendMissingCarModelError(carModelEO.getCarModelCode(), aErrorCodeMap);
						return;
					}

					BigDecimal discountPercent = protocolCarModelDataTO.getDiscount().getPercent();
					Integer carCount = protocolCarModelDataTO.getCarModelEstimatedPotentialAnnualCarVolume().intValue();

					aProtocolRequestCarModelRequestedData.setRequestedCarCount(carCount);
					aProtocolRequestCarModelRequestedData.setRequestedDiscount(discountPercent);
					BCcPercentOrMoneyAmountData dealerRestMargin = protocolCarModelDataTO.getRestMargin();
					if (dealerRestMargin == null) {
						aProtocolRequestCarModelRequestedData.setRequestedDealerRestMargin(null);
						aProtocolRequestCarModelRequestedData.setRequestedDealerRestMarginAmount(null);
					}
					else {
						aProtocolRequestCarModelRequestedData.setRequestedDealerRestMargin(dealerRestMargin.getPercent());
						aProtocolRequestCarModelRequestedData.setRequestedDealerRestMarginAmount(resolveAmountValue(dealerRestMargin.getMoneyAmount()));
					}

					updateProtocolRequestCarModelOptions(
							aProtocolRequestCarModelRequestedData,
							protocolCarModelDataTO.getOptionalEquipmentDiscounts(),
							aProtocolRequestEO.getProtocol().getMarketMandant(),
							aErrorCodeMap);
					updateProtocolRequestCarModelVersions(
							aProtocolRequestCarModelRequestedData,
							protocolCarModelDataTO.getVersions(),
							aProtocolRequestEO.getProtocol().getMarketMandant(),
							aErrorCodeMap,
							externalCarModelVersionCache);
				});

		protocolCarModelDataMap.forEach((protocolRequestCarModelId, protocolCarModelDataTO) -> {

			BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
					protocolRequestCarModelId,
					LockMode.NONE);

			BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(protocolRequestCarModelEO.getProtocolRequestCarModelId());
			BCcCarModelEO carModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);

			BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = createProfitabilityStudyCarModel(
					protocolCarModelDataTO,
					aProfitabilityStudyEO,
					carModelEO);
			protocolRequestCarModelEO.setProfitabilityStudyCarModel(profitabilityStudyCarModelEO);

			for (BCiPpasStudySubmissionCarModelDiscountVersionDataTO versionDataTO : protocolCarModelDataTO.getVersions()) {
				BCcExternalCarModelVersionEO externalCarModelVersionEO = externalCarModelVersionCache.get(versionDataTO.getLcdv16Code());
				if (externalCarModelVersionEO != null) {
					updateVersionOptions(versionDataTO, profitabilityStudyCarModelEO, externalCarModelVersionEO);
				}
			}

		});

		protocolDAO.flush();
		try {
			protocolCoreService.validateProtocolRequestCarModels(aProtocolRequestEO.getProtocolRequestId());
		}
		catch (Throwable aThrowable) {
			appendError(
					aErrorCodeMap,
					BCnPpasStudySubmissionErrorType.INCONSISTENT_DATA,
					"Inconsistent protocol request car model data",
					aThrowable,
					BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_INCONSISTENTPROTOCOLREQUE,
					List.of());
		}

	}

	private void updateProtocolRequestCarModelOptions(
			BCiProtocolCoreService.BCiProtocolRequestCarModelRequestedData aProtocolRequestCarModelData,
			List<BCiCarModelOptionalEquipmentDiscount> aOptionDataList,
			BCcMarketMandantEO aMarketMandantEO,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		List<BCiProtocolRequestCarModelOptionData> updatedCarModelOptionalEquipmentDiscountList = new ArrayList<>();

		Map<String, ? extends BCiProtocolRequestCarModelOptionData> protocolRequestCarModelOptionMap = aProtocolRequestCarModelData.getRequestedProtocolRequestCarModelOptionList().stream()
				.collect(Collectors.toMap(
						e -> {
							BCcCarModelOptionEO carModelOptionEO = carModelDAO.getCarModelOption(e.getCarModelOptionId(), LockMode.NONE);
							return carModelOptionEO.getExternalCarModelOption().getCarModelOptionCode();
						},
						e -> e));

		for (BCiCarModelOptionalEquipmentDiscount optionData : aOptionDataList) {

			BCiProtocolRequestCarModelOptionData protocolRequestCarModelOptionData = protocolRequestCarModelOptionMap.remove(optionData.getCode());

			BCcProtocolRequestCarModelOptionData updatedProtocolRequestCarModelOptionData;
			if (protocolRequestCarModelOptionData == null) {
				BCcExternalCarModelOptionEO externalCarModelOptionEO = carModelDAO.findExternalCarModelOption(
						aMarketMandantEO.getMarketMandantId(),
						optionData.getCode());

				if (externalCarModelOptionEO == null) {
					appendError(
							aErrorCodeMap,
							BCnPpasStudySubmissionErrorType.INCONSISTENT_DATA,
							"External protocol car model option not found",
							null,
							BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_EXTERNALCARMODELOPTIONMIS,
							List.of(optionData.getCode()));
					continue;
				}

				BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelData.getProtocolRequestCarModelId());
				BCcCarModelOptionEO carModelOptionEO = carModelDAO.findCarModelOption(
						carModelId,
						externalCarModelOptionEO.getExternalCarModelOptionId());

				if (carModelOptionEO == null) {
					appendError(
							aErrorCodeMap,
							BCnPpasStudySubmissionErrorType.INCONSISTENT_DATA,
							"Car model option not found",
							null,
							BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_CARMODELOPTIONMISSING1,
							List.of(optionData.getCode()));
					continue;
				}

				updatedProtocolRequestCarModelOptionData = new BCcProtocolRequestCarModelOptionData(
						carModelOptionEO.getCarModelOptionId(),
						null,
						null,
						null,
						true,
						optionData.getDiscount().getPercent(),
						optionData.getDiscount().getMoneyAmount() == null ? null : optionData.getDiscount().getMoneyAmount().getValue(),
						false);
			}
			else {
				updatedProtocolRequestCarModelOptionData = new BCcProtocolRequestCarModelOptionData(
						protocolRequestCarModelOptionData.getCarModelOptionId(),
						protocolRequestCarModelOptionData.getCurrentSelected(),
						protocolRequestCarModelOptionData.getCurrentDiscount(),
						protocolRequestCarModelOptionData.getCurrentDiscountAmount(),
						true,
						optionData.getDiscount().getPercent(),
						resolveAmountValue(optionData.getDiscount().getMoneyAmount()),
						false);
			}

			updatedCarModelOptionalEquipmentDiscountList.add(updatedProtocolRequestCarModelOptionData);
		}

		protocolRequestCarModelOptionMap.values().forEach(protocolRequestCarModelOptionData -> updatedCarModelOptionalEquipmentDiscountList.add(
				new BCcProtocolRequestCarModelOptionData(
						protocolRequestCarModelOptionData.getCarModelOptionId(),
						protocolRequestCarModelOptionData.getCurrentSelected(),
						protocolRequestCarModelOptionData.getCurrentDiscount(),
						protocolRequestCarModelOptionData.getCurrentDiscountAmount(),
						null,
						null,
						null,
						true)));

		aProtocolRequestCarModelData.setRequestedProtocolRequestCarModelOptionList(updatedCarModelOptionalEquipmentDiscountList);
	}

	private void updateProtocolRequestCarModelVersions(
			BCiProtocolCoreService.BCiProtocolRequestCarModelRequestedData aProtocolRequestCarModelData,
			List<BCiPpasStudySubmissionCarModelDiscountVersionDataTO> aVersionDataList,
			BCcMarketMandantEO aMarketMandantEO,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap,
			Map<String, BCcExternalCarModelVersionEO> aExternalCarModelVersionCache) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		Map<String, ? extends BCiProtocolRequestCarModelVersionData> protocolRequestCarModelVersionDataMap = aProtocolRequestCarModelData.getRequestedProtocolRequestCarModelVersionList().stream()
				.collect(Collectors.toMap(
						e -> {
							BCcCarModelVersionEO carModelVersionEO = carModelDAO.getCarModelVersion(e.getCarModelVersionId(), LockMode.NONE);
							return carModelVersionEO.getExternalCarModelVersion().getCarModelVersionCode();
						},
						e -> e));

		List<BCiProtocolRequestCarModelVersionData> updatedProtocolRequestCarModelVersionDataList = new ArrayList<>();

		for (BCiPpasStudySubmissionCarModelDiscountVersionDataTO versionDataTO : aVersionDataList) {

			BCiProtocolRequestCarModelVersionData protocolRequestCarModelVersionData = protocolRequestCarModelVersionDataMap.remove(versionDataTO.getLcdv16Code());

			BCcProtocolRequestCarModelVersionData updatedProtocolRequestCarModelVersionData;

			if (protocolRequestCarModelVersionData == null) {

				BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.findExternalCarModelVersion(
						aMarketMandantEO.getMarketMandantId(),
						versionDataTO.getLcdv16Code());

				if (externalCarModelVersionEO == null) {
					appendError(
							aErrorCodeMap,
							BCnPpasStudySubmissionErrorType.ADDITIONAL_LCDV_VERSIONS,
							"Additional LCDV version",
							null,
							BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_ADDITIONALLCDVVERSION,
							List.of(versionDataTO.getLcdv16Code()));
					continue;
				}

				BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(aProtocolRequestCarModelData.getProtocolRequestCarModelId());
				BCcCarModelVersionEO carModelVersionEO = carModelDAO.findCarModelVersion(
						carModelId,
						externalCarModelVersionEO.getExternalCarModelVersionId());

				if (carModelVersionEO == null) {
					/* HPTASK vojtech.foret 22.02.2022 15:29 there will probably be new error code for this */
					appendError(
							aErrorCodeMap,
							BCnPpasStudySubmissionErrorType.ADDITIONAL_LCDV_VERSIONS,
							"Additional LCDV version",
							null,
							BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_ADDITIONALLCDVVERSION2,
							List.of(versionDataTO.getLcdv16Code()));
					continue;
				}
				aExternalCarModelVersionCache.put(versionDataTO.getLcdv16Code(), externalCarModelVersionEO);

				updatedProtocolRequestCarModelVersionData = new BCcProtocolRequestCarModelVersionData(
						carModelVersionEO.getCarModelVersionId(),
						null,
						null,
						versionDataTO.isSelectedForStudy(),
						versionDataTO.getVersionEstimatedPotentialAnnualCarVolume().intValue(),
						false);
			}
			else {
				updatedProtocolRequestCarModelVersionData = new BCcProtocolRequestCarModelVersionData(
						protocolRequestCarModelVersionData.getCarModelVersionId(),
						protocolRequestCarModelVersionData.getCurrentSelected(),
						protocolRequestCarModelVersionData.getCurrentCarCount(),
						versionDataTO.isSelectedForStudy(),
						versionDataTO.getVersionEstimatedPotentialAnnualCarVolume().intValue(),
						false);
			}

			updatedProtocolRequestCarModelVersionDataList.add(updatedProtocolRequestCarModelVersionData);
		}

		protocolRequestCarModelVersionDataMap.values()
				.forEach(aProtocolRequestCarModelVersionData -> updatedProtocolRequestCarModelVersionDataList.add(
						new BCcProtocolRequestCarModelVersionData(
								aProtocolRequestCarModelVersionData.getCarModelVersionId(),
								aProtocolRequestCarModelVersionData.getCurrentSelected(),
								aProtocolRequestCarModelVersionData.getCurrentCarCount(),
								null,
								null,
								true)));

		aProtocolRequestCarModelData.setRequestedProtocolRequestCarModelVersionList(updatedProtocolRequestCarModelVersionDataList);
	}

	private void updateVersionOptions(
			BCiPpasStudySubmissionCarModelDiscountVersionDataTO aVersionDatTO,
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCcExternalCarModelVersionEO aExternalCarModelVersionEO) {

		if (aVersionDatTO.getOptionalEquipments() != null && !aVersionDatTO.getOptionalEquipments().isEmpty()) {

			BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

			BCcProfitabilityStudyCarModelVersionEO profitabilityStudyCarModelVersionEO = new BCcProfitabilityStudyCarModelVersionEO();
			profitabilityStudyCarModelVersionEO.setProfitabilityStudyCarModel(aProfitabilityStudyCarModelEO);
			profitabilityStudyCarModelVersionEO.setExternalCarModelVersion(aExternalCarModelVersionEO);

			protocolDAO.insertProfitabilityStudyCarModelVersion(profitabilityStudyCarModelVersionEO);

			for (BCiCarModelEquipmentIdentification carModelVersionOptionDataTO : aVersionDatTO.getOptionalEquipments()) {

				BCcProfitabilityStudyCarModelVersionOptionEO profitabilityStudyCarModelVersionOptionEO = new BCcProfitabilityStudyCarModelVersionOptionEO();
				profitabilityStudyCarModelVersionOptionEO.setProfitabilityStudyCarModelVersion(profitabilityStudyCarModelVersionEO);
				profitabilityStudyCarModelVersionOptionEO.setCarModelOptionCode(carModelVersionOptionDataTO.getCode());

				protocolDAO.insertProfitabilityStudyCarModelVersionOption(profitabilityStudyCarModelVersionOptionEO);
			}

		}
	}

	private BCcProfitabilityStudyCarModelEO createProfitabilityStudyCarModel(
			BCiPpasStudySubmissionProtocolCarModelDataTO aProtocolCarModelDataTO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			BCcCarModelEO aCarModelEO) {

		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = new BCcProfitabilityStudyCarModelEO();
		profitabilityStudyCarModelEO.setProfitabilityStudy(aProfitabilityStudyEO);
		profitabilityStudyCarModelEO.setCarModel(aCarModelEO);
		profitabilityStudyCarModelEO.setCarCount(aProtocolCarModelDataTO.getCarModelEstimatedPotentialAnnualCarVolume().intValue());
		profitabilityStudyCarModelEO.setDiscountType(convertDiscountType(aProtocolCarModelDataTO.getDiscountType()));
		profitabilityStudyCarModelEO.setDiscount(aProtocolCarModelDataTO.getDiscount().getPercent());
		profitabilityStudyCarModelEO.setDiscountAmount(resolveAmountValue(aProtocolCarModelDataTO.getDiscount().getMoneyAmount()));

		BCcPercentOrMoneyAmountData f2mRestMargin = aProtocolCarModelDataTO.getFreeToMoveMargin();
		if (f2mRestMargin == null) {
			profitabilityStudyCarModelEO.setF2mRestMargin(null);
			profitabilityStudyCarModelEO.setF2mRestMarginAmount(null);
		}
		else {
			profitabilityStudyCarModelEO.setF2mRestMargin(f2mRestMargin.getPercent());
			profitabilityStudyCarModelEO.setF2mRestMarginAmount(resolveAmountValue(f2mRestMargin.getMoneyAmount()));
		}

		BCiPpasStudyRentabilityTO rentability = aProtocolCarModelDataTO.getRentability();
		if (rentability == null) {
			profitabilityStudyCarModelEO.setEstimatedRbcvPerCarPercentage(null);
			profitabilityStudyCarModelEO.setEstimatedRbcvPerCarAmount(null);
			profitabilityStudyCarModelEO.setTargetedRbcvPerCarAmount(null);
		}
		else {
			profitabilityStudyCarModelEO.setEstimatedRbcvPerCarPercentage(rentability.getEstimatedRbcvPercent());
			profitabilityStudyCarModelEO.setEstimatedRbcvPerCarAmount(resolveAmountValue(rentability.getEstimatedRbcvAmount()));
			profitabilityStudyCarModelEO.setTargetedRbcvPerCarAmount(resolveAmountValue(rentability.getTargetedRbcvAmount()));
		}

		updateCarModelMiscellaneousData(profitabilityStudyCarModelEO, aProtocolCarModelDataTO.getMiscellaneous());
		updateCarModelVariedPriceData(profitabilityStudyCarModelEO, aProtocolCarModelDataTO.getVariedPrice());
		updateCarModelBuybackData(profitabilityStudyCarModelEO, aProtocolCarModelDataTO.getBuyback());

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		profitabilityStudyCarModelEO = protocolDAO.insertProfitabilityStudyCarModel(
				profitabilityStudyCarModelEO);

		return profitabilityStudyCarModelEO;
	}

	private BigDecimal resolveAmountValue(BCcMoneyAmount aMoneyAmount) {
		return aMoneyAmount == null ? null : aMoneyAmount.getValue();
	}

	private void updateCarModelMiscellaneousData(
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCiPpasStudySubmissionCarModelMiscellaneousDataTO aCarModelMiscellaneousDataTO) {

		if (aCarModelMiscellaneousDataTO == null) {
			aProfitabilityStudyCarModelEO.setServiceContractMaintenanceAmount(null);
			aProfitabilityStudyCarModelEO.setTransportationCost(null);
			aProfitabilityStudyCarModelEO.setSubsidingOfFinancingRate(null);
			aProfitabilityStudyCarModelEO.setWarrantyConditionsAmount(null);

			aProfitabilityStudyCarModelEO.setOtherSubsidiaryBonusPercentage(null);
			aProfitabilityStudyCarModelEO.setOtherSubsidiaryBonusAmount(null);

			aProfitabilityStudyCarModelEO.setPerformancePrimePercentage(null);
			aProfitabilityStudyCarModelEO.setPerformancePrimeAmount(null);
		}
		else {
			aProfitabilityStudyCarModelEO.setServiceContractMaintenanceAmount(resolveAmountValue(aCarModelMiscellaneousDataTO.getServiceOrContractMaintenance()));
			aProfitabilityStudyCarModelEO.setTransportationCost(resolveAmountValue(aCarModelMiscellaneousDataTO.getTransporationCosts()));
			aProfitabilityStudyCarModelEO.setSubsidingOfFinancingRate(resolveAmountValue(aCarModelMiscellaneousDataTO.getSubsidingOfFinantialRate()));
			aProfitabilityStudyCarModelEO.setWarrantyConditionsAmount(resolveAmountValue(aCarModelMiscellaneousDataTO.getWarrantyConditions()));

			if (aCarModelMiscellaneousDataTO.getOtherSubsidiaryBonuses() == null) {
				aProfitabilityStudyCarModelEO.setOtherSubsidiaryBonusPercentage(null);
				aProfitabilityStudyCarModelEO.setOtherSubsidiaryBonusAmount(null);
			}
			else {
				aProfitabilityStudyCarModelEO.setOtherSubsidiaryBonusPercentage(aCarModelMiscellaneousDataTO.getOtherSubsidiaryBonuses().getPercent());
				aProfitabilityStudyCarModelEO.setOtherSubsidiaryBonusAmount(resolveAmountValue(aCarModelMiscellaneousDataTO.getOtherSubsidiaryBonuses().getMoneyAmount()));
			}

			if (aCarModelMiscellaneousDataTO.getPerformancePrime() == null) {
				aProfitabilityStudyCarModelEO.setPerformancePrimePercentage(null);
				aProfitabilityStudyCarModelEO.setPerformancePrimeAmount(null);
			}
			else {
				aProfitabilityStudyCarModelEO.setPerformancePrimePercentage(aCarModelMiscellaneousDataTO.getPerformancePrime().getPercent());
				aProfitabilityStudyCarModelEO.setPerformancePrimeAmount(resolveAmountValue(aCarModelMiscellaneousDataTO.getPerformancePrime().getMoneyAmount()));
			}
		}
	}

	private void updateCarModelVariedPriceData(
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCiPpasStudyVariedPriceTO aCarModelVariedPriceTO) {

		if (aCarModelVariedPriceTO == null) {
			aProfitabilityStudyCarModelEO.setVariedPrice(null);

			aProfitabilityStudyCarModelEO.setVariedPriceDiscount(null);
			aProfitabilityStudyCarModelEO.setVariedPriceDiscountAmount(null);
		}
		else {
			aProfitabilityStudyCarModelEO.setVariedPrice(resolveAmountValue(aCarModelVariedPriceTO.getPrice()));

			if (aCarModelVariedPriceTO.getDiscount() == null) {
				aProfitabilityStudyCarModelEO.setVariedPriceDiscount(null);
				aProfitabilityStudyCarModelEO.setVariedPriceDiscountAmount(null);
			}
			else {
				aProfitabilityStudyCarModelEO.setVariedPriceDiscount(aCarModelVariedPriceTO.getDiscount().getPercent());
				aProfitabilityStudyCarModelEO.setVariedPriceDiscountAmount(resolveAmountValue(aCarModelVariedPriceTO.getDiscount().getMoneyAmount()));
			}
		}

	}

	private void updateCarModelBuybackData(
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCiPpasStudySubmissionBuybackDataTO aCarModelBuybackTO) {

		if (aCarModelBuybackTO == null) {
			aProfitabilityStudyCarModelEO.setProvisionPercentage(null);
			aProfitabilityStudyCarModelEO.setProvisionAmount(null);

			aProfitabilityStudyCarModelEO.setResidualValuePercentage(null);
			aProfitabilityStudyCarModelEO.setSpecificDegradationPercentage(null);
			aProfitabilityStudyCarModelEO.setOriginallyForecastedPrice(null);

			aProfitabilityStudyCarModelEO.setMinimalRetentionInMonths(null);
			aProfitabilityStudyCarModelEO.setMaximalMileage(null);
		}
		else {

			if (aCarModelBuybackTO.getBuybackProvisionPerModel() == null) {
				aProfitabilityStudyCarModelEO.setProvisionPercentage(null);
				aProfitabilityStudyCarModelEO.setProvisionAmount(null);
			}
			else {
				aProfitabilityStudyCarModelEO.setProvisionPercentage(aCarModelBuybackTO.getBuybackProvisionPerModel().getPercent());
				aProfitabilityStudyCarModelEO.setProvisionAmount(resolveAmountValue(aCarModelBuybackTO.getBuybackProvisionPerModel().getMoneyAmount()));
			}

			if (aCarModelBuybackTO.getBuybackCarValue() == null) {
				aProfitabilityStudyCarModelEO.setResidualValuePercentage(null);
				aProfitabilityStudyCarModelEO.setSpecificDegradationPercentage(null);
				aProfitabilityStudyCarModelEO.setOriginallyForecastedPrice(null);
			}
			else {
				aProfitabilityStudyCarModelEO.setResidualValuePercentage(aCarModelBuybackTO.getBuybackCarValue().getResidualValue());
				aProfitabilityStudyCarModelEO.setSpecificDegradationPercentage(aCarModelBuybackTO.getBuybackCarValue().getPercentOfSpecificDegradation());
				aProfitabilityStudyCarModelEO.setOriginallyForecastedPrice(resolveAmountValue(aCarModelBuybackTO.getBuybackCarValue().getOriginallyForecastedRetailPrice()));
			}

			if (aCarModelBuybackTO.getBuybackLeasingEnd() == null) {
				aProfitabilityStudyCarModelEO.setMinimalRetentionInMonths(null);
				aProfitabilityStudyCarModelEO.setMaximalMileage(null);
			}
			else {
				aProfitabilityStudyCarModelEO.setMinimalRetentionInMonths(aCarModelBuybackTO.getBuybackLeasingEnd().getDurationMonths());
				aProfitabilityStudyCarModelEO.setMaximalMileage(aCarModelBuybackTO.getBuybackLeasingEnd().getMileage());
			}
		}
	}

	private BCnDiscountType convertDiscountType(BCnCarModelDiscountType aDiscountType) {
		switch (aDiscountType) {
		case PRICE_LIST_WITH_OPTION:
			return BCnDiscountType.DISCOUNT_WITH_OPTIONS;
		case PRICE_LIST_WITHOUT_OPTION:
			return BCnDiscountType.DISCOUNT_WITHOUT_OPTIONS;
		default:
			throw new IllegalStateException("Unknown discount type: " + aDiscountType);
		}
	}

	private void appendCarModelNotExistError(
			String aCarModelCode,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {
		appendError(
				aErrorCodeMap,
				BCnPpasStudySubmissionErrorType.INCONSISTENT_DATA,
				"Valid car model does not exist [" + aCarModelCode + " for given protocol]",
				null,
				BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_CARMODELNOTEXIST,
				Collections.singletonList(aCarModelCode));
	}

	private void appendMissingCarModelError(
			String aCarModels,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {
		appendError(
				aErrorCodeMap,
				BCnPpasStudySubmissionErrorType.INCONSISTENT_DATA,
				"Missing models :[" + aCarModels + "]",
				null,
				BCrgPSAFSBundle.PROTOCOLPROFITABILITYSTUDY_FACADE_ALLCARMODELSMISSING,
				Collections.singletonList(aCarModels));
	}

	private void appendError(
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap,
			BCnPpasStudySubmissionErrorType aErrorCode,
			String aMessage,
			Throwable aException,
			BCiResourceKey aResourceKey,
			List<Object> aResourceParamList) {

		Set<BCcProfitabilityErrorMessage> messageSet = aErrorCodeMap.computeIfAbsent(
				aErrorCode,
				aSolicitationSubmissionErrorCode1 -> new HashSet<>());
		if (StringUtils.isNotEmpty(aMessage)) {
			messageSet.add(new BCcProfitabilityErrorMessage(aMessage, aResourceKey, aResourceParamList));
		}
		if (aException != null) {
			String message = aErrorCode.value();
			if (StringUtils.isNotEmpty(aMessage)) {
				message += ":" + message;
			}
			getLog().error(message, aException);
		}
	}

	private void deleteProfitabilityStudyMessages(BCcProfitabilityStudyEO aProfitabilityStudyEO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProfitabilityStudyMessageEO> profitabilityStudyMessageList = new ArrayList<>(aProfitabilityStudyEO.getProfitabilityStudyMessageCollection());
		if (!profitabilityStudyMessageList.isEmpty()) {
			for (BCcProfitabilityStudyMessageEO profitabilityStudyMessageEO : profitabilityStudyMessageList) {
				protocolDAO.deleteProfitabilityStudyMessage(profitabilityStudyMessageEO);
			}
			protocolDAO.flush();
		}
	}

	private BCiPpasStudySubmissionErrorTO resolveStudyErrorTO(
			BCiPpasStudyIdentificationTO aStudyIdentificationTO,
			BCnPpasStudySubmissionErrorType aErrorType) {

		BCigdPpasStudySubmissionErrorTO studySubmissionErrorTO = protocolProfitabilityAnalysisTOHelper.fillPpasStudySubmissionErrorTO(
				new BCcgdPpasStudySubmissionErrorTO(),
				aStudyIdentificationTO,
				aErrorType.value(),
				aErrorType.getDefaultMessage());

		return studySubmissionErrorTO;
	}

	private void scheduleProfitabilityStudyListStatusUpdate(
			BCiSessionUser aSessionUser,
			Pair<BCcDataId, BCnMandant> aMarketMandantPair,
			List<BCcProfitabilityStudyStatusUpdateData> aProfitabilityStudyStatusUpdateDataList) {

		BCnMandant mandant = null;
		if (aMarketMandantPair != null) {
			BCiExternalContribProvider contribProvider = getExternalProviderManager().getContribProvider();
			mandant = contribProvider.resolveExternalMandant(aMarketMandantPair.getValue());
		}

		for (BCcProfitabilityStudyStatusUpdateData profitabilityStudyStatusUpdateData : aProfitabilityStudyStatusUpdateDataList) {

			String errorCode = null;
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> errorCodeMap = profitabilityStudyStatusUpdateData.getErrorCodeMap();
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> localizedErrorCodeMap = new HashMap<>();
			for (Map.Entry<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> entry : errorCodeMap.entrySet()) {
				BCnPpasStudySubmissionErrorType key = entry.getKey();
				Set<BCcProfitabilityErrorMessage> profitabilityErrorMessageSet = entry.getValue();

				if (errorCode == null) {
					errorCode = key.toString();
				}

				Set<BCcProfitabilityErrorMessage> localizedProfitabilityErrorSet = new HashSet<>();
				for (BCcProfitabilityErrorMessage profitabilityErrorMessage : profitabilityErrorMessageSet) {
					if (profitabilityErrorMessage.getResourceKey() != null) {
						localizedProfitabilityErrorSet.add(profitabilityErrorMessage);
					}

					getLog().error(key + " : " + profitabilityErrorMessage.getDefaultMessage());
				}

				if (!localizedProfitabilityErrorSet.isEmpty()) {
					localizedErrorCodeMap.put(key, localizedProfitabilityErrorSet);
				}
			}

			if (mandant != null) {
				scheduleProfitabilityStudyStatusUpdate(
						aSessionUser,
						mandant,
						null,
						profitabilityStudyStatusUpdateData.getProtocolCode(),
						profitabilityStudyStatusUpdateData.getProfitabilityStudyId(),
						profitabilityStudyStatusUpdateData.getProfitabilityStudyCode(),
						errorCodeMap.isEmpty(),
						errorCode,
						localizedErrorCodeMap);
			}
		}
	}

	/**
	 * Schedules the async process for calling profitability study status update
	 *
	 * @param aSessionUser session user
	 * @param aMandant mandant
	 * @param aCustomerCode customer code
	 * @param aProtocolCode protocol code
	 * @param aProfitabilityStudyId profitability study id
	 * @param aProfitabilityStudyCode profitability study code
	 * @param aSuccess success
	 * @param aErrorCode error code
	 * @param aLocalizedErrorMessageMap localized error message map
	 */

	private void scheduleProfitabilityStudyStatusUpdate(
			BCiSessionUser aSessionUser,
			BCnMandant aMandant,
			String aCustomerCode,
			String aProtocolCode,
			BCcDataId aProfitabilityStudyId,
			String aProfitabilityStudyCode,
			boolean aSuccess,
			String aErrorCode,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aLocalizedErrorMessageMap) {

		getAsyncProcessExecutor().createAsyncProcessTask((BCiCommonAsyncProcessTaskExecutor.BCiAsyncProcessTaskExecutorCommand<BCcDataId>) aProcessTask -> {

					if (aProfitabilityStudyId != null) {

						/* PSAFSI-1356 The update of messages was moved to the new process. The transaction was already closed.
						 * !!! This can be critical for the UNIT TESTS because this process is not under the UNIT TEST control !!!
						 * It's not any problem now because there is no data to be stored */

						getTransactionalConcurrencyMediator().execute(
								() -> saveProfitabilityStudyErrorMessages(aProfitabilityStudyId, aLocalizedErrorMessageMap),
								BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
								"Update of the profitability study error messages.");
					}

					try {
						/* The delay was modified within the PSAFSI-2936 task */
						Thread.sleep(BCsDateTimeUtils.MILLISECONDS_PER_SECOND * 3);
					}
					catch (InterruptedException ex) {
						getLog().warn("Interrupted", ex);
						Thread.currentThread().interrupt();
					}

					BCiExternalContribProvider contribProvider = getExternalProviderManager().getContribProvider();
					if (aSuccess) {
						try {
							getTransactionalConcurrencyMediator().execute(
									() -> contribProvider.notifyProfitabilityStudyValidation(aProfitabilityStudyId),
									BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
									"Update of the profitability study error messages.");
						}
						catch (Throwable e) {
							getLog().error("Exception caught during notifying profitability study validation", e);
						}

						try {
							getTransactionalConcurrencyMediator().execute(
									() -> contribProvider.downloadProfitabilityStudyDealSheet(aSessionUser, aProfitabilityStudyId),
									BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
									"Donwload of the profitability study deal sheet.");
						}
						catch (Throwable e) {
							getLog().error("Donwload of the profitability study deal sheet failed", e);
						}

					}
					else {
						contribProvider.notifyProfitabilityStudyError(
								aMandant,
								aCustomerCode,
								aProtocolCode,
								aProfitabilityStudyCode,
								aErrorCode);
					}

				}
		);

	}

	private void saveProfitabilityStudyErrorMessages(
			BCcDataId aProfitabilityStudyId,
			Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aLocalizedErrorMessageMap) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(
				aProfitabilityStudyId,
				LockMode.PESSIMISTIC_WRITE);

		deleteProfitabilityStudyMessages(profitabilityStudyEO);
		if (aLocalizedErrorMessageMap.isEmpty()) {
			return;
		}

		for (Map.Entry<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> localizedErrorMessageEntry : aLocalizedErrorMessageMap.entrySet()) {

			List<BCcProfitabilityErrorMessage> localizedErrorMessageList = localizedErrorMessageEntry.getValue().stream()
					.filter(aProfitabilityErrorMessage -> aProfitabilityErrorMessage.getResourceKey() != null)
					.collect(Collectors.toList());

			int messageSortOrder = 1;
			for (BCcProfitabilityErrorMessage profitabilityErrorMessage : localizedErrorMessageList) {

				BCcProfitabilityStudyMessageEO profitabilityStudyMessageEO = new BCcProfitabilityStudyMessageEO();
				profitabilityStudyMessageEO.setProfitabilityStudy(profitabilityStudyEO);
				profitabilityStudyMessageEO.setMessageCode(localizedErrorMessageEntry.getKey().value());
				profitabilityStudyMessageEO.setMessageType(BCnMessageType.ERROR);
				profitabilityStudyMessageEO.setDefaultMessage(profitabilityErrorMessage.getDefaultMessage());
				profitabilityStudyMessageEO.setResourceKey(profitabilityErrorMessage.getResourceKey());
				profitabilityStudyMessageEO.setSortOrder(messageSortOrder++);
				protocolDAO.insertProfitabilityStudyMessage(profitabilityStudyMessageEO);

				List<Object> resourceParamList = profitabilityErrorMessage.getResourceParamList();
				if (!resourceParamList.isEmpty()) {
					int parameterSortOrder = 1;

					for (Object param : resourceParamList) {
						BCcProfitabilityStudyMessageParameterEO profitabilityStudyMessageParameterEO = new BCcProfitabilityStudyMessageParameterEO();
						profitabilityStudyMessageParameterEO.setProfitabilityStudyMessage(profitabilityStudyMessageEO);
						profitabilityStudyMessageParameterEO.setSortOrder(parameterSortOrder++);
						if (param.getClass().isAssignableFrom(Date.class)) {
							profitabilityStudyMessageParameterEO.setDateValue((Date) param);
						}
						else if (param.getClass().isAssignableFrom(Integer.class)) {
							profitabilityStudyMessageParameterEO.setIntegerValue((Integer) param);
						}
						else {
							profitabilityStudyMessageParameterEO.setStringValue(param.toString());
						}
						protocolDAO.insertProfitabilityStudyMessageParameter(profitabilityStudyMessageParameterEO);
					}
				}
			}
		}
	}

	private static final class BCcProfitabilityErrorMessage {

		private final String defaultMessage;

		private final BCiResourceKey resourceKey;

		private final List<Object> resourceParamList;

		private BCcProfitabilityErrorMessage(
				String aDefaultMessage,
				BCiResourceKey aResourceKey,
				List<Object> aResourceParamList) {
			defaultMessage = aDefaultMessage;
			resourceKey = aResourceKey;
			resourceParamList = aResourceParamList;
		}

		public String getDefaultMessage() {
			return defaultMessage;
		}

		public BCiResourceKey getResourceKey() {
			return resourceKey;
		}

		public List<Object> getResourceParamList() {
			return resourceParamList;
		}

		@Override
		public boolean equals(Object aO) {
			if (this == aO) {
				return true;
			}
			if (aO == null || getClass() != aO.getClass()) {
				return false;
			}
			BCcProfitabilityErrorMessage that = (BCcProfitabilityErrorMessage) aO;
			return Objects.equals(defaultMessage, that.defaultMessage) && Objects.equals(resourceKey, that.resourceKey)
					&& Objects.equals(resourceParamList, that.resourceParamList);
		}

		@Override
		public int hashCode() {
			return Objects.hash(defaultMessage, resourceKey, resourceParamList);
		}
	}

	private static final class BCcProtocolRequestCarModelOptionData implements BCiProtocolRequestCarModelOptionData {

		private final BCcDataId carModelOptionId;

		private final Boolean isCurrentSelected;

		private final BigDecimal currentDiscount;

		private final BigDecimal currentDiscountAmount;

		private final Boolean isSelected;

		private final BigDecimal discount;

		private final BigDecimal discountAmount;

		private final boolean isDeleted;

		private BCcProtocolRequestCarModelOptionData(
				BCcDataId aCarModelOptionId,
				Boolean aIsCurrentSelected, BigDecimal aCurrentDiscount,
				BigDecimal aCurrentDiscountAmount,
				Boolean aIsSelected, BigDecimal aDiscount,
				BigDecimal aDiscountAmount,
				boolean aIsDeleted) {
			carModelOptionId = aCarModelOptionId;
			isCurrentSelected = aIsCurrentSelected;

			currentDiscount = aCurrentDiscount;
			currentDiscountAmount = aCurrentDiscountAmount;
			isSelected = aIsSelected;
			discount = aDiscount;
			discountAmount = aDiscountAmount;
			isDeleted = aIsDeleted;
		}

		@Override
		public BCcDataId getCarModelOptionId() {
			return carModelOptionId;
		}

		@Override
		public Boolean getCurrentSelected() {
			return isCurrentSelected;
		}

		@Override
		public BigDecimal getCurrentDiscount() {
			return currentDiscount;
		}

		@Override
		public BigDecimal getCurrentDiscountAmount() {
			return currentDiscountAmount;
		}

		@Override
		public Boolean getSelected() {
			return isSelected;
		}

		@Override
		public BigDecimal getDiscount() {
			return discount;
		}

		@Override
		public BigDecimal getDiscountAmount() {
			return discountAmount;
		}

		@Override
		public Boolean getDeleted() {
			return isDeleted;
		}
	}

	private static final class BCcProtocolRequestCarModelVersionData implements BCiProtocolRequestCarModelVersionData {

		private final BCcDataId carModelVersionId;

		private final Boolean currentSelected;

		private final Integer currentCarCount;

		private final Boolean selected;

		private final Integer carCount;

		private final boolean isDeleted;

		private BCcProtocolRequestCarModelVersionData(
				BCcDataId aCarModelVersionId,
				Boolean aCurrentSelected,
				Integer aCurrentCarCount,
				Boolean aSelected,
				Integer aCarCount,
				boolean aIsDeleted) {
			carModelVersionId = aCarModelVersionId;
			currentSelected = aCurrentSelected;
			currentCarCount = aCurrentCarCount;
			selected = aSelected;
			carCount = aCarCount;
			isDeleted = aIsDeleted;
		}

		@Override
		public BCcDataId getCarModelVersionId() {
			return carModelVersionId;
		}

		@Override
		public Boolean getSelected() {
			return selected;
		}

		@Override
		public Boolean getCurrentSelected() {
			return currentSelected;
		}

		@Override
		public Integer getCurrentCarCount() {
			return currentCarCount;
		}

		@Override
		public Integer getCarCount() {
			return carCount;
		}

		@Override
		public Boolean getDeleted() {
			return isDeleted;
		}

	}

	private static final class BCcProfitabilityStudyStatusUpdateData {

		private final BCcDataId profitabilityStudyId;

		private final String profitabilityStudyCode;

		private final String protocolCode;

		private final Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> errorCodeMap;

		private BCcProfitabilityStudyStatusUpdateData(
				BCcDataId aProfitabilityStudyId,
				String aProfitabilityStudyCode,
				String aProtocolCode,
				Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap) {
			profitabilityStudyId = aProfitabilityStudyId;
			profitabilityStudyCode = aProfitabilityStudyCode;
			protocolCode = aProtocolCode;
			errorCodeMap = aErrorCodeMap;
		}

		public BCcDataId getProfitabilityStudyId() {
			return profitabilityStudyId;
		}

		public String getProfitabilityStudyCode() {
			return profitabilityStudyCode;
		}

		public String getProtocolCode() {
			return protocolCode;
		}

		public Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> getErrorCodeMap() {
			return errorCodeMap;
		}
	}

	private static class BCxStudySubmissionException extends RuntimeException {

		private static final long serialVersionUID = -71578649374067400L;

		private final Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> errorCodeMap;

		private final BCcDataId profitabilityStudyId;

		BCxStudySubmissionException(
				Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> aErrorCodeMap,
				BCcDataId aProfitabilityStudyId) {
			errorCodeMap = aErrorCodeMap;
			profitabilityStudyId = aProfitabilityStudyId;
		}

		public Map<BCnPpasStudySubmissionErrorType, Set<BCcProfitabilityErrorMessage>> getErrorCodeMap() {
			return errorCodeMap;
		}

		public BCcDataId getProfitabilityStudyId() {
			return profitabilityStudyId;
		}
	}

}