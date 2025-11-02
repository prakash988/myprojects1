package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.protocol.accounting.BCiProtocolAccountingDefinitionFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.accounting.BCiProtocolAccountingDefinitionTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.accounting.BCsProtocolAccountingDefinitionFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdChangedProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCcgdNewProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiChangedProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiNewProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCiProtocolAccountingDefinitionDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdChangedProtocolAccountingDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.accounting.BCigdNewProtocolAccountingDefinitionITO;

/**
 * <p>
 * Title: {@link BCtcProtocolAccountingDefinitionFacadeTest}
 * </p>
 * <p>
 * Description: Protocol accounting definition facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 22.05.2023 10:09
 */
public class BCtcProtocolAccountingDefinitionFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProtocolAccountingDefinitionFacade protocolAccountingDefinitionFacade;

	private final BCiProtocolAccountingDefinitionFacadeTestParameter protocolAccountingDefinitionFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProtocolAccountingDefinitionFacadeTest}
	 *
	 * @param aProtocolAccountingDefinitionFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolAccountingDefinitionFacadeTestParameterProvider.class)
	public BCtcProtocolAccountingDefinitionFacadeTest(BCiProtocolAccountingDefinitionFacadeTestParameter aProtocolAccountingDefinitionFacadeTestParameter) {
		super();
		protocolAccountingDefinitionFacadeTestParameter = aProtocolAccountingDefinitionFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return protocolAccountingDefinitionFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProtocolAccountingDefinitionFacade#getProtocolAccountingDefinitionBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolAccountingDefinitionBrowseView() {

		BCiProtocolAccountingDefinitionTestParameter testParameter = protocolAccountingDefinitionFacadeTestParameter.getProtocolAccountingDefinitionTestParameter();

		testBrowseViewMethod(
				e -> protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionBrowseView(e),
				null,
				null,
				BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.PROMO_CODE,
				testParameter.getExpectedProtocolAccountingDefinitionCount(),
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolAccountingDefinitionFacade#getProtocolAccountingDefinitionBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolAccountingDefinitionBrowseExportAsyncProcess() {

		BCiProtocolAccountingDefinitionTestParameter testParameter = protocolAccountingDefinitionFacadeTestParameter.getProtocolAccountingDefinitionTestParameter();

		testBrowseExportAsyncMethod(
				e -> protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionBrowseExportAsyncProcess(e),
				null,
				List.of(
						BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.PROMO_CODE),
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolAccountingDefinitionFacade#getProtocolAccountingDefinitionDataImportTemplateAsyncProcess()}
	 */
	@Test
	public void testGetProtocolAccountingDefinitionDataImportTemplateAsyncProcess() {

		BCiProtocolAccountingDefinitionTestParameter testParameter = protocolAccountingDefinitionFacadeTestParameter.getProtocolAccountingDefinitionTestParameter();

		testBrowseExportAsyncMethod(
				e -> protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionBrowseExportAsyncProcess(e),
				null,
				List.of(
						BCcgTOMetadata.PROTOCOL_ACCOUNTING_PROTOCOL_ACCOUNTING_DEFINITION_FLAT_ITEM_OTO.PROMO_CODE),
				testParameter.getExpectedExceptions());

		assertDataGenerationAsyncMethodCall(
				() -> protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionDataImportTemplateAsyncProcess(),
				testParameter.getExpectedExceptions().getExpectedProtocolAccountingDefinitionDataImportTemplateException());
	}

	/**
	 * Tests {@link BCiProtocolAccountingDefinitionFacade#getImportProtocolAccountingDefinitionDataAsyncProcess(BCcDataId)}
	 *
	 * @throws IOException exception if test import file is not found
	 */
	@Test()
	public void testGetImportProtocolAccountingDefinitionDataAsyncProcess() throws IOException {

		BCiProtocolAccountingDefinitionTestParameter testParameter = protocolAccountingDefinitionFacadeTestParameter.getProtocolAccountingDefinitionTestParameter();
		String importProtocolAccountingDefinitionDataFileName = testParameter.getImportProtocolAccountingDefinitionDataFileName();

		if (importProtocolAccountingDefinitionDataFileName == null) {
			return;
		}
		BCcDataId documentId = uploadDocument(importProtocolAccountingDefinitionDataFileName);

		assertAsyncProcessMethodCall(
				() -> protocolAccountingDefinitionFacade.getImportProtocolAccountingDefinitionDataAsyncProcess(documentId),
				Void.class,
				testParameter.getExpectedExceptions().getExpectedProtocolAccountingDefinitionDataImportingException());
	}

	/**
	 * Tests {@link BCiProtocolAccountingDefinitionFacade#getProtocolAccountingDefinitionDetail(BCcDataId)}
	 */
	@Test
	public void testGetProtocolAccountingDefinitionDetail() {

		BCiProtocolAccountingDefinitionTestParameter testParameter = protocolAccountingDefinitionFacadeTestParameter.getProtocolAccountingDefinitionTestParameter();
		testViewDetailMethod(
				testParameter.getProtocolAccountingDefinitionId(),
				protocolAccountingDefinitionFacade::getProtocolAccountingDefinitionDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolAccountingDefinitionFacade#getProtocolAccountingDefinitionDetailForNew(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetProtocolAccountingDefinitionDetailForNew() {

		BCiProtocolAccountingDefinitionTestParameter testParameter = protocolAccountingDefinitionFacadeTestParameter.getProtocolAccountingDefinitionTestParameter();
		BCiMethodCallResult<BCiProtocolAccountingDefinitionDetailOTO> result = BCsAssert.assertMethodCall(
				() -> protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionDetailForNew(
						testParameter.getPromoCodeId(),
						testParameter.getSubSubChannelId(),
						testParameter.getProtocolAccountingDefinitionId()),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiProtocolAccountingDefinitionDetailOTO protocolAccountingDefinitionDetailOTO = result.getResult();
		Assert.assertNotNull(protocolAccountingDefinitionDetailOTO);
	}

	/**
	 * Tests {@link BCiProtocolAccountingDefinitionFacade#createProtocolAccountingDefinition(BCiNewProtocolAccountingDefinitionITO)}
	 */
	@Test
	public void testCreateProtocolAccountingDefinition() {

		BCiProtocolAccountingDefinitionTestParameter testParameter = protocolAccountingDefinitionFacadeTestParameter.getProtocolAccountingDefinitionTestParameter();

		String opeCode = "code";
		String eotpCode = "AAA-BA12E314-AAABC-AAAA";
		final BCigdNewProtocolAccountingDefinitionITO newProtocolAccountingDefinitionITO = new BCcgdNewProtocolAccountingDefinitionITO();
		newProtocolAccountingDefinitionITO.setSourceProtocolAccountingDefinitionId(testParameter.getProtocolAccountingDefinitionId());
		newProtocolAccountingDefinitionITO.setPromoCodeId(testParameter.getPromoCodeId());
		newProtocolAccountingDefinitionITO.setSubSubChannelId(testParameter.getSubSubChannelId());
		newProtocolAccountingDefinitionITO.setValidSince(testParameter.getNewValidSince());
		newProtocolAccountingDefinitionITO.setValidUntil(testParameter.getNewValidUntil());
		newProtocolAccountingDefinitionITO.setEotpCode(eotpCode);
		newProtocolAccountingDefinitionITO.setOpeCode(opeCode);

		BCiMethodCallResult<BCcDataId> createDetailResult = BCsAssert.assertMethodCall(
				() -> protocolAccountingDefinitionFacade.createProtocolAccountingDefinition(newProtocolAccountingDefinitionITO),
				testParameter.getExpectedExceptions().getExpectedCreationException());

		if (createDetailResult.isTestSkipped()) {
			return;
		}

		BCcDataId definitionId = createDetailResult.getResult();
		BCiProtocolAccountingDefinitionDetailOTO protocolAccountingDefinitionDetailOTO = protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionDetail(
				definitionId);

		Assert.assertNotNull(protocolAccountingDefinitionDetailOTO);
		Assert.assertEquals(protocolAccountingDefinitionDetailOTO.getEotpCode(), eotpCode);
		Assert.assertEquals(protocolAccountingDefinitionDetailOTO.getOpeCode(), opeCode);
		Assert.assertEquals(
				protocolAccountingDefinitionDetailOTO.getValidSince(),
				BCsCommonUtils.normalizeValidSince(testParameter.getNewValidSince()));
		Assert.assertEquals(
				protocolAccountingDefinitionDetailOTO.getValidUntil(),
				BCsCommonUtils.normalizeValidUntil(testParameter.getNewValidUntil()));
	}

	/**
	 * Tests {@link BCiProtocolAccountingDefinitionFacade#modifyProtocolAccountingDefinition(BCiChangedProtocolAccountingDefinitionITO)}
	 */
	@Test
	public void testModifyProtocolAccountingDefinition() {

		BCiProtocolAccountingDefinitionTestParameter testParameter = protocolAccountingDefinitionFacadeTestParameter.getProtocolAccountingDefinitionTestParameter();

		final BCcDataId protocolAccountingDefinitionId = testParameter.getProtocolAccountingDefinitionId();

		if (protocolAccountingDefinitionId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolAccountingDefinitionDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionDetail(protocolAccountingDefinitionId),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolAccountingDefinitionDetailOTO detail = methodCallResult.getResult();
		Assert.assertNotNull(detail);

		String code = "code";

		BCigdChangedProtocolAccountingDefinitionITO changedProtocolAccountingDefinitionITO = new BCcgdChangedProtocolAccountingDefinitionITO();
		changedProtocolAccountingDefinitionITO.setChangeTimestamp(detail.getChangeTimestamp());
		changedProtocolAccountingDefinitionITO.setEotpCode(code);
		changedProtocolAccountingDefinitionITO.setOpeCode(code);
		changedProtocolAccountingDefinitionITO.setValidSince(testParameter.getModifiedValidSince());
		changedProtocolAccountingDefinitionITO.setValidUntil(testParameter.getModifiedValidUntil());

		BCiMethodCallResult<Void> modifyDefinitionResult = BCsAssert.assertMethodCall(
				() -> protocolAccountingDefinitionFacade.modifyProtocolAccountingDefinition(changedProtocolAccountingDefinitionITO),
				testParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyDefinitionResult.isTestSkipped()) {
			return;
		}

		BCiProtocolAccountingDefinitionDetailOTO protocolAccountingDefinitionDetailOTO = protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionDetail(
				protocolAccountingDefinitionId);
		Assert.assertNotNull(protocolAccountingDefinitionDetailOTO);
		Assert.assertEquals(protocolAccountingDefinitionDetailOTO.getOpeCode(), code);
		Assert.assertEquals(protocolAccountingDefinitionDetailOTO.getEotpCode(), code);
		Assert.assertEquals(
				protocolAccountingDefinitionDetailOTO.getValidSince(),
				BCsCommonUtils.normalizeValidSince(testParameter.getModifiedValidSince()));
		Assert.assertEquals(
				protocolAccountingDefinitionDetailOTO.getValidUntil(),
				BCsCommonUtils.normalizeValidUntil(testParameter.getModifiedValidUntil()));
	}

	/**
	 * Tests {@link BCiProtocolAccountingDefinitionFacade#deleteProtocolAccountingDefinition(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteProtocolAccountingDefinition() {

		BCiProtocolAccountingDefinitionTestParameter testParameter = protocolAccountingDefinitionFacadeTestParameter.getProtocolAccountingDefinitionTestParameter();

		testDeleteMethod(
				testParameter.getProtocolAccountingDefinitionId(),
				protocolAccountingDefinitionFacade::deleteProtocolAccountingDefinition,
				protocolAccountingDefinitionFacade::getProtocolAccountingDefinitionDetail,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolAccountingDefinitionFacade#terminateProtocolAccountingDefinition(BCcDataId, Long)}
	 */
	@Test
	public void testTerminateSubSubChannel() {

		BCiProtocolAccountingDefinitionTestParameter testParameter = protocolAccountingDefinitionFacadeTestParameter.getProtocolAccountingDefinitionTestParameter();

		final BCcDataId protocolAccountingDefinitionId = testParameter.getProtocolAccountingDefinitionId();

		if (protocolAccountingDefinitionId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolAccountingDefinitionDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolAccountingDefinitionFacade.getProtocolAccountingDefinitionDetail(protocolAccountingDefinitionId),
				testParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolAccountingDefinitionDetailOTO detail = methodCallResult.getResult();
		Assert.assertNotNull(detail);

		BCsAssert.assertMethodCall(
				() -> protocolAccountingDefinitionFacade.terminateProtocolAccountingDefinition(
						protocolAccountingDefinitionId,
						detail.getChangeTimestamp()),
				testParameter.getExpectedExceptions().getExpectedProtocolAccountingDefinitionTerminatingException());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getAvailableFilterMarketNameList()}
	 */
	@Test
	public void testGetAvailableFilterMarketNameList() {

		List<BCiKeyValueOTO<String, String>> availableMarketNameList = protocolAccountingDefinitionFacade.getAvailableFilterMarketNameList();
		Assert.assertNotNull(availableMarketNameList);
		Assert.assertFalse(availableMarketNameList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolAuthorizationFacade#getAvailableFilterMandantList()}
	 */
	@Test
	public void testGetAvailableFilterMandantList() {

		List<BCnMandant> availableMandantList = protocolAccountingDefinitionFacade.getAvailableFilterMandantList();
		Assert.assertNotNull(availableMandantList);
		Assert.assertFalse(availableMandantList.isEmpty());
	}
}
