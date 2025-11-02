package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.common.grid.BCcgdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCcgdGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCiGridConfigurationOTO;
import com.bcpraha.common.common.grid.BCiGridFieldDefinitionOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolSolicitationAnalysisCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisFieldType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSolicitationAnalysisTreeItemType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCommonItemOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO;
import com.bcpraha.prj.psafs.bl.common.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeItemOTO;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis.BCiScoringGroupChangeRequestTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.solicitation.analysis.BCsProtocolSolicitationAnalysisFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdProtocolSolicitationAnalysisFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdScoringGroupChangeRequestExecutionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCcgdScoringGroupChangeRequestITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiProtocolSolicitationAnalysisTreeDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestCarModelModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestExecutionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCiScoringGroupChangeRequestITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.solicitation.analysis.BCigdScoringGroupChangeRequestExecutionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcProtocolSolicitationAnalysisFacadeTest}
 * </p>
 * <p>
 * Description: Protocol solicitation analysis facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 14.11.2023 11:12
 */
public class BCtcProtocolSolicitationAnalysisFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProtocolSolicitationAnalysisFacade protocolSolicitationAnalysisFacade;

	private final BCiProtocolSolicitationAnalysisFacadeTestParameter protocolSolicitationAnalysisFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProtocolSolicitationAnalysisFacadeTest}
	 *
	 * @param aProtocolSolicitationAnalysisFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolSolicitationAnalysisFacadeTestParameterProvider.class)
	public BCtcProtocolSolicitationAnalysisFacadeTest(BCiProtocolSolicitationAnalysisFacadeTestParameter aProtocolSolicitationAnalysisFacadeTestParameter) {
		super();
		protocolSolicitationAnalysisFacadeTestParameter = aProtocolSolicitationAnalysisFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return protocolSolicitationAnalysisFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#getProtocolSolicitationAnalysisFilter(BCiProtocolSolicitationAnalysisFilterITO)}
	 */
	@Test
	public void testDefaultGetProtocolSolicitationAnalysisFilter() {

		BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getProtocolSolicitationAnalysisTestParameter();
		BCsAssert.assertMethodCall(
				() -> protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisFilter(null),
				protocolSolicitationAnalysisTestParameter.getExpectedExceptions().getExpectedViewDetailException());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#getProtocolSolicitationAnalysisFilter(BCiProtocolSolicitationAnalysisFilterITO)}
	 */
	@Test
	public void testGetProtocolSolicitationAnalysisFilter() {

		BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getProtocolSolicitationAnalysisTestParameter();

		BCcgdProtocolSolicitationAnalysisFilterITO protocolSolicitationAnalysisFilterITO = new BCcgdProtocolSolicitationAnalysisFilterITO();
		protocolSolicitationAnalysisFilterITO.setMarketId(protocolSolicitationAnalysisTestParameter.getMarketId());
		protocolSolicitationAnalysisFilterITO.setMandantId(protocolSolicitationAnalysisTestParameter.getMandantId());
		protocolSolicitationAnalysisFilterITO.setScoringGroupId(protocolSolicitationAnalysisTestParameter.getScoringGroupId());
		protocolSolicitationAnalysisFilterITO.setScoringGroupChangeRequestId(protocolSolicitationAnalysisTestParameter.getScoringGroupChangeRequestId());

		BCiMethodCallResult<BCiProtocolSolicitationAnalysisFilterOTO> bCiProtocolSolicitationAnalysisFilterOTOBCiMethodCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisFilter(protocolSolicitationAnalysisFilterITO),
				protocolSolicitationAnalysisTestParameter.getExpectedExceptions().getExpectedViewDetailException());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#getProtocolSolicitationAnalysisCarModelBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolAuthorizationCarModelBrowseView() {

		BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getProtocolSolicitationAnalysisTestParameter();

		if (protocolSolicitationAnalysisTestParameter.getScoringGroupId() == null) {
			return;
		}

		testBrowseViewMethod(
				e -> protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisCarModelBrowseView(
						protocolSolicitationAnalysisTestParameter.getScoringGroupId(),
						protocolSolicitationAnalysisTestParameter.getScoringGroupChangeRequestId(),
						e),
				null,
				null,
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ITEM_OTO.CAR_MODEL_ID,
				protocolSolicitationAnalysisTestParameter.getExpectedProtocolSolicitationAnalysisCarModelCount(),
				protocolSolicitationAnalysisTestParameter.getExpectedExceptions().getExpectedBrowseViewException());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#modifyProtocolSolicitationAnalysisCarModelGridConfiguration(BCcDataId, BCcDataId, BCnProtocolSolicitationAnalysisCarModelGridViewType, BCiGridConfigurationOTO)}
	 */
	@Test
	public void testModifyProtocolSolicitationAnalysisCarModelGridConfiguration() {

		BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getProtocolSolicitationAnalysisTestParameter();

		if (protocolSolicitationAnalysisTestParameter.getScoringGroupId() == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO> modifyGridConfigurationCallResult =
				callModifyProtocolSolicitationAnalysisCarModelGridConfiguration(
						protocolSolicitationAnalysisTestParameter.getScoringGroupId(),
						protocolSolicitationAnalysisTestParameter.getScoringGroupChangeRequestId(),
						protocolSolicitationAnalysisTestParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (modifyGridConfigurationCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO protocolSolicitationAnalysisCarModelGridConfigurationOTO =
				modifyGridConfigurationCallResult.getResult();
		List<BCiGridConfigFieldOTO> exportFieldList = protocolSolicitationAnalysisCarModelGridConfigurationOTO.getFields();
		List<String> exportFieldNames = exportFieldList.stream().map(BCiGridConfigFieldOTO::getName).collect(Collectors.toList());

		testBrowseExportAsyncMethod(
				(e) -> protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisCarModelBrowseExportAsyncProcess(
						protocolSolicitationAnalysisTestParameter.getScoringGroupId(),
						protocolSolicitationAnalysisTestParameter.getScoringGroupChangeRequestId(),
						e),
				null,
				exportFieldNames,
				protocolSolicitationAnalysisTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests
	 * {@link BCiProtocolSolicitationAnalysisFacade#getProtocolSolicitationAnalysisCarModelBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolSolicitationAnalysisCarModelBrowseExportAsyncProcess() {

		BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getProtocolSolicitationAnalysisTestParameter();

		if (protocolSolicitationAnalysisTestParameter.getScoringGroupId() == null) {
			return;
		}

		testBrowseExportAsyncMethod(
				(e) -> protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisCarModelBrowseExportAsyncProcess(
						protocolSolicitationAnalysisTestParameter.getScoringGroupId(),
						protocolSolicitationAnalysisTestParameter.getScoringGroupChangeRequestId(),
						e),
				null,
				List.of(BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE),
				protocolSolicitationAnalysisTestParameter.getExpectedExceptions().getExpectedBrowseExportException());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#getProtocolSolicitationAnalysisTreeData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolSolicitationAnalysisTreeData() {

		BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getProtocolSolicitationAnalysisTestParameter();

		if (protocolSolicitationAnalysisTestParameter.getScoringGroupId() == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolSolicitationAnalysisTreeDataOTO> methodCallResult =
				BCsAssert.assertMethodCall(
						() -> protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisTreeData(protocolSolicitationAnalysisTestParameter.getScoringGroupId()),
						protocolSolicitationAnalysisTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationAnalysisTreeDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolSolicitationAnalysisTreeDataOTO protocolSolicitationAnalysisTreeDataOTO = methodCallResult.getResult();

		Assert.assertFalse(protocolSolicitationAnalysisTreeDataOTO.getData().isEmpty());
		Assert.assertNotNull(protocolSolicitationAnalysisTreeDataOTO.getGridConfiguration());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#getProtocolSolicitationAnalysisTreeItemList(BCcDataId, BCcDataId, BCnProtocolSolicitationAnalysisTreeItemType, BCcDataId)}
	 */
	@Test
	public void testGetProtocolSolicitationAnalysisTreeItemList() {

		BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getProtocolSolicitationAnalysisTestParameter();

		if (protocolSolicitationAnalysisTestParameter.getScoringGroupId() == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolSolicitationAnalysisTreeDataOTO> protocolSolicitationAnalysisTreeDataCallResult =
				BCsAssert.assertMethodCall(
						() -> protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisTreeData(protocolSolicitationAnalysisTestParameter.getScoringGroupId()),
						protocolSolicitationAnalysisTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationAnalysisTreeDataViewingException());

		if (protocolSolicitationAnalysisTreeDataCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolSolicitationAnalysisTreeDataOTO protocolSolicitationAnalysisTreeDataOTO = protocolSolicitationAnalysisTreeDataCallResult.getResult();

		for (BCiProtocolSolicitationAnalysisTreeItemOTO itemOTO : protocolSolicitationAnalysisTreeDataOTO.getData()) {

			if (!itemOTO.getLeaf()) {
				BCiMethodCallResult<List<BCiProtocolSolicitationAnalysisTreeItemOTO>> methodCallResult =
						BCsAssert.assertMethodCall(
								() -> protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisTreeItemList(
										protocolSolicitationAnalysisTestParameter.getScoringGroupId(),
										itemOTO.getCarModelId(),
										itemOTO.getItemType(),
										itemOTO.getItemId()),
								protocolSolicitationAnalysisTestParameter.getExpectedExceptions().getExpectedProtocolSolicitationAnalysisTreeDataViewingException());

				if (methodCallResult.isTestSkipped()) {
					return;
				}

				List<BCiProtocolSolicitationAnalysisTreeItemOTO> protocolSolicitationAnalysisTreeItemList = methodCallResult.getResult();
				Assert.assertFalse(protocolSolicitationAnalysisTreeItemList.isEmpty());

				Map<String, Integer> reduce = protocolSolicitationAnalysisTreeItemList.stream()
						.map(BCiProtocolSolicitationAnalysisCommonItemOTO::getAnalysisManualSolicitationValueMap)
						.map(this::transformMap)
						.filter(Objects::nonNull)
						.reduce(new HashMap<>(), this::sumMaps);

				Map<String, Integer> analysisManualSolicitationValueMap = transformMap(itemOTO.getAnalysisManualSolicitationValueMap());
				for (String key : analysisManualSolicitationValueMap.keySet()) {
					Assert.assertEquals(analysisManualSolicitationValueMap.get(key), reduce.get(key));
				}
			}
		}
	}

	private Map<String, Integer> transformMap(Map<String, BCiProtocolSolicitationAnalysisManualSolicitationCellValueOTO> aMap) {
		HashMap<String, Integer> map = new HashMap<>();

		for (int i = 0; i < 40; i++) {
			String key = "solicitation_analysis_" + i;
			map.put(
					key,
					aMap.get(key) == null
							? 0
							: (aMap.get(key).getProtocolSolicitationCount() == null ? 0 : aMap.get(key).getProtocolSolicitationCount()));
		}

		return map;
	}

	private Map<String, Integer> sumMaps(
			Map<String, Integer> aMapA,
			Map<String, Integer> aMapB) {

		if (aMapA.isEmpty()) {
			return aMapB;
		}

		HashMap<String, Integer> map = new HashMap<>();

		for (String key : aMapA.keySet()) {
			map.put(key, aMapA.get(key) + aMapB.get(key));
		}
		return map;
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = protocolSolicitationAnalysisFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#getAvailableMandantList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableMandantList() {

		BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getProtocolSolicitationAnalysisTestParameter();

		List<BCiMandantKeyValueOTO> availableMandantList = protocolSolicitationAnalysisFacade.getAvailableMandantList(
				protocolSolicitationAnalysisTestParameter.getMarketId());
		Assert.assertNotNull(availableMandantList);
		Assert.assertFalse(availableMandantList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#getAvailableScoringGroupList(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableScoringGroupList() {

		BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getProtocolSolicitationAnalysisTestParameter();

		List<BCiKeyValueOTO<BCcDataId, String>> availableScoringGroupList = protocolSolicitationAnalysisFacade.getAvailableScoringGroupList(
				protocolSolicitationAnalysisTestParameter.getMarketId(), protocolSolicitationAnalysisTestParameter.getMandantId());
		Assert.assertNotNull(availableScoringGroupList);
		Assert.assertFalse(availableScoringGroupList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#getAvailableCarModelSetList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableCarModelSetList() {

		BCiProtocolSolicitationAnalysisTestParameter protocolSolicitationAnalysisTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getProtocolSolicitationAnalysisTestParameter();

		List<BCiKeyValueOTO<BCcDataId, String>> availableCarModelSetList = protocolSolicitationAnalysisFacade.getAvailableCarModelSetList(
				protocolSolicitationAnalysisTestParameter.getScoringGroupId());
		Assert.assertNotNull(availableCarModelSetList);
		Assert.assertFalse(availableCarModelSetList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#createScoringGroupChangeRequest(BCiScoringGroupChangeRequestITO)}
	 */
	@Test
	public void testCreateScoringGroupChangeRequest() {
		callCreateScoringGroupChangeRequest();
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#getScoringGroupChangeRequestExecutionData(BCcDataId)}
	 */
	@Test
	public void testScoringGroupChangeRequestExecutionData() {

		BCiMethodCallResult<BCcDataId> createChangeRequestCallResult = callCreateScoringGroupChangeRequest();

		if (createChangeRequestCallResult.isTestSkipped()) {
			return;
		}
		BCcDataId scoringGroupChangeRequestId = createChangeRequestCallResult.getResult();

		assertModifyScoringGroupChangeRequestCarModelDiscount(createChangeRequestCallResult.getResult());

		BCiScoringGroupChangeRequestTestParameter scoringGroupChangeRequestTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getScoringGroupChangeRequestTestParameter();
		BCsAssert.assertMethodCall(
				() -> protocolSolicitationAnalysisFacade.getScoringGroupChangeRequestExecutionData(scoringGroupChangeRequestId),
				scoringGroupChangeRequestTestParameter.getExpectedExceptions().getExpectedScoringGroupChangeRequestExecutionDataViewingException());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#executeScoringGroupChangeRequest(BCiScoringGroupChangeRequestExecutionDataITO)}
	 */
	@Test
	public void testExecuteScoringGroupChangeRequest() {

		BCiMethodCallResult<BCcDataId> createChangeRequestCallResult = callCreateScoringGroupChangeRequest();

		if (createChangeRequestCallResult.isTestSkipped()) {
			return;
		}
		BCcDataId scoringGroupChangeRequestId = createChangeRequestCallResult.getResult();

		assertModifyScoringGroupChangeRequestCarModelDiscount(createChangeRequestCallResult.getResult());

		BCiScoringGroupChangeRequestTestParameter scoringGroupChangeRequestTestParameter = protocolSolicitationAnalysisFacadeTestParameter.getScoringGroupChangeRequestTestParameter();

		BCcgdProtocolSolicitationAnalysisFilterITO protocolSolicitationAnalysisFilterITO = new BCcgdProtocolSolicitationAnalysisFilterITO();
		protocolSolicitationAnalysisFilterITO.setMarketId(scoringGroupChangeRequestTestParameter.getMarketId());
		protocolSolicitationAnalysisFilterITO.setMandantId(scoringGroupChangeRequestTestParameter.getMandantId());
		protocolSolicitationAnalysisFilterITO.setScoringGroupId(scoringGroupChangeRequestTestParameter.getScoringGroupId());
		protocolSolicitationAnalysisFilterITO.setScoringGroupChangeRequestId(scoringGroupChangeRequestId);

		BCiProtocolSolicitationAnalysisFilterOTO protocolSolicitationAnalysisFilterOTO =
				protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisFilter(protocolSolicitationAnalysisFilterITO);

		BCigdScoringGroupChangeRequestExecutionDataITO executionDataITO = new BCcgdScoringGroupChangeRequestExecutionDataITO();
		executionDataITO.setScoringGroupChangeRequestId(scoringGroupChangeRequestId);
		executionDataITO.setChangeTimestamp(protocolSolicitationAnalysisFilterOTO.getScoringGroupChangeRequestChangeTimestamp());
		executionDataITO.setValidSince(scoringGroupChangeRequestTestParameter.getValidSince());
		executionDataITO.setValidUntil(scoringGroupChangeRequestTestParameter.getValidUntil());

		BCsAssert.assertMethodCall(
				() -> protocolSolicitationAnalysisFacade.executeScoringGroupChangeRequest(executionDataITO),
				scoringGroupChangeRequestTestParameter.getExpectedExceptions().getExpectedScoringGroupChangeRequestExecutionException());
	}

	/**
	 * Tests {@link BCiProtocolSolicitationAnalysisFacade#cancelScoringGroupChangeRequest(BCcDataId, Long)}
	 */
	@Test
	public void testCancelScoringGroupChangeRequest() {

		BCiMethodCallResult<BCcDataId> createChangeRequestCallResult = callCreateScoringGroupChangeRequest();

		if (createChangeRequestCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId scoringGroupChangeRequestId = createChangeRequestCallResult.getResult();

		BCiScoringGroupChangeRequestTestParameter scoringGroupChangeRequestTestParameter =
				protocolSolicitationAnalysisFacadeTestParameter.getScoringGroupChangeRequestTestParameter();

		BCcgdProtocolSolicitationAnalysisFilterITO protocolSolicitationAnalysisFilterITO = new BCcgdProtocolSolicitationAnalysisFilterITO();
		protocolSolicitationAnalysisFilterITO.setMarketId(scoringGroupChangeRequestTestParameter.getMarketId());
		protocolSolicitationAnalysisFilterITO.setMandantId(scoringGroupChangeRequestTestParameter.getMandantId());
		protocolSolicitationAnalysisFilterITO.setScoringGroupId(scoringGroupChangeRequestTestParameter.getScoringGroupId());
		protocolSolicitationAnalysisFilterITO.setScoringGroupChangeRequestId(null);

		BCiProtocolSolicitationAnalysisFilterOTO protocolSolicitationAnalysisFilterOTO =
				protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisFilter(protocolSolicitationAnalysisFilterITO);

		Assert.assertEquals(scoringGroupChangeRequestId, protocolSolicitationAnalysisFilterOTO.getScoringGroupChangeRequestId());

		BCsAssert.assertMethodCall(
				() -> protocolSolicitationAnalysisFacade.cancelScoringGroupChangeRequest(
						scoringGroupChangeRequestId,
						protocolSolicitationAnalysisFilterOTO.getScoringGroupChangeRequestChangeTimestamp()),
				scoringGroupChangeRequestTestParameter.getExpectedExceptions().getExpectedScoringGroupChangeRequestCancellationException());

		BCiProtocolSolicitationAnalysisFilterOTO protocolSolicitationAnalysisFilterAfterCancellationOTO =
				protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisFilter(protocolSolicitationAnalysisFilterITO);

		Assert.assertNull(protocolSolicitationAnalysisFilterAfterCancellationOTO.getScoringGroupChangeRequestId());
	}

	/**
	 * Tests {@link  BCiProtocolSolicitationAnalysisFacade#modifyScoringGroupChangeRequestCarModelDiscount(BCcDataId, BCcDataId, BCcDataId, BigDecimal, Long)}
	 */
	@Test
	public void testModifyScoringGroupChangeRequestCarModelDiscount() {
		BCiMethodCallResult<BCcDataId> createChangeRequestCallResult = callCreateScoringGroupChangeRequest();

		if (createChangeRequestCallResult.isTestSkipped()) {
			return;
		}

		assertModifyScoringGroupChangeRequestCarModelDiscount(createChangeRequestCallResult.getResult());
	}

	private void assertModifyScoringGroupChangeRequestCarModelDiscount(BCcDataId aScoringGroupChangeRequestId) {

		if (aScoringGroupChangeRequestId == null) {
			return;
		}

		BCiScoringGroupChangeRequestTestParameter scoringGroupChangeRequestTestParameter =
				protocolSolicitationAnalysisFacadeTestParameter.getScoringGroupChangeRequestTestParameter();

		BCiMethodCallResult<BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO> modifyGridConfigurationCallResult =
				callModifyProtocolSolicitationAnalysisCarModelGridConfiguration(
						scoringGroupChangeRequestTestParameter.getScoringGroupId(),
						aScoringGroupChangeRequestId);

		if (modifyGridConfigurationCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO protocolSolicitationAnalysisCarModelGridConfigurationOTO =
				modifyGridConfigurationCallResult.getResult();

		String fieldDefinitionSystemName =
				protocolSolicitationAnalysisCarModelGridConfigurationOTO.getScoringLevelGroupFieldDefinitionList().stream()
						.filter(aProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO -> aProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO.getScoringLevel().equals(
								scoringGroupChangeRequestTestParameter.getScoringLevel()))
						.flatMap(aProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO -> aProtocolSolicitationAnalysisScoringLevelGroupFieldDefinitionOTO.getGroupFieldDefinitionList().stream()
								.flatMap(gfd -> gfd.getFieldDefinitionList().stream()))
						.filter(fd -> fd.getFieldType().equals(BCnProtocolSolicitationAnalysisFieldType.NEW_DISCOUNT))
						.map(BCiGridFieldDefinitionOTO::getSystemName)
						.findAny().orElse(null);

		Assert.assertNotNull(fieldDefinitionSystemName);

		BCiMethodCallResult<BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO> getBrowseViewCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationAnalysisFacade.getProtocolSolicitationAnalysisCarModelBrowseView(
						scoringGroupChangeRequestTestParameter.getScoringGroupId(),
						aScoringGroupChangeRequestId,
						BCsFilterUtils.createFilter()));

		if (getBrowseViewCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolSolicitationAnalysisCarModelBrowseViewOTO protocolSolicitationAnalysisCarModelBrowseViewOTO =
				getBrowseViewCallResult.getResult();

		Map<String, BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO> protocolSolicitationAnalysisNewDiscountCellValueMap =
				protocolSolicitationAnalysisCarModelBrowseViewOTO.getData().stream()
						.filter(data -> data.getCarModelId().equals(scoringGroupChangeRequestTestParameter.getCarModelId()))
						.map(BCiProtocolSolicitationAnalysisCarModelItemOTO::getAnalysisNewDiscountValueMap)
						.findFirst().orElse(Collections.emptyMap());

		BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO protocolSolicitationAnalysisNewDiscountCellValueOTO =
				protocolSolicitationAnalysisNewDiscountCellValueMap.getOrDefault(fieldDefinitionSystemName, null);

		Long changeTimestamp = protocolSolicitationAnalysisNewDiscountCellValueOTO != null
				? protocolSolicitationAnalysisNewDiscountCellValueOTO.getChangeTimestamp()
				: null;

		BCiMethodCallResult<BCiScoringGroupChangeRequestCarModelModificationResultOTO> modifyDiscountCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationAnalysisFacade.modifyScoringGroupChangeRequestCarModelDiscount(
						aScoringGroupChangeRequestId,
						scoringGroupChangeRequestTestParameter.getScoringGroupProtocolTypeId(),
						scoringGroupChangeRequestTestParameter.getCarModelId(),
						scoringGroupChangeRequestTestParameter.getDiscount(),
						changeTimestamp),
				scoringGroupChangeRequestTestParameter.getExpectedExceptions().getExpectedScoringGroupChangeRequestCarModelDiscountModificationException());

		if (modifyDiscountCallResult.isTestSkipped()) {
			return;
		}

		BCiScoringGroupChangeRequestCarModelModificationResultOTO scoringGroupChangeRequestCarModelModificationResultOTO =
				modifyDiscountCallResult.getResult();

		BCiProtocolSolicitationAnalysisNewDiscountCellValueOTO modificationResultNewDiscountCellValueOTO =
				scoringGroupChangeRequestCarModelModificationResultOTO.getCurrentItem().getAnalysisNewDiscountValueMap().get(
						fieldDefinitionSystemName);

		Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
				modificationResultNewDiscountCellValueOTO.getValue(),
				scoringGroupChangeRequestTestParameter.getDiscount()));

	}

	private BCiMethodCallResult<BCcDataId> callCreateScoringGroupChangeRequest() {
		BCiScoringGroupChangeRequestTestParameter scoringGroupChangeRequestTestParameter =
				protocolSolicitationAnalysisFacadeTestParameter.getScoringGroupChangeRequestTestParameter();

		BCcgdScoringGroupChangeRequestITO scoringGroupChangeRequestITO = new BCcgdScoringGroupChangeRequestITO();
		scoringGroupChangeRequestITO.setScoringGroupId(scoringGroupChangeRequestTestParameter.getScoringGroupId());
		scoringGroupChangeRequestITO.setCarModelSetId(scoringGroupChangeRequestTestParameter.getCarModelSetId());

		BCiMethodCallResult<BCcDataId> createChangeRequestCallResult = BCsAssert.assertMethodCall(
				() -> protocolSolicitationAnalysisFacade.createScoringGroupChangeRequest(scoringGroupChangeRequestITO),
				scoringGroupChangeRequestTestParameter.getExpectedExceptions().getExpectedScoringGroupChangeRequestCreationException());

		return createChangeRequestCallResult;
	}

	private BCiMethodCallResult<BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO> callModifyProtocolSolicitationAnalysisCarModelGridConfiguration(
			BCcDataId aScoringGroupId,
			BCcDataId aScoringGroupChangeRequestId,
			Class<?>... aExpectedExceptions) {

		List<String> fieldNameList = Arrays.asList(
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE,
				BCcgTOMetadata.PROTOCOL_SOLICITATION_ANALYSIS_PROTOCOL_SOLICITATION_ANALYSIS_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME);

		List<BCiGridConfigFieldOTO> gridConfigFieldList = fieldNameList.stream()
				.map(e -> {
					BCigdGridConfigFieldOTO gridConfigFieldOTO = new BCcgdGridConfigFieldOTO();
					gridConfigFieldOTO.setName(e);
					gridConfigFieldOTO.setIsSelected(true);
					gridConfigFieldOTO.setWidth(100);

					return gridConfigFieldOTO;
				}).collect(Collectors.toList());

		BCcgdGridConfigurationOTO gridConfigurationOTO = new BCcgdGridConfigurationOTO();
		gridConfigurationOTO.setIdGridConfig(1L);
		gridConfigurationOTO.setName("test");
		gridConfigurationOTO.setFields(gridConfigFieldList);
		gridConfigurationOTO.setSort(Collections.emptyList());
		gridConfigurationOTO.setRecordCount(3);
		gridConfigurationOTO.setSimpleCriteria(BCsFilterUtils.createAnd());
		gridConfigurationOTO.setAdvancedCriteria(BCsFilterUtils.createAnd());

		BCiMethodCallResult<BCiProtocolSolicitationAnalysisCarModelGridConfigurationOTO> modifyGridConfigurationCallResult =
				BCsAssert.assertMethodCall(
						() -> protocolSolicitationAnalysisFacade.modifyProtocolSolicitationAnalysisCarModelGridConfiguration(
								aScoringGroupId,
								aScoringGroupChangeRequestId,
								BCnProtocolSolicitationAnalysisCarModelGridViewType.DEFAULT,
								gridConfigurationOTO),
						aExpectedExceptions);

		return modifyGridConfigurationCallResult;
	}

}
