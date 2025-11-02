package com.bcpraha.prj.psafs.bl.facade.protocol;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyAutomaticCreationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyInfoOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.profitability.BCiProfitabilityStudyManualCreationResultOTO;

/**
 * <p>
 * Title: {@link BCtcProfitabilityStudyFacadeTest}
 * </p>
 * <p>
 * Description: profitability study facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 7/1/2021 10:36 AM
 */
public class BCtcProfitabilityStudyFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProfitabilityStudyFacade profitabilityStudyFacade;

	@Autowired
	private BCiProtocolRequestFacade protocolRequestFacade;

	private final BCiProfitabilityStudyFacadeTestParameter profitabilityStudyFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProfitabilityStudyFacadeTest}
	 *
	 * @param aProfitabilityStudyFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProfitabilityStudyFacadeTestParameterProvider.class)
	public BCtcProfitabilityStudyFacadeTest(BCiProfitabilityStudyFacadeTestParameter aProfitabilityStudyFacadeTestParameter) {
		super();
		profitabilityStudyFacadeTestParameter = aProfitabilityStudyFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return profitabilityStudyFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProfitabilityStudyFacade#createProfitabilityStudy(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testCreateProfitabilityStudy() {

		BCiProfitabilityStudyTestParameter profitabilityStudyTestParameter = profitabilityStudyFacadeTestParameter.getProfitabilityStudyTestParameter();

		BCsAssert.assertMethodCall(
				() -> profitabilityStudyFacade.createProfitabilityStudy(
						profitabilityStudyTestParameter.getProtocolId(),
						profitabilityStudyTestParameter.getProtocolRequestId()),
				profitabilityStudyTestParameter.getExpectedExceptions().getExpectedCreationException());
	}

	/**
	 * Tests {@link BCiProfitabilityStudyFacade#createManualProfitabilityStudy(BCcDataId, BCcDataId, boolean)}
	 */
	@Test
	public void testCreateManualProfitabilityStudy() {

		BCiProfitabilityStudyTestParameter profitabilityStudyTestParameter = profitabilityStudyFacadeTestParameter.getProfitabilityStudyTestParameter();

		BCiMethodCallResult<BCiProfitabilityStudyManualCreationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> profitabilityStudyFacade.createManualProfitabilityStudy(
						profitabilityStudyTestParameter.getProtocolId(),
						profitabilityStudyTestParameter.getProtocolRequestId(),
						true),
				profitabilityStudyTestParameter.getExpectedExceptions().getExpectedProfitabilityStudyManualCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiProfitabilityStudyManualCreationResultOTO profitabilityStudyManualCreationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(profitabilityStudyManualCreationResultOTO);
		Assert.assertTrue(profitabilityStudyManualCreationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiProfitabilityStudyFacade#createAutomaticProfitabilityStudy(BCcDataId, BCcDataId, boolean)}
	 */
	@Test
	public void testCreateAutomaticProfitabilityStudy() {

		BCiProfitabilityStudyTestParameter profitabilityStudyTestParameter = profitabilityStudyFacadeTestParameter.getProfitabilityStudyTestParameter();

		BCiMethodCallResult<BCiProfitabilityStudyAutomaticCreationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> profitabilityStudyFacade.createAutomaticProfitabilityStudy(
						profitabilityStudyTestParameter.getProtocolId(),
						profitabilityStudyTestParameter.getProtocolRequestId(),
						true),
				profitabilityStudyTestParameter.getExpectedExceptions().getExpectedProfitabilityStudyAutomaticCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiProfitabilityStudyAutomaticCreationResultOTO profitabilityStudyAutomaticCreationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(profitabilityStudyAutomaticCreationResultOTO);
		Assert.assertTrue(profitabilityStudyAutomaticCreationResultOTO.isSuccess());
	}

	/**
	 * Tests {@link BCiProfitabilityStudyFacade#scheduleProfitabilityStudyDataUpdate(BCcDataId, Long)}
	 */
	@Test
	public void testScheduleProfitabilityStudyDataUpdate() {

		BCiProfitabilityStudyTestParameter profitabilityStudyTestParameter = profitabilityStudyFacadeTestParameter.getProfitabilityStudyTestParameter();

		BCcDataId protocolRequestId = profitabilityStudyTestParameter.getProtocolRequestId();

		if (protocolRequestId == null) {
			return;
		}

		BCiProfitabilityStudyDataOTO profitabilityStudyDataOTO = protocolRequestFacade.getProfitabilityStudyData(protocolRequestId);
		BCiProfitabilityStudyInfoOTO currentProfitabilityStudy = profitabilityStudyDataOTO.getCurrentProfitabilityStudy();
		if (currentProfitabilityStudy == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> profitabilityStudyFacade.scheduleProfitabilityStudyDataUpdate(
						currentProfitabilityStudy.getProfitabilityStudyId(),
						currentProfitabilityStudy.getChangeTimestamp()),
				profitabilityStudyTestParameter.getExpectedExceptions().getExpectedProfitabilityStudyDataUpdateSchedulingException());
	}

	/**
	 * Tests {@link BCiProfitabilityStudyFacade#getProfitabilityStudyMessageList(BCcDataId)}
	 */
	@Test
	public void testGetProfitabilityStudyMessageList() {

		BCiProfitabilityStudyTestParameter profitabilityStudyTestParameter = profitabilityStudyFacadeTestParameter.getProfitabilityStudyTestParameter();

		BCcDataId protocolRequestId = profitabilityStudyTestParameter.getProtocolRequestId();

		if (protocolRequestId == null) {
			return;
		}

		BCiProfitabilityStudyDataOTO profitabilityStudyDataOTO = protocolRequestFacade.getProfitabilityStudyData(protocolRequestId);
		BCiProfitabilityStudyInfoOTO currentProfitabilityStudy = profitabilityStudyDataOTO.getCurrentProfitabilityStudy();
		if (currentProfitabilityStudy == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> profitabilityStudyFacade.getProfitabilityStudyMessageList(currentProfitabilityStudy.getProfitabilityStudyId()),
				profitabilityStudyTestParameter.getExpectedExceptions().getExpectedProfitabilityStudyMessageListViewingException());
	}
}
