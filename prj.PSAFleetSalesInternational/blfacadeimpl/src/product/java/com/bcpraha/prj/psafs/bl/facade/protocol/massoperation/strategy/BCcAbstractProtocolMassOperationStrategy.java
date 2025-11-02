package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.strategy;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.enums.BCnMessageType;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDataConsistencyState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolOperationDescriptorMessageCodeType;
import com.bcpraha.prj.psafs.bl.core.car.BCiCarCoreService;
import com.bcpraha.prj.psafs.bl.core.customer.BCiCustomerCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolSecurityResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcCommonTOResolver;
import com.bcpraha.prj.psafs.bl.facade.common.BCcDataModificationContext;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolTOResolver;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCcProtocolMassOperationTOHelper;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCcgdSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolBaseConditionEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCreationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolModificationDescriptorEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolOperationDescriptorMessageEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolOperationDescriptorMessageParameterEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcAbstractProtocolMassOperationStrategy}
 * </p>
 * <p>
 * Description: Abstract protocol mass operation strategy
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.06.2024 17:05
 */
public abstract class BCcAbstractProtocolMassOperationStrategy extends BCcCommonTOResolver implements BCiProtocolMassOperationStrategy {

	@Autowired
	private BCiProtocolTOResolver protocolTOResolver;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Autowired
	private BCiProtocolSecurityResolver protocolSecurityResolver;

	@Autowired
	private BCiCustomerCoreService customerCoreService;

	@Autowired
	private BCiCarCoreService carCoreService;

	@Autowired
	private BCcProtocolMassOperationTOHelper protocolMassOperationTOHelper;

	protected BCiProtocolTOResolver getProtocolTOResolver() {
		return protocolTOResolver;
	}

	protected BCiProtocolCoreService getProtocolCoreService() {
		return protocolCoreService;
	}

	protected BCiProtocolSecurityResolver getProtocolSecurityResolver() {
		return protocolSecurityResolver;
	}

	protected BCiCustomerCoreService getCustomerCoreService() {
		return customerCoreService;
	}

	/**
	 * @return car core service
	 */
	protected BCiCarCoreService getCarCoreService() {
		return carCoreService;
	}

	protected BCcProtocolMassOperationTOHelper getProtocolMassOperationTOHelper() {
		return protocolMassOperationTOHelper;
	}

	protected abstract BCnProtocolMassOperationType getProtocolMassOperationType();

