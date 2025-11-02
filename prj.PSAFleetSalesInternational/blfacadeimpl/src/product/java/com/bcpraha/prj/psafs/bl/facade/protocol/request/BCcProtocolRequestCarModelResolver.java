package com.bcpraha.prj.psafs.bl.facade.protocol.request;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;
import static com.bcpraha.common.util.common.BCsExceptionFactory.validationException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestTransformType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService.BCiProtocolRequestCarModelValidationResult;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCcgdProtocolRequestCarModelSystemInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelSystemInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCnProtocolRequestCarModelConflictSolutionType;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcCurrencyEO;

/**
 * <p>
 * Title: {@link BCcProtocolRequestCarModelResolver}
 * </p>
 * <p>
 * Description: Protocol request car model TO resolver
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.02.2021 17:09
 */
@Component
public class BCcProtocolRequestCarModelResolver extends BCcCommonTOResolver {

	@Autowired
	private BCcProtocolRequestTOHelper protocolRequestTOHelper;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	/**
	 * @param aProtocolRequestEO protocol request EO
	 * @param aTransformType transform type
	 * @param aCurrentCarCount current car count
	 * @param aRequestedCarCount requested car count
	 * @param aCurrentDiscount current discount
	 * @param aRequestedDiscount requested discount
	 * @return show car count warning
	 */
	public boolean resolveRequestedCarCountWarning(
			BCcProtocolRequestEO aProtocolRequestEO,
			BCnProtocolRequestTransformType aTransformType,
			Integer aCurrentCarCount,
			Integer aRequestedCarCount,
			BigDecimal aCurrentDiscount,
			BigDecimal aRequestedDiscount) {

		Integer carCount;
		BigDecimal discount;
		if (BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(aTransformType)
				|| BCnProtocolRequestTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS.equals(aTransformType)) {
			carCount = aRequestedCarCount;
			discount = aRequestedDiscount;
		}
		else {
			carCount = BCsCommonUtils.coalesce(aCurrentCarCount, aRequestedCarCount);
			discount = BCsCommonUtils.coalesce(
					aCurrentDiscount,
					aRequestedDiscount);
		}

		if (carCount != null) {
			return false;
		}

		if (discount == null) {
			return false;
		}

		boolean carCountRequired = resolveIsRequestedCarCountRequired(aProtocolRequestEO);
		return carCountRequired;
	}

	/**
	 * Resolves effective car count
	 *
	 * @param aRequestedCarCount requested car count
	 * @param aOriginalRequestedCarCount original requested car count
	 * @param aCurrentCarCount current car count
	 * @return effective carCount
	 */
	public Integer resolveEffectiveCarCount(
			Integer aRequestedCarCount,
			Integer aOriginalRequestedCarCount,
			Integer aCurrentCarCount) {
		return BCsCommonUtils.coalesce(
				aRequestedCarCount,
				aOriginalRequestedCarCount,
				aCurrentCarCount);
	}

	/**
	 * Resolves effective discount
	 *
	 * @param aRequestedDiscount requested discount
	 * @param aOriginalRequestedDiscount original requested discount
	 * @param aDefaultDiscount default discount
	 * @param aCurrentDiscount current discount
	 * @return effective discount
	 */
	public BigDecimal resolveEffectiveDiscount(
			BigDecimal aRequestedDiscount,
			BigDecimal aOriginalRequestedDiscount,
			BigDecimal aDefaultDiscount,
			BigDecimal aCurrentDiscount) {
		return BCsCommonUtils.coalesce(
				aRequestedDiscount,
				aOriginalRequestedDiscount,
				aDefaultDiscount,
				aCurrentDiscount);
	}

	/**
	 * Resolves effective discount type
	 *
	 * @param aRequestedDiscountType requested discount type
	 * @param aOriginalRequestedDiscountType orinal requested discount type
	 * @param aCurrentDiscountType current discount type
	 * @param aDefaultDiscountType default discount type
	 * @return discount type
	 */
	public BCnDiscountType resolveEffectiveDiscountType(
			BCnDiscountType aRequestedDiscountType,
			BCnDiscountType aOriginalRequestedDiscountType,
			BCnDiscountType aCurrentDiscountType,
			BCnDiscountType aDefaultDiscountType) {

		return BCsCommonUtils.coalesce(aRequestedDiscountType, aOriginalRequestedDiscountType, aCurrentDiscountType, aDefaultDiscountType);

	}

	/**
	 * Resolves effective discountAmount
	 *
	 * @param aRequestedDiscountAmount requested discount amount
	 * @param aOriginalRequestedDiscountAmount original requested discount amount
	 * @param aDefaultDiscountAmount default discount amount
	 * @param aCurrentDiscountAmount current discount amount
	 * @return effective discountAmount
	 */
	public BigDecimal resolveEffectiveDiscountAmount(
			BigDecimal aRequestedDiscountAmount,
			BigDecimal aOriginalRequestedDiscountAmount,
			BigDecimal aDefaultDiscountAmount,
			BigDecimal aCurrentDiscountAmount) {
		return BCsCommonUtils.coalesce(
				aRequestedDiscountAmount,
				aOriginalRequestedDiscountAmount,
				aDefaultDiscountAmount,
				aCurrentDiscountAmount);
	}

	/**
	 * Resolves effective dealerRestMargin
	 *
	 * @param aRequestedDealerRestMargin requested dealerRestMargin
	 * @param aDefaultDealerRestMargin default dealerRestMargin
	 * @param aCurrentDealerRestMargin current dealerRestMargin
	 * @return effective dealerRestMargin
	 */
	public BigDecimal resolveEffectiveDealerRestMargin(
			BigDecimal aRequestedDealerRestMargin,
			BigDecimal aDefaultDealerRestMargin,
			BigDecimal aCurrentDealerRestMargin) {
		return BCsCommonUtils.coalesce(
				aRequestedDealerRestMargin,
				aDefaultDealerRestMargin,
				aCurrentDealerRestMargin);
	}

	/**
	 * Resolves effective dealerRestMarginAmount
	 *
	 * @param aRequestedDealerRestMarginAmount requested dealerRestMarginAmount
	 * @param aDefaultDealerRestMarginAmount default dealerRestMarginAmount
	 * @param aCurrentDealerRestMarginAmount current dealerRestMarginAmount
	 * @return effective dealerRestMarginAmount
	 */
	public BigDecimal resolveEffectiveDealerRestMarginAmount(
			BigDecimal aRequestedDealerRestMarginAmount,
			BigDecimal aDefaultDealerRestMarginAmount,
			BigDecimal aCurrentDealerRestMarginAmount) {
		return BCsCommonUtils.coalesce(
				aRequestedDealerRestMarginAmount,
				aDefaultDealerRestMarginAmount,
				aCurrentDealerRestMarginAmount);
	}

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelId protocol request car model id
	 * @param aProtocolRequestCarModelITO protocol request car model ITO
	 * @return get protocol request car model detail
	 */
	public BCiProtocolRequestCarModelDetailOTO getProtocolRequestCarModelDetail(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolRequestCarModelId,
			BCiProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				aProtocolRequestCarModelId,
				LockMode.NONE);
		BCcProtocolRequestEO protocolRequestEO = protocolRequestCarModelEO.getProtocolRequest();

