package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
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
import com.bcpraha.common.common.grid.BCigdGridConfigFieldOTO;
import com.bcpraha.common.common.grid.BCigdGridConfigurationOTO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.grid.BCnProtocolAuthorizationCarModelGridViewType;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolAuthorizationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.protocol.authorization.BCiProtocolAuthorizationFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.authorization.BCiProtocolAuthorizationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.authorization.BCsProtocolAuthorizationFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdChangedProtocolAuthorizationRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCcgdProtocolAuthorizationFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiChangedProtocolAuthorizationRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationCarModelGridConfigurationOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationFilterOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCiProtocolAuthorizationRestrictionSearchResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdChangedProtocolAuthorizationRestrictionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCigdProtocolAuthorizationFilterITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.authorization.BCnProtocolAuthorizationRestrictionType;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiMandantKeyValueOTO;

/**
 * <p>
 * Title: {@link BCtcProtocolAuthorizationFacadeTest}
 * </p>
 * <p>
 * Description: Protocol authorization facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 10/11/2021 09:58 AM
 */
public class BCtcProtocolAuthorizationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProtocolAuthorizationFacade protocolAuthorizationFacade;

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	private final BCiProtocolAuthorizationFacadeTestParameter protocolAuthorizationFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProtocolAuthorizationFacadeTest}
	 *
	 * @param aProtocolAuthorizationFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolAuthorizationFacadeTestParameterProvider.class)
	public BCtcProtocolAuthorizationFacadeTest(BCiProtocolAuthorizationFacadeTestParameter aProtocolAuthorizationFacadeTestParameter) {
		super();
		protocolAuthorizationFacadeTestParameter = aProtocolAuthorizationFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return protocolAuthorizationFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationData(BCcDataId, BCnProtocolAuthorizationType, BCiProtocolAuthorizationFilterITO)}
	 */
	@Test
	public void testGetProtocolDiscountDefaultData() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		BCiMethodCallResult<BCiProtocolAuthorizationDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolAuthorizationFacade.getProtocolAuthorizationData(
						null,
						protocolAuthorizationTestParameter.getProtocolAuthorizationType(),
						null),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationDefaultDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolAuthorizationDataOTO protocolAuthorizationDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolAuthorizationDataOTO);
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationData(BCcDataId, BCnProtocolAuthorizationType, BCiProtocolAuthorizationFilterITO)}
	 */
	@Test
	public void testGetProtocolDiscountData() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();
		BCiProtocolAuthorizationFilterITO protocolAuthorizationFilterITO = createProtocolAuthorizationFilterITO(
				protocolAuthorizationTestParameter);

		BCiMethodCallResult<BCiProtocolAuthorizationDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolAuthorizationFacade.getProtocolAuthorizationData(
						null,
						protocolAuthorizationTestParameter.getProtocolAuthorizationType(),
						protocolAuthorizationFilterITO),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolAuthorizationDataOTO protocolAuthorizationDataOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolAuthorizationDataOTO);
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationFilter(BCiProtocolAuthorizationFilterITO)}
	 */
	@Test
	public void testGetProtocolAuthorizationFilter() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();
		BCigdProtocolAuthorizationFilterITO protocolAuthorizationFilterITO = createProtocolAuthorizationFilterITO(
				protocolAuthorizationTestParameter);

		protocolAuthorizationFilterITO.setProtocolBehavior(null);

		BCiMethodCallResult<BCiProtocolAuthorizationFilterOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolAuthorizationFacade.getProtocolAuthorizationFilter(
						protocolAuthorizationFilterITO),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationDefaultDataViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolAuthorizationFilterOTO protocolAuthorizationFilterOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolAuthorizationFilterOTO);
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationDataExportAsyncProcess(BCiProtocolAuthorizationFilterITO, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolAuthorizationDataExportAsyncProcess() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		BCiProtocolAuthorizationFilterITO protocolAuthorizationFilterITO = createProtocolAuthorizationFilterITO(
				protocolAuthorizationTestParameter);

		assertDataGenerationAsyncMethodCall(
				() -> protocolAuthorizationFacade.getProtocolAuthorizationDataExportAsyncProcess(
						protocolAuthorizationFilterITO, BCsFilterUtils.createFilter()),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationDataExportException());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getImportProtocolAuthorizationDataAsyncProcess(BCiProtocolAuthorizationFilterITO, BCcDataId)}
	 *
	 * @throws IOException exception if test import file is not found
	 */
	@Test
	public void testImportProtocolAuthorizationDataAsyncProcess() throws IOException {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		String importProtocolAuthorizationDataFileName = protocolAuthorizationTestParameter.getImportProtocolAuthorizationDataFileName();
		if (importProtocolAuthorizationDataFileName == null) {
			return;
		}

		BCiProtocolAuthorizationFilterITO protocolAuthorizationFilterITO = createProtocolAuthorizationFilterITO(
				protocolAuthorizationTestParameter);

		BCcDataId documentId = uploadDocument(importProtocolAuthorizationDataFileName);

		assertAsyncProcessMethodCall(
				() -> protocolAuthorizationFacade.getImportProtocolAuthorizationDataAsyncProcess(protocolAuthorizationFilterITO, documentId),
				Void.class,
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationDataImportException());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationCarModelBrowseView(BCiProtocolAuthorizationFilterITO, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolAuthorizationCarModelBrowseView() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();
		BCiProtocolAuthorizationFilterITO protocolAuthorizationFilterITO = createProtocolAuthorizationFilterITO(
				protocolAuthorizationTestParameter);

		testBrowseViewMethod(
				e -> protocolAuthorizationFacade.getProtocolAuthorizationCarModelBrowseView(
						protocolAuthorizationFilterITO,
						e),
				null,
				null,
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_LINE_NAME,
				protocolAuthorizationTestParameter.getExpectedProtocolAuthorizationCarModelCount(),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationCarModelListViewingException());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationCarModelBrowseExportAsyncProcess(BCiProtocolAuthorizationFilterITO, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolAuthorizationCarModelBrowseExportAsyncProcess() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		BCiProtocolAuthorizationFilterITO protocolAuthorizationFilterITO = createProtocolAuthorizationFilterITO(
				protocolAuthorizationTestParameter);

		List<String> fieldNameList = Arrays.asList(
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.PROTOCOL_AUTHORIZATION_CAR_MODEL_ID,
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE,
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_MODEL_NAME,
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_LINE_NAME,
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_CAR_MODEL_ITEM_OTO.CAR_UTILIZATION);

		List<BCiGridConfigFieldOTO> gridConfigFieldList = fieldNameList.stream()
				.map(e -> {
					BCigdGridConfigFieldOTO gridConfigFieldOTO = new BCcgdGridConfigFieldOTO();
					gridConfigFieldOTO.setName(e);
					gridConfigFieldOTO.setIsSelected(true);
					gridConfigFieldOTO.setWidth(100);

					return gridConfigFieldOTO;
				}).collect(Collectors.toList());

		BCigdGridConfigurationOTO gridConfigurationOTO = new BCcgdGridConfigurationOTO();
		gridConfigurationOTO.setIdGridConfig(null);
		gridConfigurationOTO.setName(null);
		gridConfigurationOTO.setRecordCount(null);
		gridConfigurationOTO.setAdvancedCriteria(null);
		gridConfigurationOTO.setFields(gridConfigFieldList);
		gridConfigurationOTO.setSort(null);
		gridConfigurationOTO.setSimpleCriteria(BCsFilterUtils.createAnd());

		BCiMethodCallResult<BCiProtocolAuthorizationCarModelGridConfigurationOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolAuthorizationFacade.modifyProtocolAuthorizationCarModelGridConfiguration(
						protocolAuthorizationFilterITO,
						BCnProtocolAuthorizationCarModelGridViewType.DEFAULT,
						gridConfigurationOTO),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationCarModelListViewingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolAuthorizationCarModelGridConfigurationOTO protocolAuthorizationCarModelGridConfigurationOTO = methodCallResult.getResult();
		List<BCiGridConfigFieldOTO> exportFieldList = protocolAuthorizationCarModelGridConfigurationOTO.getFields();
		List<String> exportFieldNames = exportFieldList.stream().map(BCiGridConfigFieldOTO::getName).collect(Collectors.toList());

		testBrowseExportAsyncMethod(
				(e) -> protocolAuthorizationFacade.getProtocolAuthorizationCarModelBrowseExportAsyncProcess(
						protocolAuthorizationFilterITO,
						e),
				null,
				exportFieldNames,
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationCarModelListExportException());

	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#findProtocolAuthorizationRestriction(BCcDataId, BCiProtocolAuthorizationFilterITO, BCiDataFilterITO)}
	 */
	@Test
	public void testFindProtocolAuthorizationRestriction() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		BCiProtocolAuthorizationFilterITO protocolAuthorizationFilterITO = createProtocolAuthorizationFilterITO(
				protocolAuthorizationTestParameter);
		BCcDataId protocolAuthorizationRestrictionId = protocolAuthorizationTestParameter.getProtocolAuthorizationRestrictionId();

		if (protocolAuthorizationRestrictionId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolAuthorizationRestrictionSearchResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolAuthorizationFacade.findProtocolAuthorizationRestriction(
						protocolAuthorizationRestrictionId,
						protocolAuthorizationFilterITO,
						BCsFilterUtils.createFilter()),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationRestrictionFindException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolAuthorizationRestrictionSearchResultOTO result = methodCallResult.getResult();
		Assert.assertEquals(result.getProtocolAuthorizationRestrictionId(), protocolAuthorizationRestrictionId);
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationRestrictionDetail(BCcDataId)}
	 */
	@Test
	public void testGetProtocolAuthorizationRestrictionDetail() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		BCcDataId protocolAuthorizationRestrictionId = createProtocolAuthorizationRestrictionDataId(protocolAuthorizationTestParameter);

		testViewDetailMethod(
				protocolAuthorizationRestrictionId,
				protocolAuthorizationFacade::getProtocolAuthorizationRestrictionDetail,
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationRestrictionViewingException());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#modifyProtocolAuthorizationRestriction(BCiChangedProtocolAuthorizationRestrictionITO, BCiProtocolAuthorizationFilterITO, boolean)}
	 */
	@Test
	public void testModifyProtocolAuthorizationRestriction() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		BCcDataId protocolAuthorizationRestrictionId = createProtocolAuthorizationRestrictionDataId(protocolAuthorizationTestParameter);

		if (protocolAuthorizationRestrictionId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolAuthorizationRestrictionDetailOTO> protocolAuthorizationRestrictionCallResult = BCsAssert.assertMethodCall(
				() -> protocolAuthorizationFacade.getProtocolAuthorizationRestrictionDetail(protocolAuthorizationRestrictionId),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationRestrictionViewingException());

		if (protocolAuthorizationRestrictionCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolAuthorizationRestrictionDetailOTO protocolAuthorizationRestrictionDetailOTO = protocolAuthorizationRestrictionCallResult.getResult();

		BCiProtocolAuthorizationFilterITO protocolAuthorizationFilterITO = createProtocolAuthorizationFilterITO(
				protocolAuthorizationTestParameter);

		BCiMethodCallResult<BCiProtocolAuthorizationRestrictionModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolAuthorizationFacade.modifyProtocolAuthorizationRestriction(
						createChangedProtocolAuthorizationRestrictionITO(protocolAuthorizationRestrictionDetailOTO, protocolAuthorizationTestParameter),
						protocolAuthorizationFilterITO,
						false),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationRestrictionModificationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolAuthorizationRestrictionModificationResultOTO protocolAuthorizationRestrictionModificationResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolAuthorizationRestrictionModificationResultOTO);
		Assert.assertTrue(protocolAuthorizationRestrictionModificationResultOTO.isSuccess());

		BCiProtocolAuthorizationRestrictionDetailOTO modifiedProtocolAuthorizationRestrictionDetailOTO = protocolAuthorizationFacade.getProtocolAuthorizationRestrictionDetail(
				protocolAuthorizationRestrictionId);
		Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
				modifiedProtocolAuthorizationRestrictionDetailOTO.getRestrictionValue(),
				protocolAuthorizationTestParameter.getRestrictionValue()));
	}

	private BCiChangedProtocolAuthorizationRestrictionITO createChangedProtocolAuthorizationRestrictionITO(
			BCiProtocolAuthorizationRestrictionDetailOTO aProtocolAuthorizationRestrictionDetailOTO,
			BCiProtocolAuthorizationTestParameter aProtocolAuthorizationTestParameter) {

		BCigdChangedProtocolAuthorizationRestrictionITO changedProtocolAuthorizationRestrictionITO = new BCcgdChangedProtocolAuthorizationRestrictionITO();
		changedProtocolAuthorizationRestrictionITO.setProtocolAuthorizationRestrictionId(aProtocolAuthorizationRestrictionDetailOTO.getProtocolAuthorizationRestrictionId());
		changedProtocolAuthorizationRestrictionITO.setRestrictionValue(aProtocolAuthorizationTestParameter.getRestrictionValue());
		changedProtocolAuthorizationRestrictionITO.setChangeTimestamp(aProtocolAuthorizationRestrictionDetailOTO.getChangeTimestamp());

		return changedProtocolAuthorizationRestrictionITO;
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationRestrictionHistoryBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolAuthorizationRestrictionHistoryBrowseView() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		BCcDataId protocolAuthorizationRestrictionId = createProtocolAuthorizationRestrictionDataId(protocolAuthorizationTestParameter);
		if (protocolAuthorizationRestrictionId == null) {
			return;
		}

		testBrowseViewMethod(
				e -> protocolAuthorizationFacade.getProtocolAuthorizationRestrictionHistoryBrowseView(protocolAuthorizationRestrictionId, e),
				null,
				null,
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.CHANGED_BY_USER_NAME,
				protocolAuthorizationTestParameter.getExpectedProtocolAuthorizationRestrictionHistoryCount(),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationRestrictionHistoryListViewingException());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationRestrictionHistoryBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolAuthorizationRestrictionHistoryBrowseExportAsyncProcess() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();
		BCcDataId protocolAuthorizationRestrictionId = createProtocolAuthorizationRestrictionDataId(protocolAuthorizationTestParameter);

		if (protocolAuthorizationRestrictionId == null) {
			return;
		}

		testBrowseExportAsyncMethod(
				e -> protocolAuthorizationFacade.getProtocolAuthorizationRestrictionHistoryBrowseExportAsyncProcess(
						protocolAuthorizationRestrictionId,
						e),
				null,
				List.of(
						BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.CHANGED_BY_USER_NAME,
						BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.CHANGED_AT,
						BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_RESTRICTION_HISTORY_ITEM_OTO.RESTRICTION_VALUE),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationRestrictionHistoryListExportException());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationInconsistencyBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolAuthorizationInconsistencyBrowseView() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		testBrowseViewMethod(
				e -> protocolAuthorizationFacade.getProtocolAuthorizationInconsistencyBrowseView(e),
				null,
				null,
				BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROMO_CODE,
				protocolAuthorizationTestParameter.getExpectedProtocolAuthorizationInconsistencyCount(),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationInconsistencyListViewingException());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getProtocolAuthorizationInconsistencyBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolAuthorizationInconsistencyBrowseExportAsyncProcess() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		testBrowseExportAsyncMethod(
				e -> protocolAuthorizationFacade.getProtocolAuthorizationInconsistencyBrowseExportAsyncProcess(e),
				null,
				List.of(
						BCcgTOMetadata.PROTOCOL_AUTHORIZATION_PROTOCOL_AUTHORIZATION_INCONSISTENCY_ITEM_OTO.PROMO_CODE),
				protocolAuthorizationTestParameter.getExpectedExceptions().getExpectedProtocolAuthorizationInconsistencyListExportException());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getAvailableMarketList()}.
	 */
	@Test
	public void testGetAvailableMarketList() {
		List<BCiKeyValueOTO<BCcDataId, String>> availableMarketList = protocolAuthorizationFacade.getAvailableMarketList();
		Assert.assertNotNull(availableMarketList);
		Assert.assertFalse(availableMarketList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getAvailableMandantList(BCcDataId)}
	 */
	@Test
	public void testGetAvailableMandantList() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		List<BCiMandantKeyValueOTO> availableMandantList = protocolAuthorizationFacade.getAvailableMandantList(
				protocolAuthorizationTestParameter.getMarketId());
		Assert.assertNotNull(availableMandantList);
		Assert.assertFalse(availableMandantList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getAvailableProtocolAuthorizationLevelList()}
	 */
	@Test
	public void testGetAvailableProtocolAuthorizationLevelList() {

		List<BCnProtocolAuthorizationLevel> availableProtocolAuthorizationLevelList = protocolAuthorizationFacade.getAvailableProtocolAuthorizationLevelList();
		Assert.assertNotNull(availableProtocolAuthorizationLevelList);
		Assert.assertFalse(availableProtocolAuthorizationLevelList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getAvailableDiscountTypeList(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetAvailableDiscountTypeList() {

		BCiProtocolAuthorizationTestParameter protocolAuthorizationTestParameter = protocolAuthorizationFacadeTestParameter.getProtocolAuthorizationTestParameter();

		List<BCnProtocolAuthorizationRestrictionType> availableRestrictionTypeList = protocolAuthorizationFacade.getAvailableDiscountTypeList(
				protocolAuthorizationTestParameter.getMarketId(),
				protocolAuthorizationTestParameter.getMandantId());
		Assert.assertNotNull(availableRestrictionTypeList);
		Assert.assertFalse(availableRestrictionTypeList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {

		List<BCiKeyValueOTO<String, String>> marketNameList = protocolAuthorizationFacade.getAvailableFilterMarketNameList();

		Assert.assertNotNull(marketNameList);
		Assert.assertFalse(marketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getAvailableFilterMandantList()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {

		List<BCnMandant> mandantList = protocolAuthorizationFacade.getAvailableFilterMandantList();

		Assert.assertNotNull(mandantList);
		Assert.assertFalse(mandantList.isEmpty());

	}

	private BCigdProtocolAuthorizationFilterITO createProtocolAuthorizationFilterITO(BCiProtocolAuthorizationTestParameter aProtocolAuthorizationTestParameter) {

		BCigdProtocolAuthorizationFilterITO filterITO = new BCcgdProtocolAuthorizationFilterITO();
		filterITO.setMarketId(aProtocolAuthorizationTestParameter.getMarketId());
		filterITO.setMandantId(aProtocolAuthorizationTestParameter.getMandantId());
		filterITO.setProtocolAuthorizationType(aProtocolAuthorizationTestParameter.getProtocolAuthorizationType());
		filterITO.setProtocolAuthorizationLevel(aProtocolAuthorizationTestParameter.getProtocolAuthorizationLevel());
		filterITO.setProtocolBehavior(aProtocolAuthorizationTestParameter.getProtocolBehavior());
		filterITO.setProtocolLevel(aProtocolAuthorizationTestParameter.getProtocolLevel());
		filterITO.setRestrictionType(aProtocolAuthorizationTestParameter.getProtocolAuthorizationRestrictionType());
		filterITO.setOnlyActivePromoCodes(aProtocolAuthorizationTestParameter.isOnlyActivePromoCodes());
		filterITO.setUnusedPromoCodesIncluded(aProtocolAuthorizationTestParameter.isUnusedPromoCodesIncluded());
		filterITO.setProtocolBaseConditionFilterActive(aProtocolAuthorizationTestParameter.getProtocolBaseConditionReferenceDate() != null);
		filterITO.setProtocolBaseConditionReferenceDate(aProtocolAuthorizationTestParameter.getProtocolBaseConditionReferenceDate());
		filterITO.setExportType(aProtocolAuthorizationTestParameter.getExportType());

		return filterITO;
	}

	private BCcDataId createProtocolAuthorizationRestrictionDataId(BCiProtocolAuthorizationTestParameter aProtocolAuthorizationTestParameter) {

		if (aProtocolAuthorizationTestParameter.encodeProtocolAuthorizationRestrictionId()) {
			if (aProtocolAuthorizationTestParameter.getProtocolAuthorizationCarModelId() == null
					|| aProtocolAuthorizationTestParameter.getPromoCodeId() == null
					|| aProtocolAuthorizationTestParameter.getRestrictionValueType() == null) {
				return null;
			}
			return protocolCoreService.encodeProtocolAuthorizationRestrictionDataId(
					null,
					aProtocolAuthorizationTestParameter.getProtocolAuthorizationCarModelId(),
					aProtocolAuthorizationTestParameter.getPromoCodeId(),
					aProtocolAuthorizationTestParameter.getRestrictionValueType());
		}
		return aProtocolAuthorizationTestParameter.getProtocolAuthorizationRestrictionId();
	}
}
