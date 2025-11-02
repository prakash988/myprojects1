package com.bcpraha.prj.psafs.bl.facade.protocol;

import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolBuybackType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCarModelSetType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolCreationStrategy;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.protocol.type.BCiProtocolTypeFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.type.BCiProtocolTypeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.type.BCsProtocolTypeFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdChangedProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCcgdNewProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiChangedProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiNewProtocolTypeITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCiProtocolTypeDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.type.BCigdNewProtocolTypeITO;

/**
 * <p>
 * Title: {@link BCtcProtocolTypeFacadeTest}
 * </p>
 * <p>
 * Description: protocol type facade test
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 8/18/2020 3:32 PM
 */
public class BCtcProtocolTypeFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProtocolTypeFacade protocolTypeFacade;

	private final BCiProtocolTypeFacadeTestParameter protocolTypeFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProtocolTypeFacadeTest}
	 *
	 * @param aProtocolTypeFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolTypeFacadeTestParameterProvider.class)
	public BCtcProtocolTypeFacadeTest(BCiProtocolTypeFacadeTestParameter aProtocolTypeFacadeTestParameter) {
		super();
		protocolTypeFacadeTestParameter = aProtocolTypeFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return protocolTypeFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProtocolTypeFacade#getProtocolTypeBrowseView(BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolTypeBrowseView() {

		BCiProtocolTypeTestParameter protocolTypeTestParameter = protocolTypeFacadeTestParameter.getProtocolTypeTestParameter();

		testBrowseViewMethod(
				protocolTypeFacade::getProtocolTypeBrowseView,
				null,
				BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.PROTOCOL_TYPE_NAME,
				protocolTypeTestParameter.getExpectedProtocolTypeCount(),
				protocolTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests
	 * {@link BCiProtocolTypeFacade#getProtocolTypeBrowseExportAsyncProcess(BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolTypeBrowseExportAsyncProcess() {

		BCiProtocolTypeTestParameter protocolTypeTestParameter = protocolTypeFacadeTestParameter.getProtocolTypeTestParameter();

		testBrowseExportAsyncMethod(
				protocolTypeFacade::getProtocolTypeBrowseExportAsyncProcess, protocolTypeTestParameter.getProtocolTypeFilterCondition(),
				BCcgTOMetadata.PROTOCOL_TYPE_PROTOCOL_TYPE_ITEM_OTO.class,
				protocolTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolTypeFacade#getProtocolTypeDetail(BCcDataId)}
	 */
	@Test
	public void testGetProtocolTypeDetail() {

		BCiProtocolTypeTestParameter protocolTypeTestParameter = protocolTypeFacadeTestParameter.getProtocolTypeTestParameter();

		testViewDetailMethod(
				protocolTypeTestParameter.getProtocolTypeId(),
				protocolTypeFacade::getProtocolTypeDetail,
				protocolTypeTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolTypeFacade#getProtocolTypeDetailForNew()}
	 */
	@Test
	public void testGetProtocolTypeDetailForNew() {

		BCiProtocolTypeTestParameter protocolTypeTestParameter = protocolTypeFacadeTestParameter.getProtocolTypeTestParameter();

		BCiMethodCallResult<BCiProtocolTypeDetailOTO> result = BCsAssert.assertMethodCall(
				() -> protocolTypeFacade.getProtocolTypeDetailForNew(),
				protocolTypeTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (result.isTestSkipped()) {
			return;
		}

		BCiProtocolTypeDetailOTO protocolTypeDetailOTO = result.getResult();
		Assert.assertNotNull(protocolTypeDetailOTO);
	}

	/**
	 * Tests {@link BCiProtocolTypeFacade#createProtocolType(BCiNewProtocolTypeITO)}
	 */
	@Test
	public void testCreateProtocolType() {

		BCiProtocolTypeTestParameter protocolTypeTestParameter = protocolTypeFacadeTestParameter.getProtocolTypeTestParameter();

		final BCigdNewProtocolTypeITO newProtocolTypeITO = new BCcgdNewProtocolTypeITO();
		newProtocolTypeITO.setMarketId(protocolTypeTestParameter.getMarketId());
		newProtocolTypeITO.setMandantId(protocolTypeTestParameter.getMandantId());
		newProtocolTypeITO.setProtocolTypeName(protocolTypeTestParameter.getProtocolTypeName());
		newProtocolTypeITO.setProtocolLevel(protocolTypeTestParameter.getProtocolLevel());
		newProtocolTypeITO.setProtocolSalesType(protocolTypeTestParameter.getProtocolSalesType());
		newProtocolTypeITO.setProtocolBuybackType(BCnProtocolBuybackType.NO_BUYBACK);
		newProtocolTypeITO.setCarModelSetType(BCnProtocolCarModelSetType.CUSTOM);
		newProtocolTypeITO.setProtocolCreationStrategy(BCnProtocolCreationStrategy.CAR_MODELS_ON_REQUEST);
		newProtocolTypeITO.setImportedCarModelSupported(true);
		newProtocolTypeITO.setCustomCarModelSupported(false);
		newProtocolTypeITO.setCarCountRequired(false);
		newProtocolTypeITO.setActive(true);

		BCiMethodCallResult<BCcDataId> createProtocolTypeResult = BCsAssert.assertMethodCall(
				() -> protocolTypeFacade.createProtocolType(newProtocolTypeITO),
				protocolTypeTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (createProtocolTypeResult.isTestSkipped()) {
			return;
		}

		BCcDataId protocolTypeId = createProtocolTypeResult.getResult();
		BCiProtocolTypeDetailOTO protocolTypeDetailOTO = protocolTypeFacade.getProtocolTypeDetail(protocolTypeId);

		Assert.assertNotNull(protocolTypeDetailOTO);
		Assert.assertEquals(protocolTypeDetailOTO.getProtocolTypeName(), newProtocolTypeITO.getProtocolTypeName());
		Assert.assertEquals(protocolTypeDetailOTO.getProtocolLevel(), newProtocolTypeITO.getProtocolLevel());
		Assert.assertEquals(protocolTypeDetailOTO.getProtocolSalesType(), newProtocolTypeITO.getProtocolSalesType());

	}

	/**
	 * Tests {@link BCiProtocolTypeFacade#modifyProtocolType(BCiChangedProtocolTypeITO)} m
	 */
	@Test
	public void testModifyProtocolType() {
		BCiProtocolTypeTestParameter protocolTypeTestParameter = protocolTypeFacadeTestParameter.getProtocolTypeTestParameter();

		final BCcDataId protocolTypeId = protocolTypeTestParameter.getProtocolTypeId();

		if (protocolTypeId == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolTypeDetailOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolTypeFacade.getProtocolTypeDetail(protocolTypeId),
				protocolTypeTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolTypeDetailOTO protocolTypeDetailOTO = methodCallResult.getResult();
		Assert.assertNotNull(protocolTypeDetailOTO);

		String newName = "new name";

		BCcgdChangedProtocolTypeITO changedProtocolTypeITO = new BCcgdChangedProtocolTypeITO();
		changedProtocolTypeITO.setChangeTimestamp(protocolTypeDetailOTO.getChangeTimestamp());
		changedProtocolTypeITO.setProtocolTypeId(protocolTypeDetailOTO.getProtocolTypeId());
		changedProtocolTypeITO.setProtocolTypeName(newName);
		changedProtocolTypeITO.setProtocolLevel(protocolTypeDetailOTO.getProtocolLevel());
		changedProtocolTypeITO.setProtocolSalesType(protocolTypeDetailOTO.getProtocolSalesType());
		changedProtocolTypeITO.setProtocolBuybackType(protocolTypeDetailOTO.getProtocolBuybackType());
		changedProtocolTypeITO.setCarModelSetType(BCnProtocolCarModelSetType.CUSTOM);
		changedProtocolTypeITO.setProtocolCreationStrategy(BCnProtocolCreationStrategy.CAR_MODELS_ON_REQUEST);
		changedProtocolTypeITO.setImportedCarModelSupported(true);
		changedProtocolTypeITO.setCustomCarModelSupported(false);
		changedProtocolTypeITO.setCarCountRequired(false);
		changedProtocolTypeITO.setActive(true);

		BCiMethodCallResult<Void> modifyProtocolTypeResult = BCsAssert.assertMethodCall(
				() -> protocolTypeFacade.modifyProtocolType(changedProtocolTypeITO),
				protocolTypeTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modifyProtocolTypeResult.isTestSkipped()) {
			return;
		}

		BCiProtocolTypeDetailOTO protocolTypeDetail = protocolTypeFacade.getProtocolTypeDetail(protocolTypeId);
		Assert.assertNotNull(protocolTypeDetail);
		Assert.assertEquals(protocolTypeDetail.getProtocolTypeName(), newName);
	}

	/**
	 * Tests {@link BCiProtocolTypeFacade#deleteProtocolType(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteProtocolType() {

		BCiProtocolTypeTestParameter protocolTypeTestParameter = protocolTypeFacadeTestParameter.getProtocolTypeTestParameter();

		testDeleteMethod(
				protocolTypeTestParameter.getProtocolTypeId(),
				protocolTypeFacade::deleteProtocolType,
				protocolTypeFacade::getProtocolTypeDetail,
				protocolTypeTestParameter.getExpectedExceptions());
	}
}
