package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;

import com.bcpraha.common.common.BCcgdMessageOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.i18n.BCrgPSAFSBundle;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDescriptorMessageCodeType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCcProtocolMassOperationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassOperationExecutionMode;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;

/**
 * <p>
 * Title: {@link BCcAbstractProtocolMassModificationStrategy}
 * </p>
 * <p>
 * Description: Abstract protocol mass modification strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 12.06.2024 13:18
 */
public abstract class BCcAbstractProtocolMassModificationStrategy extends BCcAbstractProtocolMassOperationStrategy
		implements BCiProtocolMassModificationStrategy {

	private static final Integer MAX_PROTOCOL_IMMEDIATE_EXECUTION_SIZE = 1000;
	private static final String DELAYED_EXECUTION_PROTOCOL_UPDATE_MESSAGE_CODE = "DEPUMC";
	private static final String IMMEDIATE_EXECUTION_PROTOCOL_UPDATE_MESSAGE_CODE = "IEPUMC";

	protected <T> BCiMessageOTO validateFieldValueWithoutThrowing(
			T aFieldValue,
			Consumer<T> aFieldValueValidator,
			String aLocalizedFieldName) {

		BCiMessageOTO messageOTO = validateDataWithoutThrowing(
				aFieldValue,
				aFieldValueValidator,
				BCsLocalizator.getText(
						BCrgPSAFSBundle.PROTOCOLMASSOPERATION_FACADE_PROTOCOLMASSOPERATION_INVALIDF,
						aLocalizedFieldName));

		return messageOTO;
	}

	protected <T> BCiMessageOTO validateDataWithoutThrowing(T aData, Consumer<T> aDataValidator, String aLocalizedMessage) {

		BCcProtocolMassOperationTOHelper protocolMassOperationTOHelper = getProtocolMassOperationTOHelper();

		BCiMessageOTO messageOTO = null;
		try {
			aDataValidator.accept(aData);
		}
		catch (Exception aE) {
			messageOTO = protocolMassOperationTOHelper.fillMessageOTO(new BCcgdMessageOTO(), BCnMessageType.ERROR, aLocalizedMessage);
		}

		return messageOTO;
	}


	@Override
	public boolean updateProtocolMassModificationDataConsistencyState(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO) {
		BCcProtocolMassOperationEO protocolMassOperationEO = aProtocolModificationDescriptorEO.getProtocolMassOperation();

		Map<BCnProtocolOperationDescriptorMessageCodeType, String> messageCodeMap = validateProtocolModificationDescriptor(
				aProtocolModificationDescriptorEO);
		BCnProtocolOperationDataConsistencyState dataConsistencyState = resolveProtocolOperationDataConsistencyState(messageCodeMap);

		aProtocolModificationDescriptorEO.setDataConsistencyState(dataConsistencyState);

		aProtocolModificationDescriptorEO.setProtocolChangeDate(aProtocolModificationDescriptorEO.getProtocol().getChangeDate());
		aProtocolModificationDescriptorEO.setProtocolMassOperationDefinitionChangeDate(protocolMassOperationEO.getDefinitionChangeDate());

		boolean dataChanged = updateProtocolOperationMessages(null, aProtocolModificationDescriptorEO, messageCodeMap);
		return dataChanged;
	}

	private Map<BCnProtocolOperationDescriptorMessageCodeType, String> validateProtocolModificationDescriptor(
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO) {

		BCnProtocolMassOperationType expectedProtocolMassOperationType = getProtocolMassOperationType();
		BCnProtocolMassOperationType actualProtocolMassOperationType =
				aProtocolModificationDescriptorEO.getProtocolMassOperation().getOperationType();

		if (expectedProtocolMassOperationType != actualProtocolMassOperationType) {
			throw new IllegalArgumentException(
					"Invalid protocol modification descriptor [" + aProtocolModificationDescriptorEO.getProtocolModificationDescriptorId()
							+ "]. Expected operation type is [" + expectedProtocolMassOperationType + ") but it is ["
							+ actualProtocolMassOperationType + "]");
		}

		Map<BCnProtocolOperationDescriptorMessageCodeType, String> messageMap = new HashMap<>();
		appendProtocolModificationDescriptorValidationMessages(aProtocolModificationDescriptorEO, messageMap);

		return messageMap;
	}

	protected void appendProtocolModificationDescriptorValidationMessages(
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO,
			Map<BCnProtocolOperationDescriptorMessageCodeType, String> aMessageMap) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = aProtocolModificationDescriptorEO.getProtocol();

		if (!BCnProtocolState.ACTIVE.equals(protocolEO.getProtocolState())
				&& !BCnProtocolState.RELEASED.equals(protocolEO.getProtocolState())) {

			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.INVALID_PROTOCOL_STATUS, null);
		}

		List<BCcProtocolRequestEO> protocolWithCancellationRequestList = protocolDAO.getProtocolRequestList(
				null,
				protocolEO.getProtocolId(),
				null,
				null,
				null,
				Set.of(BCnProtocolRequestType.REQUEST_FOR_CANCELLATION),
				BCnProtocolRequestState.getOpenStateSet(),
				null,
				null,
				null,
				null);
		if (!protocolWithCancellationRequestList.isEmpty()) {
			aMessageMap.put(BCnProtocolOperationDescriptorMessageCodeType.PROTOCOL_WITH_CANCELLATION_REQUEST, null);
		}
	}

	@Override
	public void updateProtocolModificationDescriptorStatisticsData(BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO) {
	}

	@Override
	public List<BCnProtocolMassOperationExecutionMode> resolveAvailableExecutionModeList(BCcProtocolMassOperationEO aProtocolMassOperationEO) {
		List<BCnProtocolMassOperationExecutionMode> availableExecutionModeList = new ArrayList<>(List.of(BCnProtocolMassOperationExecutionMode.DELAYED));
		if (MAX_PROTOCOL_IMMEDIATE_EXECUTION_SIZE >= aProtocolMassOperationEO.getProtocolModificationDescriptorCollection().size()) {
			availableExecutionModeList.add(BCnProtocolMassOperationExecutionMode.IMMEDIATE);
		}
		return availableExecutionModeList;
	}

	@Override
	public BCiProtocolMassOperationExecutionResultOTO resolveProtocolMassOperationExecutionResult(
			BCcProtocolMassOperationEO aProtocolMassOperationEO,
			BCnProtocolMassOperationExecutionMode aExecutionMode,
			List<String> aConfirmedMessageCodeList) {

		String message = null;
		String messageCode = null;
		if (BCnProtocolMassOperationExecutionMode.DELAYED.equals(aExecutionMode)) {
			if (!BCsCommonUtils.resolveIsMessageConfirmed(aConfirmedMessageCodeList, DELAYED_EXECUTION_PROTOCOL_UPDATE_MESSAGE_CODE)) {
				message = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLMASSOPERATION_FACADE_PROTOCOLMASSOPERATIONEXECUTION);
				messageCode = DELAYED_EXECUTION_PROTOCOL_UPDATE_MESSAGE_CODE;
			}
		}
		else if (BCnProtocolMassOperationExecutionMode.IMMEDIATE.equals(aExecutionMode)) {
			if (!BCsCommonUtils.resolveIsMessageConfirmed(aConfirmedMessageCodeList, IMMEDIATE_EXECUTION_PROTOCOL_UPDATE_MESSAGE_CODE)) {
				message = BCsLocalizator.getText(BCrgPSAFSBundle.PROTOCOLMASSOPERATION_FACADE_PROTOCOLMASSOPERATIONEXECUTION1);
				messageCode = IMMEDIATE_EXECUTION_PROTOCOL_UPDATE_MESSAGE_CODE;
			}
		}
		else {
			throw new IllegalStateException("Unsupported protocol mass operation execution mode [" + aExecutionMode + "]!");
		}

		BCiMessageOTO messageOTO = validateProtocolMassOperationForExecution(aProtocolMassOperationEO);

		BCiProtocolMassOperationExecutionResultOTO protocolMassOperationExecutionResultOTO = resolveProtocolMassOperationExecutionResult(
				message,
				messageCode,
				messageOTO);
		return protocolMassOperationExecutionResultOTO;
	}


	@Override
	public String getForceExecutionMessageCode() {
		return IMMEDIATE_EXECUTION_PROTOCOL_UPDATE_MESSAGE_CODE;
	}
}