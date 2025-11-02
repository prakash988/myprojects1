package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.security.access.Authorize;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProfitabilityStudyType;
import com.bcpraha.prj.psafs.bl.core.extsys.contrib.BCiExternalContribProvider;
import com.bcpraha.prj.psafs.bl.core.metadata.BCcgdActionSecurityMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonFacade;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.common.EntityLock;
import com.bcpraha.prj.psafs.bl.facade.protocol.profitability.BCcProfitabilityStudyTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCcgdProfitabilityStudyAutomaticCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCcgdProfitabilityStudyManualCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCcgdProfitabilityStudyMessageItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyAutomaticCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyManualCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyMessageItemOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProfitabilityStudyMessageParameterEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcSystemConfigurationEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcProfitabilityStudyFacade}
 * </p>
 * <p>
 * Description: profitability study facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 6/30/2021 16:14 PM
 */
@Service
public class BCcProfitabilityStudyFacade extends BCcCommonFacade implements BCiProfitabilityStudyFacade {

	private static final String PROFITABILITY_STUDY_ID_PARAM_NAME = "aProfitabilityStudyId";

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCcProfitabilityStudyTOHelper profitabilityStudyTOHelper;

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public String createProfitabilityStudy(BCcDataId aProtocolId, BCcDataId aProtocolRequestId) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel profitabilityStudyDataUpdateSchedulingPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyCreationPermissionLevel(
				sessionUser,
				aProtocolId,
				aProtocolRequestId);

		if (!BCnPermissionLevel.ENABLED.equals(profitabilityStudyDataUpdateSchedulingPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to create profitability study!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		BCcDataModificationContext modificationContext = createModificationContext(sessionUser);

		BCcProtocolRequestEO protocolRequestEO = null;
		if (aProtocolRequestId == null) {
			protocolCoreService.invalidateCurrentProtocolProfitabilityStudy(sessionUser, modificationContext, aProtocolId);
			protocolCoreService.invalidateCurrentProtocolFinancialApproval(modificationContext, aProtocolId, null);
		}
		else {
			protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
			protocolCoreService.invalidateCurrentProtocolRequestProfitabilityStudy(sessionUser, modificationContext, aProtocolRequestId);
			protocolCoreService.invalidateCurrentProtocolRequestFinancialApproval(modificationContext, aProtocolRequestId, null);
		}

		BCcProfitabilityStudyEO profitabilityStudyEO = createProfitabilityStudy(
				sessionUser,
				protocolEO,
				protocolRequestEO,
				BCnProfitabilityStudyType.HISTORICAL);
		updateCurrentProfitabilityStudy(profitabilityStudyEO, protocolEO, protocolRequestEO);

		BCiExternalContribProvider contribProvider = getExternalProviderManager().getContribProvider();
		String externalProfitabilityStudyCreationUrl = contribProvider.getExternalProfitabilityStudyCreationUrl(protocolEO.getProtocolId());

		return externalProfitabilityStudyCreationUrl;
	}

	private BCcProfitabilityStudyEO createProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCcProtocolEO aProtocolEO,
			BCcProtocolRequestEO aProtocolRequestEO,
			BCnProfitabilityStudyType aProfitabilityStudyType) {

		BCiDaoManager daoManager = getDaoManager();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcUserEO userEO = systemDAO.getUser(aSessionUser.getUserId(), LockMode.NONE);
		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		/* HPTASK simon.kohout 27.01.2022 17:25 init state/expired at field etc. */
		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();
		Date expiredAt;
		if (BCnProfitabilityStudyType.HISTORICAL.equals(aProfitabilityStudyType)) {
			expiredAt = resolveProfitabilityStudyExpiredAt(protocolTypeEO.getMarketId(), protocolTypeEO.getMandantId());
		}
		else {
			expiredAt = null;
		}

		BCcProfitabilityStudyEO profitabilityStudyEO = new BCcProfitabilityStudyEO();
		profitabilityStudyEO.setProtocol(aProtocolEO);
		profitabilityStudyEO.setProtocolRequest(aProtocolRequestEO);
		profitabilityStudyEO.setProfitabilityStudyCode(null);
		profitabilityStudyEO.setProfitabilityStudyType(aProfitabilityStudyType);
		profitabilityStudyEO.setState(BCnProfitabilityStudyState.CREATED);
		profitabilityStudyEO.setExpiredAt(expiredAt);
		profitabilityStudyEO.setHistoricalProtocolProfitabilityStudy(false);
		profitabilityStudyEO.setValidSince(null);
		profitabilityStudyEO.setValidUntil(null);
		profitabilityStudyEO.setAnnualPotentialCarCount(null);
		profitabilityStudyEO.setEstimatedRbcvPercentage(null);
		profitabilityStudyEO.setEstimatedRbcvPerCarAmount(null);
		profitabilityStudyEO.setExchangeRate(null);
		profitabilityStudyEO.setCurrency(null);
		profitabilityStudyEO.setVolumeBonusConsidered(false);
		profitabilityStudyEO.setSpecialBonusConsidered(false);
		profitabilityStudyEO.setRangeBonusConsidered(false);
		profitabilityStudyEO.setCreatedBy(userEO);
		profitabilityStudyEO.setCreatedAt(currentDate);
		profitabilityStudyEO.setChangedBy(userEO);
		profitabilityStudyEO.setChangedAt(currentDate);

		BCcProfitabilityStudyEO newProfitabilityStudyEO = protocolDAO.insertProfitabilityStudy(profitabilityStudyEO);

		return newProfitabilityStudyEO;
	}

