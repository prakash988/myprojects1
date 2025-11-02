package com.bcpraha.prj.psafs.bl.core.extsys.contrib;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.support.TransactionSynchronizationAdapter;
import org.springframework.transaction.support.TransactionSynchronizationManager;

import com.bcpraha.common.common.BCcgdDocumentOTO;
import com.bcpraha.common.common.BCiDocumentITO;
import com.bcpraha.common.common.BCigdDocumentOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.common.spring.common.async.BCiAsyncProcessTaskExecutor;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsFileUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.lib.customer.psa.ws.common.BCiUserBrandMarketContextTO;
import com.bcpraha.lib.customer.psa.ws.contrib.protocol.profitability.BCiContribResponsibilityStudyStatusUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.data.BCnStellantisBrand;
import com.bcpraha.lib.customer.psa.ws.pms.BCiCarModelEquipmentIdentification;
import com.bcpraha.lib.customer.psa.ws.pms.BCnCarModelDiscountType;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCcgdPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonCarModelMiscellaneousDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyCommonProtocolCarModelDetailDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCiPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.BCigdPpasStudyIdentificationTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCcgdPpasGetProfitabilityStudyDealSheetDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCcgdPpasProfitabilityStudyDealSheetDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasGetProfitabilityStudyDealSheetDataRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasGetProfitabilityStudyDealSheetDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCiPpasProfitabilityStudyDealSheetDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.dealsheet.BCigdPpasGetProfitabilityStudyDealSheetDataResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCcgdPpasStudyDeleteResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCiPpasStudyDeleteRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCiPpasStudyDeleteResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.delete.BCigdPpasStudyDeleteResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCcgdPpasStudyInitiationResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCiPpasStudyInitiationResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.initiation.BCigdPpasStudyInitiationResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.update.BCcgdPpasStudyStatusUpdateResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.update.BCiPpasStudyStatusUpdateDataTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.update.BCiPpasStudyStatusUpdateRequestTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.update.BCiPpasStudyStatusUpdateResponseTO;
import com.bcpraha.lib.customer.psa.ws.ppas.protocol.profitability.update.BCigdPpasStudyStatusUpdateResponseTO;
import com.bcpraha.lib.ws.BCcWsStreamingDataInputStreamDelegate;
import com.bcpraha.lib.ws.BCiWsStreamingData;
import com.bcpraha.lib.ws.to.common.BCcMoneyAmount;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.resource.BCsResourceUtils;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionCoreService;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.cml.contrib.BCiContribCommunicationProvider;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelVersionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyCarModelVersionOptionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.resource.BCcDocumentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcContribDummyCommunicationProvider}
 * </p>
 * <p>
 * Description: Contrib dummy communication provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.07.2021 14:10
 */
@SuppressWarnings("Duplicates")
public class BCcContribDummyCommunicationProvider implements BCiContribCommunicationProvider {

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiSessionCoreService sessionCoreService;

	@Autowired
	private BCiAsyncProcessTaskExecutor asyncProcessTaskExecutor;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	private static final Random RND = new Random();

	private BCiDaoManager getDaoManager() {
		return daoManager;
	}

	private BCiSessionUser getSessionUser() {
		return sessionCoreService.getSessionUser();
	}

	private BCiAsyncProcessTaskExecutor getAsyncProcessTaskExecutor() {
		return asyncProcessTaskExecutor;
	}

	private BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

	private BigDecimal generateRandomBigDecimal() {
		return new BigDecimal(BigInteger.valueOf(RND.nextInt(100000 - 10000) + 10000L), 2);
	}

	@Override
	public void updateProfitabilityStudyStatus(BCiContribResponsibilityStudyStatusUpdateRequestTO aContribResponsibilityStudyStatusUpdateRequestTO) {
		validateInput(aContribResponsibilityStudyStatusUpdateRequestTO);
	}