	@Override
	public String generateProtocolMassOperationName(
			BCcDataModificationContext aModificationContext,
			BCcMarketEO aMarketEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {

		BCnProtocolMassOperationType operationType = getProtocolMassOperationType();
		String operationCode = operationType.getOperationCode();
		String dataContextPart = resolveProtocolMassOperationNameDataContextPart(
				aModificationContext,
				aMarketEO,
				aProtocolBaseConditionEO);
		String createDate = BCsCommonUtils.formatShortDateAndTime(
				aModificationContext.getModificationDate(),
				BCsLocaleContextHolder.getTimeZone(),
				BCsLocaleContextHolder.getLocale());

		String operationName = operationCode + "_" + dataContextPart + "_" + createDate;
		return operationName;
	}

	protected String resolveProtocolMassOperationNameDataContextPart(
			BCcDataModificationContext aModificationContext,
			BCcMarketEO aMarketEO,
			BCcProtocolBaseConditionEO aProtocolBaseConditionEO) {
		BCcUserEO modificationUserEO = aModificationContext.getModificationUser();
		String initialsOfCreateUser = Character.toString(modificationUserEO.getFirstName().charAt(0)).toUpperCase() +
				Character.toString(modificationUserEO.getLastName().charAt(0)).toUpperCase();
		return initialsOfCreateUser;
	}

	@Override
	public boolean recalculateProtocolMassOperationBasicData(BCcProtocolMassOperationEO aProtocolMassOperation) {

		BCnProtocolMassOperationState operationState = aProtocolMassOperation.getOperationState();

		if (!BCnProtocolMassOperationState.IN_PROCESS.equals(operationState) &&
				!BCnProtocolMassOperationState.READY_FOR_EXECUTION.equals(operationState)) {
			return false;
		}

		boolean dataChanged = executeRefreshProtocolMassOperationBasicData(aProtocolMassOperation);
		if (dataChanged) {
			aProtocolMassOperation.setDefinitionChangeDate(BCsDateTimeUtils.createCurrentDate());
		}
		return dataChanged;
	}

	protected boolean executeRefreshProtocolMassOperationBasicData(BCcProtocolMassOperationEO aProtocolMassOperationEO) {
		return false;
	}

	protected final BCnProtocolOperationDataConsistencyState resolveProtocolOperationDataConsistencyState(
			Map<BCnProtocolOperationDescriptorMessageCodeType, String> aMessageCodeMap) {

		BCnProtocolOperationDataConsistencyState dataConsistencyState;

		if (aMessageCodeMap.isEmpty()) {
			dataConsistencyState = BCnProtocolOperationDataConsistencyState.OK;
		}
		else {
			boolean errorExist = aMessageCodeMap.keySet().stream().anyMatch(e -> BCnMessageType.ERROR.equals(e.getMessageType()));
			if (errorExist) {
				dataConsistencyState = BCnProtocolOperationDataConsistencyState.ERROR;
			}
			else {
				dataConsistencyState = BCnProtocolOperationDataConsistencyState.WARNING;
			}
		}
		return dataConsistencyState;
	}

	protected final boolean updateProtocolOperationMessages(
			BCcProtocolCreationDescriptorEO aProtocolCreationDescriptorEO,
			BCcProtocolModificationDescriptorEO aProtocolModificationDescriptorEO,
			Map<BCnProtocolOperationDescriptorMessageCodeType, String> aNewMessageMap) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();

		Collection<BCcProtocolOperationDescriptorMessageEO> protocolOperationDescriptorMessageCollection;
		if ((aProtocolCreationDescriptorEO == null) == (aProtocolModificationDescriptorEO == null)) {
			throw new IllegalArgumentException(
					"One of the parameters (aProtocolCreationDescriptorEO, aProtocolModificationDescriptorEO) must be null and the other must contain a value.");
		}
		else {
			protocolOperationDescriptorMessageCollection = aProtocolCreationDescriptorEO != null
					? aProtocolCreationDescriptorEO.getProtocolOperationDescriptorMessageCollection()
					: aProtocolModificationDescriptorEO.getProtocolOperationDescriptorMessageCollection();
		}

		Map<String, BCcProtocolOperationDescriptorMessageEO> originalMessageMap = protocolOperationDescriptorMessageCollection.stream()
				.collect(Collectors.toMap(BCcProtocolOperationDescriptorMessageEO::getMessageCode, e -> e));

		boolean dataChanged = false;
		int sortOrder = BCsCommonDaoUtils.resolveMaxSortOrder(protocolOperationDescriptorMessageCollection)
				+ aNewMessageMap.size();
		for (Map.Entry<BCnProtocolOperationDescriptorMessageCodeType, String> entry : aNewMessageMap.entrySet()) {
			BCnProtocolOperationDescriptorMessageCodeType messageCodeType = entry.getKey();
			String messageCode = messageCodeType.getItemCode();

			BCcProtocolOperationDescriptorMessageEO messageEO = originalMessageMap.remove(messageCode);
			int fakeSortOrder = ++sortOrder;
			if (messageEO == null) {

				dataChanged = true;
				BCcProtocolOperationDescriptorMessageEO protocolOperationDescriptorMessageEO = new BCcProtocolOperationDescriptorMessageEO();
				protocolOperationDescriptorMessageEO.setProtocolCreationDescriptor(aProtocolCreationDescriptorEO);
				protocolOperationDescriptorMessageEO.setProtocolModificationDescriptor(aProtocolModificationDescriptorEO);
				protocolOperationDescriptorMessageEO.setMessageType(messageCodeType.getMessageType());
				protocolOperationDescriptorMessageEO.setMessageCode(messageCode);
				protocolOperationDescriptorMessageEO.setResourceKey(messageCodeType.getResourceKey());
				protocolOperationDescriptorMessageEO.setDefaultMessage(null);
				protocolOperationDescriptorMessageEO.setSortOrder(fakeSortOrder);

				messageEO = protocolDAO.insertProtocolOperationDescriptorMessage(protocolOperationDescriptorMessageEO);
			}
			else {
				messageEO.setSortOrder(fakeSortOrder);
			}

			ArrayList<BCcProtocolOperationDescriptorMessageParameterEO> protocolOperationDescriptorMessageParameterList = new ArrayList<>(
					messageEO.getProtocolOperationDescriptorMessageParameterCollection());
			String stringParameter = entry.getValue();
			if (stringParameter != null) {
				if (!protocolOperationDescriptorMessageParameterList.isEmpty()) {

					BCcProtocolOperationDescriptorMessageParameterEO protocolOperationDescriptorMessageParameterEO = protocolOperationDescriptorMessageParameterList.remove(
							0);
					dataChanged = updateValue(
							stringParameter,
							protocolOperationDescriptorMessageParameterEO.getStringValue(),
							protocolOperationDescriptorMessageParameterEO::setStringValue,
							dataChanged);
					dataChanged = updateValue(
							null,
							protocolOperationDescriptorMessageParameterEO.getDateValue(),
							protocolOperationDescriptorMessageParameterEO::setDateValue,
							dataChanged);
					dataChanged = updateValue(
							null,
							protocolOperationDescriptorMessageParameterEO.getIntegerValue(),
							protocolOperationDescriptorMessageParameterEO::setIntegerValue,
							dataChanged);
				}
				else {
					dataChanged = true;
					BCcProtocolOperationDescriptorMessageParameterEO protocolOperationDescriptorMessageParameterEO = new BCcProtocolOperationDescriptorMessageParameterEO();
					protocolOperationDescriptorMessageParameterEO.setStringValue(stringParameter);
					protocolOperationDescriptorMessageParameterEO.setProtocolOperationDescriptorMessage(messageEO);
					protocolOperationDescriptorMessageParameterEO.setSortOrder(1);

					protocolDAO.insertProtocolOperationDescriptorMessageParameter(protocolOperationDescriptorMessageParameterEO);
				}
				if (!protocolOperationDescriptorMessageParameterList.isEmpty()) {
					dataChanged = true;
					protocolOperationDescriptorMessageParameterList.forEach(protocolDAO::deleteProtocolOperationDescriptorMessageParameter);
				}

			}

		}
		for (BCcProtocolOperationDescriptorMessageEO protocolOperationDescriptorMessageEO : originalMessageMap.values()) {
			dataChanged = true;
			protocolDAO.deleteProtocolOperationDescriptorMessage(protocolOperationDescriptorMessageEO);
		}

		protocolDAO.flush();

		AtomicInteger atomicInteger = new AtomicInteger(0);
		protocolOperationDescriptorMessageCollection.stream()
				.sorted(Comparator.comparing(message -> BCnProtocolOperationDescriptorMessageCodeType.findItem(message.getMessageCode())))
				.forEach(message -> message.setSortOrder(atomicInteger.incrementAndGet()));

		return dataChanged;
	}