	private void updateCurrentProfitabilityStudy(
			BCcProfitabilityStudyEO aProfitabilityStudyEO,
			BCcProtocolEO aProtocolEO,
			BCcProtocolRequestEO aProtocolRequestEO) {

		if (aProtocolRequestEO != null) {
			aProtocolRequestEO.setCurrentProfitabilityStudy(aProfitabilityStudyEO);
		}
		else {
			aProtocolEO.setCurrentProfitabilityStudy(aProfitabilityStudyEO);
		}
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProfitabilityStudyManualCreationResultOTO createManualProfitabilityStudy(
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			boolean aForceCreation) {

		BCiSessionUser sessionUser = getSessionUser();
		BCnPermissionLevel profitabilityStudyManualCreationPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyManualCreationPermissionLevel(
				sessionUser,
				aProtocolId,
				aProtocolRequestId);

		if (!BCnPermissionLevel.ENABLED.equals(profitabilityStudyManualCreationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to create profitability study!");
		}

		BCiProfitabilityStudyManualCreationResultOTO profitabilityStudyManualCreationResultOTO = createProfitabilityStudy(
				sessionUser,
				aProtocolId,
				aProtocolRequestId,
				aForceCreation,
				true,
				(aConfirmationMessageList) -> profitabilityStudyTOHelper.fillProfitabilityStudyManualCreationResultOTO(
						new BCcgdProfitabilityStudyManualCreationResultOTO(),
						false,
						true,
						null,
						aConfirmationMessageList,
						null),
				aExternalProfitabilityStudyCreationResult -> {

					String msg = null;
					List<BCiExternalContribProvider.BCiExternalProfitabilityStudyCreationError> errorList = aExternalProfitabilityStudyCreationResult.getErrorList();
					if (!errorList.isEmpty()) {
						StringBuilder msgBuilder = new StringBuilder();
						for (BCiExternalContribProvider.BCiExternalProfitabilityStudyCreationError externalProfitabilityStudyCreationError : errorList) {
							BCiExternalContribProvider.BCnProfitabilityCreationErrorType errorType = externalProfitabilityStudyCreationError.getErrorType();
							if (BCiExternalContribProvider.BCnProfitabilityCreationErrorType.MANUAL_PROFITABILITY_STUDY_CREATION_REQUIRED.equals(errorType)) {
								throw new IllegalStateException("Manual study required!");
							}

							msgBuilder.append(resolveProfitabilityStudyErrorMessage(externalProfitabilityStudyCreationError));
							msgBuilder.append("<br><br>");
						}
						msg = msgBuilder.toString();

					}

					if (aExternalProfitabilityStudyCreationResult.isSuccess()) {
						BCiExternalContribProvider contribProvider = getExternalProviderManager().getContribProvider();
						String externalProfitabilityStudyUrl = contribProvider.getExternalProfitabilityStudyUrl(
								aExternalProfitabilityStudyCreationResult.getProfitabilityStudyId());

						BCiMessageOTO messageOTO = null;
						if (msg != null) {
							messageOTO = profitabilityStudyTOHelper.fillMessageOTO(
									new BCcgdMessageOTO(),
									BCnMessageType.WARNING,
									msg);
						}
						return profitabilityStudyTOHelper.fillProfitabilityStudyManualCreationResultOTO(
								new BCcgdProfitabilityStudyManualCreationResultOTO(),
								true,
								false,
								externalProfitabilityStudyUrl,
								Collections.emptyList(),
								messageOTO);
					}
					else {
						BCiMessageOTO messageOTO = null;
						if (msg != null) {
							messageOTO = profitabilityStudyTOHelper.fillMessageOTO(
									new BCcgdMessageOTO(),
									BCnMessageType.ERROR,
									msg);
						}

						return profitabilityStudyTOHelper.fillProfitabilityStudyManualCreationResultOTO(
								new BCcgdProfitabilityStudyManualCreationResultOTO(),
								false,
								false,
								null,
								Collections.emptyList(),
								messageOTO);
					}
				});

		return profitabilityStudyManualCreationResultOTO;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.DEFAULT_SECURITY_ACTION.MANUAL_CHECK)
	public BCiProfitabilityStudyAutomaticCreationResultOTO createAutomaticProfitabilityStudy(
			BCcDataId aProtocolId,
			BCcDataId aProtocolRequestId,
			boolean aForceCreation) {

		BCiSessionUser sessionUser = getSessionUser();

		BCnPermissionLevel profitabilityStudyAutomaticCreationPermissionLevel = protocolSecurityResolver.resolveProfitabilityStudyAutomaticCreationPermissionLevel(
				sessionUser,
				aProtocolId,
				aProtocolRequestId);

		if (!BCnPermissionLevel.ENABLED.equals(profitabilityStudyAutomaticCreationPermissionLevel)) {
			throw new AccessDeniedException("The user is not allowed to create profitability study!");
		}

		BCiProfitabilityStudyAutomaticCreationResultOTO profitabilityStudyManualCreationResultOTO = createProfitabilityStudy(
				sessionUser,
				aProtocolId,
				aProtocolRequestId,
				aForceCreation,
				false,
				(aConfirmationMessageList) -> profitabilityStudyTOHelper.fillProfitabilityStudyAutomaticCreationResultOTO(
						new BCcgdProfitabilityStudyAutomaticCreationResultOTO(),
						false,
						true,
						false,
						aConfirmationMessageList,
						null),
				aExternalProfitabilityStudyCreationResult -> {

					List<BCiExternalContribProvider.BCiExternalProfitabilityStudyCreationError> errorList = aExternalProfitabilityStudyCreationResult.getErrorList();
					String msg = null;
					boolean manualCreationRequired = false;
					boolean multipleErrors = false;
					if (!errorList.isEmpty()) {
						StringBuilder msgBuilder = new StringBuilder();
						for (BCiExternalContribProvider.BCiExternalProfitabilityStudyCreationError externalProfitabilityStudyCreationError : errorList) {
							BCiExternalContribProvider.BCnProfitabilityCreationErrorType errorType = externalProfitabilityStudyCreationError.getErrorType();
							if (BCiExternalContribProvider.BCnProfitabilityCreationErrorType.MANUAL_PROFITABILITY_STUDY_CREATION_REQUIRED.equals(errorType)) {
								manualCreationRequired = true;
							}
							else {
								multipleErrors = true;
							}

							msgBuilder.append(resolveProfitabilityStudyErrorMessage(externalProfitabilityStudyCreationError));
							msgBuilder.append("<br><br>");
						}
						msg = msgBuilder.toString();
					}

					if (aExternalProfitabilityStudyCreationResult.isSuccess()) {
						BCiMessageOTO messageOTO = null;
						if (msg != null) {
							messageOTO = profitabilityStudyTOHelper.fillMessageOTO(
									new BCcgdMessageOTO(),
									BCnMessageType.WARNING,
									msg);
						}

						return profitabilityStudyTOHelper.fillProfitabilityStudyAutomaticCreationResultOTO(
								new BCcgdProfitabilityStudyAutomaticCreationResultOTO(),
								true,
								true,
								false,
								Collections.emptyList(),
								messageOTO);
					}

					BCiMessageOTO messageOTO = profitabilityStudyTOHelper.fillMessageOTO(
							new BCcgdMessageOTO(),
							BCnMessageType.ERROR,
							msg);

					return profitabilityStudyTOHelper.fillProfitabilityStudyAutomaticCreationResultOTO(
							new BCcgdProfitabilityStudyAutomaticCreationResultOTO(),
							false,
							true,
							manualCreationRequired && !multipleErrors,
							Collections.emptyList(),
							messageOTO);
				});

		return profitabilityStudyManualCreationResultOTO;

	}

	private <T> T createProfitabilityStudy(
			BCiSessionUser aSessionUser,
			BCcDataId aProtocolId, BCcDataId aProtocolRequestId,
			boolean aForceCreation,
			boolean aIsManualCreation,
			Function<List<BCiMessageOTO>, T> aForceCreationNeededResultSupplier,
			Function<BCiExternalContribProvider.BCiExternalProfitabilityStudyCreationResult, T> aProfitabilityStudyCreationResultResolver) {

		BCiExternalContribProvider contribProvider = getExternalProviderManager().getContribProvider();

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);
		BCcProtocolRequestEO protocolRequestEO = null;
		BCcProfitabilityStudyEO currentProfitabilityStudyEO;

		BCnProfitabilityStudyType profitabilityStudyType = aIsManualCreation
				? BCnProfitabilityStudyType.MANUAL
				: BCnProfitabilityStudyType.AUTOMATIC;

		List<String> warningList = new ArrayList<>();
		if (aProtocolRequestId == null) {
			protocolCoreService.validateProtocolProfitabilityStudyCreation(profitabilityStudyType, aProtocolId, warningList);
			currentProfitabilityStudyEO = protocolEO.getCurrentProfitabilityStudy();
		}
		else {
			protocolCoreService.validateProtocolRequestProfitabilityStudyCreation(profitabilityStudyType, aProtocolRequestId, warningList);
			protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);
			currentProfitabilityStudyEO = protocolRequestEO.getCurrentProfitabilityStudy();
		}

		if (currentProfitabilityStudyEO != null && (BCnProfitabilityStudyState.CREATED.equals(currentProfitabilityStudyEO.getState())
				|| BCnProfitabilityStudyState.IN_PROCESS.equals(currentProfitabilityStudyEO.getState()))) {
			warningList.add(BCsLocalizator.getText(BCrgPSAFSBundle.PROFITABILITYSTUDY_FACADE_EXISTINGPROFITABILITYSTUDYMUSTBED));
		}

		if (!aForceCreation && !warningList.isEmpty()) {
			List<BCiMessageOTO> messageList = warningList.stream().map(e -> profitabilityStudyTOHelper.fillMessageOTO(
					new BCcgdMessageOTO(),
					BCnMessageType.WARNING,
					e)).collect(Collectors.toList());

			return aForceCreationNeededResultSupplier.apply(messageList);
		}

		BCcDataModificationContext modificationContext = createModificationContext(aSessionUser);

		if (protocolRequestEO != null) {
			if (currentProfitabilityStudyEO != null) {
				protocolCoreService.invalidateCurrentProtocolRequestProfitabilityStudy(
						aSessionUser,
						modificationContext,
						protocolRequestEO.getProtocolRequestId());
			}
			protocolCoreService.invalidateCurrentProtocolRequestFinancialApproval(modificationContext, protocolRequestEO.getProtocolRequestId(), null);
		}
		else {
			if (currentProfitabilityStudyEO != null) {
				protocolCoreService.invalidateCurrentProtocolProfitabilityStudy(aSessionUser, modificationContext, protocolEO.getProtocolId());
			}
			protocolCoreService.invalidateCurrentProtocolFinancialApproval(modificationContext, protocolEO.getProtocolId(), null);
		}

		BCcProfitabilityStudyEO profitabilityStudyEO = createProfitabilityStudy(
				aSessionUser,
				protocolEO,
				protocolRequestEO,
				profitabilityStudyType);

		BCiExternalContribProvider.BCiExternalProfitabilityStudyCreationResult result = contribProvider.createExternalProfitabilityStudy(
				aSessionUser,
				profitabilityStudyEO.getProfitabilityStudyId(),
				aIsManualCreation);

		if (!result.isSuccess()) {
			protocolDAO.deleteProfitabilityStudy(profitabilityStudyEO);
			if (result.getErrorList() == null || result.getErrorList().isEmpty()) {
				throw new IllegalStateException("Creation of the profitability study failed for unkwnown reasons!");
			}
		}
		else {
			profitabilityStudyEO.setProfitabilityStudyCode(result.getProfitabilityStudyCode());

			updateCurrentProfitabilityStudy(profitabilityStudyEO, protocolEO, protocolRequestEO);
		}

		return aProfitabilityStudyCreationResultResolver.apply(result);

	}