	@Override
	public BCiPpasStudyInitiationResponseTO initiateStudy(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasStudyInitiationRequestTO aPpasStudyInitiationRequestTO) {

		validateInput(aContextTO);
		validateInput(aPpasStudyInitiationRequestTO);

		int i = 0;
		List<BCiPpasStudyIdentificationTO> protocolStudySubmissionSuccessList = new ArrayList<>();
		for (BCiPpasStudyInitiationDataTO studyInitiationDataTO : aPpasStudyInitiationRequestTO.getStudyStatusInitiations()) {

			String studyCode = StringUtils.substring(
					studyInitiationDataTO.getProtocolId() + BCsCommonUtils.formatDateTime(BCsDateTimeUtils.createCurrentDate(), "yyMMddHHmmss",
							BCsLocaleContextHolder.getTimeZone(), BCsLocaleContextHolder.getLocale()) + i++,
					0,
					BCcgMetadata.DPR_PROFITABILITY_STUDY_ENTITY.PROFITABILITY_STUDY_CODE_LENGTH);

			processStudyInitiationData(
					studyCode,
					studyInitiationDataTO);

			BCigdPpasStudyIdentificationTO studyIdentificationTO = new BCcgdPpasStudyIdentificationTO();
			studyIdentificationTO.setProtocolId(studyInitiationDataTO.getProtocolId());
			studyIdentificationTO.setStudyId(studyCode);

			protocolStudySubmissionSuccessList.add(studyIdentificationTO);

			createDummyProfitabilityStudyDocument(studyInitiationDataTO.getProtocolId(), studyCode);
		}

		BCigdPpasStudyInitiationResponseTO studySubmissionResponseTO = new BCcgdPpasStudyInitiationResponseTO();
		studySubmissionResponseTO.setStudyInitiationFailures(List.of());
		studySubmissionResponseTO.setStudyInitiationSuccessIdentifications(protocolStudySubmissionSuccessList);

		return studySubmissionResponseTO;
	}

	private void processStudyInitiationData(
			String aStudyCode,
			BCiPpasStudyInitiationDataTO aStudyInitiationDataTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = resolveProfitabilityStudy(aStudyInitiationDataTO.getProtocolId());

		BCcProtocolEO protocolEO = profitabilityStudyEO.getProtocol();
		BCcProtocolRequestEO protocolRequestEO = profitabilityStudyEO.getProtocolRequest();

		BCcCurrencyEO currencyEO = profitabilityStudyEO.getProtocol().getMarket().getCurrency();

		profitabilityStudyEO.setProfitabilityStudyCode(aStudyCode);
		profitabilityStudyEO.setState(BCnProfitabilityStudyState.VALIDATED);
		profitabilityStudyEO.setCurrency(currencyEO);

		Date validSince = protocolRequestEO != null ? protocolRequestEO.getValidSince() : BCsDateTimeUtils.createCurrentDate();
		Date validUntil = protocolRequestEO != null ? protocolRequestEO.getEffectiveProtocolValidUntil() : protocolEO.getValidUntil();
		profitabilityStudyEO.setValidSince(BCsCommonUtils.normalizeValidSince(validSince));
		profitabilityStudyEO.setValidUntil(BCsCommonUtils.normalizeValidUntil(validUntil));
		profitabilityStudyEO.setAnnualPotentialCarCount(aStudyInitiationDataTO.getProtocolEstimatedPotentialAnnualCarVolume());

		profitabilityStudyEO.setEstimatedRbcvPercentage(BigDecimal.TEN);
		profitabilityStudyEO.setEstimatedRbcvPerCarAmount(generateRandomBigDecimal());
		profitabilityStudyEO.setTargetedRbcvAmount(generateRandomBigDecimal());

		profitabilityStudyEO.setBuybackProvisionPercentage(BigDecimal.TEN);
		profitabilityStudyEO.setBuybackProvisionAmount(generateRandomBigDecimal());

		profitabilityStudyEO.setExchangeRate(null);
		profitabilityStudyEO.setExpiredAt(null);

		BCcUserEO userEO = systemDAO.getUser(getSessionUser().getUserId(), LockMode.NONE);
		profitabilityStudyEO.setChangedBy(userEO);
		profitabilityStudyEO.setChangedAt(BCsDateTimeUtils.createCurrentDate());

		List<BCcProfitabilityStudyCarModelEO> profitabilityStudyCarModelList = new ArrayList<>(profitabilityStudyEO.getProfitabilityStudyCarModelCollection());
		profitabilityStudyCarModelList.forEach(protocolDAO::deleteProfitabilityStudyCarModel);
		protocolDAO.flush();

		if (protocolRequestEO == null) {
			updateProtocolCarModels(
					profitabilityStudyEO,
					protocolEO,
					aStudyInitiationDataTO.getStudyInitiationCarModelDiscountDataList());
		}
		else {
			updateProtocolRequestCarModels(
					profitabilityStudyEO,
					protocolRequestEO,
					aStudyInitiationDataTO.getStudyInitiationCarModelDiscountDataList());
		}
	}