		BCcDataId protocolBaseConditionCarModelId = protocolCoreService.resolveRelevantProtocolBaseConditionCarModel(aProtocolRequestCarModelId);
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				protocolBaseConditionCarModelId,
				LockMode.NONE);

		BCcCarModelEO carModelEO = protocolBaseConditionCarModelEO.getCarModel();
		BCcDataId protocolCarModelBaseConditionId = protocolCoreService.findProtocolBaseConditionCarModel(
				protocolRequestEO.getProtocolBaseCondition().getProtocolBaseConditionId(),
				protocolBaseConditionCarModelId,
				protocolRequestEO.getProtocol().getProtocolId());

		BCcCarModelEO followupCarModelEO = resolveFollowupCarModel(protocolBaseConditionCarModelEO, protocolCarModelBaseConditionId);
		BCcDefaultDiscountData defaultDiscountData = resolveDefaultDiscountData(protocolCarModelBaseConditionId);

		BCcProtocolRequestCarModelValidSinceConfiguration protocolRequestCarModelValidSinceConfiguration = resolveValidSinceConfiguration(
				aSessionUser,
				aProtocolRequestCarModelITO,
				protocolRequestCarModelEO);
		Date validSince = protocolRequestCarModelValidSinceConfiguration.getValidSince();
		boolean isValidSinceManual = protocolRequestCarModelValidSinceConfiguration.isValidSinceManual();

		BCiProtocolRequestCarModelValidationResult protocolRequestCarModelValidationResult = protocolCoreService.validateProtocolRequestCarModel(
				protocolRequestCarModelEO.getProtocolRequestCarModelId());

		Integer requestedCarCount;
		BigDecimal requestedDiscount;
		BCnDiscountType requestedDiscountType;
		BigDecimal requestedDealerRestMargin;
		BigDecimal requestedDealerRestMarginAmount;
		String comment;
		Date validUntil;
		BCnProtocolRequestCarModelState state;
		BCnProtocolRequestCarModelConflictSolutionType conflictSolutionType;
		if (aProtocolRequestCarModelITO != null) {
			requestedCarCount = normalizeCarCount(aProtocolRequestCarModelITO.getRequestedCarCount());
			requestedDiscount = aProtocolRequestCarModelITO.getRequestedDiscount();
			requestedDiscountType = aProtocolRequestCarModelITO.getRequestedDiscountType();
			requestedDealerRestMargin = aProtocolRequestCarModelITO.getRequestedDealerRestMargin();
			requestedDealerRestMarginAmount = aProtocolRequestCarModelITO.getRequestedDealerRestMarginAmount();
			comment = aProtocolRequestCarModelITO.getComment();
			validUntil = normalizeValidUntil(aProtocolRequestCarModelITO.getValidUntil());
			state = aProtocolRequestCarModelITO.getState();

			boolean isConflictSolutionSupported = resolveIsProtocolRequestConflictSolutionSupported(protocolRequestCarModelValidationResult);
			conflictSolutionType = isConflictSolutionSupported ? aProtocolRequestCarModelITO.getConflictSolutionType() : null;
		}
		else {
			if (BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(protocolRequestCarModelEO.getTransformType())) {
				requestedCarCount = protocolRequestCarModelEO.getRequestedCarCount();
				requestedDiscount = protocolRequestCarModelEO.getRequestedDiscount();
				requestedDiscountType = protocolRequestCarModelEO.getRequestedDiscountType();
				requestedDealerRestMargin = protocolRequestCarModelEO.getRequestedDealerRestMargin();
				requestedDealerRestMarginAmount = protocolRequestCarModelEO.getRequestedDealerRestMarginAmount();
			}
			else {
				requestedCarCount = resolveEffectiveCarCount(
						protocolRequestCarModelEO.getRequestedCarCount(),
						protocolRequestCarModelEO.getOriginalRequestedCarCount(),
						protocolRequestCarModelEO.getCurrentCarCount());
				requestedDiscount = resolveEffectiveDiscount(
						protocolRequestCarModelEO.getRequestedDiscount(),
						protocolRequestCarModelEO.getOriginalRequestedDiscount(),
						defaultDiscountData.getDiscount(),
						protocolRequestCarModelEO.getCurrentDiscount());
				requestedDiscountType = resolveEffectiveDiscountType(
						protocolRequestCarModelEO.getRequestedDiscountType(),
						protocolRequestCarModelEO.getOriginalRequestedDiscountType(),
						protocolRequestCarModelEO.getCurrentDiscountType(),
						defaultDiscountData.getDiscountType());
				requestedDealerRestMargin = resolveEffectiveDealerRestMargin(
						protocolRequestCarModelEO.getRequestedDealerRestMargin(),
						defaultDiscountData.getDealerRestMargin(),
						protocolRequestCarModelEO.getCurrentDealerRestMargin());
				requestedDealerRestMarginAmount = resolveEffectiveDealerRestMarginAmount(
						protocolRequestCarModelEO.getRequestedDealerRestMarginAmount(),
						defaultDiscountData.getDealerRestMarginAmount(),
						protocolRequestCarModelEO.getCurrentDealerRestMarginAmount());
			}

			comment = protocolRequestCarModelEO.getComment();
			validUntil = protocolRequestCarModelEO.getValidUntil();
			state = null;
			conflictSolutionType = resolveOriginalProtocolRequestCarModelConflictSolutionType(
					protocolRequestCarModelEO,
					protocolRequestCarModelValidationResult);
		}

		BCcProtocolRequestCarModelValidUntilConfiguration protocolRequestCarModelValidUntilConfiguration = resolveProtocolRequestCarModelValidUntilConfiguration(
				protocolRequestCarModelEO,
				conflictSolutionType,
				validUntil,
				protocolRequestCarModelValidationResult);
		validUntil = protocolRequestCarModelValidUntilConfiguration.getValidUntil();

		boolean carCountRequired;
		boolean requestedCarCountWarning;
		BCnPermissionLevel validSinceModificationPermissionLevel;
		BCnPermissionLevel carCountAndDiscountPermissionLevel;
		BCnPermissionLevel discountTypePermissionLevel;
		BCnPermissionLevel protocolRequestDealerRestMarginAndAmountPermissionLevel;
		if (protocolRequestCarModelValidUntilConfiguration.isResetAllFields()) {
			requestedCarCount = protocolRequestCarModelEO.getCurrentCarCount();
			requestedDiscount = protocolRequestCarModelEO.getCurrentDiscount();
			requestedDiscountType = protocolRequestCarModelEO.getCurrentDiscountType();
			requestedDealerRestMargin = protocolRequestCarModelEO.getCurrentDealerRestMargin();
			requestedDealerRestMarginAmount = protocolRequestCarModelEO.getCurrentDealerRestMarginAmount();
			carCountRequired = false;
			requestedCarCountWarning = false;
			isValidSinceManual = false;
			validSince = calculateProtocolRequestCarModelValidSince(
					protocolRequestCarModelEO,
					BCnProtocolRequestTransformType.CHANGED_DISCOUNT);
			validSinceModificationPermissionLevel = BCnPermissionLevel.HIDDEN;
			carCountAndDiscountPermissionLevel = BCnPermissionLevel.DISABLED;
			discountTypePermissionLevel = BCnPermissionLevel.DISABLED;
			protocolRequestDealerRestMarginAndAmountPermissionLevel = BCnPermissionLevel.DISABLED;
		}
		else {

			validSinceModificationPermissionLevel = protocolRequestCarModelValidSinceConfiguration.getValidSinceModificationPermissionLevel();
			carCountAndDiscountPermissionLevel = resolveProtocolRequestCarCountAndDiscountPermissionLevel(
					protocolRequestCarModelEO,
					protocolRequestCarModelValidationResult);
			carCountRequired = resolveIsRequestedCarCountRequired(protocolRequestEO);
			discountTypePermissionLevel = carCountAndDiscountPermissionLevel;

			if (!BCnPermissionLevel.ENABLED.equals(carCountAndDiscountPermissionLevel)) {
				requestedCarCount = protocolRequestCarModelEO.getCurrentCarCount();
				requestedDiscount = protocolRequestCarModelEO.getCurrentDiscount();
				requestedDiscountType = protocolRequestCarModelEO.getCurrentDiscountType();
				requestedDealerRestMargin = protocolRequestCarModelEO.getCurrentDealerRestMargin();
				requestedDealerRestMarginAmount = protocolRequestCarModelEO.getCurrentDealerRestMarginAmount();
				requestedCarCountWarning = false;
			}
			else {
				requestedCarCountWarning = carCountRequired && requestedCarCount == null && requestedDiscount != null;
			}

			if (requestedDiscount == null) {
				//	requestedDiscountType = null;
				requestedDealerRestMargin = null;
				requestedDealerRestMarginAmount = null;
				//	discountTypePermissionLevel = BCnPermissionLevel.DISABLED;
				protocolRequestDealerRestMarginAndAmountPermissionLevel = BCnPermissionLevel.DISABLED;
			}
			else {
				//discountTypePermissionLevel = carCountAndDiscountPermissionLevel;
				protocolRequestDealerRestMarginAndAmountPermissionLevel = carCountAndDiscountPermissionLevel;
			}
		}

		BCnProtocolRequestTransformType transformType = protocolCoreService.resolveProtocolRequestTransformType(
				aProtocolRequestCarModelId,
				requestedCarCount,
				requestedDiscount,
				requestedDiscountType,
				requestedDealerRestMargin,
				requestedDealerRestMarginAmount,
				isValidSinceManual ? validSince : null,
				validUntil);

		List<BCnProtocolRequestCarModelState> availableStateList = resolveAvailableProtocolRequestCarModelStateList(
				transformType,
				protocolRequestEO.getProtocolRequestType());
		state = resolveProtocolRequestCarModelState(
				protocolRequestCarModelEO,
				state,
				availableStateList,
				transformType,
				requestedDiscount,
				requestedDiscountType,
				requestedDealerRestMargin,
				requestedDealerRestMarginAmount,
				defaultDiscountData,
				validUntil);

		BCiProtocolRequestCarModelSystemInfoOTO protocolRequestCarModelSystemInfoOTO = resolveProtocolRequestCarModelSystemInfoOTO(
				aSessionUser,
				protocolRequestCarModelEO,
				transformType,
				requestedDiscount,
				conflictSolutionType, protocolRequestCarModelValidationResult);

		BCnPermissionLevel followupCarModelPermissionLevel =
				followupCarModelEO == null ? BCnPermissionLevel.HIDDEN : BCnPermissionLevel.ENABLED;
		BCnPermissionLevel originalRequestedDataPermissionLevel = BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())
				? BCnPermissionLevel.DISABLED
				: BCnPermissionLevel.HIDDEN;

		BCiProtocolRequestCarModelDetailOTO protocolRequestCarModelDetailOTO = protocolRequestTOHelper.fillProtocolRequestCarModelDetailOTO(
				new BCcgdProtocolRequestCarModelDetailOTO(),
				protocolRequestCarModelEO,
				carModelEO,
				followupCarModelEO,
				requestedCarCount,
				requestedCarCountWarning,
				requestedDiscount,
				defaultDiscountData.getDiscount(),
				requestedDiscountType,
				requestedDealerRestMargin,
				requestedDealerRestMarginAmount,
				comment,
				validSince,
				protocolRequestCarModelValidSinceConfiguration.getValidSinceMinValue(),
				protocolRequestCarModelValidSinceConfiguration.getValidSinceMaxValue(),
				isValidSinceManual,
				validUntil,
				protocolRequestCarModelValidUntilConfiguration.getValidUntilMinValue(),
				protocolRequestCarModelValidUntilConfiguration.getValidUntilMaxValue(),
				protocolRequestCarModelValidUntilConfiguration.isShowValidUntilWarning(),
				state,
				protocolRequestCarModelSystemInfoOTO,
				carCountRequired,
				availableStateList,
				followupCarModelPermissionLevel,
				carCountAndDiscountPermissionLevel,
				carCountAndDiscountPermissionLevel,
				discountTypePermissionLevel,
				originalRequestedDataPermissionLevel,
				originalRequestedDataPermissionLevel,
				protocolRequestDealerRestMarginAndAmountPermissionLevel,
				protocolRequestDealerRestMarginAndAmountPermissionLevel,
				validSinceModificationPermissionLevel,
				protocolRequestCarModelValidUntilConfiguration.getValidUntilModificationPermissionLevel());

		return protocolRequestCarModelDetailOTO;
	}

	private Integer normalizeCarCount(Integer aCarCount) {
		if (aCarCount != null && aCarCount.compareTo(BCsCommonConsts.MINIMAL_PROTOCOL_CAR_COUNT) < 0) {
			return null;
		}
		return aCarCount;
	}

	private BCcCarModelEO resolveFollowupCarModel(
			BCcProtocolBaseConditionCarModelEO aCurrentProtocolBaseConditionCarModelEO,
			BCcDataId aProtocolCarModelBaseConditionId) {

		if (aProtocolCarModelBaseConditionId == null || BCsObjectUtils.objectsEqual(
				aCurrentProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId(), aProtocolCarModelBaseConditionId)) {
			return null;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				aProtocolCarModelBaseConditionId,
				LockMode.NONE);

		if (BCsObjectUtils.objectsEqual(aCurrentProtocolBaseConditionCarModelEO.getCarModel(), protocolBaseConditionCarModelEO.getCarModel())) {
			return null;
		}
		return protocolBaseConditionCarModelEO.getCarModel();
	}

	private void validateProtocolRequestCarModelBaseCondition(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCnProtocolRequestTransformType aTransformType,
			BCiProtocolRequestCarModelValidationResult aProtocolRequestCarModelValidationResult) {

		if (aProtocolRequestCarModelValidationResult.isValid()
				|| aProtocolRequestCarModelValidationResult.getRecalculatedProtocolBaseConditionCarModelId() != null
				|| aProtocolRequestCarModelValidationResult.isCustomCarModel()) {
			return;
		}

		if (aTransformType == null || BCnProtocolRequestTransformType.CHANGED_VALIDITY.equals(aTransformType)) {
			return;
		}

		BCcProtocolCarModelEO protocolCarModelEO = aProtocolRequestCarModelEO.getProtocolCarModel();
		if (protocolCarModelEO == null) {
			throw new IllegalStateException("The new car model is no longer available in the protocol base condition!");
		}
		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();

		String carModelName = protocolCarModelEO.getProtocolBaseConditionCarModel().getCarModel().getCarModelName();
		String validSinceFormatted = BCsCommonUtils.formatShortDate(
				protocolRequestEO.getProtocolBaseCondition().getValidSince(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());
		String validUntilFormatted = BCsCommonUtils.formatShortDate(
				protocolRequestEO.getProtocolBaseCondition().getValidUntil(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		throw localizableException(
				BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_CARMODELNOTAVAILABLEINPROTOCOLBASECO,
						carModelName,
						validSinceFormatted,
						validUntilFormatted),
				BCnMessageType.WARNING);
	}

	/**
	 * Modifies protocol request car model data
	 *
	 * @param aSessionUser the session user
	 * @param aProtocolRequestCarModelEO protocol request car model EO
	 * @param aProtocolRequestCarModelITO protocol request car model ITO
	 * @return is data changed flag
	 */
	public boolean modifyProtocolRequestCarModelData(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCiProtocolRequestCarModelITO aProtocolRequestCarModelITO) {

		return modifyProtocolRequestCarModelData(
				aSessionUser,
				aProtocolRequestCarModelEO,
				aProtocolRequestCarModelITO,
				true);

	}

	private boolean modifyProtocolRequestCarModelData(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCiProtocolRequestCarModelITO aProtocolRequestCarModelITO,
			boolean aThrowValidationExceptions) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();

		Integer requestedCarCount = normalizeCarCount(aProtocolRequestCarModelITO.getRequestedCarCount());
		BigDecimal requestedDiscount = aProtocolRequestCarModelITO.getRequestedDiscount();
		BCnDiscountType requestedDiscountType = aProtocolRequestCarModelITO.getRequestedDiscountType();
		BigDecimal requestedDealerRestMargin = aProtocolRequestCarModelITO.getRequestedDealerRestMargin();
		BigDecimal requestedDealerRestMarginAmount = aProtocolRequestCarModelITO.getRequestedDealerRestMarginAmount();
		String comment = aProtocolRequestCarModelITO.getComment();

		BCcProtocolRequestCarModelValidSinceConfiguration protocolRequestCarModelValidSinceConfiguration = resolveValidSinceConfiguration(
				aSessionUser,
				aProtocolRequestCarModelITO,
				aProtocolRequestCarModelEO);

		Date validSince = protocolRequestCarModelValidSinceConfiguration.getValidSince();
		Date validUntil = normalizeValidUntil(aProtocolRequestCarModelITO.getValidUntil());

		BCiProtocolRequestCarModelValidationResult protocolRequestCarModelValidationResult = protocolCoreService.validateProtocolRequestCarModel(
				aProtocolRequestCarModelEO.getProtocolRequestCarModelId());
		BCnPermissionLevel carCountAndDiscountModificationPermissionLevel = resolveProtocolRequestCarCountAndDiscountPermissionLevel(
				aProtocolRequestCarModelEO,
				protocolRequestCarModelValidationResult);

		BCnProtocolRequestTransformType transformType = protocolCoreService.resolveProtocolRequestTransformType(
				aProtocolRequestCarModelEO.getProtocolRequestCarModelId(),
				requestedCarCount,
				requestedDiscount,
				requestedDiscountType,
				requestedDealerRestMargin,
				requestedDealerRestMarginAmount,
				protocolRequestCarModelValidSinceConfiguration.isValidSinceManual() ? validSince : null,
				validUntil);

		try {
			validateProtocolRequestCarModelDiscountData(
					aProtocolRequestCarModelEO,
					aProtocolRequestCarModelITO.getState(),
					requestedCarCount,
					requestedDiscount,
					requestedDiscountType,
					requestedDealerRestMargin,
					requestedDealerRestMarginAmount,
					carCountAndDiscountModificationPermissionLevel);
			validateProtocolRequestCarModelValidityPeriod(
					aProtocolRequestCarModelEO,
					validUntil,
					validSince,
					protocolRequestCarModelValidSinceConfiguration,
					aProtocolRequestCarModelITO.getConflictSolutionType(),
					transformType,
					protocolRequestCarModelValidationResult);
			validateProtocolRequestCarModelState(
					transformType,
					protocolRequestEO.getProtocolRequestType(),
					aProtocolRequestCarModelITO.getState());
			validateProtocolRequestCarModelBaseCondition(aProtocolRequestCarModelEO, transformType, protocolRequestCarModelValidationResult);
		}
		catch (Throwable aThrowable) {
			if (aThrowValidationExceptions) {
				throw aThrowable;
			}
			return false;
		}

		boolean changed = protocolCoreService.updateProtocolRequestCarModel(
				aProtocolRequestCarModelEO.getProtocolRequestCarModelId(),
				BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(transformType),
				aProtocolRequestCarModelRequestedData -> {

					if (protocolRequestCarModelValidSinceConfiguration.isValidSinceManual()) {
						aProtocolRequestCarModelRequestedData.setForcedValidSince(normalizeValidSince(protocolRequestCarModelValidSinceConfiguration.getValidSince()));
					}

					aProtocolRequestCarModelRequestedData.setValidUntil(validUntil);
					aProtocolRequestCarModelRequestedData.setRequestedCarCount(requestedCarCount);
					aProtocolRequestCarModelRequestedData.setRequestedDiscount(requestedDiscount);
					aProtocolRequestCarModelRequestedData.setRequestedDiscountType(requestedDiscountType);
					aProtocolRequestCarModelRequestedData.setRequestedDealerRestMargin(requestedDealerRestMargin);
					aProtocolRequestCarModelRequestedData.setRequestedDealerRestMarginAmount(requestedDealerRestMarginAmount);

				}, (aOriginalState, aRecalculatedState) -> aProtocolRequestCarModelITO.getState());

		changed = updateValue(
				comment,
				aProtocolRequestCarModelEO.getComment(),
				aProtocolRequestCarModelEO::setComment,
				changed);

		protocolDAO.flush();
		return changed;
	}

	/**
	 * @param aProtocolBaseConditionCarModelId protocol base condition car model id
	 * @return default data
	 */
	public BCcDefaultDiscountData resolveDefaultDiscountData(BCcDataId aProtocolBaseConditionCarModelId) {

		if (aProtocolBaseConditionCarModelId == null) {
			return new BCcDefaultDiscountData(null, BCsCommonConsts.DEFAULT_DISCOUNT_TYPE, null, null);
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
				aProtocolBaseConditionCarModelId,
				LockMode.NONE);

		BigDecimal defaultDiscount = protocolBaseConditionCarModelEO.getDefaultDiscount();
		BigDecimal defaultDealerRestMargin = protocolBaseConditionCarModelEO.getDefaultDealerRestMargin();
		BigDecimal defaultDealerRestMarginAmount = protocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount();

		return new BCcDefaultDiscountData(
				defaultDiscount,
				protocolBaseConditionCarModelEO.getProtocolBaseCondition().getDefaultDiscountType(),
				defaultDealerRestMargin,
				defaultDealerRestMarginAmount);
	}

	private Date calculateProtocolRequestCarModelValidSince(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCnProtocolRequestTransformType aTransformType) {

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();

		Date validSince;
		if (BCnProtocolRequestTransformType.CHANGED_VALIDITY.equals(aTransformType)) {
			BCcProtocolCarModelEO protocolCarModelEO = aProtocolRequestCarModelEO.getProtocolCarModel();
			validSince = BCsCommonUtils.coalesce(
					protocolCarModelEO != null ? protocolCarModelEO.getValidSince() : null,
					protocolRequestEO.getValidSince());
		}
		else {
			validSince = protocolRequestEO.getValidSince();
		}

		return validSince;
	}

	private BCnProtocolRequestCarModelState resolveProtocolRequestCarModelState(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCnProtocolRequestCarModelState aProtocolRequestCarModelState,
			List<BCnProtocolRequestCarModelState> aAvailableProtocolRequestCarModelStateList,
			BCnProtocolRequestTransformType aTransformType,
			BigDecimal aRequestedDiscount,
			BCnDiscountType aRequestedDiscountType,
			BigDecimal aRequestedRestMargin,
			BigDecimal aRequestedRestMarginAmount,
			BCcDefaultDiscountData aDefaultDiscountData,
			Date aValidUntil) {

		if (aAvailableProtocolRequestCarModelStateList.isEmpty()) {
			return null;
		}

		BCnProtocolRequestCarModelState state = null;
		if (aProtocolRequestCarModelState != null) {
			state = aProtocolRequestCarModelState;
		}
		else if (!BCnProtocolRequestCarModelState.NONE.equals(aProtocolRequestCarModelEO.getState())) {
			state = aProtocolRequestCarModelEO.getState();
		}
		else if (aTransformType != null) {
			BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();

			if (BCsObjectUtils.objectsEqual(protocolRequestEO.getEffectiveProtocolValidUntil(), aValidUntil)
					&& BCsObjectUtils.objectsEqual(aRequestedDiscount, aDefaultDiscountData.getDiscount())
					&& BCsObjectUtils.objectsEqual(aRequestedRestMargin, aDefaultDiscountData.getDealerRestMargin())
					&& BCsObjectUtils.objectsEqual(aRequestedRestMarginAmount, aDefaultDiscountData.getDealerRestMarginAmount())) {
				state = BCnProtocolRequestCarModelState.ACCEPTED;
			}
			else {
				state = BCnProtocolRequestCarModelState.PENDING;
			}
		}

		if (state != null && aAvailableProtocolRequestCarModelStateList.contains(state)) {
			return state;
		}

		return aAvailableProtocolRequestCarModelStateList.get(0);
	}

	private BCnProtocolRequestCarModelConflictSolutionType resolveOriginalProtocolRequestCarModelConflictSolutionType(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCiProtocolRequestCarModelValidationResult aProtocolRequestCarModelValidationResult) {

		BCnProtocolRequestTransformType transformType = aProtocolRequestCarModelEO.getTransformType();
		List<BCcDataId> overlappingProtocolCarModelIdList = aProtocolRequestCarModelValidationResult.getOverlappingProtocolCarModelIdList();
		if ((!BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(transformType)
				&& !BCnProtocolRequestTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS.equals(transformType))
				|| overlappingProtocolCarModelIdList.isEmpty()
				|| aProtocolRequestCarModelEO.getValidUntil() == null) {
			return null;
		}

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		List<BCcProtocolCarModelEO> protocolCarModelList = overlappingProtocolCarModelIdList.stream()
				.map(e -> protocolDAO.getProtocolCarModel(e, LockMode.NONE))
				.collect(Collectors.toList());

		Date minValidSince = protocolCarModelList.stream().map(BCcProtocolCarModelEO::getValidSince).min(Comparator.naturalOrder()).orElse(null);
		if (minValidSince != null) {
			Date validUntil = normalizeValidUntil(minValidSince, -1);
			if (BCsObjectUtils.objectsEqual(aProtocolRequestCarModelEO.getValidUntil(), validUntil)) {
				return BCnProtocolRequestCarModelConflictSolutionType.FIT_IN;
			}
		}

		Date maxValidUntil = protocolCarModelList.stream().map(BCcProtocolCarModelEO::getValidUntil).max(Comparator.naturalOrder()).orElse(null);
		if (maxValidUntil != null && BCsObjectUtils.objectsEqual(aProtocolRequestCarModelEO.getValidUntil(), maxValidUntil)) {
			return BCnProtocolRequestCarModelConflictSolutionType.MERGE;
		}
		return null;
	}

	private BCiProtocolRequestCarModelSystemInfoOTO resolveProtocolRequestCarModelSystemInfoOTO(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCnProtocolRequestTransformType aTransformType,
			BigDecimal aRequestedDiscount,
			BCnProtocolRequestCarModelConflictSolutionType aConflictSolutionType,
			BCiProtocolRequestCarModelValidationResult aProtocolRequestCarModelValidationResult) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		List<String> messageList = new ArrayList<>();

		if (BCnProtocolRequestTransformType.NEW_CAR_MODEL.equals(aTransformType)
				|| BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(aTransformType)) {
			protocolCoreService.validateProtocolRequestCarModelDiscount(
					aSessionUser,
					aProtocolRequestCarModelEO.getProtocolRequestCarModelId(),
					aRequestedDiscount,
					messageList);
		}

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		BCcCurrencyEO currencyEO = protocolEO.getMarket().getCurrency();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolRequestEO.getProtocolBaseCondition();
		List<BCiProtocolCoreService.BCiProtocolBaseCarModelPeriod> protocolBaseCarModelPeriodList = aProtocolRequestCarModelValidationResult.getProtocolBaseCarModelPeriodList();

		BCiProtocolCoreService.BCiProtocolBaseCarModelPeriod lastValidPeriod = protocolBaseCarModelPeriodList.stream().filter(
						BCiProtocolCoreService.BCiProtocolBaseCarModelPeriod::isValidPeriod)
				.max(Comparator.comparing(BCiProtocolCoreService.BCiProtocolBaseCarModelPeriod::getValidUntil))
				.orElse(null);
		if (lastValidPeriod == null) {
			messageList.add(BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_NOBASECONDITIONFORMODEL));
		}
		else {
			if (lastValidPeriod.getValidUntil().before(protocolRequestEO.getEffectiveProtocolValidUntil())) {
				messageList.add(BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_BASECONDITIONENDBEFOREPROTOCOL));
			}

			if (protocolBaseCarModelPeriodList.size() > 1) {
				messageList.add(BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_FUTURECONDITIONS));
				AtomicInteger counter = new AtomicInteger(1);
				protocolBaseCarModelPeriodList.stream()
						.filter(e -> {
							if (e.getProtocolBaseConditionCarModelId() == null) {
								return true;
							}
							BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolDAO.getProtocolBaseConditionCarModel(
									e.getProtocolBaseConditionCarModelId(),
									LockMode.NONE);
							return !BCsObjectUtils.objectsEqual(protocolBaseConditionEO, protocolBaseConditionCarModelEO.getProtocolBaseCondition());
						})
						.map(e -> {
							if (e.getProtocolBaseConditionCarModelId() == null) {
								if (e.isValidPeriod()) {
									return null;
								}
								return BCsLocalizator.getText(
										BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_MODELWITHOUTBASECONDITION,
										counter.getAndIncrement(),
										BCsCommonUtils.formatShortDate(e.getValidSince(), aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale()),
										BCsCommonUtils.formatShortDate(e.getValidUntil(), aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale()));
							}

							BCcDefaultDiscountData defaultDiscountData = resolveDefaultDiscountData(e.getProtocolBaseConditionCarModelId());

							if (defaultDiscountData.getDiscount() == null) {
								return BCsLocalizator.getText(
										BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_CARMODELBASECONDITIONOBONUSINFO,
										counter.getAndIncrement(),
										BCsCommonUtils.formatShortDate(e.getValidSince(), aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale()),
										BCsCommonUtils.formatShortDate(e.getValidUntil(), aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale()));
							}

							if (defaultDiscountData.getDealerRestMargin() == null && defaultDiscountData.getDealerRestMarginAmount() == null) {
								return BCsLocalizator.getText(
										BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_CARMODELBASECONDITIOBONUSINFO,
										counter.getAndIncrement(),
										BCsCommonUtils.formatShortDate(e.getValidSince(), aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale()),
										BCsCommonUtils.formatShortDate(e.getValidUntil(), aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale()),
										defaultDiscountData.getDiscount());
							}

							BigDecimal value;
							String symbol;
							if (defaultDiscountData.getDealerRestMargin() != null) {
								value = defaultDiscountData.getDealerRestMargin();
								symbol = "%";
							}
							else {
								value = defaultDiscountData.getDealerRestMarginAmount();
								symbol = currencyEO.getCurrencySymbol();
							}

							return BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_DEFAULTDEALERRESTMARGININFO,
									counter.getAndIncrement(),
									BCsCommonUtils.formatShortDate(e.getValidSince(), aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale()),
									BCsCommonUtils.formatShortDate(e.getValidUntil(), aSessionUser.getCurrentTimeZone(), aSessionUser.getCurrentLocale()),
									defaultDiscountData.getDiscount(), value, symbol);

						})
						.filter(Objects::nonNull)
						.forEach(messageList::add);
			}
		}

		List<BCcDataId> overlappingProtocolCarModelIdList = aProtocolRequestCarModelValidationResult.getOverlappingProtocolCarModelIdList();

		List<String> conflictMessageList;
		if (overlappingProtocolCarModelIdList.isEmpty() || (!BCnProtocolRequestTransformType.CHANGED_DISCOUNT.equals(aTransformType)
				&& !BCnProtocolRequestTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS.equals(aTransformType)
				&& !BCnProtocolRequestTransformType.NEW_CAR_MODEL.equals(aTransformType))) {
			conflictMessageList = Collections.emptyList();
		}
		else {
			AtomicInteger counter = new AtomicInteger(1);
			conflictMessageList = overlappingProtocolCarModelIdList.stream().map(e -> {

				BCcProtocolCarModelEO protocolCarModelEO = protocolDAO.getProtocolCarModel(e, LockMode.NONE);

				BigDecimal dealerRestMarginValue;
				String symbol;
				if (protocolCarModelEO.getDealerRestMargin() != null) {
					dealerRestMarginValue = protocolCarModelEO.getDealerRestMargin();
					symbol = "%";
				}
				else if (protocolCarModelEO.getDealerRestMarginAmount() != null) {
					dealerRestMarginValue = protocolCarModelEO.getDealerRestMarginAmount();
					symbol = currencyEO.getCurrencySymbol();
				}
				else {
					dealerRestMarginValue = BigDecimal.ZERO;
					symbol = "%";
				}

				return BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_EXISTINGPROTOCOLCARMODELDISCOUNTANDD,
						counter.getAndIncrement(),
						BCsCommonUtils.formatShortDate(
								protocolCarModelEO.getValidSince(),
								aSessionUser.getCurrentTimeZone(),
								aSessionUser.getCurrentLocale()),
						BCsCommonUtils.formatShortDate(
								protocolCarModelEO.getValidUntil(),
								aSessionUser.getCurrentTimeZone(),
								aSessionUser.getCurrentLocale()),
						protocolCarModelEO.getDiscount(),
						dealerRestMarginValue,
						symbol);

			}).collect(Collectors.toList());
		}

		if (messageList.isEmpty() && conflictMessageList.isEmpty()) {
			return null;
		}

		BCnPermissionLevel conflictSolutionTypePermissionLevel = resolveProtocolRequestConflictSolutionTypePermissionLevel(
				aProtocolRequestCarModelValidationResult,
				aTransformType);
		BCnProtocolRequestCarModelConflictSolutionType conflictSolutionType = BCnPermissionLevel.ENABLED.equals(
				conflictSolutionTypePermissionLevel) ? aConflictSolutionType : null;

		BCiProtocolRequestCarModelSystemInfoOTO protocolRequestCarModelSystemInfoOTO = protocolRequestTOHelper.fillProtocolRequestCarModelSystemInfoOTO(
				new BCcgdProtocolRequestCarModelSystemInfoOTO(),
				messageList,
				conflictSolutionType,
				conflictMessageList,
				!conflictMessageList.isEmpty() && aConflictSolutionType == null,
				conflictSolutionTypePermissionLevel);

		return protocolRequestCarModelSystemInfoOTO;

	}

	private BCnPermissionLevel resolveProtocolRequestCarCountAndDiscountPermissionLevel(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCiProtocolRequestCarModelValidationResult aProtocolRequestCarModelValidationResult) {

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelBaseDataModificationPermissionLevel(aProtocolRequestCarModelEO);
		if (!BCnPermissionLevel.ENABLED.equals(permissionLevel)) {
			return permissionLevel;
		}

		return aProtocolRequestCarModelValidationResult.getRecalculatedProtocolBaseConditionCarModelId() != null
				|| aProtocolRequestCarModelValidationResult.isCustomCarModel()
				? BCnPermissionLevel.ENABLED
				: BCnPermissionLevel.DISABLED;
	}

	private BCnPermissionLevel resolveProtocolRequestConflictSolutionTypePermissionLevel(
			BCiProtocolRequestCarModelValidationResult aProtocolRequestCarModelValidationResult,
			BCnProtocolRequestTransformType aTransformType) {

		boolean isProtocolRequestConflictSolutionSupported = resolveIsProtocolRequestConflictSolutionSupported(
				aProtocolRequestCarModelValidationResult);

		return !isProtocolRequestConflictSolutionSupported || (
				!BCsObjectUtils.objectsEqual(aTransformType, BCnProtocolRequestTransformType.CHANGED_DISCOUNT)
						&& !BCsObjectUtils.objectsEqual(aTransformType, BCnProtocolRequestTransformType.CHANGED_CAR_MODEL_OPTIONS_OR_VERSIONS)
						&& !BCsObjectUtils.objectsEqual(aTransformType, BCnProtocolRequestTransformType.NEW_CAR_MODEL))
				? BCnPermissionLevel.HIDDEN
				: BCnPermissionLevel.ENABLED;
	}

	private boolean resolveIsProtocolRequestConflictSolutionSupported(BCiProtocolRequestCarModelValidationResult aProtocolRequestCarModelValidationResult) {
		return aProtocolRequestCarModelValidationResult.getRecalculatedProtocolBaseConditionCarModelId() != null
				&& !aProtocolRequestCarModelValidationResult.getOverlappingProtocolCarModelIdList().isEmpty();
	}

	private BCcProtocolRequestCarModelValidSinceConfiguration resolveValidSinceConfiguration(
			BCiSessionUser aSessionUser,
			BCiProtocolRequestCarModelITO aProtocolRequestCarModelITO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {

		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();

		Date minimalValidSince = protocolRequestEO.getEffectiveProtocolValidSince();
		Date maximalValidSince = normalizeValidSince(protocolRequestEO.getValidSince());
		BCnPermissionLevel validSinceModificationPermissionLevel = protocolSecurityResolver.resolveProtocolRequestCarModelValidSinceModificationPermissionLevel(
				aSessionUser,
				aProtocolRequestCarModelEO.getProtocolRequestCarModelId());

		if (aProtocolRequestCarModelITO == null) {
			Date validSince = BCsCommonUtils.coalesce(
					aProtocolRequestCarModelEO.getValidSince(),
					protocolRequestEO.getValidSince());
			Date calculatedValidSince = calculateProtocolRequestCarModelValidSince(
					aProtocolRequestCarModelEO,
					aProtocolRequestCarModelEO.getTransformType());

			boolean isValidSinceManual = !BCsObjectUtils.objectsEqual(validSince, calculatedValidSince);

			return new BCcProtocolRequestCarModelValidSinceConfiguration(
					isValidSinceManual,
					validSince,
					minimalValidSince,
					maximalValidSince,
					validSinceModificationPermissionLevel);
		}

		Date manualValidSince = normalizeValidSince(aProtocolRequestCarModelITO.getValidSince());
		Date validUntil = normalizeValidUntil(aProtocolRequestCarModelITO.getValidUntil());

		BCnProtocolRequestTransformType transformType = protocolCoreService.resolveProtocolRequestTransformType(
				aProtocolRequestCarModelEO.getProtocolRequestCarModelId(),
				aProtocolRequestCarModelITO.getRequestedCarCount(),
				aProtocolRequestCarModelITO.getRequestedDiscount(),
				aProtocolRequestCarModelITO.getRequestedDiscountType(),
				aProtocolRequestCarModelITO.getRequestedDealerRestMargin(),
				aProtocolRequestCarModelITO.getRequestedDealerRestMarginAmount(),
				null,
				validUntil);

		Date calculatedValidSince = calculateProtocolRequestCarModelValidSince(aProtocolRequestCarModelEO, transformType);
		if (aProtocolRequestCarModelITO.isValidSinceManual() && !BCsObjectUtils.objectsEqual(
				manualValidSince,
				calculatedValidSince)) {

			return new BCcProtocolRequestCarModelValidSinceConfiguration(
					true,
					manualValidSince,
					minimalValidSince,
					maximalValidSince,
					validSinceModificationPermissionLevel);
		}

		return new BCcProtocolRequestCarModelValidSinceConfiguration(
				false,
				calculatedValidSince,
				minimalValidSince,
				maximalValidSince,
				validSinceModificationPermissionLevel);
	}

	private BCcProtocolRequestCarModelValidUntilConfiguration resolveProtocolRequestCarModelValidUntilConfiguration(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCnProtocolRequestCarModelConflictSolutionType aConflictSolutionType,
			Date aValidUntil,
			BCiProtocolRequestCarModelValidationResult aProtocolRequestCarModelValidationResult) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();

		BCnPermissionLevel permissionLevel = resolveProtocolRequestCarModelBaseDataModificationPermissionLevel(aProtocolRequestCarModelEO);

		Date resetDate = normalizeValidUntil(protocolRequestEO.getValidSince(), -1);
		if (aConflictSolutionType == null) {
			if (aValidUntil != null) {
				if (BCsObjectUtils.objectsEqual(resetDate, aValidUntil)) {
					return new BCcProtocolRequestCarModelValidUntilConfiguration(
							true,
							false,
							resetDate,
							protocolRequestEO.getEffectiveProtocolValidUntil(),
							aValidUntil,
							permissionLevel);
				}
				return new BCcProtocolRequestCarModelValidUntilConfiguration(
						false,
						false,
						resetDate,
						protocolRequestEO.getEffectiveProtocolValidUntil(),
						aValidUntil,
						permissionLevel);
			}

			List<BCiProtocolCoreService.BCiProtocolBaseCarModelPeriod> protocolBaseCarModelPeriodList = aProtocolRequestCarModelValidationResult.getProtocolBaseCarModelPeriodList();
			Date maxValidUntil = protocolBaseCarModelPeriodList.stream()
					.filter(BCiProtocolCoreService.BCiProtocolBaseCarModelPeriod::isValidPeriod)
					.map(BCiProtocolCoreService.BCiProtocolBaseCarModelPeriod::getValidUntil)
					.max(Comparator.naturalOrder()).orElse(null);

			if (maxValidUntil != null && maxValidUntil.before(protocolRequestEO.getEffectiveProtocolValidUntil())) {
				return new BCcProtocolRequestCarModelValidUntilConfiguration(
						false,
						true,
						resetDate,
						protocolRequestEO.getEffectiveProtocolValidUntil(),
						maxValidUntil,
						permissionLevel);
			}

			return new BCcProtocolRequestCarModelValidUntilConfiguration(
					false,
					false,
					resetDate,
					protocolRequestEO.getEffectiveProtocolValidUntil(),
					protocolRequestEO.getEffectiveProtocolValidUntil(),
					permissionLevel);
		}

		List<BCcDataId> overlappingProtocolCarModelIdList = aProtocolRequestCarModelValidationResult.getOverlappingProtocolCarModelIdList();
		Date validUntil;
		if (BCnProtocolRequestCarModelConflictSolutionType.FIT_IN.equals(aConflictSolutionType)) {
			Date nextValidSince = overlappingProtocolCarModelIdList.stream().map(e -> protocolDAO.getProtocolCarModel(e, LockMode.NONE))
					.map(BCcProtocolCarModelEO::getValidSince).min(Comparator.naturalOrder()).orElseThrow();
			validUntil = normalizeValidUntil(nextValidSince, -1);
		}
		else if (BCnProtocolRequestCarModelConflictSolutionType.MERGE.equals(aConflictSolutionType)) {
			validUntil = overlappingProtocolCarModelIdList.stream().map(e -> protocolDAO.getProtocolCarModel(e, LockMode.NONE))
					.map(BCcProtocolCarModelEO::getValidUntil).max(Comparator.naturalOrder()).orElseThrow();
		}
		else {
			throw new IllegalStateException("Unsupported solution type [" + aConflictSolutionType + "]");
		}

		return new BCcProtocolRequestCarModelValidUntilConfiguration(
				false,
				false,
				null,
				null,
				validUntil,
				BCnPermissionLevel.DISABLED);
	}

	private BCnPermissionLevel resolveProtocolRequestCarModelBaseDataModificationPermissionLevel(BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO) {
		return BCnProtocolRequestTransformType.REPLACE_CAR_MODEL.equals(aProtocolRequestCarModelEO.getTransformType())
				? BCnPermissionLevel.DISABLED
				: BCnPermissionLevel.ENABLED;
	}

	private void validateProtocolRequestCarModelDiscountData(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BCnProtocolRequestCarModelState aProtocolRequestCarModelState, Integer aRequestedCarCount,
			BigDecimal aRequestedDiscount,
			BCnDiscountType aRequestedDiscountType,
			BigDecimal aRequestedDealerRestMargin,
			BigDecimal aRequestedDealerRestMarginAmount,
			BCnPermissionLevel aModificationPermissionLevel) {

		if (!BCnPermissionLevel.ENABLED.equals(aModificationPermissionLevel)) {
			if (!BCsObjectUtils.objectsEqual(aRequestedCarCount, aProtocolRequestCarModelEO.getCurrentCarCount())) {
				throw new IllegalArgumentException("The car count can't be modified!");
			}
			if (!BCsCommonUtils.bigDecimalsEqual(aRequestedDiscount, aProtocolRequestCarModelEO.getCurrentDiscount())) {
				throw new IllegalArgumentException("The discount can't be modified!");
			}
			if (!BCsCommonUtils.bigDecimalsEqual(aRequestedDealerRestMargin, aProtocolRequestCarModelEO.getCurrentDealerRestMargin())) {
				throw new IllegalArgumentException("The dealer rest margin can't be modified!");
			}
			if (!BCsCommonUtils.bigDecimalsEqual(
					aRequestedDealerRestMarginAmount,
					aProtocolRequestCarModelEO.getCurrentDealerRestMarginAmount())) {
				throw new IllegalArgumentException("The dealer rest margin amount can't be modified!");
			}
			if (!BCsObjectUtils.objectsEqual(aRequestedDiscountType, aProtocolRequestCarModelEO.getCurrentDiscountType())) {
				throw new IllegalArgumentException("The discount type can't be modified!");
			}
		}

		if (aRequestedCarCount != null) {
			if (aRequestedCarCount.compareTo(BCsCommonConsts.MINIMAL_PROTOCOL_CAR_COUNT) < 0) {
				throw new IllegalArgumentException("The car count can't be less then [" + BCsCommonConsts.MINIMAL_PROTOCOL_CAR_COUNT + "]!");
			}

			if (aRequestedDiscount == null) {
				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_DETAIL_OTO.REQUESTED_DISCOUNT,
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_REQUESTEDDISCOUNTISEMPTY),
						BCnMessageType.WARNING);
			}
		}
		else {
			if (aRequestedDiscount != null) {
				boolean carCountRequired = resolveIsRequestedCarCountRequired(aProtocolRequestCarModelEO.getProtocolRequest());

				if (carCountRequired) {
					throw validationException(
							BCcgFacadeTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_DETAIL_OTO.REQUESTED_CAR_COUNT,
							BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_REQUESTEDCARCOUNTISEMPTY),
							BCnMessageType.WARNING);
				}
			}
		}

		if (aRequestedDiscount == null) {
			if (BCnProtocolRequestCarModelState.ACCEPTED.equals(aProtocolRequestCarModelState)) {
				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_DETAIL_OTO.REQUESTED_DISCOUNT,
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_REQUESTEDDISCOUNTISEMPTY1),
						BCnMessageType.WARNING);
			}
			if (aRequestedDealerRestMargin != null || aRequestedDealerRestMarginAmount != null) {
				throw validationException(
						BCcgFacadeTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_DETAIL_OTO.REQUESTED_DISCOUNT,
						BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_DEALERMARGINWITHOUTDISCOUNT),
						BCnMessageType.WARNING);
			}
		}

		if (aRequestedDiscountType == null) {
			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_DETAIL_OTO.REQUESTED_DISCOUNT_TYPE,
					BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_MISSINGDISCOUNTTYPE),
					BCnMessageType.WARNING);
		}

	}

	private void validateProtocolRequestCarModelValidityPeriod(
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			Date aValidUntil,
			Date aValidSince,
			BCcProtocolRequestCarModelValidSinceConfiguration aValidSinceConfiguration,
			BCnProtocolRequestCarModelConflictSolutionType aConflictSolutionType,
			BCnProtocolRequestTransformType aTransformType,
			BCiProtocolRequestCarModelValidationResult aProtocolRequestCarModelValidationResult) {
		BCcProtocolRequestEO protocolRequestEO = aProtocolRequestCarModelEO.getProtocolRequest();

		BCnPermissionLevel conflictSolutionTypePermissionLevel = resolveProtocolRequestConflictSolutionTypePermissionLevel(
				aProtocolRequestCarModelValidationResult,
				aTransformType);
		if (BCnPermissionLevel.ENABLED.equals(conflictSolutionTypePermissionLevel) && aConflictSolutionType == null) {
			throw new IllegalArgumentException("Conflict solution type can not be null!");
		}
		else if (!BCnPermissionLevel.ENABLED.equals(conflictSolutionTypePermissionLevel) && aConflictSolutionType != null) {
			throw new IllegalArgumentException("Conflict solution type must be null!");
		}

		BCcProtocolRequestCarModelValidUntilConfiguration protocolRequestCarModelValidUntilData = resolveProtocolRequestCarModelValidUntilConfiguration(
				aProtocolRequestCarModelEO,
				aConflictSolutionType,
				aValidUntil,
				aProtocolRequestCarModelValidationResult);
		Date calculatedValidSince = calculateProtocolRequestCarModelValidSince(aProtocolRequestCarModelEO, aTransformType);

		if (protocolRequestCarModelValidUntilData.isResetAllFields()) {
			if ((aTransformType != null && !BCnProtocolRequestTransformType.CHANGED_VALIDITY.equals(aTransformType))
					|| !BCsObjectUtils.objectsEqual(calculatedValidSince, aValidSince)) {
				throw new IllegalArgumentException("The change validity is only transform type allowed for given valid until!");
			}
		}
		else {
			if (aValidSince.after(aValidUntil)) {
				throw new IllegalArgumentException(
						"The valid until [" + aValidUntil + "] is before valid since [" + protocolRequestEO.getValidSince() + "]!");
			}
		}

		if (!BCsObjectUtils.objectsEqual(protocolRequestCarModelValidUntilData.getValidUntil(), aValidUntil)) {
			throw new IllegalArgumentException(
					"The valid until [" + aValidUntil + "] is expected to be [" + protocolRequestCarModelValidUntilData.getValidUntil() + "]");
		}

		validateDate(
				aValidUntil,
				protocolRequestCarModelValidUntilData.getValidUntilMinValue(),
				protocolRequestCarModelValidUntilData.getValidUntilMaxValue(),
				"ValidUntil");
		validateDate(
				aValidSince,
				aValidSinceConfiguration.getValidSinceMinValue(),
				aValidSinceConfiguration.getValidSinceMaxValue(),
				"ValidSince");

		if (!BCnPermissionLevel.ENABLED.equals(aValidSinceConfiguration.getValidSinceModificationPermissionLevel())
				&& !BCsObjectUtils.objectsEqual(aValidSince, aProtocolRequestCarModelEO.getValidSince())
				&& !BCsObjectUtils.objectsEqual(aValidSince, calculatedValidSince)) {
			throw new IllegalArgumentException("Valid since can not be modified!");
		}

	}

	private void validateProtocolRequestCarModelState(
			BCnProtocolRequestTransformType aTransformType,
			BCnProtocolRequestType aProtocolRequestType,
			BCnProtocolRequestCarModelState aState) {

		List<BCnProtocolRequestCarModelState> availableStateList = resolveAvailableProtocolRequestCarModelStateList(
				aTransformType,
				aProtocolRequestType);
		if (!availableStateList.contains(aState)) {
			throw validationException(
					BCcgFacadeTOMetadata.PROTOCOL_REQUEST_PROTOCOL_REQUEST_CAR_MODEL_DETAIL_OTO.STATE,
					BCsLocalizator.getText(
							BCrgPSAFSBundle.PROTOCOLREQUEST_FACADE_INVALIDPROTOCOLREQUESTCARMODELSTATE,
							BCsLocalizator.getText(aState.getLocalizationKey())),
					BCnMessageType.WARNING);
		}
	}

	private List<BCnProtocolRequestCarModelState> resolveAvailableProtocolRequestCarModelStateList(
			BCnProtocolRequestTransformType aTransformType,
			BCnProtocolRequestType aProtocolRequestType) {

		List<BCnProtocolRequestCarModelState> availableStateList = new ArrayList<>();
		if (aTransformType == null) {
			availableStateList.add(BCnProtocolRequestCarModelState.NONE);
			if (BCnProtocolRequestType.SOLICITATION.equals(aProtocolRequestType)) {
				availableStateList.add(BCnProtocolRequestCarModelState.REJECTED);
			}
		}
		else {
			availableStateList.add(BCnProtocolRequestCarModelState.PENDING);
			availableStateList.add(BCnProtocolRequestCarModelState.ACCEPTED);
			availableStateList.add(BCnProtocolRequestCarModelState.REJECTED);
		}

		return availableStateList;
	}

	/**
	 * Resolves whether requested car count is required for given protocol request car model
	 *
	 * @param aProtocolRequestEO the protocol request EO
	 * @return true, if the requested car count is required
	 */
	public boolean resolveIsRequestedCarCountRequired(BCcProtocolRequestEO aProtocolRequestEO) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolRequestEO.getProtocolBaseCondition().getProtocolType();
		return protocolTypeEO.isCarCountRequired();
	}

	/**
	 * @param aSessionUser session user
	 * @param aProtocolRequestCarModelEO protocol request car model EO
	 * @param aChangeTimestamp change timestamp
	 * @param aState new state
	 * @return result
	 */
	public boolean modifyProtocolRequestModelState(
			BCiSessionUser aSessionUser,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			Long aChangeTimestamp,
			BCnProtocolRequestCarModelState aState) {

		if (BCsObjectUtils.objectsEqual(aProtocolRequestCarModelEO.getState(), aState)) {
			return true;
		}

		BCiProtocolRequestCarModelDetailOTO protocolRequestCarModelDetailOTO = this.getProtocolRequestCarModelDetail(
				aSessionUser,
				aProtocolRequestCarModelEO.getProtocolRequestCarModelId(),
				null);

		List<BCnProtocolRequestCarModelState> availableStateList = protocolRequestCarModelDetailOTO.getAvailableStateList();
		if (!availableStateList.contains(aState)) {
			return false;
		}

		BCiProtocolRequestCarModelSystemInfoOTO systemInfoOTO = protocolRequestCarModelDetailOTO.getSystemInfo();
		BCnProtocolRequestCarModelConflictSolutionType conflictSolutionType = null;
		if (systemInfoOTO != null) {
			if (BCnProtocolRequestCarModelState.ACCEPTED.equals(aState) && systemInfoOTO.isSystemInfoWarning()) {
				return false;
			}
			conflictSolutionType = systemInfoOTO.getConflictSolutionType();
		}

		/* Use default data */
		BCcgdProtocolRequestCarModelITO protocolRequestCarModelITO = new BCcgdProtocolRequestCarModelITO();
		protocolRequestCarModelITO.setProtocolRequestCarModelId(protocolRequestCarModelDetailOTO.getProtocolRequestCarModelId());
		protocolRequestCarModelITO.setRequestedCarCount(protocolRequestCarModelDetailOTO.getRequestedCarCount());
		protocolRequestCarModelITO.setRequestedDiscount(protocolRequestCarModelDetailOTO.getRequestedDiscount());
		protocolRequestCarModelITO.setRequestedDiscountType(protocolRequestCarModelDetailOTO.getRequestedDiscountType());
		protocolRequestCarModelITO.setRequestedDealerRestMargin(protocolRequestCarModelDetailOTO.getRequestedDealerRestMargin());
		protocolRequestCarModelITO.setRequestedDealerRestMarginAmount(protocolRequestCarModelDetailOTO.getRequestedDealerRestMarginAmount());
		protocolRequestCarModelITO.setComment(protocolRequestCarModelDetailOTO.getComment());
		protocolRequestCarModelITO.setValidSince(protocolRequestCarModelDetailOTO.getValidSince());
		protocolRequestCarModelITO.setValidSinceManual(protocolRequestCarModelDetailOTO.isValidSinceManual());
		protocolRequestCarModelITO.setValidUntil(protocolRequestCarModelDetailOTO.getValidUntil());
		protocolRequestCarModelITO.setConflictSolutionType(conflictSolutionType);
		protocolRequestCarModelITO.setState(aState);
		protocolRequestCarModelITO.setChangeTimestamp(aChangeTimestamp);

		boolean success = modifyProtocolRequestCarModelData(
				aSessionUser,
				aProtocolRequestCarModelEO,
				protocolRequestCarModelITO,
				false);
		return success;
	}

	public static final class BCcDefaultDiscountData {

		private final BigDecimal discount;
		private final BCnDiscountType discountType;
		private final BigDecimal dealerRestMargin;
		private final BigDecimal dealerRestMarginAmount;

		private BCcDefaultDiscountData(
				BigDecimal aDiscount,
				BCnDiscountType aDiscountType,
				BigDecimal aDealerRestMargin,
				BigDecimal aDealerRestMarginAmount) {
			discount = aDiscount;
			discountType = aDiscountType;
			dealerRestMargin = aDealerRestMargin;
			dealerRestMarginAmount = aDealerRestMarginAmount;
		}

		/**
		 * @return the discount
		 */
		public BigDecimal getDiscount() {
			return discount;
		}

		/**
		 * @return the discount type
		 */
		public BCnDiscountType getDiscountType() {
			return discountType;
		}

		/**
		 * @return the dealer rest margin
		 */
		public BigDecimal getDealerRestMargin() {
			return dealerRestMargin;
		}

		/**
		 * @return the dealer rest margin amount
		 */
		public BigDecimal getDealerRestMarginAmount() {
			return dealerRestMarginAmount;
		}
	}

	private static final class BCcProtocolRequestCarModelValidSinceConfiguration {

		private final boolean isValidSinceManual;
		private final Date validSince;
		private final Date validSinceMinValue;
		private final Date validSinceMaxValue;
		private final BCnPermissionLevel validSinceModificationPermissionLevel;

		private BCcProtocolRequestCarModelValidSinceConfiguration(
				boolean aIsValidSinceManual,
				Date aValidSince,
				Date aValidSinceMinValue,
				Date aValidSinceMaxValue,
				BCnPermissionLevel aValidSinceModificationPermissionLevel) {
			isValidSinceManual = aIsValidSinceManual;
			validSince = aValidSince;

			validSinceMinValue = aValidSinceMinValue;
			validSinceMaxValue = aValidSinceMaxValue;
			validSinceModificationPermissionLevel = aValidSinceModificationPermissionLevel;
		}

		public boolean isValidSinceManual() {
			return isValidSinceManual;
		}

		public Date getValidSince() {
			return validSince;
		}

		public Date getValidSinceMinValue() {
			return validSinceMinValue;
		}

		public Date getValidSinceMaxValue() {
			return validSinceMaxValue;
		}

		public BCnPermissionLevel getValidSinceModificationPermissionLevel() {
			return validSinceModificationPermissionLevel;
		}
	}

	private static final class BCcProtocolRequestCarModelValidUntilConfiguration {

		private final Date validUntilMinValue;
		private final Date validUntilMaxValue;
		private final Date validUntil;
		private final boolean showValidUntilWarning;
		private final boolean resetAllFields;
		private final BCnPermissionLevel validUntilModificationPermissionLevel;

		private BCcProtocolRequestCarModelValidUntilConfiguration(
				boolean aResetAllFields,
				boolean aShowValidUntilWarning,
				Date aValidUntilMinValue,
				Date aValidUntilMaxValue,
				Date aValidUntil,
				BCnPermissionLevel aValidUntilModificationPermissionLevel) {
			validUntilMinValue = aValidUntilMinValue;
			validUntilMaxValue = aValidUntilMaxValue;
			validUntil = aValidUntil;
			showValidUntilWarning = aShowValidUntilWarning;
			resetAllFields = aResetAllFields;
			validUntilModificationPermissionLevel = aValidUntilModificationPermissionLevel;
		}

		public Date getValidUntilMinValue() {
			return validUntilMinValue;
		}

		public Date getValidUntilMaxValue() {
			return validUntilMaxValue;
		}

		public Date getValidUntil() {
			return validUntil;
		}

		public boolean isShowValidUntilWarning() {
			return showValidUntilWarning;
		}

		public boolean isResetAllFields() {
			return resetAllFields;
		}

		public BCnPermissionLevel getValidUntilModificationPermissionLevel() {
			return validUntilModificationPermissionLevel;
		}
	}

}