	private String resolveProfitabilityStudyErrorMessage(BCiExternalContribProvider.BCiExternalProfitabilityStudyCreationError aProfitabilityStudyCreationError) {
		BCiExternalContribProvider.BCnProfitabilityCreationErrorType errorType = aProfitabilityStudyCreationError.getErrorType();
		String msg;
		if (BCiExternalContribProvider.BCnProfitabilityCreationErrorType.MANUAL_PROFITABILITY_STUDY_CREATION_REQUIRED.equals(errorType)) {
			msg = BCsLocalizator.getText(BCrgPSAFSBundle.PROFITABILITYSTUDY_FACADE_PROFITABILITYSTUDYMUSTBECREATEDMA);
		}
		else if (BCiExternalContribProvider.BCnProfitabilityCreationErrorType.INVALID_CAR_MODEL_VERSION.equals(errorType)) {
			msg = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROFITABILITYSTUDY_FACADE_INVALIDLCDVVERSION,
					aProfitabilityStudyCreationError.getErrorDetail());
		}
		else if (BCiExternalContribProvider.BCnProfitabilityCreationErrorType.OUTDATED_CAR_MODEL_VERSION.equals(errorType)) {
			msg = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROFITABILITYSTUDY_FACADE_OUTDATEDCARMODELVERSIONS,
					aProfitabilityStudyCreationError.getErrorDetail());
		}
		else if (BCiExternalContribProvider.BCnProfitabilityCreationErrorType.INVALID_CAR_MODEL_OPTION.equals(errorType)) {
			msg = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROFITABILITYSTUDY_FACADE_INVALIDCARMODELOPTIONS,
					aProfitabilityStudyCreationError.getErrorDetail());
		}
		else {
			msg = BCsLocalizator.getText(
					BCrgPSAFSBundle.PROFITABILITYSTUDY_FACADE_EXTERNALPROFITABILITYSTUDYFAILED,
					aProfitabilityStudyCreationError.getExternalErrorMessage());
		}
		return msg;
	}

	@Override
	@Transactional(rollbackFor = Throwable.class)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.SCHEDULE_PROFITABILITY_STUDY_DATA_UPDATE, paramName = PROFITABILITY_STUDY_ID_PARAM_NAME)
	@EntityLock(entityClass = BCcProfitabilityStudyEO.class, idParamName= PROFITABILITY_STUDY_ID_PARAM_NAME )
	public void scheduleProfitabilityStudyDataUpdate(BCcDataId aProfitabilityStudyId, Long aChangeTimestamp) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.PESSIMISTIC_WRITE);

		profitabilityStudyEO.setChangeTimestamp(aChangeTimestamp);

		Date expiredAt;
		if (BCnProfitabilityStudyType.HISTORICAL.equals(profitabilityStudyEO.getProfitabilityStudyType())) {
			BCcProtocolTypeEO protocolTypeEO = profitabilityStudyEO.getProtocol().getProtocolBaseCondition().getProtocolType();
			expiredAt = resolveProfitabilityStudyExpiredAt(protocolTypeEO.getMarketId(), protocolTypeEO.getMandantId());
		}
		else {
			expiredAt = null;
		}

		profitabilityStudyEO.setExpiredAt(expiredAt);
	}

	private Date resolveProfitabilityStudyExpiredAt(BCcDataId aMarketId, BCcDataId aMandantId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		Date currentDate = BCsDateTimeUtils.createCurrentDate();

		BCcSystemConfigurationEO systemConfigurationEO = systemDAO.getSystemConfiguration(aMarketId, aMandantId);

		Integer profitabilityStudyProgressDurationInMinutes = systemConfigurationEO.getProfitabilityStudyProgressDurationInMinutes();

		Date expiredAt = BCsDateTimeUtils.add(
				currentDate,
				BCsDateTimeUtils.MILLISECONDS_PER_SECOND * 60 * profitabilityStudyProgressDurationInMinutes);

		return expiredAt;
	}

	@Override
	@Transactional(readOnly = true)
	@Authorize(actionName = BCcgdActionSecurityMetadata.PROTOCOL_SECURITY_ACTION.VIEW_PROFITABILITY_STUDY_MESSAGE_LIST, paramName = PROFITABILITY_STUDY_ID_PARAM_NAME)
	public List<BCiProfitabilityStudyMessageItemOTO> getProfitabilityStudyMessageList(BCcDataId aProfitabilityStudyId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProfitabilityStudyEO profitabilityStudyEO = protocolDAO.getProfitabilityStudy(aProfitabilityStudyId, LockMode.NONE);
		Collection<BCcProfitabilityStudyMessageEO> profitabilityStudyMessageCollection = profitabilityStudyEO.getProfitabilityStudyMessageCollection();

		List<BCiProfitabilityStudyMessageItemOTO> profitabilityStudyMessageList = profitabilityStudyMessageCollection.stream()
				.sorted(Comparator.comparing(BCcProfitabilityStudyMessageEO::getSortOrder))
				.map(aProfitabilityStudyMessageEO -> {
					Object[] parameters = aProfitabilityStudyMessageEO.getProfitabilityStudyMessageParameterCollection().stream()
							.sorted(Comparator.comparing(BCcProfitabilityStudyMessageParameterEO::getSortOrder))
							.map(aProfitabilityStudyMessageParameterEO -> BCsCommonUtils.coalesce(
									aProfitabilityStudyMessageParameterEO.getStringValue(),
									aProfitabilityStudyMessageParameterEO.getIntegerValue(),
									aProfitabilityStudyMessageParameterEO.getDateValue()))
							.filter(Objects::nonNull)
							.toArray(Object[]::new);

					String text = BCsLocalizator.getText(aProfitabilityStudyMessageEO.getResourceKey(), parameters);
					BCiProfitabilityStudyMessageItemOTO profitabilityStudyMessageItemOTO = profitabilityStudyTOHelper.fillProfitabilityStudyMessageItemOTO(
							new BCcgdProfitabilityStudyMessageItemOTO(),
							aProfitabilityStudyMessageEO,
							text);
					return profitabilityStudyMessageItemOTO;
				})
				.collect(Collectors.toList());
		return profitabilityStudyMessageList;
	}
}