	private BCcProfitabilityStudyEO resolveProfitabilityStudy(
			String aProtocolCode) {

		if (aProtocolCode == null) {
			throw new IllegalStateException("Protocol code missing");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.findProtocol(
				null,
				aProtocolCode);

		if (protocolEO == null) {
			throw new IllegalStateException("Protocol not found");
		}

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolEO.getProfitabilityStudyCollection().stream()
				.max(Comparator.comparing(BCcProfitabilityStudyEO::getCreatedAt))
				.orElse(null);

		if (profitabilityStudyEO == null) {
			throw new IllegalStateException("No study found!");
		}

		return profitabilityStudyEO;
	}

	protected BCcMarketMandantEO resolveMarketMandant(String aCountryIs2Code, BCnStellantisBrand aPsaBrand) {

		if (StringUtils.isEmpty(aCountryIs2Code) || aPsaBrand == null) {
			return null;
		}

		BCcMarketEO marketEO = resolveMarket(aCountryIs2Code);

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(marketEO, aPsaBrand);
		return marketMandantEO;
	}

	protected BCcMarketMandantEO resolveMarketMandant(BCcMarketEO aMarketEO, BCnStellantisBrand aPsaBrand) {

		if (aMarketEO == null) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcMarketMandantEO marketMandantEO = null;
		if (BCnStellantisBrand.PEUGEOT.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.PEUGEOT);
		}
		else if (BCnStellantisBrand.CITROEN.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.CITROEN);
		}
		else if (BCnStellantisBrand.DS.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.DS);
		}
		else if (BCnStellantisBrand.OPEL_VAUXHALL.equals(aPsaBrand)) {
			marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.OPEL);
			if (marketMandantEO == null) {
				marketMandantEO = systemDAO.findMarketMandant(aMarketEO.getMarketId(), BCnMandant.VAUXHALL);
			}
		}
		return marketMandantEO;

	}

	protected BCcMarketEO resolveMarket(String aCountryIs2Code) {
		if (StringUtils.isEmpty(aCountryIs2Code)) {
			return null;
		}

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketEO marketEO = systemDAO.getMarketByCountryIso2Code(aCountryIs2Code);
		return marketEO;
	}

	private void updateProtocolCarModels(
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			BCcProtocolEO aProtocolEO,
			List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> aProtocolCarModelDataList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolEO.getProtocolBaseCondition();
		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(aProtocolEO.getProtocolId(), null, false);
		Map<BCcDataId, BCcProtocolCarModelEO> protocolCarModelMap = protocolCarModelList.stream()
				.collect(Collectors.toMap(
						e -> e.getProtocolBaseConditionCarModel().getProtocolBaseConditionCarModelId(),
						e -> e));

		for (BCiPpasStudyCommonProtocolCarModelDetailDataTO protocolCarModelDataTO : aProtocolCarModelDataList) {

			String carModelCode = protocolCarModelDataTO.getCarModelCode();
			BCcDataId protocolBaseConditionCarModelId = protocolCoreService.findProtocolBaseConditionCarModel(
					protocolBaseConditionEO.getProtocolBaseConditionId(),
					carModelCode,
					aProtocolEO.getProtocolId());

			if (protocolBaseConditionCarModelId == null) {
				continue;
			}

			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
					protocolBaseConditionCarModelId,
					LockMode.NONE);
			BCcProtocolCarModelEO protocolCarModelEO = protocolCarModelMap.remove(protocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());

			if (protocolCarModelEO == null) {
				continue;
			}

			// removed changes in protocolCarModelEO

			BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = createProfitabilityStudyCarModel(
					protocolCarModelDataTO,
					aProfitabilityStudyEO,
					protocolBaseConditionCarModelEO.getCarModel());
			protocolCarModelEO.setProfitabilityStudyCarModel(profitabilityStudyCarModelEO);

			// removed protocol car model options update
			updateProtocolCarModelVersions(protocolCarModelEO, protocolCarModelDataTO.getVersions());
		}

		protocolDAO.flush();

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

	private void updateProtocolCarModelVersions(
			BCcProtocolCarModelEO aProtocolCarModelEO,
			List<BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO> aVersionDataList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

		for (BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO versionDataTO : aVersionDataList) {

			//removed car model version update
			BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.findExternalCarModelVersion(
					aProtocolCarModelEO.getProtocol().getMarketMandantId(),
					versionDataTO.getLcdv16Code());

			updateVersionOptions(versionDataTO, aProtocolCarModelEO.getProfitabilityStudyCarModel(), externalCarModelVersionEO);
		}
	}

	private void updateProtocolRequestCarModels(
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			BCcProtocolRequestEO aProtocolRequestEO,
			List<BCiPpasStudyCommonProtocolCarModelDetailDataTO> aProtocolCarModelDataList) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		Map<BCcDataId, BCiPpasStudyCommonProtocolCarModelDetailDataTO> protocolCarModelDataMap = new HashMap<>();
		for (BCiPpasStudyCommonProtocolCarModelDetailDataTO protocolCarModelDataTO : aProtocolCarModelDataList) {
			BCcDataId protocolRequestCarModelId = protocolCoreService.findProtocolRequestCarModel(
					aProtocolRequestEO.getProtocolRequestId(),
					protocolCarModelDataTO.getCarModelCode());

			if (protocolRequestCarModelId == null) {
				BCcDataId protocolBaseConditionCarModelId = protocolCoreService.findProtocolBaseConditionCarModel(
						aProtocolRequestEO.getProtocolBaseCondition().getProtocolBaseConditionId(),
						protocolCarModelDataTO.getCarModelCode(),
						aProtocolRequestEO.getProtocol().getProtocolId());

				if (protocolBaseConditionCarModelId == null) {
					continue;
				}

				protocolRequestCarModelId = protocolCoreService.addProtocolRequestCarModel(
						aProtocolRequestEO.getProtocolRequestId(),
						protocolBaseConditionCarModelId);
			}

			protocolCarModelDataMap.put(protocolRequestCarModelId, protocolCarModelDataTO);
		}

		//protocol request car models update removed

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

			for (BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO versionDataTO : protocolCarModelDataTO.getVersions()) {
				BCcExternalCarModelVersionEO externalCarModelVersionEO = carModelDAO.findExternalCarModelVersion(
						aProtocolRequestEO.getProtocol().getMarketMandant().getMarketMandantId(),
						versionDataTO.getLcdv16Code());
				if (externalCarModelVersionEO == null) {
					continue;
				}
				updateVersionOptions(versionDataTO, profitabilityStudyCarModelEO, externalCarModelVersionEO);
			}

		});

		protocolDAO.flush();
	}

	private void updateVersionOptions(
			BCiPpasStudyCommonCarModelDiscountVersionDetailDataTO aVersionDatTO,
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
			BCiPpasStudyCommonProtocolCarModelDetailDataTO aProtocolCarModelDataTO,
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			BCcCarModelEO aCarModelEO) {

		BCcProfitabilityStudyCarModelEO profitabilityStudyCarModelEO = new BCcProfitabilityStudyCarModelEO();
		profitabilityStudyCarModelEO.setProfitabilityStudy(aProfitabilityStudyEO);
		profitabilityStudyCarModelEO.setCarModel(aCarModelEO);
		profitabilityStudyCarModelEO.setCarCount(aProtocolCarModelDataTO.getCarModelEstimatedPotentialAnnualCarVolume().intValue());
		profitabilityStudyCarModelEO.setDiscountType(convertDiscountType(aProtocolCarModelDataTO.getDiscountType()));
		profitabilityStudyCarModelEO.setDiscount(aProtocolCarModelDataTO.getDiscount().getPercent());
		profitabilityStudyCarModelEO.setDiscountAmount(resolveAmountValue(aProtocolCarModelDataTO.getDiscount().getMoneyAmount()));

		profitabilityStudyCarModelEO.setEstimatedRbcvPerCarPercentage(BigDecimal.TEN);
		profitabilityStudyCarModelEO.setEstimatedRbcvPerCarAmount(generateRandomBigDecimal());
		profitabilityStudyCarModelEO.setTargetedRbcvPerCarAmount(generateRandomBigDecimal());

		updateCarModelMiscellaneousData(profitabilityStudyCarModelEO, aProtocolCarModelDataTO.getMiscellaneous());
		updateCarModelVariedPriceData(profitabilityStudyCarModelEO);
		updateCarModelBuybackData(profitabilityStudyCarModelEO);

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		profitabilityStudyCarModelEO = protocolDAO.insertProfitabilityStudyCarModel(
				profitabilityStudyCarModelEO);

		return profitabilityStudyCarModelEO;
	}

	private void updateCarModelMiscellaneousData(
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO,
			BCiPpasStudyCommonCarModelMiscellaneousDataTO aCarModelMiscellaneousDataTO) {

		aProfitabilityStudyCarModelEO.setServiceContractMaintenanceAmount(generateRandomBigDecimal());
		aProfitabilityStudyCarModelEO.setTransportationCost(generateRandomBigDecimal());
		aProfitabilityStudyCarModelEO.setSubsidingOfFinancingRate(generateRandomBigDecimal());
		aProfitabilityStudyCarModelEO.setWarrantyConditionsAmount(generateRandomBigDecimal());

		aProfitabilityStudyCarModelEO.setOtherSubsidiaryBonusPercentage(null);
		aProfitabilityStudyCarModelEO.setOtherSubsidiaryBonusAmount(generateRandomBigDecimal());

		aProfitabilityStudyCarModelEO.setPerformancePrimePercentage(null);
		aProfitabilityStudyCarModelEO.setPerformancePrimeAmount(generateRandomBigDecimal());
	}

	private void updateCarModelVariedPriceData(
			BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO) {

		aProfitabilityStudyCarModelEO.setVariedPrice(generateRandomBigDecimal());

		aProfitabilityStudyCarModelEO.setVariedPriceDiscount(null);
		aProfitabilityStudyCarModelEO.setVariedPriceDiscountAmount(generateRandomBigDecimal());

	}

	private void updateCarModelBuybackData(BCcProfitabilityStudyCarModelEO aProfitabilityStudyCarModelEO) {

		aProfitabilityStudyCarModelEO.setProvisionPercentage(null);
		aProfitabilityStudyCarModelEO.setProvisionAmount(generateRandomBigDecimal());

		aProfitabilityStudyCarModelEO.setResidualValuePercentage(generateRandomBigDecimal());
		aProfitabilityStudyCarModelEO.setSpecificDegradationPercentage(generateRandomBigDecimal());
		aProfitabilityStudyCarModelEO.setOriginallyForecastedPrice(generateRandomBigDecimal());

		aProfitabilityStudyCarModelEO.setMinimalRetentionInMonths(RND.nextInt(24));
		aProfitabilityStudyCarModelEO.setMaximalMileage(RND.nextInt(50000));

	}

	private BigDecimal resolveAmountValue(BCcMoneyAmount aMoneyAmount) {
		return aMoneyAmount == null ? null : aMoneyAmount.getValue();
	}

	@Override
	public BCiPpasStudyDeleteResponseTO deleteStudy(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasStudyDeleteRequestTO aPpasStudyDeleteRequestTO) {
		validateInput(aContextTO);
		validateInput(aPpasStudyDeleteRequestTO);

		BCigdPpasStudyDeleteResponseTO ppasStudyDeleteResponseTO = new BCcgdPpasStudyDeleteResponseTO();
		ppasStudyDeleteResponseTO.setStudyDeleteSuccessIdentifications(aPpasStudyDeleteRequestTO.getIdentificationsOfStudiesForDelete());
		ppasStudyDeleteResponseTO.setStudyDeleteFailures(Collections.emptyList());

		return ppasStudyDeleteResponseTO;
	}

	@Override
	public BCiPpasStudyStatusUpdateResponseTO updateStudyStatus(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasStudyStatusUpdateRequestTO aPpasStudyStatusUpdateRequestTO) {
		validateInput(aContextTO);
		validateInput(aPpasStudyStatusUpdateRequestTO);

		List<BCiPpasStudyIdentificationTO> studyIdentificationList = aPpasStudyStatusUpdateRequestTO.getStudyStatusUpdates().stream()
				.map(BCiPpasStudyStatusUpdateDataTO::getStudyIdentification)
				.collect(Collectors.toList());

		BCigdPpasStudyStatusUpdateResponseTO ppasStudyStatusUpdateResponseTO = new BCcgdPpasStudyStatusUpdateResponseTO();
		ppasStudyStatusUpdateResponseTO.setStudyUpdateSuccessIdentifications(studyIdentificationList);
		ppasStudyStatusUpdateResponseTO.setStudyUpdateFailures(Collections.emptyList());

		return ppasStudyStatusUpdateResponseTO;
	}

	private void createDummyProfitabilityStudyDocument(String aProtocolCode, String aProfitabilityStudyCode) {

		if (StringUtils.isEmpty(aProfitabilityStudyCode)) {
			return;
		}

		TransactionSynchronizationManager.registerSynchronization(new TransactionSynchronizationAdapter() {

			@Override
			public void afterCommit() {
				getAsyncProcessTaskExecutor().createAsyncProcessTask(aProcessTask -> {

					try {
						Thread.sleep(BCsDateTimeUtils.MILLISECONDS_PER_SECOND * 30);
					}
					catch (InterruptedException aE) {
						throw new RuntimeException(aE);
					}

					getTransactionalConcurrencyMediator().execute(() -> {

						BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
						BCcProtocolEO protocolEO = protocolDAO.findProtocol(null, aProtocolCode);
						if (protocolEO == null) {
							return;
						}

						BCcProfitabilityStudyEO profitabilityStudyEO = protocolEO.getCurrentProfitabilityStudy();
						if (profitabilityStudyEO == null || !BCsObjectUtils.objectsEqual(
								profitabilityStudyEO.getProfitabilityStudyCode(),
								aProfitabilityStudyCode)) {
							return;
						}

						BCigdDocumentOTO documentOTO = new BCcgdDocumentOTO();
						documentOTO.setDocumentData(new byte[] {});
						documentOTO.setDocumentExtension("xlsx");
						documentOTO.setDocumentName("dummy");

						final BCiDocumentITO documentForInsert = BCsFileUtils.createDocumentForInsert(documentOTO);
						BCcDocumentEO documentEO = BCsResourceUtils.insertDocument(daoManager, documentForInsert, false);

						profitabilityStudyEO.setDealSheetDocument(documentEO);

					}, BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND, "test");

				});
			}
		});

	}

	@Override
	public BCiPpasGetProfitabilityStudyDealSheetDataResponseTO getProfitabilityStudyDealSheetData(
			BCiUserBrandMarketContextTO aContextTO,
			BCiPpasGetProfitabilityStudyDealSheetDataRequestTO aPpasGetProfitabilityStudyDealSheetDataRequestTO) {

		List<BCiPpasProfitabilityStudyDealSheetDataTO> profitabilityStudyDealSheetDataList = new ArrayList<>();
		for (BCiPpasStudyIdentificationTO studyIdentificationsOfRequestedDealSheet : aPpasGetProfitabilityStudyDealSheetDataRequestTO.getStudyIdentificationsOfRequestedDealSheets()) {

			BCiWsStreamingData wsStreamingData = new BCcWsStreamingDataInputStreamDelegate(() -> {
				Workbook workbook = WorkbookFactory.create(true);

				ByteArrayOutputStream bos = new ByteArrayOutputStream();
				workbook.write(bos);
				byte[] data = bos.toByteArray();
				InputStream is = new ByteArrayInputStream(data);
				return is;
			});

			BCcgdPpasProfitabilityStudyDealSheetDataTO ppasProfitabilityStudyDealSheetDataTO = new BCcgdPpasProfitabilityStudyDealSheetDataTO();
			ppasProfitabilityStudyDealSheetDataTO.setDealSheetDataContent(wsStreamingData);
			ppasProfitabilityStudyDealSheetDataTO.setStudyIdentification(studyIdentificationsOfRequestedDealSheet);

			profitabilityStudyDealSheetDataList.add(ppasProfitabilityStudyDealSheetDataTO);
		}

		BCigdPpasGetProfitabilityStudyDealSheetDataResponseTO ppasGetProfitabilityStudyDealSheetDataResponseTO = new BCcgdPpasGetProfitabilityStudyDealSheetDataResponseTO();
		ppasGetProfitabilityStudyDealSheetDataResponseTO.setStudyDealSheetDataFailures(List.of());
		ppasGetProfitabilityStudyDealSheetDataResponseTO.setStudyDealSheetDataSuccesses(profitabilityStudyDealSheetDataList);

		return ppasGetProfitabilityStudyDealSheetDataResponseTO;
	}

	private void validateInput(BCiSmartDataObject aSmartDataObject) {
		if (aSmartDataObject == null) {
			throw new IllegalArgumentException("Input can not be null!");
		}
		aSmartDataObject.checkSmartDataObjectValidity();
	}
}
