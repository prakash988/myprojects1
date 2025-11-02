package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.workflow;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;

import org.apache.commons.lang3.time.DateUtils;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCsWorkflowProcessor;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationContext;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWorkflowTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcTerminalWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.BCiProtocolMassOperationFacade;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerMandantItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationAddLeasersDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationProtocolValidityUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerMandantItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationAddLeasersDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationLeaserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationProtocolValidityUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationProtocolValidityUpdateDataITO;

/**
 * <p>
 * Title: {@link BCtcProtocolMassOperationWorkflowTest}
 * </p>
 * <p>
 * Description: Protocol Mass Operation Workflow Test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 11.06.2024 14:00
 */
public class BCtcProtocolMassOperationWorkflowTest extends BCcAbstractCommonTransactionalWorkflowTest {

	/**
	 * BCnProtocolMassOperationType.PROTOCOL_UPDATE with protocol mass operation creation
	 *
	 * @return data
	 */
	@DataProvider(name = "dataProvider1")
	public Iterator<Object[]> provideData1() {

		//init
		List<Object[]> data = new LinkedList<>();
		BCcProtocolMassOperationWorkflowBuilder protocolMassOperationWorkflowBuilder = new BCcProtocolMassOperationWorkflowBuilder();

		//add workflow steps
		/* HPTASK martin.jurcik 19.06.2024 12:54 should use non-supervisor user */
		protocolMassOperationWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		BCcDataId protocolBaseConditionId = BCsFacadeTestUtils.createProtocolBaseConditionId(501L);

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassOperationBrowseViewCommand(
				BCnProtocolMassOperationContext.PROTOCOL_MODIFICATION,
				protocolBaseConditionId,
				BCsFilterUtils.createFilter()));