	protected BCiProtocolMassOperationExecutionResultOTO resolveProtocolMassOperationExecutionResult(
			String aMessage,
			String aMessageCode,
			BCiMessageOTO aMessageOTO) {

		BCcProtocolMassOperationTOHelper protocolMassOperationTOHelper = getProtocolMassOperationTOHelper();
		List<BCiSkippableMessageOTO> skippableMessageList = new ArrayList<>();

		boolean isForceExecutionPossible = false;
		if (aMessageOTO != null) {

			BCiSkippableMessageOTO skippableMessageOTO = protocolMassOperationTOHelper.fillSkippableMessageOTO(
					new BCcgdSkippableMessageOTO(),
					aMessageOTO.getMessageType(),
					aMessageOTO.getText(),
					false,
					aMessageCode);
			skippableMessageList.add(skippableMessageOTO);
		}

		BCiProtocolMassOperationExecutionResultOTO protocolMassOperationExecutionResultOTO;
		if (aMessage != null) {
			isForceExecutionPossible = skippableMessageList.isEmpty();

			BCiSkippableMessageOTO skippableMessageOTO = protocolMassOperationTOHelper.fillSkippableMessageOTO(
					new BCcgdSkippableMessageOTO(),
					BCnMessageType.WARNING,
					aMessage,
					true,
					aMessageCode);
			skippableMessageList.add(skippableMessageOTO);
		}

		protocolMassOperationExecutionResultOTO = getProtocolMassOperationTOHelper().fillProtocolMassOperationExecutionResultOTO(
				new BCcgdProtocolMassOperationExecutionResultOTO(),
				skippableMessageList.isEmpty(),
				isForceExecutionPossible,
				null,
				!skippableMessageList.isEmpty() ? skippableMessageList : null);
		return protocolMassOperationExecutionResultOTO;
	}

}
