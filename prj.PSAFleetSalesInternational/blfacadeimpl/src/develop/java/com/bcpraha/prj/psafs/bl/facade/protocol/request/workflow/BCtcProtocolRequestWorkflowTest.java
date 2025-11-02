package com.bcpraha.prj.psafs.bl.facade.protocol.request.workflow;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.security.access.AccessDeniedException;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.test.workflow.BCiWorkflowStep;
import com.bcpraha.common.test.workflow.BCsWorkflowProcessor;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestCarModelState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolResponsibleUserGroup;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolState;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiBigDecimalCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.discount.BCiProtocolCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalWorkflowTest;
import com.bcpraha.prj.psafs.bl.facade.common.BCcLoginWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCcTerminalWorkflowStepCommand;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.protocol.workflow.BCcProtocolCarModelCreationCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.workflow.BCcProtocolCarModelItemModificationCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.workflow.BCcProtocolCarModelTransactionCommitCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.workflow.BCcProtocolCreationConfigurableCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.workflow.BCcProtocolModificationCommand;
import com.bcpraha.prj.psafs.bl.facade.protocol.workflow.BCsProtocolWorkflowHelper;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCigdCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdChangedProtocolBaseDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCcgdProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.base.BCiProtocolBenefitOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.discount.BCiProtocolCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCiProtocolRequestCarModelDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCigdProtocolRequestCarModelITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.request.BCnProtocolRequestCarModelConflictSolutionType;

/**
 * <p>
 * Title: {@link BCtcProtocolRequestWorkflowTest}
 * </p>
 * <p>
 * Description: Tests workflow cases for protocol request
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 12/1/2020 4:56 PM
 */
public class BCtcProtocolRequestWorkflowTest extends BCcAbstractCommonTransactionalWorkflowTest {

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider1")
	public Iterator<Object[]> provideData1() {

		List<Object[]> data = new LinkedList<>();

		BCcProtocolRequestWorkflowBuilder protocolRequestWorkflowBuilder = new BCcProtocolRequestWorkflowBuilder();

		protocolRequestWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return BCsFacadeTestUtils.createProtocolId(106L);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelCreationCommand(), AccessDeniedException.class);

//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelModificationCommand() {
//			@Override
//			public void modifyCarModel(BCigdCarModelITO aCarModelITO) {
//				aCarModelITO.setCarModelName("new name");
//			}
//		}, AccessDeniedException.class);

		protocolRequestWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				protocolRequestWorkflowBuilder.toWorkflowQueue(), null, null
		});

		protocolRequestWorkflowBuilder.clear();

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
	 * @return data
	 */
	@DataProvider(name = "dataProvider2")
	public Iterator<Object[]> provideData2() {

		List<Object[]> data = new LinkedList<>();

		BCcProtocolRequestWorkflowBuilder protocolRequestWorkflowBuilder = new BCcProtocolRequestWorkflowBuilder();

		protocolRequestWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		Date newValidSince;
		Date newValidUntil;
		try {
			newValidSince = BCsDateTimeUtils.parseDateStringInDefaultFormat("2020-12-01");
			newValidUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolCreationConfigurableCommand(
				BCsFacadeTestUtils.createCustomerId(5L),
				BCsFacadeTestUtils.createMandantId(1L),
				BCsFacadeTestUtils.createKamDistrictId(402L),
				newValidSince,
				newValidUntil,
				BCsFacadeTestUtils.createProtocolTypeId(5002L),
				Collections.singletonList(BCsFacadeTestUtils.createPromoCodeId(1012L)),
				BCnProtocolState.IN_PROCESS,
				BCnProtocolResponsibleUserGroup.MANAGER));

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolCarModelCreationCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolCarModelItemModificationCommand<BigDecimal, BCiBigDecimalCellValueOTO>() {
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

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolCarModelTransactionCommitCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolModificationCommand() {

			@Override
			public BCcgdChangedProtocolBaseDataITO modifyProtocol(BCcgdChangedProtocolBaseDataITO aChangedProtocolBaseDataITO) {
				aChangedProtocolBaseDataITO.setProtocolState(BCnProtocolState.RELEASED);
				return aChangedProtocolBaseDataITO;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return null;
			}
		});
		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestProtocolDataModificationCommand() {

			@Override
			public Collection<BCiProtocolBenefitOTO> modifyBenefits(
					List<BCiProtocolBenefitOTO> aProtocolBenefitList,
					List<BCiProtocolBenefitOTO> aAvailableProtocolBenefitList) {
				List<BCiProtocolBenefitOTO> protocolBenefitList = Stream.of(
						aProtocolBenefitList.stream(),
						aAvailableProtocolBenefitList.stream()).flatMap(e -> e).distinct().collect(Collectors.toList());

				BCcgdProtocolBenefitOTO protocolBenefitOTO = new BCcgdProtocolBenefitOTO();
				protocolBenefitOTO.setBenefitId(null);
				protocolBenefitOTO.setBenefitName("Protocol request benefit test");
				protocolBenefitOTO.setDescription("test");

				protocolBenefitList.add(protocolBenefitOTO);

				return protocolBenefitList;
			}

			@Override
			public Date modifyValidUntil(Date aValidUntil) {
				Date newValidUntil = BCsDateTimeUtils.add(aValidUntil, BCsDateTimeUtils.MILLISECONDS_PER_DAY * 10);
				return newValidUntil;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelCreationCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelResettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelCreationCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelModificationCommand() {
			@Override
			public void modifyCarModel(BCigdCarModelITO aCarModelITO) {
				aCarModelITO.setCarModelName("new name");
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDataModificationCommand() {
			@Override
			void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setRequestedCarCount(10);
				aProtocolRequestCarModelITO.setRequestedDiscount(new BigDecimal(15));
				aProtocolRequestCarModelITO.setRequestedDiscountType(BCnDiscountType.DISCOUNT_WITH_OPTIONS);
				aProtocolRequestCarModelITO.setRequestedDealerRestMargin(new BigDecimal(14));
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestStateModificationCommand() {

			@Override
			BCnProtocolRequestState getState() {
				return BCnProtocolRequestState.WAITING;
			}

			@Override
			BCcDataId getResponsibleUserId() {
				return BCsFacadeTestUtils.createUserId(1L);
			}

			@Override
			String getComment() {
				return "new comment";
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				protocolRequestWorkflowBuilder.toWorkflowQueue(), null, null
		});

		protocolRequestWorkflowBuilder.clear();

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
	 * @return data
	 */
	@DataProvider(name = "dataProvider3")
	public Iterator<Object[]> provideData3() {

		List<Object[]> data = new LinkedList<>();

		BCcProtocolRequestWorkflowBuilder protocolRequestWorkflowBuilder = new BCcProtocolRequestWorkflowBuilder();

		protocolRequestWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		//Date newValidSince;
		Date firstRequestValidUntil;
		String carModelCode = "2021-M-DE-P00001";
		final BCcDataId protocolId = BCsFacadeTestUtils.createProtocolId(405L);
		try {
			firstRequestValidUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}
		Date secondRequestValidSince = BCsDateTimeUtils.add(firstRequestValidUntil, -10 * BCsDateTimeUtils.MILLISECONDS_PER_DAY);
		Date thirdRequestValidSince = BCsDateTimeUtils.add(firstRequestValidUntil, -40 * BCsDateTimeUtils.MILLISECONDS_PER_DAY);
		Date fourthRequestValidSince = BCsDateTimeUtils.add(firstRequestValidUntil, -20 * BCsDateTimeUtils.MILLISECONDS_PER_DAY);
		Date fifthRequestValidSince = BCsDateTimeUtils.add(firstRequestValidUntil, -50 * BCsDateTimeUtils.MILLISECONDS_PER_DAY);

		/* First request */

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return protocolId;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelItemGetCommand() {

			@Override
			String getCarModelCode() {
				return carModelCode;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setValidUntil(firstRequestValidUntil);
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}

		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDataModificationCommand() {
			@Override
			void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setRequestedCarCount(10);
				aProtocolRequestCarModelITO.setRequestedDiscount(new BigDecimal(15));
				aProtocolRequestCarModelITO.setState(BCnProtocolRequestCarModelState.ACCEPTED);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestStateModificationCommand() {

			@Override
			BCnProtocolRequestState getState() {
				return BCnProtocolRequestState.APPROVED;
			}

			@Override
			BCcDataId getResponsibleUserId() {
				return BCsFacadeTestUtils.createUserId(1L);
			}

			@Override
			String getComment() {
				return "new comment1";
			}
		});

		/* Second request */

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return protocolId;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestValidSinceModificationCommand() {
			@Override
			Date getValidSince() {
				return secondRequestValidSince;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelItemGetCommand() {

			@Override
			String getCarModelCode() {
				return carModelCode;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setRequestedDiscount(BigDecimal.valueOf(25L));
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}

		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDataModificationCommand() {
			@Override
			void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setState(BCnProtocolRequestCarModelState.ACCEPTED);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestStateModificationCommand() {

			@Override
			BCnProtocolRequestState getState() {
				return BCnProtocolRequestState.APPROVED;
			}

			@Override
			BCcDataId getResponsibleUserId() {
				return BCsFacadeTestUtils.createUserId(1L);
			}

		});

		/* Third request */

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return protocolId;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestValidSinceModificationCommand() {
			@Override
			Date getValidSince() {
				return thirdRequestValidSince;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelItemGetCommand() {

			@Override
			String getCarModelCode() {
				return carModelCode;
			}
		});
		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setRequestedDiscount(BigDecimal.valueOf(18L));
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setRequestedDiscountType(BCnDiscountType.DISCOUNT_WITH_OPTIONS);
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setConflictSolutionType(BCnProtocolRequestCarModelConflictSolutionType.FIT_IN);
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDataModificationCommand() {
			@Override
			void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setState(BCnProtocolRequestCarModelState.ACCEPTED);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {

			@Override
			public void assertRecalculatedDetailOTO(BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO) {
				Assert.assertEquals(aProtocolRequestCarModelDetailOTO.getState(), BCnProtocolRequestCarModelState.ACCEPTED);
				Assert.assertEquals(aProtocolRequestCarModelDetailOTO.getRequestedDiscountType(), BCnDiscountType.DISCOUNT_WITH_OPTIONS);
				Assert.assertEquals(
						aProtocolRequestCarModelDetailOTO.getSystemInfo().getConflictSolutionType(),
						BCnProtocolRequestCarModelConflictSolutionType.FIT_IN);
				super.assertRecalculatedDetailOTO(aProtocolRequestCarModelDetailOTO);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDataModificationCommand() {
			@Override
			void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setState(BCnProtocolRequestCarModelState.ACCEPTED);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestStateModificationCommand() {

			@Override
			BCnProtocolRequestState getState() {
				return BCnProtocolRequestState.APPROVED;
			}

			@Override
			BCcDataId getResponsibleUserId() {
				return BCsFacadeTestUtils.createUserId(1L);
			}

		});

		/* Fourth request */

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return protocolId;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestValidSinceModificationCommand() {
			@Override
			Date getValidSince() {
				return thirdRequestValidSince;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelItemGetCommand() {

			@Override
			String getCarModelCode() {
				return carModelCode;
			}
		});
		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setValidUntil(BCsDateTimeUtils.add(
						fourthRequestValidSince,
						20 * BCsDateTimeUtils.MILLISECONDS_PER_DAY));
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDataModificationCommand() {
			@Override
			void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setState(BCnProtocolRequestCarModelState.ACCEPTED);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestStateModificationCommand() {

			@Override
			BCnProtocolRequestState getState() {
				return BCnProtocolRequestState.APPROVED;
			}

			@Override
			BCcDataId getResponsibleUserId() {
				return BCsFacadeTestUtils.createUserId(1L);
			}
		});

		/* Fifth request */

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return protocolId;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestValidSinceModificationCommand() {
			@Override
			Date getValidSince() {
				return fifthRequestValidSince;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelItemGetCommand() {

			@Override
			String getCarModelCode() {
				return carModelCode;
			}
		});
		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setRequestedDiscount(BigDecimal.valueOf(32L));
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setConflictSolutionType(BCnProtocolRequestCarModelConflictSolutionType.MERGE);
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDataModificationCommand() {
			@Override
			void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setState(BCnProtocolRequestCarModelState.ACCEPTED);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestStateModificationCommand() {

			@Override
			BCnProtocolRequestState getState() {
				return BCnProtocolRequestState.APPROVED;
			}

			@Override
			BCcDataId getResponsibleUserId() {
				return BCsFacadeTestUtils.createUserId(1L);
			}

			@Override
			String getComment() {
				return "new comment5";
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				protocolRequestWorkflowBuilder.toWorkflowQueue(), null, null
		});

		protocolRequestWorkflowBuilder.clear();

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
	 * @return data
	 */
	@DataProvider(name = "dataProvider4")
	public Iterator<Object[]> provideData4() {

		List<Object[]> data = new LinkedList<>();

		BCcProtocolRequestWorkflowBuilder protocolRequestWorkflowBuilder = new BCcProtocolRequestWorkflowBuilder();

		protocolRequestWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		//Date newValidSince;
		Date firstRequestValidUntil;
		String carModelCode = "2021-M-DE-P00001";
		final BCcDataId protocolId = BCsFacadeTestUtils.createProtocolId(405L);
		try {
			firstRequestValidUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-07-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}
		//	Date secondRequestValidSince = BCsDateTimeUtils.add(firstRequestValidUntil, -10 * BCsDateTimeUtils.MILLISECONDS_PER_DAY);

		/* First request */

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return protocolId;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestValidSinceModificationCommand() {
			@Override
			Date getValidSince() {
				return firstRequestValidUntil;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelItemGetCommand() {

			@Override
			String getCarModelCode() {
				return carModelCode;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setRequestedDiscount(BigDecimal.valueOf(25L));
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}

		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setValidSince(BCsDateTimeUtils.add(
						firstRequestValidUntil,
						-3 * BCsDateTimeUtils.MILLISECONDS_PER_DAY));
				aProtocolRequestCarModelITO.setValidSinceManual(true);
				aProtocolRequestCarModelITO.setRequestedDiscount(BigDecimal.valueOf(24L));
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}

		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDataModificationCommand() {
			@Override
			void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setState(BCnProtocolRequestCarModelState.ACCEPTED);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestStateModificationCommand() {

			@Override
			BCnProtocolRequestState getState() {
				return BCnProtocolRequestState.APPROVED;
			}

			@Override
			BCcDataId getResponsibleUserId() {
				return BCsFacadeTestUtils.createUserId(1L);
			}

			@Override
			String getComment() {
				return "new comment6";
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				protocolRequestWorkflowBuilder.toWorkflowQueue(), null, null
		});

		protocolRequestWorkflowBuilder.clear();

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

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider5")
	public Iterator<Object[]> provideData5() {

		List<Object[]> data = new LinkedList<>();

		BCcProtocolRequestWorkflowBuilder protocolRequestWorkflowBuilder = new BCcProtocolRequestWorkflowBuilder();

		protocolRequestWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return BCsFacadeTestUtils.createProtocolId(106L); //103L, 403L
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelItemGetCommand() {
			@Override
			String getCarModelCode() {
				return "2021-M-DE-P00001"; // 103L - 2021-M-DE-P00001/2021-M-DE-P00002, 403L - 2021-M-DE-P00001
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelOptionAssignmentDetailGettingCommand() {
			@Override
			BCcDataId getCarModelOptionId() {
				return BCsFacadeTestUtils.createCarModelOptionId(115012L);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelOptionSelectionModificationCommand() {
			@Override
			boolean getIsSelected() {
				return true;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelOptionDiscountAmountModificationCommand() {
			@Override
			BigDecimal getDiscountAmount() {
				return new BigDecimal(30);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelOptionRollbackCommand() {
			@Override
			Integer getExpectedProtocolRequestCarModelOptionCount() {
				return 0;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelOptionAssignmentDetailGettingCommand() {
			@Override
			BCcDataId getCarModelOptionId() {
				return BCsFacadeTestUtils.createCarModelOptionId(115011L); // 2021-M-DE-P00001 - 115011L/115012L/115013L/115014L/115015L, 2021-M-DE-P00002 - 115021L/115022L/115023L/115024L/115025L
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelOptionDiscountModificationCommand() {
			@Override
			BigDecimal getDiscount() {
				return new BigDecimal(10);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelOptionCommitCommand() {
			@Override
			Integer getExpectedProtocolRequestCarModelOptionCount() {
				return 1;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDataModificationCommand() {
			@Override
			void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setState(BCnProtocolRequestCarModelState.ACCEPTED);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestStateModificationCommand() {

			@Override
			BCnProtocolRequestState getState() {
				return BCnProtocolRequestState.APPROVED;
			}

			@Override
			BCcDataId getResponsibleUserId() {
				return BCsFacadeTestUtils.createUserId(1L);
			}

			@Override
			String getComment() {
				return "new comment1";
			}
		});

// NO VERSION FOR CAR MODEL IN DATABASE

//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionAssignmentDetailGettingCommand() {
//			@Override
//			BCcDataId getCarModelVersionId() {
//				return BCsFacadeTestUtils.createCarModelVersionId(0L);
//			}
//		});
//
//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionSelectionModificationCommand() {
//			@Override
//			boolean isSelected() {
//				return true;
//			}
//		});
//
//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionCarCountModificationCommand() {
//			@Override
//			Integer getCarCount() {
//				return 10;
//			}
//		});
//
//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionCommitCommand() {
//			@Override
//			Integer getExpectedProtocolRequestCarModelVersionCount() {
//				return 1;
//			}
//		});
//
//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionAssignmentDetailGettingCommand() {
//			@Override
//			BCcDataId getCarModelVersionId() {
//				return BCsFacadeTestUtils.createCarModelVersionId(0L);
//			}
//		});
//
//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionSelectionModificationCommand() {
//			@Override
//			boolean isSelected() {
//				return false;
//			}
//		});
//
//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionCommitCommand() {
//			@Override
//			Integer getExpectedProtocolRequestCarModelVersionCount() {
//				return 0;
//			}
//		});
//
//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionAssignmentDetailGettingCommand() {
//			@Override
//			BCcDataId getCarModelVersionId() {
//				return BCsFacadeTestUtils.createCarModelVersionId(0L);
//			}
//		});
//
//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionSelectionModificationCommand() {
//			@Override
//			boolean isSelected() {
//				return true;
//			}
//		});
//
//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionCarCountModificationCommand() {
//			@Override
//			Integer getCarCount() {
//				return 10;
//			}
//		});
//
//		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelVersionRollbackCommand() {
//			@Override
//			Integer getExpectedProtocolRequestCarModelVersionCount() {
//				return 0;
//			}
//		});

		protocolRequestWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				protocolRequestWorkflowBuilder.toWorkflowQueue(), null, null
		});

		protocolRequestWorkflowBuilder.clear();

		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider5")
	public void test5(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider6")
	public Iterator<Object[]> provideData6() {

		List<Object[]> data = new LinkedList<>();

		BCcProtocolRequestWorkflowBuilder protocolRequestWorkflowBuilder = new BCcProtocolRequestWorkflowBuilder();

		protocolRequestWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		Date newProtocolValidSince;
		Date newProtocolValidUntil;
		Date newProtocolRequestValidUntil;
		try {
			newProtocolValidSince = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-01-01");
			newProtocolValidUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-28");
			newProtocolRequestValidUntil = BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31");
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		protocolRequestWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return BCsFacadeTestUtils.createProtocolId(106L);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelItemGetCommand() {
			@Override
			String getCarModelCode() {
				return "2021-M-DE-P00001"; // 103L - 2021-M-DE-P00001/2021-M-DE-P00002, 403L - 2021-M-DE-P00001
			}
		});


		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDetailGettingChainCommand() {
			@Override
			public void modifyProtocolRequestCarModelITO(
					BCiProtocolRequestCarModelDetailOTO aProtocolRequestCarModelDetailOTO,
					BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setRequestedDiscount(BigDecimal.valueOf(32L));
				aProtocolRequestCarModelITO.setValidUntil(newProtocolRequestValidUntil);
				super.modifyProtocolRequestCarModelITO(aProtocolRequestCarModelDetailOTO, aProtocolRequestCarModelITO);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelDataModificationCommand() {
			@Override
			void modify(BCigdProtocolRequestCarModelITO aProtocolRequestCarModelITO) {
				aProtocolRequestCarModelITO.setState(BCnProtocolRequestCarModelState.REJECTED);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelItemGetCommand() {
			@Override
			String getCarModelCode() {
				return "2021-M-DE-P00001"; // 103L - 2021-M-DE-P00001/2021-M-DE-P00002, 403L - 2021-M-DE-P00001
			}
		});
		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelStateSwitchingCommand() {
			@Override
			public BCnProtocolRequestCarModelState getExpectedState() {
				return BCnProtocolRequestCarModelState.PENDING;
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestModelBulkApprovalCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestProtocolDataModificationCommand() {

			@Override
			public Date modifyValidSince(Date aValidSince) {
				return newProtocolValidSince;
			}

			@Override
			public Date modifyValidUntil(Date aValidUntil) {
				return newProtocolValidUntil;
			}

			@Override
			public Collection<BCcDataId> modifyPromoCodes(
					List<BCcDataId> aPromoCodeIdList, List<BCcDataId> aAvailablePromoCodeIdList) {
				return Stream.of(aPromoCodeIdList.stream(), aAvailablePromoCodeIdList.stream()).flatMap(e -> e).collect(Collectors.toList());
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestStateModificationCommand() {

			@Override
			BCnProtocolRequestState getState() {
				return BCnProtocolRequestState.APPROVED;
			}

			@Override
			BCcDataId getResponsibleUserId() {
				return BCsFacadeTestUtils.createUserId(1L);
			}

			@Override
			String getComment() {
				return "new comment";
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				protocolRequestWorkflowBuilder.toWorkflowQueue(), null, null
		});

		protocolRequestWorkflowBuilder.clear();

		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider6")
	public void test6(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}

	/**
	 * @return data
	 */
	@DataProvider(name = "dataProvider7")
	public Iterator<Object[]> provideData7() {

		List<Object[]> data = new LinkedList<>();

		BCcProtocolRequestWorkflowBuilder protocolRequestWorkflowBuilder = new BCcProtocolRequestWorkflowBuilder();

		protocolRequestWorkflowBuilder.addLoginStep(new BCcLoginWorkflowStepCommand(BCsTestUserHelper.SUPERVISOR_GERMANY));

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolCancellationRequestCreationCommand() {
			@Override
			BCcDataId getProtocolId() {
				return BCsFacadeTestUtils.createProtocolId(105L);
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestCarModelCreationCommand(), AccessDeniedException.class);

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestDetailGettingCommand());

		protocolRequestWorkflowBuilder.addStep(new BCcProtocolRequestStateModificationCommand() {

			@Override
			BCnProtocolRequestState getState() {
				return BCnProtocolRequestState.APPROVED;
			}

			@Override
			BCcDataId getResponsibleUserId() {
				return BCsFacadeTestUtils.createUserId(1L);
			}

			@Override
			String getComment() {
				return "new comment";
			}
		});

		protocolRequestWorkflowBuilder.addStep(new BCcTerminalWorkflowStepCommand());

		data.add(new Object[] {
				protocolRequestWorkflowBuilder.toWorkflowQueue(), null, null
		});

		protocolRequestWorkflowBuilder.clear();

		return data.iterator();
	}

	/**
	 * @param aWorkflowQueue ...
	 * @param aInitParam ...
	 * @param aExpectedResult ...
	 * @throws Exception e
	 */
	@Test(dataProvider = "dataProvider7")
	public void test7(Queue<BCiWorkflowStep> aWorkflowQueue, Object aInitParam, Object aExpectedResult) throws Exception {

		Object result = BCsWorkflowProcessor.processWorkflow(aWorkflowQueue, aInitParam);
		Assert.assertEquals(aExpectedResult, result);
	}
}
