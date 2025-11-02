package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import javax.annotation.PostConstruct;
import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import javax.validation.Validator;
import javax.validation.ValidatorFactory;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.common.util.datatype.BCcMonthYear;
import com.bcpraha.common.util.datatype.BCsCalendarUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.lib.customer.psa.ws.common.BCcgdPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCiPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.common.BCigdPsaErrorTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.BCiSolicitationServerBusinessEndpoint;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.BCxServerSolicitationQueryException;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.BCxServerSolicitationSubmissionException;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCcgdSolicitationStateTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCarModelDiscountTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerAddressTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerBranchTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerCarPoolBrandSegmentTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerCarPoolTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerContactPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationCustomerTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationDealerPersonTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationFinancingTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationStateTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCiSolicitationTechnicalInfoTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.common.BCnSolicitationState;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCiSolicitationQueryRequestTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCiSolicitationSubmissionRequestTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.input.BCiSolicitationSubmissionTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCcgdSolicitationDetailTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCcgdSolicitationQueryResponseTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCcgdSolicitationSubmissionResponseTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCiSolicitationDetailTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCiSolicitationQueryResponseTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCiSolicitationSubmissionResponseTO;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationQueryErrorCode;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationQueryResponseType;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationSubmissionErrorCode;
import com.bcpraha.lib.customer.psa.ws.sdh.protocol.solicitation.output.BCnSolicitationSubmissionResponseType;
import com.bcpraha.lib.ws.soap.BCnWsSoap11FaultCategory;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.common.BCnEmailSupportType;
import com.bcpraha.prj.psafs.bl.common.common.BCnNoEmailReason;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerBuyPhaseState;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerCareType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationKind;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerRelationType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolFinancingType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;
import com.bcpraha.prj.psafs.bl.common.system.BCnSalesAreaType;
import com.bcpraha.prj.psafs.bl.common.system.BCnUserOriginType;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.dealer.BCiDealerCoreService;
import com.bcpraha.prj.psafs.bl.core.extsys.BCnExternalSystemNotificationType;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService.BCiProtocolRequestAssignmentData;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.BCcPsaDefServerBusinessEndpoint;
import com.bcpraha.prj.psafs.bl.facade.customer.BCiCustomerTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.request.BCcProtocolRequestCarModelCreationData;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.BCcProtocolSolicitationResolver;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoConsts;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelSetItemEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiExternalLibraryItemEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcConsentToPersonalDataProcessingEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBranchEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerBusinessTypeEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerCategoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRelationEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerTrafficLightEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarPoolProfileEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestContactPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestDealerPersonEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestSolicitationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketCountryEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalesAreaRelationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSalutationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProtocolSolicitationServerBusinessEndpoint}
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
public class BCcProtocolSolicitationServerBusinessEndpoint extends BCcPsaDefServerBusinessEndpoint
		implements BCiSolicitationServerBusinessEndpoint {

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiDealerCoreService dealerCoreService;

	@Autowired
	private BCcProtocolSolicitationQueryTOHelper protocolSolicitationQueryTOHelper;

	@Autowired
	private BCcProtocolSolicitationSubmissionTOHelper protocolSolicitationSubmissionTOHelper;

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiCustomerTOResolver customerTOResolver;

	@Autowired
	private BCcProtocolSolicitationResolver protocolSolicitationResolver;

	private Validator validator;

	@PostConstruct
	protected void initValidator() {
		ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
		validator = factory.getValidator();
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_REQUEST_SOLICITATION)
	public BCiSolicitationQueryResponseTO querySolicitation(BCiSolicitationQueryRequestTO aSolicitationQueryRequestTO)
			throws BCxServerSolicitationQueryException {

		BCcDataId dealerId = resolveDealerId(aSolicitationQueryRequestTO);
		if (dealerId == null) {
			throw createSolicitationQueryException(BCnSolicitationQueryErrorCode.DEALER_NOT_FOUND);
		}

		List<BCcProtocolRequestSolicitationEO> protocolRequestSolicitationList = resolveProtocolRequestSolicitationList(
				dealerId,
				aSolicitationQueryRequestTO.getSolicitationState(),
				aSolicitationQueryRequestTO.getCustomerNationalIdentificationCode(),
				BCsDateUtils.toDate(aSolicitationQueryRequestTO.getMinimumSolicitationCreationDate()));

		List<BCiSolicitationDetailTO> solicitationDetailList = protocolRequestSolicitationList.stream().map(e -> {
			BCiSolicitationStateTO solicitationStateTO = protocolSolicitationQueryTOHelper.fillSolicitationStateTO(
					new BCcgdSolicitationStateTO(), e, resolveSolicitationState(e));

			BCiSolicitationDetailTO solicitationDetailTO = protocolSolicitationQueryTOHelper.fillSolicitationDetailTO(
					new BCcgdSolicitationDetailTO(),
					e,
					solicitationStateTO);
			return solicitationDetailTO;
		}).collect(Collectors.toList());

		BCiSolicitationQueryResponseTO solicitationQueryResponseTO = protocolSolicitationQueryTOHelper.fillSolicitationQueryResponseTO(
				new BCcgdSolicitationQueryResponseTO(),
				BCnSolicitationQueryResponseType.COMPLETE_RESPONSE,
				solicitationDetailList);

		return solicitationQueryResponseTO;
	}

	private BCcDataId resolveDealerId(BCiSolicitationQueryRequestTO aSolicitationQueryRequestTO) {

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(aSolicitationQueryRequestTO);
		if (marketMandantEO == null) {
			return null;
		}

		if (StringUtils.isEmpty(aSolicitationQueryRequestTO.getDealerPdvCode())) {
			return null;
		}

		BCcDataId dealerId = dealerCoreService.findDealer(
				marketMandantEO.getMarketMandantId(),
				aSolicitationQueryRequestTO.getDealerPdvCode(),
				null,
				null);
		return dealerId;
	}

	private BCcMarketMandantEO resolveMarketMandant(BCiSolicitationQueryRequestTO aSolicitationQueryRequestTO) {

		if (aSolicitationQueryRequestTO == null) {
			return null;
		}

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(
				aSolicitationQueryRequestTO.getSolicitationCountryIso2Code(),
				aSolicitationQueryRequestTO.getSolicitationBrand());

		return marketMandantEO;
	}

	private List<BCcProtocolRequestSolicitationEO> resolveProtocolRequestSolicitationList(
			BCcDataId aDealerId,
			BCnSolicitationState aSolicitationState,
			String aCustomerNationalIdent,
			Date aCreatedAtStartDate) {

		BCnProtocolRequestState protocolRequestState = null;
		if (aSolicitationState != null) {
			protocolRequestState = resolveRequestState(aSolicitationState);
			if (protocolRequestState == null) {
				return Collections.emptyList();
			}
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		String customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(aCustomerNationalIdent);

		List<BCcProtocolRequestSolicitationEO> protocolRequestSolicitationList = protocolDAO.getProtocolRequestSolicitationList(
				null,
				aDealerId,
				null,
				customerNationalIdent,
				protocolRequestState,
				null,
				aCreatedAtStartDate,
				null,
				false,
				null);
		return protocolRequestSolicitationList;
	}

	private BCnProtocolRequestState resolveRequestState(BCnSolicitationState aSolicitationState) {

		if (aSolicitationState == null) {
			return null;
		}

		if (BCnSolicitationState.WAITING_FOR_ASSIGNMENT.equals(aSolicitationState)) {
			return BCnProtocolRequestState.INITIALIZATION;
		}
		else if (BCnSolicitationState.IN_PROGRESS.equals(aSolicitationState)) {
			return BCnProtocolRequestState.WAITING;
		}
		else if (BCnSolicitationState.REJECTED.equals(aSolicitationState)) {
			return BCnProtocolRequestState.REJECTED;
		}
		else if (BCnSolicitationState.CONVERTED_INTO_LOCAL_PROTOCOL.equals(aSolicitationState)
				|| BCnSolicitationState.ASSOCIATED_WITH_NATIONAL_PROTOCOL.equals(aSolicitationState)) {
			return BCnProtocolRequestState.APPROVED;
		}
		else {
			throw new IllegalStateException("Unknown Solicitation state " + aSolicitationState + "!");
		}
	}

	private BCnSolicitationState resolveSolicitationState(BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO) {
		BCnProtocolRequestState protocolRequestState = aProtocolRequestSolicitationEO.getProtocolRequestState();

		if (BCnProtocolRequestState.CREATED.equals(protocolRequestState)
				|| BCnProtocolRequestState.INITIALIZATION.equals(protocolRequestState)) {
			return BCnSolicitationState.WAITING_FOR_ASSIGNMENT;
		}
		else if (BCnProtocolRequestState.WAITING.equals(protocolRequestState)
				|| BCnProtocolRequestState.WAITING_FOR_FINANCE.equals(protocolRequestState)
				|| BCnProtocolRequestState.APPROVED_BY_FINANCE.equals(protocolRequestState)
				|| BCnProtocolRequestState.DENIED_BY_FINANCE.equals(protocolRequestState)) {
			return BCnSolicitationState.IN_PROGRESS;
		}
		else if (BCnProtocolRequestState.REJECTED.equals(protocolRequestState)) {
			return BCnSolicitationState.REJECTED;
		}
		else if (BCnProtocolRequestState.APPROVED.equals(protocolRequestState)) {
			BCcProtocolEO protocolEO = aProtocolRequestSolicitationEO.getProtocol();
			BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

			return BCnProtocolLevel.NATIONAL.equals(protocolTypeEO.getProtocolLevel())
					? BCnSolicitationState.ASSOCIATED_WITH_NATIONAL_PROTOCOL
					: BCnSolicitationState.CONVERTED_INTO_LOCAL_PROTOCOL;
		}
		else {
			throw new IllegalStateException("Unknown protocol request state " + protocolRequestState + "!");
		}
	}

	private BCxServerSolicitationQueryException createSolicitationQueryException(BCnSolicitationQueryErrorCode aErrorCode) {
		BCigdPsaErrorTO<BCnSolicitationQueryErrorCode> solicitationQueryErrorTO = protocolSolicitationQueryTOHelper.fillSolicitationQueryErrorTO(
				new BCcgdPsaErrorTO<>(),
				aErrorCode);
		return new BCxServerSolicitationQueryException(
				"Errors by querying solicitations resolved.",
				BCnWsSoap11FaultCategory.SERVER_ERROR,
				List.of(solicitationQueryErrorTO));
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.CREATE_PROTOCOL_REQUEST_SOLICITATION)
	public BCiSolicitationSubmissionResponseTO submitSolicitation(BCiSolicitationSubmissionRequestTO aSolicitationSubmissionRequestTO)
			throws BCxServerSolicitationSubmissionException {

		BCiSessionUser sessionUser = getSessionUser();

		BCcProtocolRequestSolicitationData protocolSolicitationData = validateProtocolSolicitation(
				sessionUser,
				aSolicitationSubmissionRequestTO);
		Map<BCnSolicitationSubmissionErrorCode, Set<String>> errorCodeMap = protocolSolicitationData.getErrorHolder().getErrorCodeMap();

		if (!errorCodeMap.isEmpty()) {
			List<BCiPsaErrorTO<BCnSolicitationSubmissionErrorCode>> submissionErrorList = errorCodeMap.entrySet().stream()
					.map(e -> {

						BCnSolicitationSubmissionErrorCode errorCode = e.getKey();
						Set<String> messageSet = e.getValue();

						logValidationErrors(aSolicitationSubmissionRequestTO, errorCode, messageSet);
						return protocolSolicitationSubmissionTOHelper.fillSolicitationSubmissionErrorTO(
								new BCcgdPsaErrorTO<>(),
								errorCode,
								messageSet);

					}).collect(Collectors.toList());
			throw new BCxServerSolicitationSubmissionException(
					"Errors encountered during the evaluation submitting",
					BCnWsSoap11FaultCategory.SERVER_ERROR,
					submissionErrorList);
		}

		processProtocolSolicitation(sessionUser, aSolicitationSubmissionRequestTO.getSubmissionSolicitation(), protocolSolicitationData);

		BCiSolicitationSubmissionResponseTO solicitationSubmissionResponseTO = protocolSolicitationSubmissionTOHelper.fillSolicitationSubmissionResponseTO(
				new BCcgdSolicitationSubmissionResponseTO(),
				BCnSolicitationSubmissionResponseType.REQUEST_TAKEN_INTO_ACCOUNT);

		return solicitationSubmissionResponseTO;
	}

	private BCcProtocolRequestSolicitationData validateProtocolSolicitation(
			BCiSessionUser aSessionUser,
			BCiSolicitationSubmissionRequestTO aSolicitationSubmissionRequestTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiSolicitationSubmissionTO submissionSolicitationTO = aSolicitationSubmissionRequestTO.getSubmissionSolicitation();
		BCiSolicitationTechnicalInfoTO technicalInformationTO = submissionSolicitationTO.getTechnicalInformation();
		BCiSolicitationCustomerTO customerTO = submissionSolicitationTO.getCustomer();

		BCcProtocolRequestSolicitationErrorHolder errorHolder = new BCcProtocolRequestSolicitationErrorHolder();

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(technicalInformationTO);
		if (marketMandantEO == null) {
			errorHolder.appendError(
					BCnSolicitationSubmissionErrorCode.DEALER_NOT_FOUND,
					"The country/brand combination is not supported [" + technicalInformationTO.getSolicitationCountryIso2Code() + "/"
							+ technicalInformationTO.getSolicitationForPsaBrand().getCode() + "]");

			return new BCcProtocolRequestSolicitationData(
					errorHolder,
					null,
					null,
					null,
					false,
					null,
					null,
					null,
					null,
					null,
					null,
					null,
					null);
		}

		Calendar calendar = BCsCalendarUtils.getCalendarInstance(aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale());
		calendar.add(Calendar.DATE, 1);

		Date validSince = normalizeValidSince(calendar.getTime());

		BCcDealerEO dealerEO = validateDealer(aSolicitationSubmissionRequestTO, marketMandantEO, errorHolder);
		BCcSalesAreaEO salesAreaEO = validateSalesArea(aSolicitationSubmissionRequestTO, dealerEO, errorHolder);
		BCcCustomerEO customerEO = validateCustomer(customerTO, marketMandantEO, validSince, errorHolder);
		Map<String, BCcCarModelEO> carModelMap = validateCarModels(
				marketMandantEO,
				submissionSolicitationTO.getDemandedDiscounts(),
				errorHolder);
		validateCustomerCarPool(submissionSolicitationTO.getCustomerCarPool(), errorHolder);

		/* Validate protocol data */
		BCcUserEO dealerUserEO = resolveUser(aSessionUser, submissionSolicitationTO.getDealerPerson());

		BCcDataModificationContext modificationContext = new BCcDataModificationContext(dealerUserEO.getUserId(), daoManager);

		String promoCode = submissionSolicitationTO.getPromoCode();

		BCcPromoCodeEO promoCodeEO = StringUtils.isNotEmpty(promoCode) ? protocolDAO.findPromoCode(
				marketMandantEO.getMarketMandantId(),
				promoCode,
				validSince) : null;
		BCcProtocolEO protocolEO = null;
		BCcProtocolBaseConditionEO protocolBaseConditionEO = null;
		boolean protocolResetNecessary = false;

		if (promoCodeEO == null) {
			errorHolder.appendError(
					BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
					"The promocode [" + promoCode + "] is not defined in the system.");
		}
		else {
			BCiProtocolRequestAssignmentData protocolRequestAssignmentData = protocolCoreService.resolveProtocolRequestAssignmentData(
					customerEO != null ? customerEO.getCustomerId() : null,
					marketMandantEO.getMarketMandantId(),
					null,
					BCnProtocolLevel.LOCAL,
					BCnProtocolSalesType.INDIRECT,
					List.of(promoCodeEO.getPromoCodeId()),
					validSince,
					true);

			if (protocolRequestAssignmentData.isValid()) {
				if (protocolRequestAssignmentData.getProtocolId() != null) {
					protocolEO = protocolDAO.getProtocol(protocolRequestAssignmentData.getProtocolId(), LockMode.NONE);
					BCnProtocolState protocolState = protocolEO.getProtocolState();
					protocolResetNecessary = BCnProtocolState.REFUSED.equals(protocolState);

					if (!BCnDataOriginType.APPLICATION.equals(protocolEO.getOriginType())) {
						errorHolder.appendError(
								BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
								"You cannot create this solicitation, because it affects an outdated protocol, Please inform your ZM and let him create a new protocol.");
					}
				}
				if (protocolRequestAssignmentData.getProtocolBaseConditionId() != null) {
					protocolBaseConditionEO = protocolDAO.getProtocolBaseCondition(
							protocolRequestAssignmentData.getProtocolBaseConditionId(),
							LockMode.NONE);
				}
			}
		}

		validateProtocolBehavior(promoCode, protocolEO, protocolBaseConditionEO, errorHolder);

		Date newProtocolValidUntil = null;
		if (protocolBaseConditionEO == null) {
			errorHolder.appendError(
					BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
					"No active base conditions have been found.");
		}
		else {
			if (!BCnDataOriginType.APPLICATION.equals(protocolBaseConditionEO.getOriginType())) {
				errorHolder.appendError(
						BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
						"You cannot create this solicitation, only old base conditions have been found. Please inform your ZM and let him create a new base conditions.");
			}

			if (protocolEO == null || protocolResetNecessary) {
				List<BCcDataId> promoCodeList = List.of(promoCodeEO.getPromoCodeId());

				newProtocolValidUntil = protocolTOResolver.resolveDefaultProtocolValidUntil(
						customerEO,
						protocolEO,
						protocolBaseConditionEO,
						promoCodeList,
						validSince,
						null, protocolResetNecessary);
				try {
					protocolTOResolver.validateProtocolDatesAndPromoCodes(
							customerEO,
							marketMandantEO,
							protocolBaseConditionEO,
							protocolEO,
							validSince,
							newProtocolValidUntil,
							promoCodeList,
							BCnPermissionLevel.ENABLED,
							BCnPermissionLevel.ENABLED,
							BCnPermissionLevel.ENABLED,
							BCnPermissionLevel.ENABLED,
							null,
							true,
							true);
				}
				catch (Exception aException) {
					if (aException instanceof BCxLocalizableException) {
						errorHolder.appendError(
								BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
								"New protocol can not be created. Requested protocol parameters are not valid. " + aException.getLocalizedMessage());
					}
					else {
						getLog().error("Unexpected validation error for the new protocol", aException);
						errorHolder.appendError(
								BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
								"New protocol can not be created. Requested protocol parameters are not valid. " + aException.getMessage());
					}
				}
			}
		}

		return new BCcProtocolRequestSolicitationData(
				errorHolder,
				marketMandantEO,
				validSince,
				newProtocolValidUntil,
				protocolResetNecessary,
				customerEO,
				dealerEO,
				salesAreaEO,
				protocolEO,
				protocolBaseConditionEO,
				promoCodeEO,
				carModelMap,
				modificationContext);
	}

	private BCcMarketMandantEO resolveMarketMandant(BCiSolicitationTechnicalInfoTO aTechnicalInformationTO) {

		if (aTechnicalInformationTO == null) {
			return null;
		}

		BCcMarketMandantEO marketMandantEO = resolveMarketMandant(
				aTechnicalInformationTO.getSolicitationCountryIso2Code(),
				aTechnicalInformationTO.getSolicitationForPsaBrand());

		return marketMandantEO;
	}

	private BCcUserEO resolveUser(BCiSessionUser aSessionUser, BCiSolicitationDealerPersonTO aSolicitationDealerPersonTO) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		if (aSolicitationDealerPersonTO != null && StringUtils.isNotEmpty(aSolicitationDealerPersonTO.getPersonalRpiCode())) {
			BCcUserEO userEO = systemDAO.findUser(aSolicitationDealerPersonTO.getPersonalRpiCode(), null);
			if (userEO != null) {
				return userEO;
			}

			String userCode = getBusinessCodeGeneratorProvider().generateUserCode();
			userEO = new BCcUserEO();
			userEO.setUserCode(userCode);
			userEO.setUserIdent(aSolicitationDealerPersonTO.getPersonalRpiCode());
			userEO.setUsername(aSolicitationDealerPersonTO.getPersonalRpiCode());
			userEO.setFirstName(aSolicitationDealerPersonTO.getFirstName());
			userEO.setLastName(aSolicitationDealerPersonTO.getSurname());
			userEO.setUserOriginType(BCnUserOriginType.PSA);
			userEO.setEmail(aSolicitationDealerPersonTO.getEmail());
			userEO.setPreferredEmail(null);
			userEO.setPhone(aSolicitationDealerPersonTO.getPhoneNumber());
			userEO.setPreferredPhone(null);
			userEO.setActive(false);
			userEO.setVisible(false);

			Set<ConstraintViolation<BCcUserEO>> constraintViolations = validator.validate(userEO);
			if (constraintViolations.isEmpty()) {
				systemDAO.insertUser(userEO);
				return userEO;
			}
		}

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		return userEO;
	}

	private BCcDealerEO validateDealer(
			BCiSolicitationSubmissionRequestTO aSolicitationSubmissionRequestTO,
			BCcMarketMandantEO aMarketMandantEO,
			BCcProtocolRequestSolicitationErrorHolder aErrorHolder) {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		BCcDealerEO dealerEO;
		if (StringUtils.isNotEmpty(aSolicitationSubmissionRequestTO.getDealerPdvCode())) {

			BCcDataId dealerId = dealerCoreService.findDealer(
					aMarketMandantEO.getMarketMandantId(),
					aSolicitationSubmissionRequestTO.getDealerPdvCode(),
					null,
					true);

			dealerEO = dealerId == null ? null : dealerDAO.getDealer(dealerId, LockMode.NONE);
		}
		else {
			dealerEO = null;
		}

		if (dealerEO == null) {
			BCiSolicitationTechnicalInfoTO technicalInformationTO = aSolicitationSubmissionRequestTO.getSubmissionSolicitation().getTechnicalInformation();

			aErrorHolder.appendError(
					BCnSolicitationSubmissionErrorCode.DEALER_NOT_FOUND,
					"The dealer [" + aSolicitationSubmissionRequestTO.getDealerPdvCode() + "] was not found for the ["
							+ technicalInformationTO.getSolicitationCountryIso2Code() + "/" + technicalInformationTO.getSolicitationForPsaBrand() + "]");
		}

		return dealerEO;
	}

	private BCcSalesAreaEO validateSalesArea(
			BCiSolicitationSubmissionRequestTO aSolicitationSubmissionRequestTO,
			BCcDealerEO aDealerEO,
			BCcProtocolRequestSolicitationErrorHolder aErrorHolder) {

		if (aDealerEO == null) {
			return null;
		}

		BCcSalesAreaEO salesAreaEO = protocolSolicitationResolver.resolveProtocolSolicitationSalesArea(aDealerEO);

		if (salesAreaEO == null) {
			aErrorHolder.appendError(
					BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
					"The dealer [" + aDealerEO.getFrrBrsNumber() + "] has no valid sales area");
		}
		return salesAreaEO;
	}

	private BCcSalesAreaEO resolveSalesArea(BCcSalesAreaEO aSalesAreaEO, BCnSalesAreaType aSalesAreaType) {
		if (BCsObjectUtils.objectsEqual(aSalesAreaEO.getSalesAreaType(), aSalesAreaType)) {
			return aSalesAreaEO;
		}

		BCcSalesAreaEO salesAreaEO = aSalesAreaEO.getMasterSalesAreaRelationCollection().stream()
				.map(BCcSalesAreaRelationEO::getMasterSalesArea)
				.filter(e -> BCsObjectUtils.objectsEqual(e.getSalesAreaType(), aSalesAreaType))
				.findFirst()
				.orElse(null);
		return salesAreaEO;
	}

	private BCcCustomerEO validateCustomer(
			BCiSolicitationCustomerTO aSolicitationCustomerTO,
			BCcMarketMandantEO aMarketMandantEO,
			Date aDate,
			BCcProtocolRequestSolicitationErrorHolder aErrorHolder) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();

		String customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(aSolicitationCustomerTO.getNationalIdentificationCode());
		BCcCustomerEO customerEO = customerDAO.findCustomerByNationalIdent(
				aMarketMandantEO.getMarketId(),
				customerNationalIdent);
		if (customerEO != null) {
			if (!BCnCustomerCareType.DEALER.equals(customerEO.getCustomerCareType())) {
				aErrorHolder.appendError(
						BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
						"The client [" + customerNationalIdent
								+ "] is not the local client. The solicitation request is possible only on local clients. Please contact your Zone Manager!");
			}

			List<BCcCustomerRelationEO> customerRelationList = customerDAO.getCustomerRelationList(
					null,
					null,
					null,
					customerEO.getCustomerId(),
					aDate,
					aDate,
					BCnCustomerRelationKind.CUSTOMER_SUBSIDIARY);
			if (!customerRelationList.isEmpty()) {

				BCcCustomerRelationEO customerRelationEO = customerRelationList.get(0);
				BCcCustomerEO masterCustomerEO = customerRelationEO.getMasterCustomer();

				aErrorHolder.appendError(
						BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
						"The chosen client is the subsidiary of client "
								+ "[" + masterCustomerEO.getCustomerNationalIdent() + " " + aSolicitationCustomerTO.getLegalName() + "]."
								+ " The solicitation request can not be sent. Please contact your Zone Manager");
			}
		}

		return customerEO;
	}

	private Map<String, BCcCarModelEO> validateCarModels(
			BCcMarketMandantEO aMarketMandantEO,
			List<BCiSolicitationCarModelDiscountTO> aCarModelDiscountList,
			BCcProtocolRequestSolicitationErrorHolder aErrorHolder) {

		BCiCarModelDAO carModelDAO = getDaoManager().getCarModelDAO();

		BCcCarModelSetEO carModelSetEO = carModelDAO.findCarModelSetByAvailableForDealers(aMarketMandantEO.getMarketMandantId());
		Map<String, BCcCarModelEO> availableCarModelMap = carModelSetEO == null
				? Collections.emptyMap()
				: carModelSetEO.getCarModelSetItemCollection().stream()
						.map(BCcCarModelSetItemEO::getCarModel)
						.collect(Collectors.toMap(BCcCarModelEO::getCarModelCode, e -> e));

		Map<String, BCcCarModelEO> carModelMap = new HashMap<>();
		Set<String> invalidCarModelSet = new HashSet<>();
		Set<String> duplicatedCarModelSet = new HashSet<>();

		for (BCiSolicitationCarModelDiscountTO solicitationCarModelDiscountTO : aCarModelDiscountList) {
			String carModelCode = solicitationCarModelDiscountTO.getCarModel();
			BCcCarModelEO carModelEO = availableCarModelMap.get(carModelCode);

			if (carModelEO == null) {
				invalidCarModelSet.add(carModelCode);
			}
			else if (carModelMap.put(carModelCode, carModelEO) != null) {
				duplicatedCarModelSet.add(carModelCode);
			}
		}

		if (!invalidCarModelSet.isEmpty()) {
			aErrorHolder.appendError(
					BCnSolicitationSubmissionErrorCode.CAR_MODEL_NOT_SOLD_OR_FROM_ANOTHER_COUNTRY,
					"Following car models are not available :" + String.join(",", invalidCarModelSet));
		}
		if (!duplicatedCarModelSet.isEmpty()) {
			aErrorHolder.appendError(
					BCnSolicitationSubmissionErrorCode.MULTIPLE_REQUESTS_FOR_DISCOUNTS_TO_SAME_CAR_MODEL_IN_SOLICITATIONS,
					"Folowing car models are duplicated in this request :" + String.join("," + duplicatedCarModelSet));
		}

		return carModelMap;
	}

	private void validateCustomerCarPool(
			BCiSolicitationCustomerCarPoolTO aCustomerCarPoolTO,
			BCcProtocolRequestSolicitationErrorHolder aErrorHolder) {
		if (aCustomerCarPoolTO.getTotalCarCount() == null) {
			aErrorHolder.appendError(BCnSolicitationSubmissionErrorCode.INVALID_TOTAL_CAR_POOL_SIZE, null);
		}
		else if (aCustomerCarPoolTO.getTotalCarCount() < 1 && StringUtils.isEmpty(aCustomerCarPoolTO.getCommentForZeroTotalCarCountReason())) {
			aErrorHolder.appendError(
					BCnSolicitationSubmissionErrorCode.ZERO_TOTAL_CAR_POOL_SIZE_UNDESCRIBED, null);
		}

	}

	private void validateProtocolBehavior(
			String aPromoCode,
			BCcProtocolEO aProtocolEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
			BCcProtocolRequestSolicitationErrorHolder aErrorHolder) {

		if (aProtocolEO != null) {
			BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
			if (BCnProtocolCarModelSetType.CUSTOM.equals(protocolTypeEO.getCarModelSetType())) {
				aErrorHolder.appendError(
						BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
						"The selected promo code \"" + aPromoCode
								+ "\" affects an existing tender protocol. In order to update/modify this protocol, please ask your Zone manager to update/modify it manually.");
			}
		}
		else if (aProtocolBaseConditionEO != null) {
			BCcProtocolTypeEO protocolTypeEO = aProtocolBaseConditionEO.getProtocolType();
			if (BCnProtocolCarModelSetType.CUSTOM.equals(protocolTypeEO.getCarModelSetType())) {
				aErrorHolder.appendError(
						BCnSolicitationSubmissionErrorCode.SOLICITATION_CREATION_ERROR,
						"The selected promo code \"" + aPromoCode
								+ "\" is only valid for tender protocols. You cannot send a solicitation for this promo code. Please inform your Zone manager and ask him to create the protocol manually");
			}
		}
	}

	private void processProtocolSolicitation(
			BCiSessionUser aSessionUser,
			BCiSolicitationSubmissionTO aSolicitationSubmissionTO,
			BCcProtocolRequestSolicitationData aProtocolSolicitationData) {

		BCcCustomerEO customerEO = aProtocolSolicitationData.getCustomerEO();
		if (customerEO == null) {
			customerEO = createCustomer(
					aSolicitationSubmissionTO.getCustomer(),
					aSolicitationSubmissionTO.getContactPersonList(),
					aProtocolSolicitationData);
		}

		protocolSolicitationResolver.appendProtocolSolicitationSalesAreaToCustomer(customerEO, aProtocolSolicitationData.getSalesAreaEO());

		BCcProtocolEO protocolEO = aProtocolSolicitationData.getProtocolEO();
		if (protocolEO == null) {
			protocolEO = protocolSolicitationResolver.createProtocolForSolicitation(
					aSessionUser,
					aProtocolSolicitationData.getModificationContext(),
					customerEO,
					aProtocolSolicitationData.getMarketMandantEO(),
					aProtocolSolicitationData.getDealerEO(),
					aProtocolSolicitationData.getProtocolBaseCondition(),
					aProtocolSolicitationData.getPromoCodeEO() != null
							? List.of(aProtocolSolicitationData.getPromoCodeEO().getPromoCodeId())
							: List.of(),
					aProtocolSolicitationData.getSalesAreaEO(),
					resolveFinancingType(aSolicitationSubmissionTO.getFinancing()),
					aProtocolSolicitationData.getValidSince(),
					aProtocolSolicitationData.getNewProtocolValidUntil());
		}
		else {
			if (aProtocolSolicitationData.isProtocolResetNecessary()) {
				protocolSolicitationResolver.resetRefusedProtocolForNewSolicitation(
						aSessionUser,
						aProtocolSolicitationData.getModificationContext(),
						protocolEO,
						aProtocolSolicitationData.getDealerEO(),
						aProtocolSolicitationData.getProtocolBaseCondition(),
						aProtocolSolicitationData.getPromoCodeEO() != null
								? List.of(aProtocolSolicitationData.getPromoCodeEO().getPromoCodeId())
								: List.of(),
						aProtocolSolicitationData.getValidSince(),
						aProtocolSolicitationData.getNewProtocolValidUntil());
			}
			protocolSolicitationResolver.updateProtocolDealerAccess(
					aProtocolSolicitationData.getModificationContext(),
					protocolEO,
					aProtocolSolicitationData.getDealerEO(),
					false);
		}

		protocolCoreService.updateProtocolDealerAccesses(aProtocolSolicitationData.getModificationContext(), protocolEO.getProtocolId());
		createProtocolRequestSolicitation(aSessionUser, aProtocolSolicitationData, aSolicitationSubmissionTO, protocolEO);

	}

	private BCcCustomerEO createCustomer(
			BCiSolicitationCustomerTO aSolicitationCustomerTO,
			List<BCiSolicitationCustomerContactPersonTO> aCustomerContactPersonList,
			BCcProtocolRequestSolicitationData aProtocolSolicitationData) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcMarketMandantEO marketMandantEO = aProtocolSolicitationData.getMarketMandantEO();
		BCcMarketEO marketEO = marketMandantEO.getMarket();

		String customerCode = getBusinessCodeGeneratorProvider().generateCustomerCode(marketEO.getMarketId());

		BCiSolicitationCustomerAddressTO customerAddressTO = aSolicitationCustomerTO.getCustomerAddress();
		BCcCountryEO countryEO;
		if (StringUtils.isNotEmpty(customerAddressTO.getCountryIso2Code())) {
			countryEO = systemDAO.findCountryByIso2Code(customerAddressTO.getCountryIso2Code());
		}
		else {
			countryEO = marketEO.getMarketCountryCollection().stream().map(BCcMarketCountryEO::getCountry).findFirst().orElse(null);
		}

		String[] streetAndNumber = BCsCommonUtils.normalizeStreetString(customerAddressTO.getStreet1());

		/* HPTASK simon.kohout 14.12.2020 11:29  source/origin - static code for "import" */

		BCiSolicitationCustomerBranchTO customerBranchTO = aSolicitationCustomerTO.getBranche();
		String branchCode = customerBranchTO.getBrancheCode();
		BCcCustomerBranchEO customerBranchEO = resolveCustomerBranch(
				marketEO.getMarketId(),
				branchCode);

		BCcCustomerBusinessTypeEO customerBusinessTypeEO = customerDAO.findCustomerBusinessType(
				BCnCustomerCareType.DEALER,
				BCsCommonDaoConsts.DEFAULT_DEALER_CUSTOMER_BUSINESS_TYPE_CODE);

		BCcCustomerCategoryEO customerCategoryEO = customerDAO.findCustomerCategory(
				BCsCommonDaoConsts.DEFAULT_DEALER_CUSTOMER_CATEGORY_CODE);

		BCcCustomerTrafficLightEO customerTrafficLightEO = customerDAO.findCustomerTrafficLight(
				marketEO.isInternationalMarket(),
				BCsCommonDaoConsts.DEFAULT_DEALER_CUSTOMER_TRAFFIC_LIGHT_CODE);

		String customerNationalIdent = customerCoreService.normalizeCustomerNationalIdent(aSolicitationCustomerTO.getNationalIdentificationCode());
		String customerCommercialName = StringUtils.isNotEmpty(aSolicitationCustomerTO.getCommercialName())
				? aSolicitationCustomerTO.getCommercialName()
				: aSolicitationCustomerTO.getLegalName();

		BCcCustomerEO customerEO = new BCcCustomerEO();
		customerEO.setMarket(marketEO);
		customerEO.setCustomerNationalIdent(customerNationalIdent);
		customerEO.setCustomerCode(customerCode);
		customerEO.setCustomerType(BCnCustomerType.PROSPECTIVE_CUSTOMER);
		customerEO.setCustomerRelationType(BCnCustomerRelationType.NONE);
		customerEO.setLeaser(false);
		customerEO.setLeaserType(null);
		customerEO.setTcoCode(null);
		customerEO.setCcbCode(null);

		customerEO.setCustomerBuyPhaseState(BCnCustomerBuyPhaseState.WARM);

		customerEO.setCustomerCareType(BCnCustomerCareType.DEALER);
		customerEO.setCustomerLegalName(aSolicitationCustomerTO.getLegalName());
		customerEO.setCustomerCommercialName(customerCommercialName);

		customerEO.setStreet(streetAndNumber[0]);
		customerEO.setStreetNumber(streetAndNumber.length > 1 ? streetAndNumber[1] : null);
		customerEO.setCity(customerAddressTO.getCity());
		customerEO.setZip(customerAddressTO.getZipCode());
		customerEO.setProvince(customerAddressTO.getProvince());
		customerEO.setCountry(countryEO);
		customerEO.setCustomerAddress1(customerAddressTO.getStreet1());
		customerEO.setCustomerAddress2(customerAddressTO.getStreet2());
		customerEO.setPhone(aSolicitationCustomerTO.getPhoneNumber());
		customerEO.setFax(aSolicitationCustomerTO.getFaxNumber());
		customerEO.setEmail(null);
		customerEO.setWww(null);
		customerEO.setCustomerOrigin(null);
		customerEO.setEmployeeCount(aSolicitationCustomerTO.getEmployeeCount());

		customerEO.setCustomerBranch(customerBranchEO);
		customerEO.setCustomerActivityCode(branchCode);
		customerEO.setCustomerBusinessType(customerBusinessTypeEO);
		customerEO.setCustomerBusinessClassification(null);
		customerEO.setCustomerCategory(customerCategoryEO);
		customerEO.setCustomerTrafficLight(customerTrafficLightEO);

		customerEO = customerDAO.insertCustomer(customerEO);
		createMainCustomerPerson(customerEO, aCustomerContactPersonList, aProtocolSolicitationData);

		return customerEO;
	}

	private void createMainCustomerPerson(
			BCcCustomerEO aCustomerEO,
			List<BCiSolicitationCustomerContactPersonTO> aCustomerContactPersonList,
			BCcProtocolRequestSolicitationData aProtocolRequestSolicitationData) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCustomerDAO customerDAO = daoManager.getCustomerDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		List<BCcSalutationEO> salutationList = systemDAO.getSalutationList();
		Map<String, BCcSalutationEO> salutationMap = salutationList.stream()
				.collect(Collectors.toMap(BCcSalutationEO::getSalutationCode, e -> e));

		BCcCustomerPersonEO customerPersonEO = aCustomerContactPersonList.stream()
				.sorted(Comparator.comparing(
						BCiSolicitationCustomerContactPersonTO::getCustomerContactOrder))
				.map(e -> {
					BCcCustomerPersonEO newCustomerPersonEO = new BCcCustomerPersonEO();
					newCustomerPersonEO.setCustomer(aCustomerEO);

					newCustomerPersonEO.setFirstName(e.getFirstName());
					newCustomerPersonEO.setLastName(e.getSurname());
					newCustomerPersonEO.setJobName(e.getJobName());

					String email = StringUtils.isEmpty(e.getEmail()) ? null : e.getEmail();

					newCustomerPersonEO.setSalutation(e.getSalutation() != null ? salutationMap.get(e.getSalutation()) : null);
					newCustomerPersonEO.setEmail(email);
					newCustomerPersonEO.setNoEmailReason(email == null ? BCnNoEmailReason.NO_EMAIL_WAS_GIVEN : null);
					newCustomerPersonEO.setEmailSupportType(email != null ? BCnEmailSupportType.NO_CONSENT : null);
					newCustomerPersonEO.setBusinessPhone(e.getPhoneNumber());
					newCustomerPersonEO.setMobile(e.getMobileNumber());

					Set<ConstraintViolation<BCcCustomerPersonEO>> constraintViolations = validator.validate(newCustomerPersonEO);
					if (!constraintViolations.isEmpty()) {
						return null;
					}
					newCustomerPersonEO.setActive(true);
					return newCustomerPersonEO;
				}).filter(Objects::nonNull)
				.findFirst()
				.orElse(null);

		if (customerPersonEO != null) {

			BCcConsentToPersonalDataProcessingEO consentToPersonalDataProcessingEO = customerTOResolver.createDefaultConsentToPersonalDataProcessing(
					customerPersonEO,
					aProtocolRequestSolicitationData.getModificationContext().getModificationUser(),
					aProtocolRequestSolicitationData.getModificationContext().getModificationDate());
			customerDAO.insertCustomerPerson(customerPersonEO, consentToPersonalDataProcessingEO, true);
		}

	}

	private BCcCustomerBranchEO resolveCustomerBranch(BCcDataId aMarketId, String aCustomerBranchCode) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerBranchEO customerBranchEO = customerDAO.findCustomerBranchByExternalCode(aMarketId, aCustomerBranchCode);
		if (customerBranchEO == null) {
			customerBranchEO = customerDAO.findCustomerBranch(aMarketId, aCustomerBranchCode);
		}
		return customerBranchEO;
	}

	private BCnProtocolFinancingType resolveFinancingType(BCiSolicitationFinancingTO aSolicitationFinancingTO) {
		if (aSolicitationFinancingTO.isUsedPsaFinancing()) {
			return BCnProtocolFinancingType.F2M_PROTOCOL;
		}
		return BCnProtocolFinancingType.CASH_PROTOCOL;
	}

	private BCcProtocolRequestSolicitationEO createProtocolRequestSolicitation(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestSolicitationData aProtocolSolicitationData,
			BCiSolicitationSubmissionTO aSolicitationSubmissionTO,
			BCcProtocolEO aProtocolEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiSolicitationTechnicalInfoTO technicalInformationTO = aSolicitationSubmissionTO.getTechnicalInformation();
		BCiSolicitationFinancingTO financingTO = aSolicitationSubmissionTO.getFinancing();

		Date validSince = aProtocolSolicitationData.getValidSince();
		BCcMonthYear monthYear = BCsDateTimeUtils.createMonthYearOfDate(
				validSince,
				aSessionUser.getCurrentTimeZone(),
				aSessionUser.getCurrentLocale());

		String protocolRequestCode = getBusinessCodeGeneratorProvider().generateProtocolRequestCode(
				aProtocolSolicitationData.getMarketMandantEO().getMarketMandantId(),
				monthYear.getYear(),
				monthYear.getMonth());

		BCcDataId ownerUserId = protocolCoreService.resolveProtocolOwner(aProtocolEO.getProtocolId());
		BCnProtocolFinancingType financingType = resolveFinancingType(financingTO);

		BCcDataModificationContext modificationContext = aProtocolSolicitationData.getModificationContext();

		BCcProtocolRequestSolicitationEO protocolRequestSolicitationEO = new BCcProtocolRequestSolicitationEO();
		protocolRequestSolicitationEO.setProtocol(aProtocolEO);
		protocolRequestSolicitationEO.setProtocolRequestCode(protocolRequestCode);
		protocolRequestSolicitationEO.setProtocolRequestType(BCnProtocolRequestType.SOLICITATION);
		protocolRequestSolicitationEO.setDealer(aProtocolSolicitationData.getDealerEO());
		protocolRequestSolicitationEO.setValidSince(validSince);
		protocolRequestSolicitationEO.setValidUntil(aProtocolEO.getValidUntil());
		protocolRequestSolicitationEO.setProtocolRequestState(BCnProtocolRequestState.INITIALIZATION);
		protocolRequestSolicitationEO.setProtocolRequestStateChangedBy(modificationContext.getModificationUser());
		protocolRequestSolicitationEO.setProtocolRequestStateChangedAt(modificationContext.getModificationDate());
		protocolRequestSolicitationEO.setProtocolBaseCondition(aProtocolSolicitationData.getProtocolBaseCondition());
		protocolRequestSolicitationEO.setCurrentProfitabilityStudy(null);
		protocolRequestSolicitationEO.setResponsibleUserGroup(
				ownerUserId != null ? BCnProtocolRequestResponsibleUserGroup.OWNER : BCnProtocolRequestResponsibleUserGroup.MANAGER);
		protocolRequestSolicitationEO.setOriginalValidSince(validSince);
		protocolRequestSolicitationEO.setCreatedBy(modificationContext.getModificationUser());
		protocolRequestSolicitationEO.setCreatedAt(modificationContext.getModificationDate());
		protocolRequestSolicitationEO.setChangedBy(modificationContext.getModificationUser());
		protocolRequestSolicitationEO.setChangedAt(modificationContext.getModificationDate());

		protocolRequestSolicitationEO.setCountryIso2Code(technicalInformationTO.getSolicitationCountryIso2Code());
		protocolRequestSolicitationEO.setPsaBrandCode(technicalInformationTO.getSolicitationForPsaBrand().getCode());
		protocolRequestSolicitationEO.setCurrencyName(technicalInformationTO.getSolicitationCurrency());
		protocolRequestSolicitationEO.setFinancingModeName(financingTO.getFinancingMode());
		protocolRequestSolicitationEO.setStellantisFinancing(financingTO.isUsedPsaFinancing());
		protocolRequestSolicitationEO.setSolicitationProtocolFinancingType(financingType);
		protocolRequestSolicitationEO.setPromoCode(aSolicitationSubmissionTO.getPromoCode());

		protocolDAO.insertProtocolRequestSolicitation(protocolRequestSolicitationEO);

		protocolCoreService.generateProtocolRequestStateHistory(modificationContext, protocolRequestSolicitationEO.getProtocolRequestId());

		createProtocolRequestCarModels(
				aSessionUser,
				aProtocolSolicitationData,
				protocolRequestSolicitationEO,
				aSolicitationSubmissionTO.getDemandedDiscounts());
		createProtocolRequestDealerPersons(protocolRequestSolicitationEO, aSolicitationSubmissionTO.getDealerPerson());
		createProtocolContactPersons(protocolRequestSolicitationEO, aSolicitationSubmissionTO.getContactPersonList());
		createProtocolRequestCarPoolProfile(protocolRequestSolicitationEO, aSolicitationSubmissionTO.getCustomerCarPool());

		getExternalSystemNotifier().notifyExternalSystem(
				BCnExternalSystemNotificationType.PROTOCOL_REQUEST_STATE_UPDATE,
				protocolRequestSolicitationEO.getProtocolRequestId());

		return protocolRequestSolicitationEO;
	}

	private void createProtocolRequestCarModels(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestSolicitationData aProtocolSolicitationData,
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO,
			List<BCiSolicitationCarModelDiscountTO> aSolicitationCarModelDiscountList) {

		Map<String, BCcCarModelEO> carModelMap = aProtocolSolicitationData.getCarModelMap();

		Stream<BCiProtocolCoreService.BCiProtocolRequestCarModelCreationData> creationDataStream = aSolicitationCarModelDiscountList.stream().map(
				aSolicitationCarModelDiscountTO -> {
					BCcCarModelEO carModelEO = carModelMap.get(aSolicitationCarModelDiscountTO.getCarModel());

					/* HPTASK simon.kohout 02.02.2022 17:12 aSolicitationCarModelDiscountTO.getDiscountType()? missing BCnProtocolCarModelDiscountType value, originalDiscountType?  */
					BCnDiscountType discountType;
					if (aSolicitationCarModelDiscountTO.getDemandedDiscountPercentage() == null) {
						discountType = null;
					}
					else {
						/* HPTASK simon.kohout 04.02.2022 11:17 BCnProtocolCarModelDiscountType has only one value DISCOUNT WITH OPTIONS. We should extend it... */
						discountType = BCnDiscountType.DISCOUNT_WITH_OPTIONS;
					}

					return new BCcProtocolRequestCarModelCreationData(
							carModelEO.getCarModelId(),
							aSolicitationCarModelDiscountTO.getCarCount(),
							aSolicitationCarModelDiscountTO.getDemandedDiscountPercentage(),
							discountType,
							null,
							null,
							aSolicitationCarModelDiscountTO.getCarCount(),
							aSolicitationCarModelDiscountTO.getDemandedDiscountPercentage(),
							discountType,
							aSolicitationCarModelDiscountTO.getDiscountAdditionalInformation(),
							null,
							null);
				});

		protocolCoreService.createProtocolRequestCarModels(
				aProtocolRequestSolicitationEO.getProtocolRequestId(),
				creationDataStream);
	}

	private void createProtocolRequestDealerPersons(
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO,
			BCiSolicitationDealerPersonTO aSolicitationDealerPersonTO) {

		if (aSolicitationDealerPersonTO == null) {
			return;
		}
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestDealerPersonEO protocolRequestDealerPersonEO = new BCcProtocolRequestDealerPersonEO();
		protocolRequestDealerPersonEO.setProtocolRequest(aProtocolRequestSolicitationEO);
		protocolRequestDealerPersonEO.setDealerPersonIdent(aSolicitationDealerPersonTO.getPersonalRpiCode());
		protocolRequestDealerPersonEO.setFirstName(aSolicitationDealerPersonTO.getFirstName());
		protocolRequestDealerPersonEO.setLastName(aSolicitationDealerPersonTO.getSurname());
		protocolRequestDealerPersonEO.setPhone(aSolicitationDealerPersonTO.getPhoneNumber());
		protocolRequestDealerPersonEO.setEmail(aSolicitationDealerPersonTO.getEmail());

		protocolDAO.insertProtocolRequestDealerPerson(protocolRequestDealerPersonEO);

	}

	private void createProtocolContactPersons(
			BCcProtocolRequestSolicitationEO aProtocolRequestSolicitationEO,
			List<BCiSolicitationCustomerContactPersonTO> aSolicitationDealerPersonList) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		for (BCiSolicitationCustomerContactPersonTO solicitationDealerPersonTO : aSolicitationDealerPersonList) {
			BCcProtocolRequestContactPersonEO protocolRequestContactPersonEO = new BCcProtocolRequestContactPersonEO();

			protocolRequestContactPersonEO.setProtocolRequest(aProtocolRequestSolicitationEO);
			protocolRequestContactPersonEO.setSalutation(solicitationDealerPersonTO.getSalutation());
			protocolRequestContactPersonEO.setFirstName(solicitationDealerPersonTO.getFirstName());
			protocolRequestContactPersonEO.setLastName(solicitationDealerPersonTO.getSurname());
			protocolRequestContactPersonEO.setJobName(solicitationDealerPersonTO.getJobName());
			protocolRequestContactPersonEO.setPhone(solicitationDealerPersonTO.getPhoneNumber());
			protocolRequestContactPersonEO.setMobile(solicitationDealerPersonTO.getMobileNumber());
			protocolRequestContactPersonEO.setEmail(solicitationDealerPersonTO.getEmail());
			protocolRequestContactPersonEO.setSortOrder(solicitationDealerPersonTO.getCustomerContactOrder());

			protocolDAO.insertProtocolRequestContactPerson(protocolRequestContactPersonEO);
		}

	}

	private void createProtocolRequestCarPoolProfile(
			BCcProtocolRequestEO aProtocolRequestEO,
			BCiSolicitationCustomerCarPoolTO aSolicitationCustomerCarPoolTO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiCarDAO carDAO = daoManager.getCarDAO();

		BCcProtocolRequestCarPoolProfileEO protocolRequestCarPoolProfileEO = new BCcProtocolRequestCarPoolProfileEO();

		protocolRequestCarPoolProfileEO.setProtocolRequest(aProtocolRequestEO);
		protocolRequestCarPoolProfileEO.setTotalCarCount(aSolicitationCustomerCarPoolTO.getTotalCarCount());
		protocolRequestCarPoolProfileEO.setZeroTotalCountReason(aSolicitationCustomerCarPoolTO.getCommentForZeroTotalCarCountReason());

		protocolDAO.insertProtocolRequestCarPoolProfile(protocolRequestCarPoolProfileEO);

		List<BCcCarBrandEO> carBrandList = carDAO.getCarBrandList(null, null, null, null, null);
		Map<String, BCcCarBrandEO> carBrandMap = carBrandList.stream().collect(Collectors.toMap(
				BCiExternalLibraryItemEO::getExternalItemCodeOrDefault,
				e -> e));

		for (BCiSolicitationCustomerCarPoolBrandSegmentTO solicitationCustomerCarPoolBrandSegmentTO : aSolicitationCustomerCarPoolTO.getBrandSegments()) {
			BCcCarBrandEO carBrandEO = carBrandMap.get(solicitationCustomerCarPoolBrandSegmentTO.getBrand());

			BCcProtocolRequestCarPoolEO protocolRequestCarPoolEO = new BCcProtocolRequestCarPoolEO();
			protocolRequestCarPoolEO.setProtocolRequestCarPoolProfile(protocolRequestCarPoolProfileEO);
			protocolRequestCarPoolEO.setCarBrand(carBrandEO);
			protocolRequestCarPoolEO.setCarBrandName(carBrandEO == null ? solicitationCustomerCarPoolBrandSegmentTO.getBrand() : null);
			protocolRequestCarPoolEO.setPassengerCarCount(solicitationCustomerCarPoolBrandSegmentTO.getPassengerCarCount());
			protocolRequestCarPoolEO.setCommercialCarCount(solicitationCustomerCarPoolBrandSegmentTO.getPassengerCarCount());
			protocolRequestCarPoolEO.setTotalCarCount(solicitationCustomerCarPoolBrandSegmentTO.getTotalCarCount());

			protocolDAO.insertProtocolRequestCarPool(protocolRequestCarPoolEO);
		}

	}

	private void logValidationErrors(
			BCiSolicitationSubmissionRequestTO aSolicitationSubmissionRequestTO,
			BCnSolicitationSubmissionErrorCode aSolicitationSubmissionErrorCode,
			Set<String> aMessageSet) {

		String ident = "";
		if (StringUtils.isNotEmpty(aSolicitationSubmissionRequestTO.getDealerPdvCode())) {
			ident += "Dealer: [" + aSolicitationSubmissionRequestTO.getDealerPdvCode() + "]";
		}

		BCiSolicitationSubmissionTO submissionSolicitationTO = aSolicitationSubmissionRequestTO.getSubmissionSolicitation();
		BCiSolicitationCustomerTO customerTO = submissionSolicitationTO.getCustomer();
		if (StringUtils.isNotEmpty(customerTO.getNationalIdentificationCode())) {
			ident += "Customer: [" + customerTO.getNationalIdentificationCode() + "]";
		}

		if (StringUtils.isNotEmpty(submissionSolicitationTO.getPromoCode())) {
			ident += "Promocode: [" + submissionSolicitationTO.getPromoCode() + "]";
		}

		getLog().warn("Invalid request! [" + ident + "], Error code: [" + aSolicitationSubmissionErrorCode + "] Messages:" + StringUtils.join(
				aMessageSet,
				","));
	}

	private static final class BCcProtocolRequestSolicitationData {

		private final BCcProtocolRequestSolicitationErrorHolder errorHolder;
		private final BCcMarketMandantEO marketMandantEO;
		private final Date validSince;
		private final Date newProtocolValidUntil;
		private final boolean protocolResetNecessary;
		private final BCcCustomerEO customerEO;
		private final BCcDealerEO dealerEO;
		private final BCcProtocolEO protocolEO;
		private final BCcSalesAreaEO salesAreaEO;
		private final BCcProtocolBaseConditionEO protocolBaseConditionEO;
		private final BCcPromoCodeEO promoCodeEO;
		private final Map<String, BCcCarModelEO> carModelMap;
		private final BCcDataModificationContext modificationContext;

		private BCcProtocolRequestSolicitationData(
				BCcProtocolRequestSolicitationErrorHolder aErrorHolder,
				BCcMarketMandantEO aMarketMandantEO,
				Date aValidSince,
				Date aNewProtocolValidUntil,
				boolean aProtocolResetNecessary,
				BCcCustomerEO aCustomerEO,
				BCcDealerEO aDealerEO,
				BCcSalesAreaEO aSalesAreaEO,
				BCcProtocolEO aProtocolEO,
				BCcProtocolBaseConditionEO aProtocolBaseConditionEO,
				BCcPromoCodeEO aPromoCodeEO,
				Map<String, BCcCarModelEO> aCarModelMap,
				BCcDataModificationContext aModificationContext) {

			marketMandantEO = aMarketMandantEO;
			validSince = aValidSince;
			newProtocolValidUntil = aNewProtocolValidUntil;
			protocolResetNecessary = aProtocolResetNecessary;
			customerEO = aCustomerEO;
			dealerEO = aDealerEO;
			salesAreaEO = aSalesAreaEO;
			protocolEO = aProtocolEO;
			protocolBaseConditionEO = aProtocolBaseConditionEO;
			promoCodeEO = aPromoCodeEO;
			carModelMap = aCarModelMap;
			modificationContext = aModificationContext;
			errorHolder = aErrorHolder;
		}

		/**
		 * @return the errorHolder
		 */
		public BCcProtocolRequestSolicitationErrorHolder getErrorHolder() {
			return errorHolder;
		}

		/**
		 * @return the marketMandantEO
		 */
		public BCcMarketMandantEO getMarketMandantEO() {
			return marketMandantEO;
		}

		/**
		 * @return the validSince
		 */
		public Date getValidSince() {
			return validSince;
		}

		/**
		 * @return the valid until
		 */
		public Date getNewProtocolValidUntil() {
			return newProtocolValidUntil;
		}

		/**
		 * @return protocol reset necessary
		 */
		public boolean isProtocolResetNecessary() {
			return protocolResetNecessary;
		}

		/**
		 * @return the customerEO
		 */
		public BCcCustomerEO getCustomerEO() {
			return customerEO;
		}

		/**
		 * @return the dealerEO
		 */
		public BCcDealerEO getDealerEO() {
			return dealerEO;
		}

		/**
		 * @return sales area
		 */
		public BCcSalesAreaEO getSalesAreaEO() {
			return salesAreaEO;
		}

		/**
		 * @return the protocolEO
		 */
		public BCcProtocolEO getProtocolEO() {
			return protocolEO;
		}

		/**
		 * @return the protocolBaseConditionEO
		 */
		public BCcProtocolBaseConditionEO getProtocolBaseCondition() {
			return protocolBaseConditionEO;
		}

		/**
		 * @return the promoCodeEO
		 */
		public BCcPromoCodeEO getPromoCodeEO() {
			return promoCodeEO;
		}

		/**
		 * @return the carModelMap
		 */
		public Map<String, BCcCarModelEO> getCarModelMap() {
			return carModelMap;
		}

		/**
		 * @return the modificationContext
		 */
		public BCcDataModificationContext getModificationContext() {
			return modificationContext;
		}
	}

	private static final class BCcProtocolRequestSolicitationErrorHolder {

		private final Map<BCnSolicitationSubmissionErrorCode, Set<String>> errorCodeMap;

		private BCcProtocolRequestSolicitationErrorHolder() {
			errorCodeMap = new HashMap<>();
		}

		public void appendError(BCnSolicitationSubmissionErrorCode aSolicitationSubmissionErrorCode, String aMessage) {
			Set<String> messageSet = errorCodeMap.computeIfAbsent(
					aSolicitationSubmissionErrorCode,
					aSolicitationSubmissionErrorCode1 -> new HashSet<>());
			if (StringUtils.isNotEmpty(aMessage)) {
				messageSet.add(aMessage);
			}
		}

		/**
		 * @return the errorCodeMap
		 */
		public Map<BCnSolicitationSubmissionErrorCode, Set<String>> getErrorCodeMap() {
			return errorCodeMap;
		}
	}
}
