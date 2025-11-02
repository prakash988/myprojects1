package com.bcpraha.prj.sdbp.bl.facade.planning.monetary;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.sdbp.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdbp.bl.common.planning.monetary.BCnPromoteActionCarBrand;
import com.bcpraha.prj.sdbp.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.sdbp.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.sdbp.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics.BCcPromoteActionStatisticsExpectedExceptions;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics.BCcPromoteActionStatisticsFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics.BCcPromoteActionStatisticsTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics.BCiPromoteActionStatisticsFacadeTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.planning.monetary.action.statistics.BCiPromoteActionStatisticsTestParameter;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsDataOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsItemOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCiPromoteActionStatisticsOverviewOTO;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.statistics.BCnPromoteActionStatisticsGroupingType;

/**
 * <p>
 * Title: {@link BCtcPromoteActionStatisticsFacadeTest}
 * </p>
 * <p>
 * Description: Promote action statistics facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 3/10/2020 9:44 AM
 */
public class BCtcPromoteActionStatisticsFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiPromoteActionStatisticsFacade promoteActionStatisticsFacade;

	private final BCiPromoteActionStatisticsFacadeTestParameter promoteActionStatisticsFacadeTestParameter;

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		//[0]
		parameterBag.add(new BCcPromoteActionStatisticsFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcPromoteActionStatisticsTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCnPromoteActionStatisticsGroupingType.MODEL,
						BCnPromoteActionStatisticsGroupingType.CUSTOMER_CATEGORY,
						BCnPromoteActionCarBrand.SEAT,
						List.of(1, 2, 2),
						new BCcPromoteActionStatisticsExpectedExceptions(null))));

		//[1]
		parameterBag.add(new BCcPromoteActionStatisticsFacadeTestParameter(
				BCsTestUserHelper.PROMOTION_MANAGER_SCHWARTZ,
				new BCcPromoteActionStatisticsTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCnPromoteActionStatisticsGroupingType.MODEL,
						null,
						BCnPromoteActionCarBrand.SEAT,
						List.of(1, 2),
						new BCcPromoteActionStatisticsExpectedExceptions(null))));

		//[2]
		parameterBag.add(new BCcPromoteActionStatisticsFacadeTestParameter(
				BCsTestUserHelper.PROMOTION_NOVAK,
				new BCcPromoteActionStatisticsTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCnPromoteActionStatisticsGroupingType.CUSTOMER_CATEGORY,
						BCnPromoteActionStatisticsGroupingType.MODEL,
						BCnPromoteActionCarBrand.SEAT,
						List.of(1, 1, 2),
						new BCcPromoteActionStatisticsExpectedExceptions(null))));

		//[3]
		parameterBag.add(new BCcPromoteActionStatisticsFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcPromoteActionStatisticsTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCnPromoteActionStatisticsGroupingType.CUSTOMER_CATEGORY,
						null,
						BCnPromoteActionCarBrand.SEAT,
						List.of(1, 1),
						new BCcPromoteActionStatisticsExpectedExceptions(null))));

		//[4]
		parameterBag.add(new BCcPromoteActionStatisticsFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcPromoteActionStatisticsTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						BCnPromoteActionStatisticsGroupingType.CUSTOMER_CATEGORY,
						null,
						BCnPromoteActionCarBrand.SEAT,
						List.of(1, 1),
						new BCcPromoteActionStatisticsExpectedExceptions(null))));
		//[5]
		parameterBag.add(new BCcPromoteActionStatisticsFacadeTestParameter(
				BCsTestUserHelper.ADMINISTRATOR_BROWN,
				new BCcPromoteActionStatisticsTestParameter(
						BCsFacadeTestUtils.createPromoteActionVersionId(11L),
						null,
						null,
						null,
						List.of(1, 1),
						new BCcPromoteActionStatisticsExpectedExceptions(null))));

		return parameterBag.getData();
	}

	/**
	 * Constructs {@link BCtcPromoteActionStatisticsFacadeTest}
	 *
	 * @param aPromoteActionStatisticsFacadeTestParameter the test parameter
	 */
	@Factory(dataProvider = "dataProvider")
	public BCtcPromoteActionStatisticsFacadeTest(BCiPromoteActionStatisticsFacadeTestParameter aPromoteActionStatisticsFacadeTestParameter) {
		super();
		promoteActionStatisticsFacadeTestParameter = aPromoteActionStatisticsFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return promoteActionStatisticsFacadeTestParameter;
	}

	/* Promote action statistics */

	/**
	 * Tests {@link BCiPromoteActionStatisticsFacade#getPromoteActionStatisticsOverview()}
	 */
	@Test
	public void testGetPromoteActionStatisticsOverview() {

		BCiPromoteActionStatisticsTestParameter promoteActionStatisticsTestParameter = promoteActionStatisticsFacadeTestParameter.getPromoteActionStatisticsTestParameter();

		BCiMethodCallResult<BCiPromoteActionStatisticsOverviewOTO> result = BCsAssert.assertMethodCall(
				() -> promoteActionStatisticsFacade.getPromoteActionStatisticsOverview(),
				promoteActionStatisticsTestParameter.getExpectedExceptions().getExpectedPromoteActionStatisticsOverviewViewingException());
		if (result.isTestSkipped()) {
			return;
		}

		BCiPromoteActionStatisticsOverviewOTO promoteActionStatisticsOverviewOTO = result.getResult();
		Assert.assertNotNull(promoteActionStatisticsOverviewOTO);
	}

	/**
	 * Tests {@link BCiPromoteActionStatisticsFacade#getPromoteActionStatisticsData(BCcDataId, BCnPromoteActionCarBrand, BCnPromoteActionStatisticsGroupingType, BCnPromoteActionStatisticsGroupingType, Boolean)}
	 */
	@Test
	public void testGetPromoteActionStatisticsData() {

		BCiPromoteActionStatisticsTestParameter promoteActionStatisticsTestParameter = promoteActionStatisticsFacadeTestParameter.getPromoteActionStatisticsTestParameter();

		BCcDataId promoteActionVersionId = promoteActionStatisticsTestParameter.getPromoteActionVersionId();
		if (promoteActionVersionId == null) {
			return;
		}

		BCiMethodCallResult<BCiPromoteActionStatisticsDataOTO> result = BCsAssert.assertMethodCall(
				() -> promoteActionStatisticsFacade.getPromoteActionStatisticsData(
						promoteActionStatisticsTestParameter.getPromoteActionVersionId(),
						promoteActionStatisticsTestParameter.getPromoteActionCarBrand(),
						promoteActionStatisticsTestParameter.getPrimaryGroupingType(),
						promoteActionStatisticsTestParameter.getSecondaryGroupingType(),
						true),
				promoteActionStatisticsTestParameter.getExpectedExceptions().getExpectedPromoteActionStatisticsReportGenerationException()
		);

		BCiPromoteActionStatisticsDataOTO promoteActionStatisticsDataOTO = result.getResult();
		Assert.assertNotNull(promoteActionStatisticsDataOTO);
		Assert.assertNotNull(promoteActionStatisticsDataOTO.getItemList());

		List<Integer> treeInfo = resolveTreeLevelInfo(promoteActionStatisticsDataOTO.getItemList().get(0));

		// depth of the tree.
		Assert.assertEquals(
				treeInfo.size(),
				promoteActionStatisticsTestParameter.getExpectedNumberOfNodesOfLEachLevelList().size());
		// nodes per level.
		for (int i = 0; i < treeInfo.size(); ++i) {
			Assert.assertEquals(
					treeInfo.get(i),
					promoteActionStatisticsTestParameter.getExpectedNumberOfNodesOfLEachLevelList().get(i));
		}

	}

	/**
	 * Tests {@link BCiPromoteActionStatisticsFacade#getPromoteActionStatisticsReport(BCcDataId, BCnPromoteActionCarBrand, BCnPromoteActionStatisticsGroupingType, BCnPromoteActionStatisticsGroupingType, Boolean, Boolean)}
	 */
	@Test
	public void testGetPromoteActionStatisticsReport() {

		BCiPromoteActionStatisticsTestParameter promoteActionStatisticsTestParameter = promoteActionStatisticsFacadeTestParameter.getPromoteActionStatisticsTestParameter();

		BCcDataId promoteActionVersionId = promoteActionStatisticsTestParameter.getPromoteActionVersionId();
		BCnPromoteActionStatisticsGroupingType aPrimaryGroupingType = promoteActionStatisticsTestParameter.getPrimaryGroupingType();
		if (promoteActionVersionId == null || aPrimaryGroupingType == null) {
			return;
		}

		BCiMethodCallResult<BCcDataId> result = BCsAssert.assertMethodCall(
				() -> promoteActionStatisticsFacade.getPromoteActionStatisticsReport(
						promoteActionStatisticsTestParameter.getPromoteActionVersionId(),
						promoteActionStatisticsTestParameter.getPromoteActionCarBrand(),
						promoteActionStatisticsTestParameter.getPrimaryGroupingType(),
						promoteActionStatisticsTestParameter.getSecondaryGroupingType(),
						true,
						true),
				promoteActionStatisticsTestParameter.getExpectedExceptions().getExpectedPromoteActionStatisticsReportGenerationException()
		);

		if (result.isTestSkipped()) {
			return;
		}

		BCcDataId documentId = result.getResult();
		Assert.assertNotNull(documentId);
	}

	private List<Integer> resolveTreeLevelInfo(BCiPromoteActionStatisticsItemOTO aPromoteActionStatisticsItemOTO) {

		List<Integer> treeLevelInfo = new ArrayList<>();

		Queue<BCiPromoteActionStatisticsItemOTO> queue = new LinkedList<>();
		queue.offer(aPromoteActionStatisticsItemOTO);

		while (!queue.isEmpty()) {
			int size = queue.size();
			Integer nodesLevel = 0;
			for (int i = 0; i < size; i++) {
				BCiPromoteActionStatisticsItemOTO node = queue.poll();
				if (node != null) {
					nodesLevel++;
					for (BCiPromoteActionStatisticsItemOTO child : node.getChildren()) {
						queue.offer(child);
					}
				}
			}
			treeLevelInfo.add(nodesLevel);
		}
		return treeLevelInfo;
	}

}
