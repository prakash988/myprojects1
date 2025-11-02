package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.tuple.Pair;
import org.hibernate.LockMode;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCcDateRange;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDescriptorMessageCodeType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolRequestCarModelEffectiveData;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCcProtocolMassOperationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationProtocolUpdateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolUpdateDataOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassModificationCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolUpdateMassModificationEO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationProtocolUpdateStrategy}
 * </p>
 * <p>
 * Description: Protocol mass modification protocol update strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.06.2024 13:23
 */
@Component
public class BCcProtocolMassModificationProtocolUpdateStrategy extends BCcAbstractProtocolMassModificationProtocolRequestRelatedStrategy
		implements BCiProtocolMassModificationStrategy {

	/**
	 * Resolves the protocol mass modification protocol update data OTO
	 *
	 * @param aSessionUser session user
	 * @param aProtocolUpdateMassModificationEO protocol update mass modification EO
	 * @return protocol mass modification protocol update data OTO
	 */
	public BCiProtocolMassModificationProtocolUpdateDataOTO resolveProtocolMassModificationProtocolUpdateData(
			BCiSessionUser aSessionUser,
			BCcProtocolUpdateMassModificationEO aProtocolUpdateMassModificationEO) {

		BCiProtocolSecurityResolver protocolSecurityResolver = getProtocolSecurityResolver();

		BCnPermissionLevel validSinceFieldPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationProtocolUpdateValidSinceFieldPermissionLevel(
						aSessionUser,
						aProtocolUpdateMassModificationEO.getProtocolMassOperationId());

		BCcProtocolMassOperationTOHelper protocolMassOperationTOHelper = getProtocolMassOperationTOHelper();

		BCiProtocolMassModificationProtocolUpdateDataOTO protocolMassModificationProtocolUpdateDataOTO =
				protocolMassOperationTOHelper.fillProtocolMassModificationProtocolUpdateDataOTO(
						new BCcgdProtocolMassModificationProtocolUpdateDataOTO(),
						aProtocolUpdateMassModificationEO,
						resolveMinimalProtocolMassModificationProtocolUpdateValidSince(aProtocolUpdateMassModificationEO),
						resolveMaximalProtocolMassModificationProtocolUpdateValidSince(aProtocolUpdateMassModificationEO),
						validSinceFieldPermissionLevel);

		return protocolMassModificationProtocolUpdateDataOTO;
	}

	/**
	 * Modifies protocol update mass modification
	 *
	 * @param aSessionUser session user
	 * @param aProtocolUpdateMassModificationEO protocol update mass modification EO
	 * @param aProtocolUpdateDataITO protocol update data ITO
	 * @return is changed flag
	 */
	public boolean modifyProtocolUpdateMassModificationData(
			BCiSessionUser aSessionUser, BCcProtocolUpdateMassModificationEO aProtocolUpdateMassModificationEO,
			BCiProtocolMassModificationProtocolUpdateDataITO aProtocolUpdateDataITO) {

		BCiProtocolSecurityResolver protocolSecurityResolver = getProtocolSecurityResolver();

		Date validSince = aProtocolUpdateDataITO.getValidSince() != null
				? normalizeValidSince(aProtocolUpdateDataITO.getValidSince())
				: null;

		validateDate(
				validSince,
				resolveMinimalProtocolMassModificationProtocolUpdateValidSince(aProtocolUpdateMassModificationEO),
				resolveMaximalProtocolMassModificationProtocolUpdateValidSince(aProtocolUpdateMassModificationEO),
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_PROTOCOL_UPDATE_DATA_OTO.VALID_SINCE);

		boolean isChanged = validateAndUpdateValue(
				validSince,
				aProtocolUpdateMassModificationEO.getValidSince(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_UPDATE_MASS_MODIFICATION_ENTITY.VALID_SINCE_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolMassModificationProtocolUpdateValidSinceFieldPermissionLevel(
						aSessionUser,
						aProtocolUpdateMassModificationEO.getProtocolMassOperationId()),
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_PROTOCOL_UPDATE_DATA_OTO.VALID_SINCE,
				aProtocolUpdateMassModificationEO::setValidSince,
				false);

		return isChanged;
	}

	@Override
	public BCiMessageOTO validateProtocolMassOperationForExecution(BCcProtocolMassOperationEO aProtocolMassOperation) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolUpdateMassModificationEO protocolUpdateMassModificationEO =
				protocolDAO.getProtocolUpdateMassModification(aProtocolMassOperation.getProtocolMassOperationId(), LockMode.NONE);

		BCiMessageOTO messageOTO = validateFieldValueWithoutThrowing(
				protocolUpdateMassModificationEO.getValidSince(),
				aValidSince -> validateDate(
						aValidSince,
						resolveMinimalProtocolMassModificationProtocolUpdateValidSince(protocolUpdateMassModificationEO),
						resolveMaximalProtocolMassModificationProtocolUpdateValidSince(protocolUpdateMassModificationEO),
						BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_PROTOCOL_UPDATE_DATA_OTO.VALID_SINCE),
				BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLMASSOPERATION_FACADE_PROTOCOLUPDATEMASSMODIFICATION));

		return messageOTO;
	}

	private Date resolveMinimalProtocolMassModificationProtocolUpdateValidSince(
			BCcProtocolUpdateMassModificationEO aProtocolUpdateMassModificationEO) {

		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolUpdateMassModificationEO.getProtocolBaseCondition();
		Date minimalValidSince = protocolBaseConditionEO.getValidSince();

		BCnProtocolMassOperationState operationState = aProtocolUpdateMassModificationEO.getOperationState();
		if (BCnProtocolMassOperationState.INITIALIZATION.equals(operationState)
				|| BCnProtocolMassOperationState.IN_PROCESS.equals(operationState)
				|| BCnProtocolMassOperationState.READY_FOR_EXECUTION.equals(operationState)) {

			Date tomorrow = normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
			minimalValidSince = BCsCommonUtils.resolveMaxValue(minimalValidSince, tomorrow);
		}
		return minimalValidSince;
	}

	private Date resolveMaximalProtocolMassModificationProtocolUpdateValidSince(BCcProtocolUpdateMassModificationEO aProtocolUpdateMassModificationEO) {
		BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolUpdateMassModificationEO.getProtocolBaseCondition();
		Date maximalValidSince = normalizeValidSince(protocolBaseConditionEO.getValidUntil());
		return maximalValidSince;
	}

	@Override
	protected boolean executeRefreshProtocolMassOperationBasicData(BCcProtocolMassOperationEO aProtocolMassOperationEO) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcProtocolUpdateMassModificationEO protocolUpdateMassModificationEO = protocolDAO.getProtocolUpdateMassModification(
				aProtocolMassOperationEO.getProtocolMassOperationId(),
				LockMode.NONE);

		boolean dataChanged = false;
		Date normalizedTomorrow = normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);

		Date baseConditionValidUntil = protocolUpdateMassModificationEO.getProtocolBaseCondition().getValidUntil();
		if (protocolUpdateMassModificationEO.getValidSince().before(normalizedTomorrow)
				&& !baseConditionValidUntil.before(normalizedTomorrow)) {
			protocolUpdateMassModificationEO.setValidSince(normalizedTomorrow);
			protocolUpdateMassModificationEO.setDefinitionChangeDate(BCsDateTimeUtils.createCurrentDate());
			dataChanged = true;
		}

		return dataChanged;
	}

	@Override
	public void executeProtocolModification(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();

		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCiCarCoreService carCoreService = getCarCoreService();
		BCiProtocolCoreService protocolCoreService = getProtocolCoreService();

		BCcProtocolUpdateMassModificationEO protocolMassOperationEO = protocolDAO.getProtocolUpdateMassModification(
				aProtocolModificationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId(),
				LockMode.NONE);

		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();

		BCcProtocolRequestEO protocolRequestEO = createProtocolRequest(
				aSessionUser,
				aModificationContext,
				aProtocolModificationDescriptorEO,
				protocolMassOperationEO.getProtocolBaseCondition(),
				protocolMassOperationEO.getValidSince());

		Map<BCcDataId, BCcProtocolBaseConditionCarModelEO> protocolBaseConditionCarModelMap = protocolMassOperationEO.getProtocolBaseCondition().getProtocolBaseConditionCarModelCollection()
				.stream().collect(Collectors.toMap(carModelId -> carModelId.getCarModel().getCarModelId(), e -> e));
		Map<BCcDataId, BCcProtocolMassModificationCarModelEO> protocolMassModificationCarModelMap = protocolMassOperationEO.getProtocolMassModificationCarModelCollection().stream().collect(
				Collectors.toMap(e -> e.getCarModel().getCarModelId(), e -> e));

		/* Update existing models - one to one modifcation */
		Map<BCcDataId, BCcProtocolRequestCarModelEO> protocolRequestCarModelMap = new HashMap<>();
		for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : protocolRequestEO.getProtocolRequestCarModelCollection()) {
			BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(protocolRequestCarModelEO.getProtocolRequestCarModelId());

			BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolBaseConditionCarModelMap.get(carModelId);
			BCcProtocolMassModificationCarModelEO protocolMassModificationCarModelEO = protocolMassModificationCarModelMap.remove(carModelId);

			if (protocolMassModificationCarModelEO == null
					|| BCnProtocolMassModificationCarModelUpdateRule.NONE.equals(protocolMassModificationCarModelEO.getCarModelUpdateRule())) {
				protocolRequestCarModelMap.put(carModelId, protocolRequestCarModelEO);
				continue;
			}

			if (BCnProtocolMassModificationCarModelUpdateRule.CREATE.equals(protocolMassModificationCarModelEO.getCarModelUpdateRule())) {
				continue;
			}

			updateProtocolRequestCarModel(
					protocolRequestCarModelEO,
					aProtocolRequestCarModelRequestedData -> resolveProtocolRequestCarModelData(
							protocolMassModificationCarModelEO,
							protocolBaseConditionCarModelEO,
							protocolRequestCarModelEO,
							protocolRequestCarModelEO.getCurrentDiscount(), aProtocolRequestCarModelRequestedData
					));

		}

		/* Create/replace models */
		protocolMassModificationCarModelMap.values()
				.forEach(aProtocolMassModificationCarModelEO -> {

					BCnProtocolMassModificationCarModelUpdateRule carModelUpdateRule = aProtocolMassModificationCarModelEO.getCarModelUpdateRule();
					if (BCnProtocolMassModificationCarModelUpdateRule.NONE.equals(carModelUpdateRule)
							|| BCnProtocolMassModificationCarModelUpdateRule.TERMINATE.equals(carModelUpdateRule)) {
						return;
					}

					BCcCarModelEO newCarModelEO = aProtocolMassModificationCarModelEO.getCarModel();
					BCcProtocolBaseConditionCarModelEO protocolBaseConditionCarModelEO = protocolBaseConditionCarModelMap.get(newCarModelEO.getCarModelId());

					Set<BCcDataId> carModelIdSet = new HashSet<>(protocolRequestCarModelMap.keySet());
					carModelIdSet.add(newCarModelEO.getCarModelId());

					List<BCcDataId> overlappingCarModelIdList = carCoreService.validateCarModelSet(carModelIdSet, false);
					Set<BCcProtocolRequestCarModelEO> overlappingProtocolRequestCarModelSet = overlappingCarModelIdList.stream()
							.filter(e -> !BCsObjectUtils.objectsEqual(e, newCarModelEO.getCarModelId()))
							.map(protocolRequestCarModelMap::remove)
							.filter(Objects::nonNull).collect(Collectors.toSet());

					if (BCnProtocolMassModificationCarModelUpdateRule.CREATE.equals(carModelUpdateRule)) {
						if (!overlappingProtocolRequestCarModelSet.isEmpty()) {
							/* Create new model only if there is no overlapping with existing models */
							return;
						}
						createProtocolRequestCarModel(
								protocolRequestEO,
								aProtocolMassModificationCarModelEO,
								protocolBaseConditionCarModelEO,
								protocolBaseConditionCarModelEO.getDefaultDiscount());
					}
					else if (BCnProtocolMassModificationCarModelUpdateRule.REPLACE.equals(carModelUpdateRule)) {
						if (overlappingProtocolRequestCarModelSet.isEmpty()) {
							/* No model to replace */
							return;
						}

						createOrReplaceProtocolRequestCarModels(
								protocolRequestEO,
								aProtocolMassModificationCarModelEO,
								protocolBaseConditionCarModelEO,
								overlappingProtocolRequestCarModelSet);
					}
					else if (BCnProtocolMassModificationCarModelUpdateRule.CREATE_OR_REPLACE.equals(carModelUpdateRule)) {
						createOrReplaceProtocolRequestCarModels(
								protocolRequestEO,
								aProtocolMassModificationCarModelEO,
								protocolBaseConditionCarModelEO,
								overlappingProtocolRequestCarModelSet);
					}
					else {
						throw new IllegalArgumentException("Unsupported update rule [" + carModelUpdateRule + "]");
					}
				});

		protocolDAO.flush();

		if (StringUtils.isNotEmpty(protocolMassOperationEO.getInternalComment())) {
			protocolEO.setInternalComment(BCsCommonUtils.concatenateValues(
					"\n",
					protocolMassOperationEO.getInternalComment(),
					protocolEO.getInternalComment()));
		}

		approveProtocolRequest(aSessionUser, aModificationContext, protocolRequestEO);
	}

	private void createProtocolRequestCarModel(
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO, BigDecimal aDefaultDiscount) {

		BCiProtocolCoreService protocolCoreService = getProtocolCoreService();
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		BCcDataId protocolRequestCarModelId = protocolCoreService.addProtocolRequestCarModel(
				aProtocolRequestEO.getProtocolRequestId(),
				aProtocolBaseConditionCarModelEO.getProtocolBaseConditionCarModelId());
		BCcProtocolRequestCarModelEO protocolRequestCarModelEO = protocolDAO.getProtocolRequestCarModel(
				protocolRequestCarModelId,
				LockMode.NONE);

		updateProtocolRequestCarModel(
				protocolRequestCarModelEO,
				aProtocolRequestCarModelRequestedData -> resolveProtocolRequestCarModelData(
						aProtocolMassModificationCarModelEO,
						aProtocolBaseConditionCarModelEO,
						protocolRequestCarModelEO,
						aDefaultDiscount, aProtocolRequestCarModelRequestedData
				));
	}

	private void createOrReplaceProtocolRequestCarModels(
			BCcProtocolRequestEO aProtocolRequestEO,
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			Set<BCcProtocolRequestCarModelEO> aOverlappingProtocolRequestCarModelSet) {

		BCiDaoManager daoManager = getDaoManager();
		BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();
		BCiProtocolCoreService protocolCoreService = getProtocolCoreService();

		BCcCarModelEO newCarModelEO = aProtocolMassModificationCarModelEO.getCarModel();
		BCcProtocolRequestCarModelEO equivalentProtocolRequestCarModelEO = null;

		BigDecimal minimalOverlappingDiscount = null;
		for (BCcProtocolRequestCarModelEO protocolRequestCarModelEO : aOverlappingProtocolRequestCarModelSet) {
			BCcDataId carModelId = protocolCoreService.resolveRelevantCarModelForProtocolRequestCarModel(protocolRequestCarModelEO.getProtocolRequestCarModelId());
			BCcCarModelEO originalCarModelEO = carModelDAO.getCarModel(carModelId, LockMode.NONE);

			if (minimalOverlappingDiscount == null || (protocolRequestCarModelEO.getCurrentDiscount() != null
					&& minimalOverlappingDiscount.compareTo(protocolRequestCarModelEO.getCurrentDiscount()) > 0)) {
				minimalOverlappingDiscount = protocolRequestCarModelEO.getCurrentDiscount();
			}

			boolean isSameCarModel = BCsCommonDaoUtils.resolveIsSameCarModel(newCarModelEO, originalCarModelEO);
			if (isSameCarModel) {
				if (equivalentProtocolRequestCarModelEO != null) {
					throw new IllegalStateException("Duplicated models!");
				}
				equivalentProtocolRequestCarModelEO = protocolRequestCarModelEO;
			}
			else {
				/* Terminate model */
				updateProtocolRequestCarModel(
						protocolRequestCarModelEO,
						aProtocolRequestCarModelRequestedData -> fillProtocolRequestCarModelTerminationData(
								aProtocolRequestCarModelRequestedData,
								aProtocolMassModificationCarModelEO.getProtocolMassOperation()));

			}
		}

		if (equivalentProtocolRequestCarModelEO == null) {
			/* Create new protocol request car model */
			createProtocolRequestCarModel(
					aProtocolRequestEO,
					aProtocolMassModificationCarModelEO,
					aProtocolBaseConditionCarModelEO,
					minimalOverlappingDiscount != null ? minimalOverlappingDiscount : aProtocolBaseConditionCarModelEO.getDefaultDiscount());
		}
		else {
			/* Replace/update existing model */
			final BCcProtocolRequestCarModelEO protocolRequestCarModelEO = equivalentProtocolRequestCarModelEO;
			updateProtocolRequestCarModel(
					equivalentProtocolRequestCarModelEO,
					aProtocolRequestCarModelRequestedData -> resolveProtocolRequestCarModelData(
							aProtocolMassModificationCarModelEO,
							aProtocolBaseConditionCarModelEO,
							protocolRequestCarModelEO,
							protocolRequestCarModelEO.getCurrentDiscount(), aProtocolRequestCarModelRequestedData
					));
		}
	}

	private void updateProtocolRequestCarModel(
			BCcProtocolRequestCarModelEO aProtocolMassModificationCarModelEO,
			Consumer<BCiProtocolCoreService.BCiProtocolRequestCarModelRequestedData> aProtocolRequestCarModelRequestedDataUpdater) {

		BCiProtocolCoreService protocolCoreService = getProtocolCoreService();
		protocolCoreService.updateProtocolRequestCarModel(
				aProtocolMassModificationCarModelEO.getProtocolRequestCarModelId(),
				null,
				aProtocolRequestCarModelRequestedDataUpdater,
				(aOriginalState, aRecalculatedState) ->
						BCnProtocolRequestCarModelState.NONE.equals(aRecalculatedState)
								? aRecalculatedState
								: BCnProtocolRequestCarModelState.ACCEPTED);
	}

	private void resolveProtocolRequestCarModelData(
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BCcProtocolRequestCarModelEO aProtocolRequestCarModelEO,
			BigDecimal aCurrentDiscountValue,
			BCiProtocolCoreService.BCiProtocolRequestCarModelRequestedData aProtocolRequestCarModelRequestedData) {

		BCcProtocolUpdateMassModificationEO protocolMassOperationEO = aProtocolMassModificationCarModelEO.getProtocolMassOperation();
		BCnProtocolMassModificationCarModelUpdateRule carModelUpdateRule = aProtocolMassModificationCarModelEO.getCarModelUpdateRule();

		if (BCnProtocolMassModificationCarModelUpdateRule.TERMINATE.equals(carModelUpdateRule)) {
			fillProtocolRequestCarModelTerminationData(aProtocolRequestCarModelRequestedData, protocolMassOperationEO);
		}
		else if (
				BCnProtocolMassModificationCarModelUpdateRule.CREATE_OR_REPLACE.equals(carModelUpdateRule)
						|| BCnProtocolMassModificationCarModelUpdateRule.CREATE.equals(carModelUpdateRule)
						|| BCnProtocolMassModificationCarModelUpdateRule.REPLACE.equals(carModelUpdateRule)) {

			if (aProtocolBaseConditionCarModelEO == null) {
				throw new IllegalStateException("Protocol base condition car model cannot be null!");
			}

			BigDecimal discount = resolveDiscount(
					aProtocolMassModificationCarModelEO,
					aProtocolBaseConditionCarModelEO,
					aCurrentDiscountValue);
			BCiProtocolRequestCarModelEffectiveData protocolRequestCarModelEffectiveData = getProtocolCoreService().resolveProtocolRequestCarModelEffectiveData(
					aProtocolRequestCarModelRequestedData.getProtocolRequestCarModelId());

			BCcProtocolEO protocolEO = aProtocolRequestCarModelEO.getProtocolRequest().getProtocol();

			Integer carCount;
			BCnDiscountType discountType;
			BigDecimal dealerRestMargin;
			BigDecimal dealerRestMarginAmount;
			if (protocolRequestCarModelEffectiveData.getDiscount() == null) {
				BCcProtocolBaseConditionEO protocolBaseConditionEO = aProtocolBaseConditionCarModelEO.getProtocolBaseCondition();
				BCcProtocolTypeEO protocolTypeEO = protocolBaseConditionEO.getProtocolType();

				carCount = protocolTypeEO.isCarCountRequired() ? 1 : null;
				discountType = protocolBaseConditionEO.getDefaultDiscountType();
				dealerRestMargin = aProtocolBaseConditionCarModelEO.getDefaultDealerRestMargin();
				dealerRestMarginAmount = aProtocolBaseConditionCarModelEO.getDefaultDealerRestMarginAmount();
			}
			else {
				carCount = protocolRequestCarModelEffectiveData.getCarCount();
				discountType = protocolRequestCarModelEffectiveData.getDiscountType();
				dealerRestMargin = protocolRequestCarModelEffectiveData.getDealerRestMargin();
				dealerRestMarginAmount = protocolRequestCarModelEffectiveData.getDealerRestMarginAmount();
			}

			aProtocolRequestCarModelRequestedData.setRequestedCarCount(carCount);
			aProtocolRequestCarModelRequestedData.setRequestedDiscount(discount);
			aProtocolRequestCarModelRequestedData.setRequestedDiscountType(discountType);
			aProtocolRequestCarModelRequestedData.setRequestedDealerRestMargin(dealerRestMargin);
			aProtocolRequestCarModelRequestedData.setRequestedDealerRestMarginAmount(dealerRestMarginAmount);
			aProtocolRequestCarModelRequestedData.setValidUntil(protocolEO.getValidUntil());
		}
		else {
			throw new IllegalArgumentException("Unsupported rule [" + carModelUpdateRule + "]!");
		}

	}

	private void fillProtocolRequestCarModelTerminationData(
			BCiProtocolCoreService.BCiProtocolRequestCarModelRequestedData aProtocolRequestCarModelRequestedData,
			BCcProtocolUpdateMassModificationEO aProtocolMassOperationEO) {

		aProtocolRequestCarModelRequestedData.setRequestedCarCount(null);
		aProtocolRequestCarModelRequestedData.setRequestedDiscount(null);
		aProtocolRequestCarModelRequestedData.setRequestedDiscountType(null);
		aProtocolRequestCarModelRequestedData.setRequestedDealerRestMargin(null);
		aProtocolRequestCarModelRequestedData.setRequestedDealerRestMarginAmount(null);
		aProtocolRequestCarModelRequestedData.setValidUntil(normalizeValidUntil(aProtocolMassOperationEO.getValidSince(), -1));
	}

	private BigDecimal resolveDiscount(
			BCcProtocolMassModificationCarModelEO aProtocolMassModificationCarModelEO,
			BCcProtocolBaseConditionCarModelEO aProtocolBaseConditionCarModelEO,
			BigDecimal aCurrentDiscount) {

		BCnProtocolMassModificationCarModelDiscountBasisType discountBasisType = aProtocolMassModificationCarModelEO.getDiscountBasisType();

		BigDecimal discount;
		if (BCnProtocolMassModificationCarModelDiscountBasisType.ABSOLUTE.equals(discountBasisType)) {
			discount = aProtocolMassModificationCarModelEO.getDiscount();
		}
		else if (BCnProtocolMassModificationCarModelDiscountBasisType.CURRENT.equals(discountBasisType)) {
			discount = BCsCommonUtils.sumBigDecimals(
					aCurrentDiscount,
					aProtocolMassModificationCarModelEO.getDiscount());

		}
		else if (BCnProtocolMassModificationCarModelDiscountBasisType.PROTOCOL_BASE_CONDITION.equals(discountBasisType)) {
			discount = BCsCommonUtils.sumBigDecimals(
					aProtocolBaseConditionCarModelEO.getDefaultDiscount(),
					aProtocolMassModificationCarModelEO.getDiscount());
		}
		else {
			throw new IllegalStateException("Unsupported basis type!");
		}

		if (discount == null) {
			throw new IllegalStateException("Discount cannot be null!");
		}

		/* HPTASK simon.kohout 24.06.2024 14:28 is it error? */
		if (discount.compareTo(BCsCommonConsts.MAXIMAL_DECIMAL_PROTOCOL_DISCOUNT) > 0) {
			discount = BCsCommonConsts.MAXIMAL_DECIMAL_PROTOCOL_DISCOUNT;
		}
		else if (discount.compareTo(BCsCommonConsts.MINIMAL_DECIMAL_PROTOCOL_DISCOUNT) < 0) {
			discount = BCsCommonConsts.MINIMAL_DECIMAL_PROTOCOL_DISCOUNT;
		}

		return discount;
	}

	/**
	 * Updates (create/modify/delete) BCcProtocolModificationDescriptorCarModelEOs regarding new carModels. Checks "overlapping" car models.
	 * Does not automatically delete all previous data = tries to modify existing data rather than deleting it and creating it again
	 *
	 * @param aProtocolModificationDescriptorEO protocol modification descriptor EO
	 */
	@Override
	public void updateProtocolModificationDescriptorStatisticsData(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO) {

		BCiCarCoreService carCoreService = getCarCoreService();
		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolUpdateMassModificationEO protocolMassOperationEO = protocolDAO.getProtocolUpdateMassModification(
				aProtocolModificationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId(),
				LockMode.NONE);

		BCnProtocolMassOperationState operationState = protocolMassOperationEO.getOperationState();
		if (!BCnProtocolMassOperationState.IN_PROCESS.equals(operationState) &&
				!BCnProtocolMassOperationState.READY_FOR_EXECUTION.equals(operationState)) {
			return;
		}

		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();

		// Get all car model ids from this protocol mass operation, that are relevant for this protocol
		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
				protocolEO.getProtocolId(),
				null,
				protocolMassOperationEO.getValidSince(),
				protocolMassOperationEO.getValidSince(),
				null,
				null,
				null,
				null,
				null,
				false);
		Set<BCcDataId> relevantCarModelIdSet = protocolCarModelList.stream()
				.map(e -> e.getProtocolBaseConditionCarModel().getCarModel().getCarModelId())
				.collect(Collectors.toSet());

		Map<BCcDataId, BCcProtocolMassModificationCarModelEO> relevantProtocolMassModificationCarModelMap = new HashMap<>();
		Set<BCcDataId> allCarModelIdsToCheckForOverlaps = new HashSet<>();

		for (BCcProtocolMassModificationCarModelEO protocolMassModificationCarModelEO : protocolMassOperationEO.getProtocolMassModificationCarModelCollection()) {
			BCcDataId carModelId = protocolMassModificationCarModelEO.getCarModel().getCarModelId();
			if (relevantCarModelIdSet.contains(carModelId)) {
				relevantProtocolMassModificationCarModelMap.put(carModelId, protocolMassModificationCarModelEO);
			}
			BCnProtocolMassModificationCarModelUpdateRule updateRule = protocolMassModificationCarModelEO.getCarModelUpdateRule();
			if (BCnProtocolMassModificationCarModelUpdateRule.CREATE_OR_REPLACE.equals(updateRule)
					|| BCnProtocolMassModificationCarModelUpdateRule.REPLACE.equals(updateRule)) {
				allCarModelIdsToCheckForOverlaps.add(carModelId);
			}
		}

		//Resolve only models that need to be checked for overlaps (BCcProtocolMassModificationCarModelEO == null || update rule == TERMINATED || update rule == NONE)
		//pair<carModelId, updateRule>
		List<Pair<BCcDataId, BCnProtocolMassModificationCarModelUpdateRule>> originalCarLodelList = relevantCarModelIdSet.stream()
				.map(e -> {
					BCcProtocolMassModificationCarModelEO result = relevantProtocolMassModificationCarModelMap.get(e);

					if (result == null) {
						/* This should not happen */
						return null;
					}

					if (BCnProtocolMassModificationCarModelUpdateRule.NONE.equals(result.getCarModelUpdateRule())
							|| BCnProtocolMassModificationCarModelUpdateRule.TERMINATE.equals(result.getCarModelUpdateRule())) {
						return Pair.of(e, result.getCarModelUpdateRule());
					}

					return null;
				})
				.filter(Objects::nonNull)
				.collect(Collectors.toList());

		//Get already existing BCcProtocolModificationDescriptorCarModelEO so that we can modify/delete them if needed
		//Map<Pair<origId, replacingId>, BCcProtocolModificationDescriptorCarModelEO>
		Map<Pair<BCcDataId, BCcDataId>, BCcProtocolModificationDescriptorCarModelEO> existingProtocolModificationDescriptorCarModelMap =
				aProtocolModificationDescriptorEO
						.getProtocolModificationDescriptorCarModelCollection().stream()
						.collect(Collectors.toMap(
								e -> Pair.of(
										e.getOriginalCarModel().getCarModelId(),
										e.getReplacingCarModel() != null ? e.getReplacingCarModel().getCarModelId() : null),
								e -> e));

		//Check overlaps and create/modify BCcProtocolModificationDescriptorCarModelEO

		boolean isCarModelOverlapping = false;
		for (Pair<BCcDataId, BCnProtocolMassModificationCarModelUpdateRule> pair : originalCarLodelList) {
			List<BCcDataId> carModelIdList = new ArrayList<>();
			carModelIdList.add(pair.getLeft());
			carModelIdList.addAll(allCarModelIdsToCheckForOverlaps);

			List<BCcDataId> invalidCarModelIdList = carCoreService.validateCarModelSet(carModelIdList, false);

			if (BCnProtocolMassModificationCarModelUpdateRule.TERMINATE.equals(pair.getRight())) {
				isCarModelOverlapping = true;
				if (invalidCarModelIdList.isEmpty()) {
					createOrUpdateProtocolModificationDescriptorCarModel(
							existingProtocolModificationDescriptorCarModelMap,
							aProtocolModificationDescriptorEO,
							pair.getLeft(),
							null,
							BCnProtocolMassModificationCarModelUpdateRule.TERMINATE);
				}
				else {
					invalidCarModelIdList.stream()
							.filter(e -> !BCsObjectUtils.objectsEqual(pair.getLeft(), e))
							.forEach(elem -> createOrUpdateProtocolModificationDescriptorCarModel(
									existingProtocolModificationDescriptorCarModelMap,
									aProtocolModificationDescriptorEO,
									pair.getLeft(),
									elem,
									BCnProtocolMassModificationCarModelUpdateRule.REPLACE));
				}
			}
			else if (BCnProtocolMassModificationCarModelUpdateRule.NONE.equals(pair.getRight())) {
				if (!invalidCarModelIdList.isEmpty()) {
					isCarModelOverlapping = true;
					invalidCarModelIdList.stream()
							.filter(e -> !BCsObjectUtils.objectsEqual(pair.getLeft(), e))
							.forEach(elem -> createOrUpdateProtocolModificationDescriptorCarModel(
									existingProtocolModificationDescriptorCarModelMap,
									aProtocolModificationDescriptorEO,
									pair.getLeft(),
									elem,
									BCnProtocolMassModificationCarModelUpdateRule.REPLACE));
				}
			}
			else {
				throw new BCxInvalidDataException("Unexpected state.");
			}
		}

		existingProtocolModificationDescriptorCarModelMap.values()
				.forEach(protocolDAO::deleteProtocolModificationDescriptorCarModel);
		aProtocolModificationDescriptorEO.setCarModelOverlapping(isCarModelOverlapping);

	}

	private void createOrUpdateProtocolModificationDescriptorCarModel(
			Map<Pair<BCcDataId, BCcDataId>, BCcProtocolModificationDescriptorCarModelEO> aExistingProtocolModificationDescriptorCarModelMap,
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO,
			BCcDataId aOriginalCarModelId,
			BCcDataId aReplacingCarModelId,
			BCnProtocolMassModificationCarModelUpdateRule aCarModelUpdateRule) {

		BCcProtocolModificationDescriptorCarModelEO protocolModificationDescriptorCarModelEO =
				aExistingProtocolModificationDescriptorCarModelMap.remove(Pair.of(aOriginalCarModelId, aReplacingCarModelId));

		if (protocolModificationDescriptorCarModelEO == null) {
			// create
			BCiDaoManager daoManager = getDaoManager();
			BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
			BCiCarModelDAO carModelDAO = daoManager.getCarModelDAO();

			BCcCarModelEO originalCarModelEO = carModelDAO.getCarModel(aOriginalCarModelId, LockMode.NONE);
			BCcCarModelEO replacingCarModelEO =
					aReplacingCarModelId != null ? carModelDAO.getCarModel(aReplacingCarModelId, LockMode.NONE) : null;

			BCcProtocolModificationDescriptorCarModelEO newProtocolModificationDescriptorCarModelEO = new BCcProtocolModificationDescriptorCarModelEO();
			newProtocolModificationDescriptorCarModelEO.setProtocolModificationDescriptor(aProtocolModificationDescriptorEO);
			newProtocolModificationDescriptorCarModelEO.setOriginalCarModel(originalCarModelEO);
			newProtocolModificationDescriptorCarModelEO.setReplacingCarModel(replacingCarModelEO);
			newProtocolModificationDescriptorCarModelEO.setCarModelUpdateRule(aCarModelUpdateRule);

			protocolDAO.insertProtocolModificationDescriptorCarModel(newProtocolModificationDescriptorCarModelEO);
		}
		else {
			// modify
			protocolModificationDescriptorCarModelEO.setCarModelUpdateRule(aCarModelUpdateRule);
		}
	}

	@Override
	protected BCnProtocolMassOperationType getProtocolMassOperationType() {
		return BCnProtocolMassOperationType.PROTOCOL_UPDATE;
	}

	@Override
	protected void appendProtocolModificationDescriptorValidationMessages(
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO,
			Map<BCnProtocolOperationDescriptorMessageCodeType, String> aMessageMap) {

		super.appendProtocolModificationDescriptorValidationMessages(aProtocolModificationDescriptorEO, aMessageMap);

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();
		BCcProtocolMassOperationEO protocolMassOperationEO = aProtocolModificationDescriptorEO.getProtocolMassOperation();
		BCcProtocolUpdateMassModificationEO protocolUpdateMassModificationEO = protocolDAO.getProtocolUpdateMassModification(
				protocolMassOperationEO.getProtocolMassOperationId(),
				LockMode.NONE);

		if (protocolEO.getValidSince().after(BCsDateTimeUtils.createCurrentDate())
				&& protocolEO.getValidSince().after(protocolUpdateMassModificationEO.getValidSince())) {

			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.INACTIVE_PROTOCOL, null);
		}

		if (protocolUpdateMassModificationEO.getValidSince().after(protocolEO.getValidUntil())) {

			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.PROTOCOL_OUTDATED, null);
		}


		/* HPTASK martin.hruska 5/6/2024 12:40 PM resolve MISSING_ACCOUNTING_INFO */
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolMassOperationEO.getProtocolBaseCondition();
		if (protocolBaseConditionEO != null) {
			BCcDateRange protocolBaseConditionDateRange = BCcDateRange.of(
					protocolBaseConditionEO.getValidSince(),
					protocolBaseConditionEO.getValidUntil());
			Date currentDate = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate());
			if (!protocolUpdateMassModificationEO.getValidSince().after(currentDate)
					|| !BCsCommonUtils.resolveIsInDateRange(protocolBaseConditionDateRange, protocolUpdateMassModificationEO.getValidSince())) {

				Date tomorrowDate = BCsCommonUtils.normalizeValidSince(currentDate, 1);
				if (tomorrowDate.compareTo(protocolBaseConditionDateRange.getEndDate()) > 0) {

					String protocolBaseConditionValidUntilValue = BCsCommonUtils.formatShortDate(
							protocolBaseConditionDateRange.getEndDate(),
							BCsLocaleContextHolder.getTimeZone(),
							BCsLocaleContextHolder.getFormattingLocale());

					aMessageMap.put(
							BCnProtocolOperationDescriptorMessageCodeType.INVALID_REQUEST_VALID_FROM_DATE,
							protocolBaseConditionValidUntilValue);
				}
			}
		}

		List<BCcProtocolCarModelEO> protocolCarModelList = protocolDAO.getProtocolCarModelList(
				aProtocolModificationDescriptorEO.getProtocol().getProtocolId(),
				normalizeValidSince(protocolUpdateMassModificationEO.getValidSince(), 1),
				null,
				null,
				null,
				null,
				null,
				null,
				null,
				false);
		if (!protocolCarModelList.isEmpty()) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.FUTURE_PROTOCOL_CAR_MODEL_EXIST, null);
		}

	}

}