		//CREATE PROTOCOL MASS OPERATION
		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationGetCreationDataCommand(protocolBaseConditionId));

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationCreationCommand());

		//MODIFY PROTOCOL MASS MODIFICATION
		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassOperationGetDetailCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationModificationCommand() {
			@Override
			public BCiProtocolMassModificationProtocolUpdateDataITO getProtocolMassModificationProtocolUpdateDataITO(
					BCiProtocolMassOperationDetailOTO aParam) {
				BCigdProtocolMassModificationProtocolUpdateDataITO ito = new BCcgdProtocolMassModificationProtocolUpdateDataITO();
				ito.setValidSince(BCsCommonUtils.coalesce(
						aParam.getProtocolUpdateData().getMaximalValidSince(),
						BCsDateTimeUtils.createCurrentDate()));
				return ito;
			}
		});

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolModificationDescriptorBrowseViewCommand(null));

		protocolMassOperationWorkflowBuilder.addStep(new BCcAvailableProtocolMassModificationProtocolBrowseViewCommand(null));

		//Manually selected protocol from previous browse view
		BCcDataId protocolId = BCsFacadeTestUtils.createProtocolId(104L);
		protocolMassOperationWorkflowBuilder.addStep(new BCcSelectSingleAvailableMassModificationProtocolCommand(protocolId));

		protocolMassOperationWorkflowBuilder.addStep(new BCcInvertAvailableMassModificationProtocolSelectionCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcDeselectSingleAvailableMassModificationProtocolCommand(protocolId));

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationDescriptorCreationCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationCarModelBrowseViewCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcStartProtocolMassModificationCarModelTransactionCommand());

		//Manually selected car model from previous browse view
		String carModelCode = "2020-M-P00002";
		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationCarModelDiscountBasisTypeModificationCommand(
				carModelCode,
				BCnProtocolMassModificationCarModelDiscountBasisType.PROTOCOL_BASE_CONDITION));
		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationCarModelDiscountModificationCommand(
				carModelCode,
				new BigDecimal(10)));

		protocolMassOperationWorkflowBuilder.addStep(new BCcCommitProtocolMassModificationCarModelTransactionCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationInternalCommentModificationCommand(
				"My code doesn't have bugs, it just develops random features"));

		//This is not part of normal user generated workflow, but because of issues with concurrency, it has to be done manually
		protocolMassOperationWorkflowBuilder.addStep(new BCcCalculateProtocolMassModificationDataConsistencyStateCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcMarkProtocolMassOperationAsReadyForExecutionCommand());

		protocolMassOperationWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		protocolMassOperationWorkflowBuilder.addStep(new BCcExecuteProtocolMassOperationCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		//build data
		data.add(new Object[] { protocolMassOperationWorkflowBuilder.build(), null, null });
		protocolMassOperationWorkflowBuilder.clear();
		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider1")
	public void test1(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {
		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

	/**
	 * BCnProtocolMassOperationType.ADD_LEASERS with existing protocol mass operation
	 *
	 * @return data
	 */
	@DataProvider(name = "dataProvider2")
	public Iterator<Object[]> provideData2() {

		//init
		List<Object[]> data = new LinkedList<>();
		BCcProtocolMassOperationWorkflowBuilder protocolMassOperationWorkflowBuilder = new BCcProtocolMassOperationWorkflowBuilder();

		//add workflow steps
		/* HPTASK martin.jurcik 19.06.2024 12:54 should use non-supervisor user */
		protocolMassOperationWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassOperationBrowseViewCommand(
				BCnProtocolMassOperationContext.GLOBAL,
				null,
				BCsFilterUtils.createFilter()));

		BCcDataId protocolMassOperationId = BCsFacadeTestUtils.createProtocolMassOperationId(3L);
		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolModificationDescriptorBrowseViewCommand(protocolMassOperationId));

		//MODIFY PROTOCOL MASS MODIFICATION
		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassOperationGetDetailCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationModificationCommand() {
			@Override
			public BCiProtocolMassModificationAddLeasersDataITO getProtocolMassModificationAddLeasersDataITO(BCiProtocolMassOperationDetailOTO aParam) {
				BCiProtocolMassOperationFacade facade = BCsProtocolMassOperationWorkflowHelper.getProtocolMassOperationFacade();

				List<BCiProtocolMassModificationLeaserKeyValueOTO> leaserKeyValueList = facade.getAvailableProtocolMassModificationLeaserList(aParam.getProtocolMassOperationId());
				List<BCcDataId> leaserList = leaserKeyValueList.stream().map(BCiProtocolMassModificationLeaserKeyValueOTO::getId).collect(Collectors.toList());

				BCcgdProtocolMassModificationAddLeasersDataITO leasersIto = new BCcgdProtocolMassModificationAddLeasersDataITO();
				leasersIto.setLeaserIdList(leaserList);
				leasersIto.setValidSince(BCsCommonUtils.coalesce(
						aParam.getAddLeasersData().getValidSince(),
						aParam.getAddLeasersData().getMinimalValidSince(),
						BCsDateTimeUtils.createCurrentDate()));
				leasersIto.setValidUntil(BCsCommonUtils.coalesce(
						aParam.getAddLeasersData().getValidUntil(),
						aParam.getAddLeasersData().getMaximalValidUntil(),
						BCsDateTimeUtils.createCurrentDate()));
				return leasersIto;
			}
		});

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolModificationDescriptorBrowseViewCommand(null));

		protocolMassOperationWorkflowBuilder.addStep(new BCcAvailableProtocolMassModificationProtocolBrowseViewCommand(null));

		//Manually selected protocol from previous browse view
		BCcDataId protocolId = BCsFacadeTestUtils.createProtocolId(104L);
		protocolMassOperationWorkflowBuilder.addStep(new BCcSelectSingleAvailableMassModificationProtocolCommand(protocolId));

		protocolMassOperationWorkflowBuilder.addStep(new BCcInvertAvailableMassModificationProtocolSelectionCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcDeselectSingleAvailableMassModificationProtocolCommand(protocolId));

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationDescriptorCreationCommand());

		//This is not part of normal user generated workflow, but because of issues with concurrency, it has to be done manually
		protocolMassOperationWorkflowBuilder.addStep(new BCcCalculateProtocolMassModificationDataConsistencyStateCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcMarkProtocolMassOperationAsReadyForExecutionCommand());

		protocolMassOperationWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		protocolMassOperationWorkflowBuilder.addStep(new BCcExecuteProtocolMassOperationCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		//build data
		data.add(new Object[] { protocolMassOperationWorkflowBuilder.build(), null, null });
		protocolMassOperationWorkflowBuilder.clear();
		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider2")
	public void test2(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {
		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

	/**
	 * BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE with existing protocol mass operation
	 *
	 * @return data
	 */
	@DataProvider(name = "dataProvider3")
	public Iterator<Object[]> provideData3() {

		//init
		List<Object[]> data = new LinkedList<>();
		BCcProtocolMassOperationWorkflowBuilder protocolMassOperationWorkflowBuilder = new BCcProtocolMassOperationWorkflowBuilder();

		//add workflow steps
		/* HPTASK martin.jurcik 19.06.2024 12:54 should use non-supervisor user */
		protocolMassOperationWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassOperationBrowseViewCommand(
				BCnProtocolMassOperationContext.GLOBAL,
				null,
				BCsFilterUtils.createFilter()));

		BCcDataId protocolMassOperationId = BCsFacadeTestUtils.createProtocolMassOperationId(2L);
		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolModificationDescriptorBrowseViewCommand(protocolMassOperationId));

		//MODIFY PROTOCOL MASS MODIFICATION
		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassOperationGetDetailCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationModificationCommand() {
			@Override
			public BCiProtocolMassModificationProtocolValidityUpdateDataITO getProtocolMassModificationProtocolValidityUpdateDataITO(
					BCiProtocolMassOperationDetailOTO aParam) {
				BCigdProtocolMassModificationProtocolValidityUpdateDataITO ito = new BCcgdProtocolMassModificationProtocolValidityUpdateDataITO();

				Date newValidUntil = BCsCommonUtils.coalesce(
						aParam.getProtocolValidityUpdateData().getMaximalValidUntil(),
						DateUtils.addDays(BCsDateTimeUtils.createCurrentDate(), 7));

				ito.setValidUntil(newValidUntil);
				return ito;
			}
		});

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolModificationDescriptorBrowseViewCommand(null));

		protocolMassOperationWorkflowBuilder.addStep(new BCcAvailableProtocolMassModificationProtocolBrowseViewCommand(null));

		//Manually selected protocol from previous browse view
		BCcDataId protocolId = BCsFacadeTestUtils.createProtocolId(104L);
		protocolMassOperationWorkflowBuilder.addStep(new BCcSelectSingleAvailableMassModificationProtocolCommand(protocolId));

		protocolMassOperationWorkflowBuilder.addStep(new BCcInvertAvailableMassModificationProtocolSelectionCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcDeselectSingleAvailableMassModificationProtocolCommand(protocolId));

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassModificationDescriptorCreationCommand());

		//This is not part of normal user generated workflow, but because of issues with concurrency, it has to be done manually
		protocolMassOperationWorkflowBuilder.addStep(new BCcCalculateProtocolMassModificationDataConsistencyStateCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcMarkProtocolMassOperationAsReadyForExecutionCommand());

		protocolMassOperationWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		protocolMassOperationWorkflowBuilder.addStep(new BCcExecuteProtocolMassOperationCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		//build data
		data.add(new Object[] { protocolMassOperationWorkflowBuilder.build(), null, null });
		protocolMassOperationWorkflowBuilder.clear();
		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider3")
	public void test3(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {
		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

	/**
	 * BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE with existing protocol mass operation
	 *
	 * @return data
	 */
	@DataProvider(name = "dataProvider4")
	public Iterator<Object[]> provideData4() {

		//init
		List<Object[]> data = new LinkedList<>();
		BCcProtocolMassOperationWorkflowBuilder protocolMassOperationWorkflowBuilder = new BCcProtocolMassOperationWorkflowBuilder();

		//add workflow steps
		protocolMassOperationWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.KING_PEUGEOT));

		BCcDataId customerId = BCsFacadeTestUtils.createCustomerId(5L);

		Date validSince = BCsDateTimeUtils.createCurrentDate();
		Date validUntil = BCsDateTimeUtils.add(validSince, BCsDateTimeUtils.MILLISECONDS_PER_DAY * 365);
		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassCreationForCustomerCreationDataCommand(customerId) {
			@Override
			public List<BCiProtocolMassCreationForCustomerMandantItemITO> resolveMandantList(BCiProtocolMassCreationForCustomerDefinitionOTO aProtocolMassCreationForCustomerDefinitionOTO) {
				List<BCiProtocolMassCreationForCustomerMandantItemITO> mandantList = new ArrayList<>();

				BCcgdProtocolMassCreationForCustomerMandantItemITO peugeotItemOTO = new BCcgdProtocolMassCreationForCustomerMandantItemITO();
				peugeotItemOTO.setMandantId(BCsFacadeTestUtils.createMandantId(1L));
				peugeotItemOTO.setProtocolTypeId(BCsFacadeTestUtils.createProtocolTypeId(5001L));
				peugeotItemOTO.setPromoCodeIdList(List.of(BCsFacadeTestUtils.createPromoCodeId(1001L)));

				mandantList.add(peugeotItemOTO);

				return mandantList;
			}

			@Override
			public Date resolveValidSince(BCiProtocolMassCreationForCustomerDefinitionOTO aProtocolMassCreationForCustomerDefinitionOTO) {
				return validSince;
			}

			@Override
			public Date resolveValidUntil(BCiProtocolMassCreationForCustomerDefinitionOTO aProtocolMassCreationForCustomerDefinitionOTO) {
				return validUntil;
			}
		});

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassOperationGetDetailCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolMassCreationForCustomerDefinitionModificationCommand());
		protocolMassOperationWorkflowBuilder.addStep(new BCcProtocolCreationDescriptorBrowseViewCommand(1L));

		protocolMassOperationWorkflowBuilder.addStep(new BCcExecuteProtocolMassOperationCommand());

		protocolMassOperationWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		//build data
		data.add(new Object[] { protocolMassOperationWorkflowBuilder.build(), null, null });
		protocolMassOperationWorkflowBuilder.clear();
		return data.iterator();

	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider4")
	public void test4(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {
		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

}
