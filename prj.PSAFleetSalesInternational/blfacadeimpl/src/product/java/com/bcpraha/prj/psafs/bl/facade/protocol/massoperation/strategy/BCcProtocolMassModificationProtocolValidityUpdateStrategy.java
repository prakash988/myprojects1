package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDescriptorMessageCodeType;
import com.bcpraha.prj.psafs.bl.common.to.metadata.BCcgTOConstraintMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.core.session.BCiSessionUser;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCcProtocolMassOperationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationProtocolValidityUpdateDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolValidityUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolValidityUpdateDataOTO;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolValidityUpdateMassModificationEO;

/**
 * <p>
 * Title: {@link BCcProtocolMassModificationProtocolValidityUpdateStrategy}
 * </p>
 * <p>
 * Description: Protocol mass modification protocol validity update strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.06.2024 13:25
 */
@Component
public class BCcProtocolMassModificationProtocolValidityUpdateStrategy
		extends BCcAbstractProtocolMassModificationProtocolRequestRelatedStrategy
		implements BCiProtocolMassModificationStrategy {

	/**
	 * Resolves the protocol mass modification protocol validity update data OTO
	 *
	 * @param aSessionUser session user
	 * @param aProtocolValidityUpdateMassModificationEO protocol validity update mass modification EO
	 * @return protocol mass modification protocol validity update data OTO
	 */
	public BCiProtocolMassModificationProtocolValidityUpdateDataOTO resolveProtocolMassModificationProtocolValidityUpdateData(
			BCiSessionUser aSessionUser,
			BCcProtocolValidityUpdateMassModificationEO aProtocolValidityUpdateMassModificationEO) {

		BCiProtocolSecurityResolver protocolSecurityResolver = getProtocolSecurityResolver();

		BCnPermissionLevel validUntilFieldPermissionLevel =
				protocolSecurityResolver.resolveProtocolMassModificationProtocolValidityUpdateValidUntilFieldPermissionLevel(
						aSessionUser,
						aProtocolValidityUpdateMassModificationEO.getProtocolMassOperationId());

		BCcProtocolMassOperationTOHelper protocolMassOperationTOHelper = getProtocolMassOperationTOHelper();

		BCiProtocolMassModificationProtocolValidityUpdateDataOTO protocolMassModificationProtocolValidityUpdateDataOTO =
				protocolMassOperationTOHelper.fillProtocolMassModificationProtocolValidityUpdateDataOTO(
						new BCcgdProtocolMassModificationProtocolValidityUpdateDataOTO(),
						aProtocolValidityUpdateMassModificationEO,
						resolveMinimalProtocolMassModificationProtocolValidityUpdateValidUntil(),
						resolveMaximalProtocolMassModificationProtocolValidityUpdateValidUntil(),
						validUntilFieldPermissionLevel);

		return protocolMassModificationProtocolValidityUpdateDataOTO;
	}

	/**
	 * Modifies protocol validity update mass modification
	 *
	 * @param aSessionUser session user
	 * @param aProtocolValidityUpdateMassModificationEO protocol validity update mass modification EO
	 * @param aProtocolValidityUpdateDataITO protocol validity update data ITO
	 * @return is changed flag
	 */
	public boolean modifyProtocolValidityUpdateMassModification(
			BCiSessionUser aSessionUser, BCcProtocolValidityUpdateMassModificationEO aProtocolValidityUpdateMassModificationEO,
			BCiProtocolMassModificationProtocolValidityUpdateDataITO aProtocolValidityUpdateDataITO) {

		BCiProtocolSecurityResolver protocolSecurityResolver = getProtocolSecurityResolver();

		Date validUntil = aProtocolValidityUpdateDataITO.getValidUntil() != null
				? normalizeValidUntil(aProtocolValidityUpdateDataITO.getValidUntil())
				: null;

		validateDate(
				validUntil,
				resolveMinimalProtocolMassModificationProtocolValidityUpdateValidUntil(),
				resolveMaximalProtocolMassModificationProtocolValidityUpdateValidUntil(),
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_PROTOCOL_VALIDITY_UPDATE_DATA_OTO.VALID_UNTIL);

		boolean isChanged = validateAndUpdateValue(
				validUntil,
				aProtocolValidityUpdateMassModificationEO.getValidUntil(),
				!BCcgTOConstraintMetadata.DPR_PROTOCOL_VALIDITY_UPDATE_MASS_MODIFICATION_ENTITY.VALID_UNTIL_NULLABLE,
				() -> protocolSecurityResolver.resolveProtocolMassModificationProtocolValidityUpdateValidUntilFieldPermissionLevel(
						aSessionUser,
						aProtocolValidityUpdateMassModificationEO.getProtocolMassOperationId()),
				BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_PROTOCOL_VALIDITY_UPDATE_DATA_OTO.VALID_UNTIL,
				aProtocolValidityUpdateMassModificationEO::setValidUntil,
				false);

		return isChanged;
	}

	@Override
	public BCiMessageOTO validateProtocolMassOperationForExecution(BCcProtocolMassOperationEO aProtocolMassOperation) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolValidityUpdateMassModificationEO protocolValidityUpdateMassModificationEO =
				protocolDAO.getProtocolValidityUpdateMassModification(aProtocolMassOperation.getProtocolMassOperationId(), LockMode.NONE);

		BCiMessageOTO messageOTO = validateFieldValueWithoutThrowing(
				protocolValidityUpdateMassModificationEO.getValidUntil(),
				aValidUntil -> validateDate(
						aValidUntil,
						resolveMinimalProtocolMassModificationProtocolValidityUpdateValidUntil(),
						resolveMaximalProtocolMassModificationProtocolValidityUpdateValidUntil(),
						BCcgFacadeTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_PROTOCOL_VALIDITY_UPDATE_DATA_OTO.VALID_UNTIL),
				BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLMASSOPERATION_FACADE_PROTOCOLVALIDITYUPDATEMASSMODI));

		return messageOTO;
	}

	private Date resolveMinimalProtocolMassModificationProtocolValidityUpdateValidUntil() {
		return normalizeValidUntil(BCsDateTimeUtils.createCurrentDate());
	}

	private Date resolveMaximalProtocolMassModificationProtocolValidityUpdateValidUntil() {
		return null;
	}

	@Override
	public void executeProtocolModification(
			BCiSessionUser aSessionUser,
			BCcDataModificationContext aModificationContext,
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		BCcProtocolValidityUpdateMassModificationEO protocolMassOperationEO = protocolDAO.getProtocolValidityUpdateMassModification(
				aProtocolModificationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId(),
				LockMode.NONE);

		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();
		BCcProtocolBaseConditionEO protocolBaseConditionEO = protocolEO.getProtocolBaseCondition();

		BCiProtocolTOResolver protocolTOResolver = getProtocolTOResolver();
		BCiProtocolCoreService protocolCoreService = getProtocolCoreService();

		BCcProtocolRequestEO protocolRequestEO = createProtocolRequest(
				aSessionUser,
				aModificationContext,
				aProtocolModificationDescriptorEO,
				protocolBaseConditionEO,
				protocolEO.getValidSince());

		Date validUntil = protocolMassOperationEO.getValidUntil();

		List<BCcDataId> promoCodeIdList = protocolRequestEO.getProtocolRequestPromoCodeCollection().stream()
				.map(e -> e.getPromoCode().getPromoCodeId())
				.collect(Collectors.toList());

		protocolTOResolver.validateProtocolRequestProtocolData(
				aSessionUser,
				protocolRequestEO,
				protocolRequestEO.getEffectiveProtocolValidSince(),
				validUntil,
				promoCodeIdList);

		protocolRequestEO.setProtocolDataChanged(true);
		protocolRequestEO.setProtocolValidUntil(validUntil);
		protocolCoreService.updateProtocolRequest(protocolRequestEO.getProtocolRequestId(), true);

		approveProtocolRequest(aSessionUser, aModificationContext, protocolRequestEO);

	}

	@Override
	protected BCnProtocolMassOperationType getProtocolMassOperationType() {
		return BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE;
	}

	@Override
	protected void appendProtocolModificationDescriptorValidationMessages(
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO,
			Map<BCnProtocolOperationDescriptorMessageCodeType, String> aMessageMap) {

		super.appendProtocolModificationDescriptorValidationMessages(aProtocolModificationDescriptorEO, aMessageMap);

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();
		BCiProtocolTOResolver protocolTOResolver = getProtocolTOResolver();

		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();
		BCcProtocolValidityUpdateMassModificationEO protocolValidityUpdateMassModificationEO =
				protocolDAO.getProtocolValidityUpdateMassModification(
						aProtocolModificationDescriptorEO.getProtocolMassOperation().getProtocolMassOperationId(),
						LockMode.NONE);

		if (protocolValidityUpdateMassModificationEO.getValidUntil() != null) {
			if (protocolEO.getValidSince().compareTo(protocolValidityUpdateMassModificationEO.getValidUntil()) >= 0) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.PROTOCOL_VALIDITY_OUT_OF_RANGE, null);
			}

			if (protocolEO.getProtocolCarModelCollection().stream()
					.filter(e -> !e.isDeleted())
					.anyMatch(e -> e.getValidSince().compareTo(protocolValidityUpdateMassModificationEO.getValidUntil()) >= 0)) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.DISCOUNT_LINE_VALIDITY_OUT_OF_RANGE, null);
			}

			if (protocolEO.getValidUntil().equals(protocolValidityUpdateMassModificationEO.getValidUntil())) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.UNCHANGED_PROTOCOL_VALIDITY, null);
			}

			List<BCcProtocolEO> overlappingProtocolList = protocolTOResolver.resolveOverlappedProtocolList(
					protocolEO.getCustomer(),
					protocolEO.getProtocolBaseCondition().getMarketMandant(),
					protocolEO,
					protocolEO.getValidSince(),
					protocolValidityUpdateMassModificationEO.getValidUntil(),
					protocolEO.getProtocolPromoCodeCollection().stream()
							.map(e -> e.getPromoCode().getPromoCodeId())
							.collect(Collectors.toList()));

			if (!overlappingProtocolList.isEmpty()) {
				aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.OVERLAPPING_FUTURE_PROTOCOL, null);
			}
		}

	}

}