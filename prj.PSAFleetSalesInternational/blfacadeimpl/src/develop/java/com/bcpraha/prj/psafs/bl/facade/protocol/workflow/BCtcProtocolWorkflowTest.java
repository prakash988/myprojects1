package com.bcpraha.prj.psafs.bl.facade.protocol.workflow;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCsWorkflowProcessor;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiIntegerCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiStringCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWorkflowTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcTerminalWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdChangedProtocolBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;

/**
 * <p>
 * Title: {@link BCtcProtocolWorkflowTest}
 * </p>
 * <p>
 * Description: Tests workflow cases for protocol
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2020 11:30 AM
 */
public class BCtcProtocolWorkflowTest extends BCcAbstractCommonTransactionalWorkflowTest {

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider")
	public Iterator<Object[]> provideData1() {

		List<Object[]> data = new LinkedList<>();

		BCcProtocolWorkflowBuilder protocolWorkflowBuilder = new BCcProtocolWorkflowBuilder();

		protocolWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		Date newValidSince;
		Date newValidUntil;
		try {
			newValidSince = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-12-01");
			newValidUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		protocolWorkflowBuilder.addStep(new BCcProtocolCreationConfigurableCommand(
				BCsFacadeTestUtils.createCustomerId(5L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCsFacadeTestUtils.createKamDistrictId(402L),
				newValidSince,
				newValidUntil,
				BCsFacadeTestUtils.createProtocolTypeId(5002L),
				Collections.singletonList(BCsFacadeTestUtils.createPromoCodeId(1012L)),
				BCnProtocolState.IN_PROCESS,
				BCnProtocolResponsibleUserGroup.MANAGER));

		protocolWorkflowBuilder.addStep(new BCcProtocolCarModelCreationCommand());

		protocolWorkflowBuilder.addStep(new BCcProtocolCarModelModificationCommand());

		protocolWorkflowBuilder.addStep(new BCcProtocolCarModelItemModificationCommand<Integer, BCiIntegerCellValueOTO>() {
			@Override
			public BCiIntegerCellValueOTO getCell(BCiProtocolCarModelItemOTO aProtocolCarModelItemOTO) {
				return aProtocolCarModelItemOTO.getCarCount();
			}

			@Override
			public Integer provideNewValue(BCiIntegerCellValueOTO aCellValueOTO) {
				return aCellValueOTO.getMinValue();
			}

			@Override
			public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelItem(
					BCcDataId aProtocolCarModelId,
					BCcDataId aTransactionId,
					Integer aNewValue,
					Long aChangeTimestamp,
					BCigdDataFilterITO<?> aFilter) {
				return BCsProtocolWorkflowHelper.getProtocolDiscountFacade().modifyProtocolCarModelCarCount(
						aProtocolCarModelId,
						aTransactionId,
						aNewValue,
						aChangeTimestamp,
						aFilter);
			}
		});

		protocolWorkflowBuilder.addStep(new BCcProtocolCarModelItemModificationCommand<BigDecimal, BCiBigDecimalCellValueOTO>() {
			@Override
			public BCiBigDecimalCellValueOTO getCell(BCiProtocolCarModelItemOTO aProtocolCarModelItemOTO) {
				return aProtocolCarModelItemOTO.getDiscount();
			}

			@Override
			public BigDecimal provideNewValue(BCiBigDecimalCellValueOTO aCellValueOTO) {
				return aCellValueOTO.getMinValue();
			}

			@Override
			public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelItem(
					BCcDataId aProtocolCarModelId,
					BCcDataId aTransactionId,
					BigDecimal aNewValue,
					Long aChangeTimestamp,
					BCigdDataFilterITO<?> aFilter) {
				return BCsProtocolWorkflowHelper.getProtocolDiscountFacade().modifyProtocolCarModelDiscount(
						aProtocolCarModelId,
						aTransactionId,
						aNewValue,
						aChangeTimestamp,
						aFilter);
			}
		});

		protocolWorkflowBuilder.addStep(new BCcProtocolCarModelItemModificationCommand<String, BCiStringCellValueOTO>() {
			@Override
			public BCiStringCellValueOTO getCell(BCiProtocolCarModelItemOTO aProtocolCarModelItemOTO) {
				return aProtocolCarModelItemOTO.getCarModelComment();
			}

			@Override
			public String provideNewValue(BCiStringCellValueOTO aCellValueOTO) {
				return "new car model comment";
			}

			@Override
			public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelItem(
					BCcDataId aProtocolCarModelId, BCcDataId aTransactionId, String aNewValue, Long aChangeTimestamp, BCigdDataFilterITO<?> aFilter) {
				return BCsProtocolWorkflowHelper.getProtocolDiscountFacade().modifyProtocolCarModelCarModelComment(
						aProtocolCarModelId,
						aTransactionId,
						aNewValue,
						aChangeTimestamp,
						aFilter);
			}
		});

		protocolWorkflowBuilder.addStep(new BCcProtocolCarModelItemModificationCommand<String, BCiStringCellValueOTO>() {
			@Override
			public BCiStringCellValueOTO getCell(BCiProtocolCarModelItemOTO aProtocolCarModelItemOTO) {
				return aProtocolCarModelItemOTO.getPremiumComment();
			}

			@Override
			public String provideNewValue(BCiStringCellValueOTO aCellValueOTO) {
				return "new premium comment";
			}

			@Override
			public BCiProtocolCarModelModificationResultOTO modifyProtocolCarModelItem(
					BCcDataId aProtocolCarModelId, BCcDataId aTransactionId, String aNewValue, Long aChangeTimestamp, BCigdDataFilterITO<?> aFilter) {
				return BCsProtocolWorkflowHelper.getProtocolDiscountFacade().modifyProtocolCarModelPremiumComment(
						aProtocolCarModelId,
						aTransactionId,
						aNewValue,
						aChangeTimestamp,
						aFilter);
			}
		});

		protocolWorkflowBuilder.addStep(new BCcProtocolCarModelTransactionCommitCommand());

		protocolWorkflowBuilder.addStep(new BCcProtocolModificationCommand() {
			@Override
			public BCcgdChangedProtocolBaseDataITO modifyProtocol(BCcgdChangedProtocolBaseDataITO aChangedProtocolBaseDataITO) {
				aChangedProtocolBaseDataITO.setProtocolState(BCnProtocolState.RELEASED);
				return aChangedProtocolBaseDataITO;
			}
		});

		protocolWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				protocolWorkflowBuilder.toWorkflowQueue(), null, null
		});

		protocolWorkflowBuilder.clear();

		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider")
	public void test(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

}
