package com.bcpraha.prj.psafs.bl.facade.protocol;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.testng.Assert;
import org.testng.annotations.Factory;
import org.testng.annotations.Test;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.common.common.filter.BCigdDataFilterITO;
import com.bcpraha.common.common.filter.exports.BCiExportDataFilterITO;
import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationContext;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCcAbstractCommonTransactionalFacadeTest;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCiProtocolMassCreationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCiProtocolMassModificationCarModelTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCiProtocolMassModificationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCiProtocolMassOperationFacadeTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCiProtocolMassOperationTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCiProtocolModificationDescriptorTestParameter;
import com.bcpraha.prj.psafs.bl.facade.protocol.massoperation.BCsProtocolMassOperationFacadeTestParameterProvider;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.common.BCiSkippableMessageOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerCreationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerDefinitionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerDefinitionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassCreationForCustomerMandantItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationAddLeasersDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationInternalCommentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassModificationProtocolValidityUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationExecutionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCcgdProtocolMassOperationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiAvailableProtocolMassModificationProtocolBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiAvailableProtocolMassModificationTypeOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerCreationDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassCreationForCustomerMandantItemITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelBrowseViewOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCarModelItemOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationCreationDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationInternalCommentDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationInternalCommentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassModificationLeaserKeyValueOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationDetailOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionDataOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationExecutionResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCiProtocolMassOperationModificationResultOTO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationAddLeasersDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationInternalCommentITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationProtocolUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassModificationProtocolValidityUpdateDataITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCigdProtocolMassOperationITO;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassOperationExecutionMode;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolMassOperationEO;

/**
 * <p>
 * Title: {@link BCtcProtocolMassOperationFacadeTest}
 * </p>
 * <p>
 * Description: Protocol mass operation facade
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 12:24
 */
public class BCtcProtocolMassOperationFacadeTest extends BCcAbstractCommonTransactionalFacadeTest {

	@Autowired
	private BCiProtocolMassOperationFacade protocolMassOperationFacade;

	private final BCiProtocolMassOperationFacadeTestParameter protocolMassOperationFacadeTestParameter;

	/**
	 * Constructs {@link BCtcProtocolMassOperationFacadeTest}
	 *
	 * @param aProtocolMassOperationFacadeTestParameter Test parameter
	 */
	@Factory(dataProvider = "dataProvider", dataProviderClass = BCsProtocolMassOperationFacadeTestParameterProvider.class)
	public BCtcProtocolMassOperationFacadeTest(BCiProtocolMassOperationFacadeTestParameter aProtocolMassOperationFacadeTestParameter) {
		super();
		protocolMassOperationFacadeTestParameter = aProtocolMassOperationFacadeTestParameter;
	}

	@Override
	protected BCiCommonTestParameter getTestParameter() {
		return protocolMassOperationFacadeTestParameter;
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolCreationDescriptorBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolCreationDescriptorBrowseView() {

		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();

		BCcDataId protocolBaseConditionId = protocolMassOperationTestParameter.getProtocolBaseConditionId();
		if (protocolBaseConditionId == null) {
			return;
		}

		testBrowseViewMethod(
				dataFilter -> protocolMassOperationFacade.getProtocolCreationDescriptorBrowseView(
						null,
						protocolBaseConditionId,
						dataFilter),
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NAME,
				protocolMassOperationTestParameter.getExpectedProtocolCreationDescriptorCount(),
				protocolMassOperationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolCreationDescriptorBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolCreationDescriptorBrowseExportAsyncProcess() {
		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();

		BCcDataId protocolBaseConditionId = protocolMassOperationTestParameter.getProtocolBaseConditionId();
		if (protocolBaseConditionId == null) {
			return;
		}

		testBrowseExportAsyncMethod(
				dataFilter -> protocolMassOperationFacade.getProtocolCreationDescriptorBrowseExportAsyncProcess(
						null, protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter().getProtocolBaseConditionId(),
						dataFilter
				),
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.class,
				protocolMassOperationTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassCreationDataImportTemplateAsyncProcess(BCcDataId)}
	 */
	@Test
	public void testGetProtocolMassCreationDataImportTemplateAsyncProcess() {

		BCiProtocolMassCreationTestParameter protocolMassCreationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassCreationTestParameter();

		assertDataGenerationAsyncMethodCall(
				() -> protocolMassOperationFacade.getProtocolMassCreationDataImportTemplateAsyncProcess(protocolMassCreationTestParameter.getProtocolBaseConditionId()),
				protocolMassCreationTestParameter.getExpectedExceptions().getExpectedProtocolMassCreationDataImportTemplateException());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getImportProtocolMassCreationDataAsyncProcess(BCcDataId, BCcDataId)}
	 *
	 * @throws IOException exception
	 */
	@Test
	public void testGetImportProtocolMassCreationDataAsyncProcess() throws IOException {

		BCiProtocolMassCreationTestParameter testParameter = protocolMassOperationFacadeTestParameter.getProtocolMassCreationTestParameter();

		BCcDataId protocolBaseConditionId = testParameter.getProtocolBaseConditionId();
		String importProtocolMassCreationDataDocumentName = testParameter.getImportProtocolMassCreationDataDocumentName();

		if (importProtocolMassCreationDataDocumentName == null) {
			return;
		}
		BCcDataId documentId = uploadDocument(importProtocolMassCreationDataDocumentName);
		assertAsyncProcessMethodCall(() -> protocolMassOperationFacade.getImportProtocolMassCreationDataAsyncProcess(
				protocolBaseConditionId,
				documentId), String.class, testParameter.getExpectedExceptions().getExpectedProtocolMassCreationDataImportingException());

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassCreationForCustomerCreationData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolMassCreationForCustomerCreationData() {

		BCiProtocolMassCreationTestParameter protocolMassCreationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassCreationTestParameter();

		if (protocolMassCreationTestParameter.getCustomerId() == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolMassCreationForCustomerCreationDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getProtocolMassCreationForCustomerCreationData(
						protocolMassCreationTestParameter.getCustomerId()),
				protocolMassCreationTestParameter.getExpectedExceptions().getExpectedProtocolMassCreationForCustomerCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolMassCreationForCustomerCreationDataOTO result = methodCallResult.getResult();
		Assert.assertNotNull(result);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#createProtocolMassCreationForCustomer(BCiProtocolMassCreationForCustomerCreationDataITO)}
	 */
	@Test
	public void testCreateProtocolMassCreationForCustomer() {

		BCiProtocolMassCreationTestParameter protocolMassCreationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassCreationTestParameter();

		BCcDataId customerId = protocolMassCreationTestParameter.getCustomerId();
		if (customerId == null) {
			return;
		}

		Date tomorrowValidSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		Date tomorrowValidUntil = BCsCommonUtils.normalizeValidUntil(BCsDateTimeUtils.createCurrentDate(), 1);

		BCcgdProtocolMassCreationForCustomerDefinitionITO protocolMassCreationForCustomerDefinitionITO = new BCcgdProtocolMassCreationForCustomerDefinitionITO();
		protocolMassCreationForCustomerDefinitionITO.setValidSince(tomorrowValidSince);
		protocolMassCreationForCustomerDefinitionITO.setValidUntil(tomorrowValidUntil);
		protocolMassCreationForCustomerDefinitionITO.setMandantList(Collections.emptyList());

		BCiMethodCallResult<BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO> validationMethodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.validateProtocolMassCreationForCustomerDefinition(
						customerId,
						null,
						protocolMassCreationForCustomerDefinitionITO),
				protocolMassCreationTestParameter.getExpectedExceptions().getExpectedProtocolMassCreationForCustomerCreationException());

		if (validationMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO protocolMassCreationForCustomerDefinitionValidationResultOTO = validationMethodCallResult.getResult();

		List<BCiProtocolMassCreationForCustomerMandantItemITO> mandantList = protocolMassCreationForCustomerDefinitionValidationResultOTO.getMandantList().stream()
				.map(itemOTO -> {
					BCcDataId mandantId = itemOTO.getMandantId();
					List<BCiKeyValueOTO<BCcDataId, String>> availableProtocolTypeList = protocolMassOperationFacade.getAvailableProtocolTypeList(
							customerId,
							null,
							mandantId,
							tomorrowValidSince);

					if (availableProtocolTypeList.isEmpty()) {
						return null;
					}

					BCiKeyValueOTO<BCcDataId, String> protocolType = availableProtocolTypeList.get(0);
					BCcDataId protocolTypeId = protocolType.getId();

					List<BCiKeyValueOTO<BCcDataId, String>> availablePromoCodeList = protocolMassOperationFacade.getAvailablePromoCodeList(
							protocolTypeId,
							tomorrowValidSince);

					if (availablePromoCodeList.isEmpty()) {
						return null;
					}

					List<BCcDataId> promoCodeIdList = availablePromoCodeList.stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList());

					protocolMassOperationFacade.getAvailableProtocolTypeList(
							customerId,
							null,
							mandantId,
							tomorrowValidSince);

					BCcgdProtocolMassCreationForCustomerMandantItemITO itemITO = new BCcgdProtocolMassCreationForCustomerMandantItemITO();
					itemITO.setMandantId(mandantId);
					itemITO.setProtocolTypeId(protocolTypeId);
					itemITO.setPromoCodeIdList(promoCodeIdList);

					return itemITO;
				})
				.filter(Objects::nonNull)
				.collect(Collectors.toList());

		BCcgdProtocolMassCreationForCustomerCreationDataITO creationDataITO = new BCcgdProtocolMassCreationForCustomerCreationDataITO();
		creationDataITO.setCustomerId(customerId);
		creationDataITO.setValidSince(protocolMassCreationForCustomerDefinitionValidationResultOTO.getValidSince());
		creationDataITO.setValidUntil(protocolMassCreationForCustomerDefinitionValidationResultOTO.getValidUntil());
		creationDataITO.setMandantList(mandantList);

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.createProtocolMassCreationForCustomer(creationDataITO),
				protocolMassCreationTestParameter.getExpectedExceptions().getExpectedProtocolMassCreationForCustomerCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId result = methodCallResult.getResult();
		Assert.assertNotNull(result);

		protocolMassOperationFacade.getProtocolMassCreationForCustomerDefinitionData(result);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassCreationForCustomerDefinitionData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolMassCreationForCustomerDefinitionData() {

		BCiProtocolMassCreationTestParameter protocolMassCreationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassCreationTestParameter();

		BCcDataId protocolMassOperationId = protocolMassCreationTestParameter.getProtocolMassOperationId();
		if (protocolMassOperationId == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getProtocolMassCreationForCustomerDefinitionData(protocolMassOperationId),
				protocolMassCreationTestParameter.getExpectedExceptions().getExpectedProtocolMassCreationForCustomerDefinitionDataViewingException());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#modifyProtocolMassCreationForCustomerDefinition(BCiProtocolMassCreationForCustomerDefinitionDataITO)}
	 */
	@Test
	public void testModifyProtocolMassCreationForCustomerDefinition() {

		BCiProtocolMassCreationTestParameter protocolMassCreationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassCreationTestParameter();

		BCcDataId protocolMassOperationId = protocolMassCreationTestParameter.getProtocolMassOperationId();
		if (protocolMassOperationId == null) {
			return;
		}

		Date tomorrowValidSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		Date tomorrowValidUntil = BCsCommonUtils.normalizeValidUntil(BCsDateTimeUtils.createCurrentDate(), 1);

		BCcgdProtocolMassCreationForCustomerDefinitionITO protocolMassCreationForCustomerDefinitionITO = new BCcgdProtocolMassCreationForCustomerDefinitionITO();
		protocolMassCreationForCustomerDefinitionITO.setValidSince(tomorrowValidSince);
		protocolMassCreationForCustomerDefinitionITO.setValidUntil(tomorrowValidUntil);
		protocolMassCreationForCustomerDefinitionITO.setMandantList(Collections.emptyList());

		BCiMethodCallResult<BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO> validationMethodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.validateProtocolMassCreationForCustomerDefinition(
						null,
						protocolMassOperationId,
						protocolMassCreationForCustomerDefinitionITO),
				protocolMassCreationTestParameter.getExpectedExceptions().getExpectedProtocolMassCreationForCustomerDefinitionModificationException());

		if (validationMethodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolMassCreationForCustomerDefinitionValidationResultOTO protocolMassCreationForCustomerDefinitionValidationResultOTO = validationMethodCallResult.getResult();

		List<BCiProtocolMassCreationForCustomerMandantItemITO> mandantList = protocolMassCreationForCustomerDefinitionValidationResultOTO.getMandantList().stream()
				.map(itemOTO -> {
					BCcDataId mandantId = itemOTO.getMandantId();
					List<BCiKeyValueOTO<BCcDataId, String>> availableProtocolTypeList = protocolMassOperationFacade.getAvailableProtocolTypeList(
							null,
							protocolMassOperationId,
							mandantId,
							tomorrowValidSince);

					if (availableProtocolTypeList.isEmpty()) {
						return null;
					}

					BCiKeyValueOTO<BCcDataId, String> protocolType = availableProtocolTypeList.get(0);
					BCcDataId protocolTypeId = protocolType.getId();

					List<BCiKeyValueOTO<BCcDataId, String>> availablePromoCodeList = protocolMassOperationFacade.getAvailablePromoCodeList(
							protocolTypeId,
							tomorrowValidSince);

					if (availablePromoCodeList.isEmpty()) {
						return null;
					}

					List<BCcDataId> promoCodeIdList = availablePromoCodeList.stream().map(BCiKeyValueOTO::getId).collect(Collectors.toList());

					protocolMassOperationFacade.getAvailableProtocolTypeList(
							null,
							protocolMassOperationId,
							mandantId,
							tomorrowValidSince);

					BCcgdProtocolMassCreationForCustomerMandantItemITO itemITO = new BCcgdProtocolMassCreationForCustomerMandantItemITO();
					itemITO.setMandantId(mandantId);
					itemITO.setProtocolTypeId(protocolTypeId);
					itemITO.setPromoCodeIdList(promoCodeIdList);

					return itemITO;
				})
				.filter(Objects::nonNull)
				.collect(Collectors.toList());

		BCcgdProtocolMassCreationForCustomerDefinitionDataITO creationDataITO = new BCcgdProtocolMassCreationForCustomerDefinitionDataITO();
		creationDataITO.setProtocolMassOperationId(protocolMassOperationId);
		creationDataITO.setValidSince(protocolMassCreationForCustomerDefinitionValidationResultOTO.getValidSince());
		creationDataITO.setValidUntil(protocolMassCreationForCustomerDefinitionValidationResultOTO.getValidUntil());
		creationDataITO.setMandantList(mandantList);

		BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.modifyProtocolMassCreationForCustomerDefinition(creationDataITO),
				protocolMassCreationTestParameter.getExpectedExceptions().getExpectedProtocolMassCreationForCustomerDefinitionModificationException());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getAvailableProtocolTypeList(BCcDataId, BCcDataId, BCcDataId, Date)}
	 */
	@Test
	public void testGetAvailableProtocolTypeList() {

		BCiProtocolMassCreationTestParameter protocolMassCreationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassCreationTestParameter();

		Date tomorrowValidSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);

		List<BCiKeyValueOTO<BCcDataId, String>> availableProtocolTypeList = protocolMassOperationFacade.getAvailableProtocolTypeList(
				protocolMassCreationTestParameter.getCustomerId(),
				protocolMassCreationTestParameter.getProtocolMassOperationId(),
				protocolMassCreationTestParameter.getMandantId(),
				tomorrowValidSince);

		Assert.assertNotNull(availableProtocolTypeList);
		Assert.assertFalse(availableProtocolTypeList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getAvailablePromoCodeList(BCcDataId, Date)}
	 */
	@Test
	public void testGetAvailablePromoCodeList() {

		BCiProtocolMassCreationTestParameter protocolMassCreationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassCreationTestParameter();

		Date tomorrowValidSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.createCurrentDate(), 1);
		List<BCiKeyValueOTO<BCcDataId, String>> availableProtocolTypeList = protocolMassOperationFacade.getAvailableProtocolTypeList(
				protocolMassCreationTestParameter.getCustomerId(),
				protocolMassCreationTestParameter.getProtocolMassOperationId(),
				protocolMassCreationTestParameter.getMandantId(),
				tomorrowValidSince);

		Assert.assertNotNull(availableProtocolTypeList);
		Assert.assertFalse(availableProtocolTypeList.isEmpty());

		BCiKeyValueOTO<BCcDataId, String> protocolTypeKeyValueOTO = availableProtocolTypeList.get(0);

		List<BCiKeyValueOTO<BCcDataId, String>> availablePromoCodeList = protocolMassOperationFacade.getAvailablePromoCodeList(
				protocolTypeKeyValueOTO.getId(),
				tomorrowValidSince);

		Assert.assertNotNull(availablePromoCodeList);
		Assert.assertFalse(availablePromoCodeList.isEmpty());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#deleteProtocolMassOperation(BCcDataId, Long)}
	 */
	@Test
	public void testDeleteProtocolMassOperation() {

		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();
		BCcDataId protocolMassOperationId = protocolMassOperationTestParameter.getProtocolMassOperationId();

		BCcProtocolMassOperationEO protocolMassOperationEO = getDaoManager().getProtocolDAO().getProtocolMassOperation(
				protocolMassOperationId,
				LockMode.NONE);

		BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.deleteProtocolMassOperation(
						protocolMassOperationId,
						protocolMassOperationEO.getChangeTimestamp()),
				protocolMassOperationTestParameter.getExpectedExceptions().getExpectedDeletionException());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#rejectProtocolMassOperation(BCcDataId, Long)}
	 */
	@Test
	public void testRejectProtocolMassOperation() {

		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();
		if (protocolMassOperationTestParameter.getProtocolMassOperationId() == null) {
			return;
		}

		/* HPTASK simon.kohout 21.06.2023 13:16 temp */
		BCcProtocolMassOperationEO protocolMassOperationEO = getDaoManager().getProtocolDAO().getProtocolMassOperation(
				protocolMassOperationTestParameter.getProtocolMassOperationId(),
				LockMode.NONE);

		BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.rejectProtocolMassOperation(
						protocolMassOperationTestParameter.getProtocolMassOperationId(),
						protocolMassOperationEO.getChangeTimestamp()),
				protocolMassOperationTestParameter.getExpectedExceptions().getExpectedProtocolMassOperationRejectionException());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#markProtocolMassOperationAsReadyForExecution(BCcDataId, Long)}
	 */
	@Test
	public void testMarkProtocolMassOperationAsReadyForExecution() {

		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();

		BCcDataId protocolMassOperationId = protocolMassOperationTestParameter.getProtocolMassOperationId();

		/* HPTASK dagmar.kalabova 07.06.2024 11:46 temp*/
		BCcProtocolMassOperationEO protocolMassOperationEO = getDaoManager().getProtocolDAO().getProtocolMassOperation(
				protocolMassOperationId,
				LockMode.NONE);

		BCiMethodCallResult<BCiModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.markProtocolMassOperationAsReadyForExecution(
						protocolMassOperationId,
						protocolMassOperationEO.getChangeTimestamp()),
				protocolMassOperationTestParameter.getExpectedExceptions().getExpectedProtocolMassOperationMarkAsReadyForExecutionException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiModificationResultOTO markProtocolMassOperationAsReadyForExecutionResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(markProtocolMassOperationAsReadyForExecutionResultOTO);
		/* HPTASK dagmar.kalabova 11.06.2024 10:52 create data with valid until date in DB to get OK message? */
		Assert.assertEquals(
				protocolMassOperationEO.getOperationState(),
				protocolMassOperationTestParameter.getExpectedProtocolMassOperationState());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#unmarkProtocolMassOperationAsReadyForExecution(BCcDataId, Long)}
	 */
	@Test
	public void testUnmarkProtocolMassOperationAsReadyForExecution() {
		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();

		BCcDataId protocolMassOperationId = protocolMassOperationTestParameter.getProtocolMassOperationId();

		/* HPTASK dagmar.kalabova 07.06.2024 11:46 temp*/
		BCcProtocolMassOperationEO protocolMassOperationEO = getDaoManager().getProtocolDAO().getProtocolMassOperation(
				protocolMassOperationId,
				LockMode.NONE);

		BCiMethodCallResult<BCiModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.markProtocolMassOperationAsReadyForExecution(
						protocolMassOperationId,
						protocolMassOperationEO.getChangeTimestamp()),
				protocolMassOperationTestParameter.getExpectedExceptions().getExpectedProtocolMassOperationMarkAsReadyForExecutionException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		BCiModificationResultOTO result = methodCallResult.getResult();
		if (!result.isSuccess()) {
			return;
		}

		/* HPTASK dagmar.kalabova 07.06.2024 11:46 temp*/
		BCcProtocolMassOperationEO protocolMassOperationEOUnmark = getDaoManager().getProtocolDAO().getProtocolMassOperation(
				protocolMassOperationId,
				LockMode.NONE);

		BCiMethodCallResult<BCiModificationResultOTO> methodCallResultForUnmark = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.unmarkProtocolMassOperationAsReadyForExecution(
						protocolMassOperationId,
						protocolMassOperationEOUnmark.getChangeTimestamp()),
				protocolMassOperationTestParameter.getExpectedExceptions().getExpectedProtocolMassOperationUnmarkAsReadyForExecutionException());

		if (methodCallResultForUnmark.isTestSkipped()) {
			return;
		}

		/* HPTASK dagmar.kalabova 07.06.2024 11:46 temp*/
		BCcProtocolMassOperationEO protocolMassOperationEOUnmark2 = getDaoManager().getProtocolDAO().getProtocolMassOperation(
				protocolMassOperationId,
				LockMode.NONE);

		BCiModificationResultOTO unmarkProtocolMassOperationAsReadyForExecutionResultOTO = methodCallResultForUnmark.getResult();
		Assert.assertNotNull(unmarkProtocolMassOperationAsReadyForExecutionResultOTO);
		Assert.assertEquals(protocolMassOperationEOUnmark2.getOperationState(), BCnProtocolMassOperationState.IN_PROCESS);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassOperationExecutionData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolMassOperationExecutionData() {

		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();
		if (protocolMassOperationTestParameter.getProtocolMassOperationId() == null) {
			return;
		}

		BCiMethodCallResult<BCiProtocolMassOperationExecutionDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getProtocolMassOperationExecutionData(
						protocolMassOperationTestParameter.getProtocolMassOperationId()),
				protocolMassOperationTestParameter.getExpectedExceptions().getExpectedProtocolMassOperationExecutionDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolMassOperationExecutionDataOTO protocolMassOperationExecutionDataOTO = methodCallResult.getResult();

		List<BCnProtocolMassOperationExecutionMode> availableExecutionModeList = protocolMassOperationExecutionDataOTO.getAvailableExecutionModeList();
		List<BCnProtocolMassOperationExecutionMode> expectedExecutionModeList = protocolMassOperationTestParameter.getExpectedProtocolMassOperationExecutionModeList();
		Assert.assertEquals(
				availableExecutionModeList == null ? 0 : availableExecutionModeList.size(),
				expectedExecutionModeList == null ? 0 : expectedExecutionModeList.size());
		if (availableExecutionModeList != null && expectedExecutionModeList != null) {
			for (BCnProtocolMassOperationExecutionMode availableExecutionMode : availableExecutionModeList) {
				Assert.assertTrue(expectedExecutionModeList.contains(availableExecutionMode));
			}
		}
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#executeProtocolMassOperation(BCiProtocolMassOperationExecutionITO, List)}
	 */
	@Test
	public void testNewExecuteProtocolMassOperation() {

		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();

		BCcDataId protocolMassOperationId = protocolMassOperationTestParameter.getProtocolMassOperationId();
		if (protocolMassOperationId == null) {
			return;
		}

		/* HPTASK simon.kohout 21.06.2023 13:16 temp */
		BCcProtocolMassOperationEO protocolMassOperationEO = getDaoManager().getProtocolDAO().getProtocolMassOperation(
				protocolMassOperationId,
				LockMode.NONE);

		BCcgdProtocolMassOperationExecutionITO protocolMassOperationExecutionITO = new BCcgdProtocolMassOperationExecutionITO();
		protocolMassOperationExecutionITO.setProtocolMassOperationId(protocolMassOperationId);
		protocolMassOperationExecutionITO.setExecutionMode(protocolMassOperationTestParameter.getExecutionMode());
		protocolMassOperationExecutionITO.setChangeTimestamp(protocolMassOperationEO.getChangeTimestamp());

		BCiMethodCallResult<BCiProtocolMassOperationExecutionResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.executeProtocolMassOperation(
						protocolMassOperationExecutionITO, protocolMassOperationTestParameter.getConfirmedMessageCodeList()),
				protocolMassOperationTestParameter.getExpectedExceptions().getExpectedProtocolMassOperationExecutionException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolMassOperationExecutionResultOTO result = methodCallResult.getResult();
		Assert.assertEquals(result.isSuccess(), protocolMassOperationTestParameter.getIsExpectedExecuteProtocolMassOperationSuccess());
		List<BCiSkippableMessageOTO> skippableMessageList = result.getSkippableMessageList();
		List<String> expectedConfirmedMessageCodeList = protocolMassOperationTestParameter.getExpectedConfirmedMessageCodeList();
		Assert.assertEquals(
				skippableMessageList == null ? 0 : skippableMessageList.size(),
				expectedConfirmedMessageCodeList == null ? 0 : expectedConfirmedMessageCodeList.size());
		if (skippableMessageList != null && expectedConfirmedMessageCodeList != null) {
			for (BCiSkippableMessageOTO skippableMessageOTO : skippableMessageList) {
				Assert.assertTrue(expectedConfirmedMessageCodeList.contains(skippableMessageOTO.getMessageCode()));
			}
		}
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#executeProtocolMassOperations()}
	 */
	@Test
	public void testExecuteProtocolMassOperations() {

		BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.executeProtocolMassOperations(),
				protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter().getExpectedExceptions().getExpectedProtocolMassOperationsExecutionException()
		);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#cancelScheduledProtocolMassOperationExecution(BCcDataId, Long)}
	 */
	@Test
	public void testCancelScheduledProtocolMassOperationExecution() {

		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();

		BCcDataId protocolMassOperationId = protocolMassOperationTestParameter.getProtocolMassOperationId();

		/* HPTASK dagmar.kalabova 11.06.2024 13:09 temp */
		BCcProtocolMassOperationEO protocolMassOperationEO = getDaoManager().getProtocolDAO().getProtocolMassOperation(
				protocolMassOperationId,
				LockMode.NONE);

		/* HPTASK dagmar.kalabova 11.06.2024 13:23 complete test cases when DB data for BCcProtocolMassOperationEO are adjusted with SCHEDULED_EXECUTION state
		 *   now all cases return access denied */
		BCiMethodCallResult<BCiModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.cancelScheduledProtocolMassOperationExecution(
						protocolMassOperationId,
						protocolMassOperationEO.getChangeTimestamp()),
				protocolMassOperationTestParameter.getExpectedExceptions().getExpectedScheduledProtocolMassOperationExecutionCancellingException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiModificationResultOTO cancelScheduledProtocolMassOperationExecutionResultOTO = methodCallResult.getResult();
		Assert.assertNotNull(cancelScheduledProtocolMassOperationExecutionResultOTO);
		Assert.assertEquals(protocolMassOperationEO.getOperationState(), BCnProtocolMassOperationState.READY_FOR_EXECUTION);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassOperationExecutionAsyncProcess(BCcDataId, Long, boolean)}
	 */
	@Test
	public void testGetProtocolMassOperationExecutionAsyncProcess() {

		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();
		if (protocolMassOperationTestParameter.getProtocolMassOperationId() == null) {
			return;
		}

		/* HPTASK simon.kohout 21.06.2023 13:16 temp */
		BCcProtocolMassOperationEO protocolMassOperationEO = getDaoManager().getProtocolDAO().getProtocolMassOperation(
				protocolMassOperationTestParameter.getProtocolMassOperationId(),
				LockMode.NONE);

		assertAsyncProcessMethodCall(
				() -> protocolMassOperationFacade.getProtocolMassOperationExecutionAsyncProcess(
						protocolMassOperationTestParameter.getProtocolMassOperationId(),
						protocolMassOperationEO.getChangeTimestamp(),
						true),
				BCiProtocolMassOperationExecutionResultOTO.class,
				protocolMassOperationTestParameter.getExpectedExceptions().getExpectedProtocolMassOperationExecutionException());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#updateProtocolMassOperations()}
	 */
	@Test
	public void testUpdateProtocolMassOperations() {

		BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.updateProtocolMassOperations(),
				protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter().getExpectedExceptions().getExpectedProtocolMassOperationsUpdatingException()
		);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassOperationBrowseView(com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationContext, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolMassOperationBrowseView() {

		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();

		testBrowseViewMethod(
				dataFilter -> protocolMassOperationFacade.getProtocolMassOperationBrowseView(
						protocolMassOperationTestParameter.getProtocolMassOperationContext(),
						protocolMassOperationTestParameter.getProtocolBaseConditionId(),
						dataFilter),
				protocolMassOperationTestParameter.getProtocolMassOperationFilterCondition(),
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROTOCOL_MASS_OPERATION_ID,
				protocolMassOperationTestParameter.getExpectedProtocolMassOperationCount(),
				protocolMassOperationTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassOperationBrowseExportAsyncProcess(BCnProtocolMassOperationContext, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolMassOperationBrowseExportAsyncProcess() {

		BCiProtocolMassOperationTestParameter protocolMassOperationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter();

		testBrowseExportAsyncMethod(
				dataFilter -> protocolMassOperationFacade.getProtocolMassOperationBrowseExportAsyncProcess(
						protocolMassOperationTestParameter.getProtocolMassOperationContext(),
						protocolMassOperationTestParameter.getProtocolBaseConditionId(),
						dataFilter),
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.class,
				protocolMassOperationTestParameter.getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolOperationDescriptorBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolOperationDescriptorBrowseView() {

		testBrowseViewMethod(
				dataFilter -> protocolMassOperationFacade.getProtocolOperationDescriptorBrowseView(
						protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter().getProtocolMassOperationId(),
						dataFilter),
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_CREATION_DESCRIPTOR_ITEM_OTO.CUSTOMER_NAME,
				protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter().getExpectedProtocolOperationDescriptorCount(),
				protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter().getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolOperationDescriptorBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolOperationDescriptorBrowseExportAsyncProcess() {

		testBrowseExportAsyncMethod(
				dataFilter -> protocolMassOperationFacade.getProtocolOperationDescriptorBrowseExportAsyncProcess(
						protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter().getProtocolMassOperationId(),
						dataFilter),
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_OPERATION_DESCRIPTOR_ITEM_OTO.class,
				protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter().getExpectedExceptions()
		);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolOperationMessageList(BCcDataId)}
	 */
	@Test
	public void testGetProtocolOperationMessageList() {

		BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getProtocolOperationMessageList(
						protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter().getProtocolOperationDescriptorId()),
				protocolMassOperationFacadeTestParameter.getProtocolMassOperationTestParameter().getExpectedExceptions().getExpectedProtocolOperationDescriptorMessageListException()
		);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassModificationCreationData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolMassModificationCreationData() {

		BCiProtocolMassModificationTestParameter protocolMassModificationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassModificationTestParameter();

		BCiMethodCallResult<BCiProtocolMassModificationCreationDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getProtocolMassModificationCreationData(protocolMassModificationTestParameter.getProtocolBaseConditionId()),
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolMassModificationCreationDataOTO protocolMassModificationCreationDataOTO = methodCallResult.getResult();

		Assert.assertNotNull(protocolMassModificationCreationDataOTO);

		List<BCiAvailableProtocolMassModificationTypeOTO> availableProtocolMassModificationTypeList =
				protocolMassModificationCreationDataOTO.getAvailableModificationTypeList();

		Assert.assertEquals(
				availableProtocolMassModificationTypeList.size(),
				protocolMassModificationTestParameter.getExpectedProtocolMassOperationTypeList().size());

		for (BCiAvailableProtocolMassModificationTypeOTO item : availableProtocolMassModificationTypeList) {
			Assert.assertTrue(protocolMassModificationTestParameter.getExpectedProtocolMassOperationTypeList().contains(item.getModificationType()));
		}
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#createProtocolMassModification(BCnProtocolMassOperationType, BCcDataId)}
	 */
	@Test
	public void testCreateProtocolMassModification() {

		BCiProtocolMassModificationTestParameter protocolMassModificationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassModificationTestParameter();

		BCiMethodCallResult<BCcDataId> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.createProtocolMassModification(
						protocolMassModificationTestParameter.getProtocolMassOperationType(),
						protocolMassModificationTestParameter.getProtocolBaseConditionId()),
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedCreationException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCcDataId protocolMassOperationId = methodCallResult.getResult();

		Assert.assertNotNull(protocolMassOperationId);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassOperationDetail(BCcDataId)}
	 */
	@Test
	public void testGetProtocolMassModificationDetail() {

		BCiProtocolMassModificationTestParameter protocolMassModificationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassModificationTestParameter();

		testViewDetailMethod(
				protocolMassModificationTestParameter.getProtocolMassOperationId(),
				protocolMassOperationFacade::getProtocolMassOperationDetail,
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedViewDetailException());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#modifyProtocolMassOperation(BCiProtocolMassOperationITO)}
	 */
	@Test
	public void testModifyProtocolMassModification() {

		BCiProtocolMassModificationTestParameter protocolMassModificationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassModificationTestParameter();

		BCcDataId protocolMassOperationId = protocolMassModificationTestParameter.getProtocolMassOperationId();

		BCiMethodCallResult<BCiProtocolMassOperationDetailOTO> detailResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getProtocolMassOperationDetail(protocolMassOperationId),
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult.isTestSkipped()) {
			return;
		}

		BCiProtocolMassOperationDetailOTO detailOTO = detailResult.getResult();

		BCigdProtocolMassModificationProtocolUpdateDataITO protocolUpdateDataITO = null;
		if (protocolMassModificationTestParameter.getProtocolUpdateValidSince() != null) {
			protocolUpdateDataITO = new BCcgdProtocolMassModificationProtocolUpdateDataITO();
			protocolUpdateDataITO.setValidSince(protocolMassModificationTestParameter.getProtocolUpdateValidSince());
		}

		BCigdProtocolMassModificationAddLeasersDataITO addLeasersDataITO = null;
		if (protocolMassModificationTestParameter.getAddLeasersValidSince() != null
				|| protocolMassModificationTestParameter.getAddLeasersValidUntil() != null
				|| protocolMassModificationTestParameter.getLeasersIdList() != null) {

			addLeasersDataITO = new BCcgdProtocolMassModificationAddLeasersDataITO();
			addLeasersDataITO.setValidSince(protocolMassModificationTestParameter.getAddLeasersValidSince());
			addLeasersDataITO.setValidUntil(protocolMassModificationTestParameter.getAddLeasersValidUntil());
			addLeasersDataITO.setLeaserIdList(protocolMassModificationTestParameter.getLeasersIdList());
		}

		BCigdProtocolMassModificationProtocolValidityUpdateDataITO protocolValidityUpdateDataITO = null;
		if (protocolMassModificationTestParameter.getProtocolValidityUpdateValidUntil() != null) {
			protocolValidityUpdateDataITO = new BCcgdProtocolMassModificationProtocolValidityUpdateDataITO();
			protocolValidityUpdateDataITO.setValidUntil(protocolMassModificationTestParameter.getProtocolValidityUpdateValidUntil());
		}

		String operationName = protocolMassModificationTestParameter.getOperationName();

		BCigdProtocolMassOperationITO protocolMassModificationITO = new BCcgdProtocolMassOperationITO();
		protocolMassModificationITO.setProtocolMassOperationId(protocolMassOperationId);
		protocolMassModificationITO.setOperationName(operationName);
		protocolMassModificationITO.setProtocolUpdateData(protocolUpdateDataITO);
		protocolMassModificationITO.setAddLeasersData(addLeasersDataITO);
		protocolMassModificationITO.setProtocolValidityUpdateData(protocolValidityUpdateDataITO);
		protocolMassModificationITO.setChangeTimestamp(detailOTO.getChangeTimestamp());

		BCiMethodCallResult<BCiProtocolMassOperationModificationResultOTO> modificationResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.modifyProtocolMassOperation(protocolMassModificationITO),
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedModificationException());

		if (modificationResult.isTestSkipped()) {
			return;
		}

		BCiMethodCallResult<BCiProtocolMassOperationDetailOTO> detailResult2 = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getProtocolMassOperationDetail(protocolMassOperationId),
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedViewDetailException());

		if (detailResult2.isTestSkipped()) {
			return;
		}

		BCiProtocolMassOperationDetailOTO protocolMassModificationDetailOTO = detailResult2.getResult();

		Assert.assertEquals(protocolMassModificationDetailOTO.getOperationName(), operationName);

		Assert.assertEquals(
				protocolMassModificationDetailOTO.getProtocolUpdateData() == null,
				protocolMassModificationTestParameter.getProtocolUpdateValidSince() == null);
		Assert.assertEquals(
				protocolMassModificationDetailOTO.getAddLeasersData() == null,
				protocolMassModificationTestParameter.getAddLeasersValidSince() == null);
		Assert.assertEquals(
				protocolMassModificationDetailOTO.getProtocolValidityUpdateData() == null,
				protocolMassModificationTestParameter.getProtocolValidityUpdateValidUntil() == null);

		if (protocolMassModificationDetailOTO.getProtocolUpdateData() != null) {
			Assert.assertEquals(
					protocolMassModificationDetailOTO.getProtocolUpdateData().getValidSince(),
					protocolMassModificationTestParameter.getProtocolUpdateValidSince());
		}

		if (protocolMassModificationDetailOTO.getAddLeasersData() != null) {
			Assert.assertEquals(
					protocolMassModificationDetailOTO.getAddLeasersData().getValidSince(),
					protocolMassModificationTestParameter.getAddLeasersValidSince());
			Assert.assertEquals(
					protocolMassModificationDetailOTO.getAddLeasersData().getValidUntil(),
					protocolMassModificationTestParameter.getAddLeasersValidUntil());

			List<BCcDataId> leasersIdList = protocolMassModificationTestParameter.getLeasersIdList();
			Assert.assertEquals(
					protocolMassModificationDetailOTO.getAddLeasersData().getLeaserList().size(),
					leasersIdList.size());

			for (BCiProtocolMassModificationLeaserKeyValueOTO leaserKeyValueOTO : protocolMassModificationDetailOTO.getAddLeasersData().getLeaserList()) {
				Assert.assertTrue(leasersIdList.contains(leaserKeyValueOTO.getId()));
			}
		}

		if (protocolMassModificationDetailOTO.getProtocolValidityUpdateData() != null) {
			Assert.assertEquals(
					protocolMassModificationDetailOTO.getProtocolValidityUpdateData().getValidUntil(),
					protocolMassModificationTestParameter.getProtocolValidityUpdateValidUntil());
		}
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#calculateProtocolMassModificationDataConsistencyState(BCcDataId, List)}
	 */
	@Test
	public void testCalculateProtocolMassModificationDataConsistencyState() {

		BCiProtocolMassModificationTestParameter protocolMassModificationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassModificationTestParameter();

		BCcDataId protocolMassOperationId = protocolMassModificationTestParameter.getProtocolMassOperationId();
		List<BCcDataId> protocolMassModificationDescriptorIdList = protocolMassModificationTestParameter.getProtocolMassModificationDescriptorIdList();
		if (protocolMassOperationId == null || protocolMassModificationDescriptorIdList == null) {
			return;
		}

		BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.calculateProtocolMassModificationDataConsistencyState(
						protocolMassOperationId,
						protocolMassModificationDescriptorIdList),
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedProtocolMassModificationDataConsistencyStateCalculationException());

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getAvailableProtocolMassModificationLeaserList(BCcDataId)}
	 */
	@Test
	public void testAvailableProtocolBaseConditionLeaserList() {

		BCiProtocolMassModificationTestParameter protocolMassModificationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassModificationTestParameter();

		BCiMethodCallResult<List<BCiProtocolMassModificationLeaserKeyValueOTO>> availableResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getAvailableProtocolMassModificationLeaserList(protocolMassModificationTestParameter.getProtocolMassOperationId()),
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedAvailableProtocolMassModificationLeaserListException());

		if (availableResult.isTestSkipped()) {
			return;
		}

		List<BCiProtocolMassModificationLeaserKeyValueOTO> availableProtocolMassModificationLeaserList = availableResult.getResult();

		Assert.assertNotNull(availableProtocolMassModificationLeaserList);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassModificationInternalCommentData(BCcDataId)}
	 */
	@Test
	public void testGetProtocolMassModificationInternalCommentData() {

		BCiProtocolMassModificationTestParameter protocolMassModificationTestParameter = protocolMassOperationFacadeTestParameter.getProtocolMassModificationTestParameter();

		BCiMethodCallResult<BCiProtocolMassModificationInternalCommentDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getProtocolMassModificationInternalCommentData(protocolMassModificationTestParameter.getProtocolMassOperationId()),
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedProtocolMassViewingInternalCommentDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolMassModificationInternalCommentDataOTO protocolMassModificationInternalCommentDataOTO = methodCallResult.getResult();

		Assert.assertNotNull(protocolMassModificationInternalCommentDataOTO);
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#modifyProtocolMassModificationInternalComment(BCiProtocolMassModificationInternalCommentITO)}
	 */
	@Test
	public void testModifyProtocolMassModificationInternalComment() {

		BCiProtocolMassModificationTestParameter protocolMassModificationTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassModificationTestParameter();

		BCcDataId protocolMassOperationId = protocolMassModificationTestParameter.getProtocolMassOperationId();

		BCiMethodCallResult<BCiProtocolMassModificationInternalCommentDataOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getProtocolMassModificationInternalCommentData(protocolMassOperationId),
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedProtocolMassViewingInternalCommentDataException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		BCiProtocolMassModificationInternalCommentDataOTO protocolMassModificationInternalCommentDataOTO = methodCallResult.getResult();

		BCigdProtocolMassModificationInternalCommentITO protocolMassModificationInternalCommentITO = new BCcgdProtocolMassModificationInternalCommentITO();
		protocolMassModificationInternalCommentITO.setProtocolMassOperationId(protocolMassOperationId);
		protocolMassModificationInternalCommentITO.setInternalComment(protocolMassModificationTestParameter.getInternalComment());
		protocolMassModificationInternalCommentITO.setChangeTimestamp(protocolMassModificationInternalCommentDataOTO.getChangeTimestamp());

		BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.modifyProtocolMassModificationInternalComment(protocolMassModificationInternalCommentITO),
				protocolMassModificationTestParameter.getExpectedExceptions().getExpectedProtocolMassModificationInternalCommentDataException());

		BCiProtocolMassModificationInternalCommentDataOTO modifiedProtocolMassModificationInternalCommentDataOTO =
				protocolMassOperationFacade.getProtocolMassModificationInternalCommentData(protocolMassOperationId);

		Assert.assertNotNull(modifiedProtocolMassModificationInternalCommentDataOTO);
		Assert.assertEquals(
				modifiedProtocolMassModificationInternalCommentDataOTO.getInternalComment(),
				protocolMassModificationTestParameter.getInternalComment());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolModificationDescriptorBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolModificationDescriptorBrowseView() {

		BCiProtocolModificationDescriptorTestParameter protocolModificationDescriptorTestParameter = protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		testBrowseViewMethod(
				dataFilter -> protocolMassOperationFacade.getProtocolModificationDescriptorBrowseView(
						protocolModificationDescriptorTestParameter.getProtocolMassOperationId(),
						null,
						dataFilter),
				null,
				null,
				protocolModificationDescriptorTestParameter.getExpectedProtocolModificationDescriptorCount(),
				protocolModificationDescriptorTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolModificationDescriptorBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolModificationDescriptorBrowseExportAsyncProcess() {

		BCiProtocolModificationDescriptorTestParameter protocolModificationDescriptorTestParameter = protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		testBrowseExportAsyncMethod(
				(aDataFilter) -> protocolMassOperationFacade.getProtocolModificationDescriptorBrowseExportAsyncProcess(
						protocolModificationDescriptorTestParameter.getProtocolMassOperationId(),
						null,
						aDataFilter),
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_ITEM_OTO.class,
				protocolModificationDescriptorTestParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#selectProtocolModificationDescriptor(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testSelectProtocolModificationDescriptor() {

		BCiProtocolModificationDescriptorTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		assertProtocolModificationDescriptor(
				(aTransactionId) -> protocolMassOperationFacade.selectProtocolModificationDescriptor(
						testParameter.getProtocolModificationDescriptorId(),
						aTransactionId),
				(aTransactionId) -> protocolMassOperationFacade.getInvertProtocolModificationDescriptorSelectionAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId,
						BCsFilterUtils.createFilter()
				),
				null,
				testParameter.getExpectedExceptions().getExpectedSelectProtocolModificationDescriptorException(),
				testParameter.getExpectedExceptions().getExpectedGetInvertProtocolModificationDescriptorSelectionAsyncProcess(),
				null);

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#deselectProtocolModificationDescriptor(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testDeselectProtocolModificationDescriptor() {

		BCiProtocolModificationDescriptorTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		assertProtocolModificationDescriptor(
				(aTransactionId) -> protocolMassOperationFacade.deselectProtocolModificationDescriptor(
						testParameter.getProtocolModificationDescriptorId(),
						aTransactionId),
				null,
				null,
				testParameter.getExpectedExceptions().getExpectedDeselectProtocolModificationDescriptorException(),
				null,
				null);

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getSelectAllProtocolModificationDescriptorsAsyncProcess(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 * Tests {@link BCiProtocolMassOperationFacade#getDeleteProtocolModificationDescriptorsAsyncProcess(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetSelectAllAndDeleteProtocolModificationDescriptorsAsyncProcess() {

		BCiProtocolModificationDescriptorTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCcDataId transactionId = assertAsyncProtocolModificationDescriptor(
				(aTransactionId) -> protocolMassOperationFacade.getSelectAllProtocolModificationDescriptorsAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId,
						dataFilterITO),
				(aTransactionId) -> protocolMassOperationFacade.getDeleteProtocolModificationDescriptorsAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId),
				testParameter.getExpectedExceptions().getExpectedSelectAllProtocolModificationDescriptorsException(),
				testParameter.getExpectedExceptions().getExpectedDeletionException());

		if (transactionId != null) {
			Long finalCount = resolveBrowseViewItemCount(
					() -> protocolMassOperationFacade.getProtocolModificationDescriptorBrowseView(
							testParameter.getProtocolMassOperationId(),
							transactionId,
							dataFilterITO),
					testParameter.getExpectedExceptions().getExpectedBrowseViewException());

			Assert.assertEquals(finalCount, 0L);

		}
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#selectProtocolModificationDescriptor(BCcDataId, BCcDataId)}
	 * Tests {@link BCiProtocolMassOperationFacade#getDeleteProtocolModificationDescriptorsAsyncProcess(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testGetSelectAndDeleteProtocolModificationDescriptorAsyncProcess() {

		BCiProtocolModificationDescriptorTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		BCcDataId transactionId = assertProtocolModificationDescriptor(
				(aTransactionId) -> protocolMassOperationFacade.selectProtocolModificationDescriptor(
						testParameter.getProtocolModificationDescriptorId(),
						aTransactionId),
				(aTransactionId) -> protocolMassOperationFacade.getDeleteProtocolModificationDescriptorsAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId),
				null,
				testParameter.getExpectedExceptions().getExpectedSelectAllProtocolModificationDescriptorsException(),
				testParameter.getExpectedExceptions().getExpectedDeletionException(),
				null);

		if (transactionId != null) {
			Long finalCount = resolveBrowseViewItemCount(
					() -> protocolMassOperationFacade.getProtocolModificationDescriptorBrowseView(
							testParameter.getProtocolMassOperationId(),
							transactionId,
							dataFilterITO),
					testParameter.getExpectedExceptions().getExpectedBrowseViewException());

			Assert.assertEquals(finalCount, testParameter.getExpectedProtocolModificationDescriptorCount() - 1);

		}
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getDeselectAllProtocolModificationDescriptorsAsyncProcess(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetDeselectAllProtocolModificationDescriptorsAsyncProcess() {

		BCiProtocolModificationDescriptorTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		assertAsyncProtocolModificationDescriptor(
				(aTransactionId) -> protocolMassOperationFacade.getDeselectAllProtocolModificationDescriptorsAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId,
						BCsFilterUtils.createFilter()),
				null,
				testParameter.getExpectedExceptions().getExpectedDeselectAllProtocolModificationDescriptorsException(),
				null);

	}

	private BCcDataId assertProtocolModificationDescriptor(
			Consumer<BCcDataId> aProtocolSelectTransactionConsumer,
			Function<BCcDataId, String> aProtocolPostSelectTransactionFunction,
			Consumer<BCcDataId> aTransactionClosingConsumer,
			Class<?> aExpectedProtocolSelectTransactionConsumerException,
			Class<?> aExpectedProtocolPostSelectTransactionFunctionException,
			Class<?> aExpectedTransactionClosingConsumerException) {

		BCiProtocolModificationDescriptorTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		return assertProtocolModificationDescriptorSelectionWorkflow(
				() -> protocolMassOperationFacade.startProtocolModificationDescriptorTransaction(testParameter.getProtocolMassOperationId()),
				aProtocolSelectTransactionConsumer,
				aProtocolPostSelectTransactionFunction,
				aTransactionClosingConsumer,
				testParameter.getExpectedExceptions().getExpectedStartTransactionException(),
				aExpectedProtocolSelectTransactionConsumerException,
				aExpectedProtocolPostSelectTransactionFunctionException,
				aExpectedTransactionClosingConsumerException);
	}

	private BCcDataId assertAsyncProtocolModificationDescriptor(
			Function<BCcDataId, String> aProtocolSelectTransactionFunction,
			Function<BCcDataId, String> aProtocolPostSelectTransactionFunction,
			Class<?> aExpectedProtocolSelectTransactionFunctionException,
			Class<?> aExpectedProtocolPostSelectTransactionFunctionException) {

		BCiProtocolModificationDescriptorTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		return assertAsyncProtocolModificationDescriptorSelectionWorkflow(
				() -> protocolMassOperationFacade.startProtocolModificationDescriptorTransaction(testParameter.getProtocolMassOperationId()),
				aProtocolSelectTransactionFunction,
				aProtocolPostSelectTransactionFunction,
				testParameter.getExpectedExceptions().getExpectedStartTransactionException(),
				aExpectedProtocolSelectTransactionFunctionException,
				aExpectedProtocolPostSelectTransactionFunctionException);
	}

	private BCcDataId assertProtocolModificationDescriptorSelectionWorkflow(
			Supplier<BCcDataId> aTransactionSupplier,
			Consumer<BCcDataId> aProtocolSelectTransactionConsumer,
			Function<BCcDataId, String> aProtocolPostSelectAsyncTransactionFunction,
			Consumer<BCcDataId> aTransactionClosingConsumer,
			Class<?> aExpectedTransactionSupplierException,
			Class<?> aExpectedProtocolSelectTransactionConsumerException,
			Class<?> aExpectedProtocolPostSelectTransactionFunctionException,
			Class<?> aExpectedTransactionClosingConsumerException
	) {

		BCiMethodCallResult<BCcDataId> transactionSupplierMethodCallResult = BCsAssert.assertMethodCall(
				aTransactionSupplier::get,
				aExpectedTransactionSupplierException);

		if (transactionSupplierMethodCallResult.isTestSkipped()) {
			return null;
		}

		Assert.assertNotNull(transactionSupplierMethodCallResult.getResult());

		BCcDataId transactionId = transactionSupplierMethodCallResult.getResult();

		if (aProtocolSelectTransactionConsumer != null) {
			BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
					() -> aProtocolSelectTransactionConsumer.accept(transactionId),
					aExpectedProtocolSelectTransactionConsumerException);

			if (methodCallResult.isTestSkipped()) {
				return transactionId;
			}
		}

		if (aProtocolPostSelectAsyncTransactionFunction != null) {
			BCiMethodCallResult<Void> methodCallResult = assertAsyncProcessMethodCall(
					() -> aProtocolPostSelectAsyncTransactionFunction.apply(transactionId),
					Void.class,
					aExpectedProtocolPostSelectTransactionFunctionException);

			if (methodCallResult.isTestSkipped()) {
				return transactionId;
			}
		}

		if (aTransactionClosingConsumer != null) {
			BCsAssert.assertMethodCall(
					() -> aTransactionClosingConsumer.accept(transactionId),
					aExpectedTransactionClosingConsumerException);

			return null;
		}

		return transactionId;
	}

	private BCcDataId assertAsyncProtocolModificationDescriptorSelectionWorkflow(
			Supplier<BCcDataId> aTransactionSupplier,
			Function<BCcDataId, String> aProtocolSelectAsyncTransactionFunction,
			Function<BCcDataId, String> aProtocolPostSelectAsyncTransactionFunction,
			Class<?> aExpectedTransactionSupplierException,
			Class<?> aExpectedProtocolSelectTransactionFunctionException,
			Class<?> aExpectedProtocolPostSelectTransactionFunctionException
	) {

		BCiMethodCallResult<BCcDataId> transactionSupplierMethodCallResult = BCsAssert.assertMethodCall(
				aTransactionSupplier::get,
				aExpectedTransactionSupplierException);

		if (transactionSupplierMethodCallResult.isTestSkipped()) {
			return null;
		}
		Assert.assertNotNull(transactionSupplierMethodCallResult.getResult());

		BCcDataId transactionId = transactionSupplierMethodCallResult.getResult();

		if (aProtocolSelectAsyncTransactionFunction != null) {
			BCiMethodCallResult<Void> protocolSelectTransactionFunctionResult = assertAsyncProcessMethodCall(
					() -> aProtocolSelectAsyncTransactionFunction.apply(transactionId),
					Void.class,
					aExpectedProtocolSelectTransactionFunctionException);

			if (protocolSelectTransactionFunctionResult.isTestSkipped()) {
				return null;
			}
		}

		if (aProtocolPostSelectAsyncTransactionFunction != null) {
			BCiMethodCallResult<Void> protocolPostSelectTransactionFunctionMethodCallResult = assertAsyncProcessMethodCall(
					() -> aProtocolPostSelectAsyncTransactionFunction.apply(transactionId),
					Void.class,
					aExpectedProtocolPostSelectTransactionFunctionException);

			if (protocolPostSelectTransactionFunctionMethodCallResult.isTestSkipped()) {
				return null;
			}
		}

		return transactionId;
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#rollbackProtocolModificationDescriptorTransaction(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testRollbackProtocolModificationDescriptorTransaction() {

		BCiProtocolModificationDescriptorTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		assertProtocolModificationDescriptor(
				(aTransactionId) -> protocolMassOperationFacade.getSelectAllProtocolModificationDescriptorsAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId,
						BCsFilterUtils.createFilter()),
				null,
				(aTransactionId) -> protocolMassOperationFacade.rollbackProtocolModificationDescriptorTransaction(
						testParameter.getProtocolMassOperationId(),
						aTransactionId),
				testParameter.getExpectedExceptions().getExpectedSelectAllProtocolModificationDescriptorsException(),
				null,
				testParameter.getExpectedExceptions().getExpectedRollbackProtocolModificationDescriptorTransactionException());

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolModificationDescriptorMessageList(BCcDataId)}
	 */
	@Test
	public void testGetProtocolModificationDescriptorMessageList() {

		BCiProtocolModificationDescriptorTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		BCiMethodCallResult<List<BCiMessageOTO>> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.getProtocolModificationDescriptorMessageList(testParameter.getProtocolModificationDescriptorId()),
				testParameter.getExpectedExceptions().getExpectedGetProtocolModificationDescriptorMessageListException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(methodCallResult.getResult());
	}

	/**
	 * Tests {@link BCcProtocolMassOperationFacade#getAvailableProtocolMassModificationProtocolBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetAvailableProtocolMassModificationProtocolBrowseView() {

		BCiAvailableProtocolMassModificationProtocolTestParameter testParameter = protocolMassOperationFacadeTestParameter.getAvailableProtocolMassModificationProtocolTestParameter();

		testBrowseViewMethod(
				dataFilter -> protocolMassOperationFacade.getAvailableProtocolMassModificationProtocolBrowseView(
						testParameter.getProtocolMassOperationId(),
						null,
						dataFilter),
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.PROTOCOL_ID,
				testParameter.getExpectedAvailableProtocolCount(),
				testParameter.getExpectedExceptions());

	}

	/**
	 * Tests {@link BCcProtocolMassOperationFacade#getAvailableProtocolMassModificationProtocolBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetAvailableProtocolMassModificationProtocolBrowseExportAsyncProcess() {

		//resolve transaction
		BCiAvailableProtocolMassModificationProtocolTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getAvailableProtocolMassModificationProtocolTestParameter();

		BCiMethodCallResult<BCiAvailableProtocolMassModificationProtocolBrowseViewOTO> methodCallResult =
				BCsAssert.assertMethodCall(
						() -> protocolMassOperationFacade.getAvailableProtocolMassModificationProtocolBrowseView(
								testParameter.getProtocolMassOperationId(),
								null,
								BCsFilterUtils.createFilter()),
						testParameter.getExpectedExceptions().getExpectedBrowseViewException());

		if (methodCallResult.isTestSkipped()) {
			return;
		}
		Assert.assertNotNull(methodCallResult.getResult());

		BCcDataId transactionId = methodCallResult.getResult().getTransactionId();

		//test export
		testBrowseExportAsyncMethod(
				filter -> protocolMassOperationFacade.getAvailableProtocolMassModificationProtocolBrowseExportAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						transactionId,
						filter),
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_AVAILABLE_PROTOCOL_MASS_MODIFICATION_PROTOCOL_FLAT_ITEM_OTO.class,
				testParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#deselectAvailableProtocolMassModificationProtocol(BCcDataId, BCcDataId, BCcDataId)}
	 */
	@Test
	public void testDeselectAvailableProtocolMassModificationProtocol() {

		BCiAvailableProtocolMassModificationProtocolTestParameter testParameter = protocolMassOperationFacadeTestParameter.getAvailableProtocolMassModificationProtocolTestParameter();

		assertProtocolMassModificationProtocol(
				BCsFilterUtils.createFilter(),
				(aTransactionId) -> protocolMassOperationFacade.deselectAvailableProtocolMassModificationProtocol(
						testParameter.getProtocolMassOperationId(),
						testParameter.getProtocolId(),
						aTransactionId),
				null,
				null,
				testParameter.getExpectedExceptions().getExpectedDeselectAvailableProtocolMassModificationProtocolException(),
				null,
				null);

	}

	/**
	 * Tests {@link BCcProtocolMassOperationFacade#getDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcess(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcess() {

		BCiAvailableProtocolMassModificationProtocolTestParameter testParameter = protocolMassOperationFacadeTestParameter.getAvailableProtocolMassModificationProtocolTestParameter();

		BCigdDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		assertAsyncProtocolMassModificationProtocol(
				dataFilterITO,
				(aTransactionId) -> protocolMassOperationFacade.getDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId,
						dataFilterITO),
				null,
				null,
				testParameter.getExpectedExceptions().getExpectedGetDeselectAllAvailableProtocolMassModificationProtocolsAsyncProcessException(),
				null,
				null);

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#selectAvailableProtocolMassModificationProtocol(BCcDataId, BCcDataId, BCcDataId)}
	 * Tests {@link BCiProtocolMassOperationFacade#getCreateProtocolModificationDescriptorsAsyncProcess(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testSelectAvailableProtocolMassModificationProtocolAndCreateDescriptor() {

		BCiAvailableProtocolMassModificationProtocolTestParameter testParameter = protocolMassOperationFacadeTestParameter.getAvailableProtocolMassModificationProtocolTestParameter();

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		Long initialCount = resolveBrowseViewItemCount(
				() -> protocolMassOperationFacade.getProtocolModificationDescriptorBrowseView(
						testParameter.getProtocolMassOperationId(),
						null,
						dataFilterITO),
				testParameter.getExpectedExceptions().getExpectedBrowseViewException());
		if (initialCount == null) {
			return;
		}

		assertProtocolMassModificationProtocol(
				dataFilterITO,
				(aTransactionId) -> protocolMassOperationFacade.selectAvailableProtocolMassModificationProtocol(
						testParameter.getProtocolMassOperationId(),
						testParameter.getProtocolId(),
						aTransactionId),
				null,
				(aTransactionId) -> protocolMassOperationFacade.getCreateProtocolModificationDescriptorsAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId),
				testParameter.getExpectedExceptions().getExpectedSelectAvailableProtocolMassModificationProtocolException(),
				null,
				testParameter.getExpectedExceptions().getExpectedProtocolModificationDescriptorCreationException());

		Long finalCount = resolveBrowseViewItemCount(
				() -> protocolMassOperationFacade.getProtocolModificationDescriptorBrowseView(
						testParameter.getProtocolMassOperationId(),
						null,
						dataFilterITO),
				testParameter.getExpectedExceptions().getExpectedBrowseViewException());
		if (finalCount == null) {
			return;
		}

		Assert.assertEquals(
				initialCount + 1,
				finalCount);

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#selectAvailableProtocolMassModificationProtocol(BCcDataId, BCcDataId, BCcDataId)}
	 * Tests {@link BCiProtocolMassOperationFacade#getInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 * Tests {@link BCiProtocolMassOperationFacade#getCreateProtocolModificationDescriptorsAsyncProcess(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testSelectAvailableProtocolMassModificationProtocolAndInvertAndCreateDescriptors() {

		BCiAvailableProtocolMassModificationProtocolTestParameter testParameter = protocolMassOperationFacadeTestParameter.getAvailableProtocolMassModificationProtocolTestParameter();

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		assertProtocolMassModificationProtocol(
				dataFilterITO,
				(aTransactionId) -> protocolMassOperationFacade.selectAvailableProtocolMassModificationProtocol(
						testParameter.getProtocolMassOperationId(),
						testParameter.getProtocolId(),
						aTransactionId),
				(aTransactionId) -> protocolMassOperationFacade.getInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId,
						dataFilterITO
				),
				(aTransactionId) -> protocolMassOperationFacade.getCreateProtocolModificationDescriptorsAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId),
				testParameter.getExpectedExceptions().getExpectedSelectAvailableProtocolMassModificationProtocolException(),
				testParameter.getExpectedExceptions().getExpectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException(),
				testParameter.getExpectedExceptions().getExpectedProtocolModificationDescriptorCreationException());

		Long finalCount = resolveBrowseViewItemCount(
				() -> protocolMassOperationFacade.getProtocolModificationDescriptorBrowseView(
						testParameter.getProtocolMassOperationId(),
						null,
						dataFilterITO),
				testParameter.getExpectedExceptions().getExpectedBrowseViewException());
		if (finalCount == null) {
			return;
		}
		Assert.assertNotNull(finalCount);

		Assert.assertEquals(
				finalCount,
				testParameter.getExpectedInvertedProtocolModificationDescriptorItemCount());

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#selectAvailableProtocolMassModificationProtocol(BCcDataId, BCcDataId, BCcDataId)}
	 * Tests {@link BCiProtocolMassOperationFacade#getInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 * Tests {@link BCiProtocolMassOperationFacade#rollbackAvailableProtocolMassModificationProtocolTransaction(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testSelectAvailableProtocolMassModificationProtocolAndInvertAndRollback() {

		BCiAvailableProtocolMassModificationProtocolTestParameter testParameter = protocolMassOperationFacadeTestParameter.getAvailableProtocolMassModificationProtocolTestParameter();

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		assertProtocolMassModificationProtocol(
				dataFilterITO,
				(aTransactionId) -> protocolMassOperationFacade.selectAvailableProtocolMassModificationProtocol(
						testParameter.getProtocolMassOperationId(),
						testParameter.getProtocolId(),
						aTransactionId),
				(aTransactionId) -> protocolMassOperationFacade.getInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId,
						dataFilterITO
				),
				(aTransactionId) -> protocolMassOperationFacade.rollbackAvailableProtocolMassModificationProtocolTransaction(
						testParameter.getProtocolMassOperationId(),
						aTransactionId),
				testParameter.getExpectedExceptions().getExpectedSelectAvailableProtocolMassModificationProtocolException(),
				testParameter.getExpectedExceptions().getExpectedGetInvertAvailableProtocolMassModificationProtocolSelectionAsyncProcessException(),
				testParameter.getExpectedExceptions().getExpectedRollbackAvailableProtocolMassModificationProtocolTransactionException());

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getSelectAllAvailableProtocolMassModificationProtocolsAsyncProcess(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 * Tests {@link BCiProtocolMassOperationFacade#getCreateProtocolModificationDescriptorsAsyncProcess(BCcDataId, BCcDataId)}
	 */
	@Test
	public void testSelectAllAvailableProtocolMassModificationProtocolsAndCreateDescriptors() {

		BCiAvailableProtocolMassModificationProtocolTestParameter testParameter = protocolMassOperationFacadeTestParameter.getAvailableProtocolMassModificationProtocolTestParameter();

		BCiDataFilterITO<?> dataFilterITO = BCsFilterUtils.createFilter();

		assertAsyncProtocolMassModificationProtocol(
				dataFilterITO,
				(aTransactionId) -> protocolMassOperationFacade.getSelectAllAvailableProtocolMassModificationProtocolsAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId,
						dataFilterITO),
				null,
				(aTransactionId) -> protocolMassOperationFacade.getCreateProtocolModificationDescriptorsAsyncProcess(
						testParameter.getProtocolMassOperationId(),
						aTransactionId),
				testParameter.getExpectedExceptions().getExpectedGetSelectAllAvailableProtocolMassModificationProtocolsAsyncProcessException(),
				null,
				testParameter.getExpectedExceptions().getExpectedProtocolModificationDescriptorCreationException());

		Long finalCount = resolveBrowseViewItemCount(
				() -> protocolMassOperationFacade.getProtocolModificationDescriptorBrowseView(
						testParameter.getProtocolMassOperationId(),
						null,
						dataFilterITO),
				testParameter.getExpectedExceptions().getExpectedBrowseViewException());
		if (finalCount == null) {
			return;
		}

		Assert.assertEquals(
				finalCount,
				testParameter.getExpectedProtocolModificationDescriptorItemCount().longValue());

	}

	private <T extends BCiBaseDataListOTO<?>> Long resolveBrowseViewItemCount(
			Supplier<T> aBrowseViewSupplier,
			Class<?> aSupplierExpectedException) {

		BCiMethodCallResult<T> methodCallResult =
				BCsAssert.assertMethodCall(
						aBrowseViewSupplier::get,
						aSupplierExpectedException);

		if (methodCallResult.isTestSkipped()) {
			return null;
		}

		Assert.assertNotNull(methodCallResult.getResult());

		return methodCallResult.getResult().getTotalCount();
	}

	private BCcDataId assertProtocolMassModificationProtocol(
			BCiDataFilterITO<?> aDataFilterITO,
			Consumer<BCcDataId> aProtocolSelectTransactionConsumer,
			Function<BCcDataId, String> aPostSelectionProtocolTransactionFunction,
			Consumer<BCcDataId> aSelectedProtocolTransactionConsumer,
			Class<?> aExpectedProtocolSelectTransactionConsumerException,
			Class<?> aExpectedPostSelectionProtocolTransactionFunctionException,
			Class<?> aExpectedSelectedProtocolTransactionConsumerException) {

		BCiAvailableProtocolMassModificationProtocolTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getAvailableProtocolMassModificationProtocolTestParameter();

		return assertProtocolMassModificationSelectionWorkflow(
				() -> {
					BCiAvailableProtocolMassModificationProtocolBrowseViewOTO browseView =
							protocolMassOperationFacade.getAvailableProtocolMassModificationProtocolBrowseView(
									testParameter.getProtocolMassOperationId(),
									null,
									aDataFilterITO);
					Assert.assertNotNull(browseView);

					return browseView.getTransactionId();
				},
				aProtocolSelectTransactionConsumer,
				aPostSelectionProtocolTransactionFunction,
				aSelectedProtocolTransactionConsumer,
				testParameter.getExpectedExceptions().getExpectedBrowseViewException(),
				aExpectedProtocolSelectTransactionConsumerException,
				aExpectedPostSelectionProtocolTransactionFunctionException,
				aExpectedSelectedProtocolTransactionConsumerException);
	}

	private void assertAsyncProtocolMassModificationProtocol(
			BCiDataFilterITO<?> aDataFilterITO,
			Function<BCcDataId, String> aProtocolSelectTransactionFunction,
			Function<BCcDataId, String> aPostSelectionProtocolTransactionFunction,
			Consumer<BCcDataId> aSelectedProtocolTransactionConsumer,
			Class<?> aExpectedProtocolSelectTransactionFunctionException,
			Class<?> aExpectedPostSelectionProtocolTransactionFunctionException,
			Class<?> aExpectedSelectedProtocolTransactionConsumerException) {

		BCiAvailableProtocolMassModificationProtocolTestParameter testParameter =
				protocolMassOperationFacadeTestParameter.getAvailableProtocolMassModificationProtocolTestParameter();
		assertAsyncProtocolMassModificationSelectionWorkflow(
				() -> {
					BCiAvailableProtocolMassModificationProtocolBrowseViewOTO browseView =
							protocolMassOperationFacade.getAvailableProtocolMassModificationProtocolBrowseView(
									testParameter.getProtocolMassOperationId(),
									null,
									aDataFilterITO);
					Assert.assertNotNull(browseView);

					return browseView.getTransactionId();
				},
				aProtocolSelectTransactionFunction,
				aPostSelectionProtocolTransactionFunction,
				aSelectedProtocolTransactionConsumer,
				testParameter.getExpectedExceptions().getExpectedBrowseViewException(),
				aExpectedProtocolSelectTransactionFunctionException,
				aExpectedPostSelectionProtocolTransactionFunctionException,
				aExpectedSelectedProtocolTransactionConsumerException);

	}

	private BCcDataId assertProtocolMassModificationSelectionWorkflow(
			Supplier<BCcDataId> aTransactionSupplier,
			Consumer<BCcDataId> aProtocolSelectTransactionConsumer,
			Function<BCcDataId, String> aPostSelectionProtocolTransactionFunction,
			Consumer<BCcDataId> aSelectedProtocolTransactionConsumer,
			Class<?> aExpectedTransactionSupplierException,
			Class<?> aExpectedProtocolSelectTransactionConsumerException,
			Class<?> aExpectedPostSelectionProtocolTransactionFunctionException,
			Class<?> aExpectedSelectedProtocolTransactionConsumerException
	) {

		BCiMethodCallResult<BCcDataId> transactionSupplierMethodCallResult = BCsAssert.assertMethodCall(
				aTransactionSupplier::get,
				aExpectedTransactionSupplierException);

		if (transactionSupplierMethodCallResult.isTestSkipped()) {
			return null;
		}

		Assert.assertNotNull(transactionSupplierMethodCallResult.getResult());

		BCcDataId transactionId = transactionSupplierMethodCallResult.getResult();

		if (aProtocolSelectTransactionConsumer != null) {
			BCiMethodCallResult<Void> protocolSelectTransactionFunctionResult = BCsAssert.assertMethodCall(
					() -> aProtocolSelectTransactionConsumer.accept(transactionId),
					aExpectedProtocolSelectTransactionConsumerException);

			if (protocolSelectTransactionFunctionResult.isTestSkipped()) {
				return null;
			}
		}

		if (aPostSelectionProtocolTransactionFunction != null) {
			BCiMethodCallResult<Void> postSelectionProtocolTransactionFunctionMethodResult = assertAsyncProcessMethodCall(
					() -> aPostSelectionProtocolTransactionFunction.apply(transactionId),
					Void.class,
					aExpectedPostSelectionProtocolTransactionFunctionException);

			if (postSelectionProtocolTransactionFunctionMethodResult.isTestSkipped()) {
				return null;
			}
		}

		if (aSelectedProtocolTransactionConsumer != null) {
			BCsAssert.assertMethodCall(
					() -> aSelectedProtocolTransactionConsumer.accept(transactionId),
					aExpectedSelectedProtocolTransactionConsumerException);
		}

		return transactionId;
	}

	private void assertAsyncProtocolMassModificationSelectionWorkflow(
			Supplier<BCcDataId> aTransactionSupplier,
			Function<BCcDataId, String> aProtocolSelectTransactionAsyncFunction,
			Function<BCcDataId, String> aPostSelectionProtocolTransactionAsyncFunction,
			Consumer<BCcDataId> aSelectedProtocolTransactionConsumer,
			Class<?> aExpectedTransactionSupplierException,
			Class<?> aExpectedProtocolSelectTransactionFunctionException,
			Class<?> aExpectedPostSelectionProtocolTransactionFunctionException,
			Class<?> aExpectedSelectedProtocolTransactionConsumerException
	) {

		BCiMethodCallResult<BCcDataId> transactionSupplierMethodCallResult = BCsAssert.assertMethodCall(
				aTransactionSupplier::get,
				aExpectedTransactionSupplierException);

		if (transactionSupplierMethodCallResult.isTestSkipped()) {
			return;
		}

		Assert.assertNotNull(transactionSupplierMethodCallResult.getResult());

		BCcDataId transactionId = transactionSupplierMethodCallResult.getResult();

		if (aProtocolSelectTransactionAsyncFunction != null) {
			BCiMethodCallResult<String> protocolSelectTransactionFunctionResult = assertAsyncProcessMethodCall(
					() -> aProtocolSelectTransactionAsyncFunction.apply(transactionId),
					null,
					aExpectedProtocolSelectTransactionFunctionException);

			if (protocolSelectTransactionFunctionResult.isTestSkipped()) {
				return;
			}
		}

		if (aPostSelectionProtocolTransactionAsyncFunction != null) {
			BCiMethodCallResult<String> postSelectionProtocolTransactionFunctionMethodResult = assertAsyncProcessMethodCall(
					() -> aPostSelectionProtocolTransactionAsyncFunction.apply(transactionId),
					null,
					aExpectedPostSelectionProtocolTransactionFunctionException);

			if (postSelectionProtocolTransactionFunctionMethodResult.isTestSkipped()) {
				return;
			}
		}

		if (aSelectedProtocolTransactionConsumer != null) {
			BCsAssert.assertMethodCall(
					() -> aSelectedProtocolTransactionConsumer.accept(transactionId),
					aExpectedSelectedProtocolTransactionConsumerException);
		}
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassModificationCarModelBrowseView(BCcDataId, BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolMassModificationCarModelBrowseView() {

		BCiProtocolMassModificationCarModelTestParameter protocolMassModificationCarModelTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassModificationCarModelTestParameter();

		testBrowseViewMethod(
				aDataFilter -> protocolMassOperationFacade.getProtocolMassModificationCarModelBrowseView(
						protocolMassModificationCarModelTestParameter.getProtocolMassOperationId(),
						null,
						aDataFilter),
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.CAR_MODEL_NAME,
				protocolMassModificationCarModelTestParameter.getExpectedProtocolMassModificationCarModelCount(),
				protocolMassModificationCarModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolMassModificationCarModelBrowseExportAsyncProcess(BCcDataId, BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolMassModificationCarModelBrowseExportAsyncProcess() {

		BCiProtocolMassModificationCarModelTestParameter protocolMassModificationCarModelTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassModificationCarModelTestParameter();

		testBrowseExportAsyncMethod(
				aDataFilter -> protocolMassOperationFacade.getProtocolMassModificationCarModelBrowseExportAsyncProcess(
						protocolMassModificationCarModelTestParameter.getProtocolMassOperationId(),
						null,
						aDataFilter),
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_MODIFICATION_CAR_MODEL_FLAT_ITEM_OTO.class,
				protocolMassModificationCarModelTestParameter.getExpectedExceptions());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#modifyProtocolMassModificationCarModelUpdateRule(BCcDataId, BCcDataId, BCcDataId, BCnProtocolMassModificationCarModelUpdateRule)}
	 */
	@Test
	public void testModifyProtocolMassModificationCarModelUpdateRule() {

		BCiProtocolMassModificationCarModelTestParameter protocolMassModificationCarModelTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassModificationCarModelTestParameter();

		BCcDataId protocolMassOperationId = protocolMassModificationCarModelTestParameter.getProtocolMassOperationId();
		BCcDataId protocolMassModificationCarModelId = protocolMassModificationCarModelTestParameter.getProtocolMassModificationCarModelId();
		BCnProtocolMassModificationCarModelUpdateRule newUpdateRule = protocolMassModificationCarModelTestParameter.getCarModelUpdateRule();

		assertProtocolMassModificationCarModelModificationTransactionalOperation(
				protocolMassOperationId,
				protocolMassModificationCarModelId,
				(aTransactionId, aProtocolMassModificationCarModelItemOTO) -> {
					Assert.assertNotNull(aProtocolMassModificationCarModelItemOTO);
					protocolMassOperationFacade.modifyProtocolMassModificationCarModelUpdateRule(
							protocolMassOperationId,
							aProtocolMassModificationCarModelItemOTO.getProtocolMassModificationCarModelId(),
							aTransactionId,
							newUpdateRule);
				},
				aProtocolMassModificationCarModelItemOTO -> {
					Assert.assertNotNull(aProtocolMassModificationCarModelItemOTO);
					Assert.assertNotNull(aProtocolMassModificationCarModelItemOTO.getCarModelUpdateRule());
					Assert.assertEquals(aProtocolMassModificationCarModelItemOTO.getCarModelUpdateRule().getValue(), newUpdateRule);
				},
				protocolMassModificationCarModelTestParameter.getExpectedExceptions().getExpectedProtocolMassModificationCarModelUpdateRuleModificationException());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#modifyProtocolMassModificationCarModelDiscountBasisType(BCcDataId, BCcDataId, BCcDataId, BCnProtocolMassModificationCarModelDiscountBasisType)} )}
	 */
	@Test
	public void testModifyProtocolMassModificationCarModelDiscountBasisType() {

		BCiProtocolMassModificationCarModelTestParameter protocolMassModificationCarModelTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassModificationCarModelTestParameter();

		BCcDataId protocolMassOperationId = protocolMassModificationCarModelTestParameter.getProtocolMassOperationId();
		BCcDataId protocolMassModificationCarModelId = protocolMassModificationCarModelTestParameter.getProtocolMassModificationCarModelId();
		BCnProtocolMassModificationCarModelDiscountBasisType newDiscountBasisType =
				protocolMassModificationCarModelTestParameter.getDiscountBasisType();

		assertProtocolMassModificationCarModelModificationTransactionalOperation(
				protocolMassOperationId,
				protocolMassModificationCarModelId,
				(aTransactionId, aProtocolMassModificationCarModelItemOTO) -> {
					Assert.assertNotNull(aProtocolMassModificationCarModelItemOTO);
					protocolMassOperationFacade.modifyProtocolMassModificationCarModelDiscountBasisType(
							protocolMassOperationId,
							aProtocolMassModificationCarModelItemOTO.getProtocolMassModificationCarModelId(),
							aTransactionId,
							newDiscountBasisType);
				},
				aProtocolMassModificationCarModelItemOTO -> {
					Assert.assertNotNull(aProtocolMassModificationCarModelItemOTO);
					Assert.assertNotNull(aProtocolMassModificationCarModelItemOTO.getCarModelUpdateRule());
					Assert.assertEquals(aProtocolMassModificationCarModelItemOTO.getDiscountBasisType().getValue(), newDiscountBasisType);
				},
				protocolMassModificationCarModelTestParameter.getExpectedExceptions().getExpectedProtocolMassModificationCarModelDiscountBasisTypeModificationException());
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#modifyProtocolMassModificationCarModelDiscount(BCcDataId, BCcDataId, BCcDataId, BigDecimal)}
	 */
	@Test
	public void testModifyProtocolMassModificationCarModelDiscount() {

		BCiProtocolMassModificationCarModelTestParameter protocolMassModificationCarModelTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassModificationCarModelTestParameter();

		BCcDataId protocolMassOperationId = protocolMassModificationCarModelTestParameter.getProtocolMassOperationId();
		BCcDataId protocolMassModificationCarModelId = protocolMassModificationCarModelTestParameter.getProtocolMassModificationCarModelId();
		BigDecimal newDiscount = protocolMassModificationCarModelTestParameter.getDiscount();

		assertProtocolMassModificationCarModelModificationTransactionalOperation(
				protocolMassOperationId,
				protocolMassModificationCarModelId,
				(aTransactionId, aProtocolMassModificationCarModelItemOTO) -> {
					Assert.assertNotNull(aProtocolMassModificationCarModelItemOTO);
					protocolMassOperationFacade.modifyProtocolMassModificationCarModelDiscount(
							protocolMassOperationId,
							protocolMassModificationCarModelId,
							aTransactionId,
							newDiscount);
				},
				aProtocolMassModificationCarModelItemOTO -> {
					Assert.assertNotNull(aProtocolMassModificationCarModelItemOTO);
					Assert.assertNotNull(aProtocolMassModificationCarModelItemOTO.getCarModelUpdateRule());
					Assert.assertTrue(BCsCommonUtils.bigDecimalsEqual(
							aProtocolMassModificationCarModelItemOTO.getDiscount().getValue(),
							newDiscount));
				},
				protocolMassModificationCarModelTestParameter.getExpectedExceptions().getExpectedProtocolMassModificationCarModelDiscountModificationException());
	}

	private void assertProtocolMassModificationCarModelModificationTransactionalOperation(
			BCcDataId aProtocolMassOperationId,
			BCcDataId aProtocolMassModificationCarModelId,
			BiConsumer<BCcDataId, BCiProtocolMassModificationCarModelItemOTO> aModifier,
			Consumer<BCiProtocolMassModificationCarModelItemOTO> aAsserter,
			Class<?> aExpectedException) {

		boolean isSuccess = assertProtocolMassModificationCarModelTransactionalOperation(aDataId -> {

			BCiProtocolMassModificationCarModelBrowseViewOTO protocolMassModificationCarModelBrowseViewOTO =
					protocolMassOperationFacade.getProtocolMassModificationCarModelBrowseView(
							aProtocolMassOperationId,
							aDataId,
							BCsFilterUtils.createFilter());
			Assert.assertNotNull(protocolMassModificationCarModelBrowseViewOTO);

			BCiProtocolMassModificationCarModelItemOTO protocolMassModificationCarModelItemOTO = protocolMassModificationCarModelBrowseViewOTO.getData()
					.stream().filter(e -> BCsObjectUtils.objectsEqual(e.getProtocolMassModificationCarModelId(), aProtocolMassModificationCarModelId))
					.findFirst()
					.orElse(null);

			BCiMethodCallResult<Void> methodCallResult = BCsAssert.assertMethodCall(
					() -> aModifier.accept(aDataId, protocolMassModificationCarModelItemOTO),
					aExpectedException);
			if (methodCallResult.isTestSkipped()) {
				return false;
			}
			protocolMassModificationCarModelBrowseViewOTO = protocolMassOperationFacade.getProtocolMassModificationCarModelBrowseView(
					aProtocolMassOperationId,
					aDataId,
					BCsFilterUtils.createFilter());

			BCiProtocolMassModificationCarModelItemOTO resultItemOTO = protocolMassModificationCarModelBrowseViewOTO.getData()
					.stream().filter(e -> BCsObjectUtils.objectsEqual(e.getProtocolMassModificationCarModelId(), aProtocolMassModificationCarModelId))
					.findFirst()
					.orElse(null);

			aAsserter.accept(resultItemOTO);

			return true;
		}, aProtocolMassOperationId);

		if (isSuccess) {
			BCiProtocolMassModificationCarModelBrowseViewOTO protocolMassModificationCarModelBrowseViewOTO =
					protocolMassOperationFacade.getProtocolMassModificationCarModelBrowseView(
							aProtocolMassOperationId,
							null,
							BCsFilterUtils.createFilter());
			Assert.assertNotNull(protocolMassModificationCarModelBrowseViewOTO);

			BCiProtocolMassModificationCarModelItemOTO protocolMassModificationCarModelItemOTO =
					protocolMassModificationCarModelBrowseViewOTO.getData().stream()
							.filter(e -> BCsObjectUtils.objectsEqual(e.getProtocolMassModificationCarModelId(), aProtocolMassModificationCarModelId))
							.findFirst()
							.orElse(null);
			aAsserter.accept(protocolMassModificationCarModelItemOTO);
		}
	}

	private boolean assertProtocolMassModificationCarModelTransactionalOperation(
			Function<BCcDataId, Boolean> aTransactionOperation,
			BCcDataId aProtocolMassModificationCarModelId) {

		BCiProtocolMassModificationCarModelTestParameter protocolMassModificationCarModelTestParameter =
				protocolMassOperationFacadeTestParameter.getProtocolMassModificationCarModelTestParameter();

		BCiMethodCallResult<BCcDataId> startTransactionMethodCall = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.startProtocolMassModificationCarModelTransaction(
						protocolMassModificationCarModelTestParameter.getProtocolMassOperationId()
				),
				protocolMassModificationCarModelTestParameter.getExpectedExceptions().getExpectedProtocolMassModificationCarModelDataModificationException());

		if (startTransactionMethodCall.isTestSkipped()) {
			return false;
		}

		BCcDataId transactionId = startTransactionMethodCall.getResult();
		Assert.assertNotNull(transactionId);

		Boolean result = aTransactionOperation.apply(transactionId);
		if (!Boolean.TRUE.equals(result)) {
			return false;
		}

		BCiMethodCallResult<BCiProtocolMassOperationModificationResultOTO> methodCallResult = BCsAssert.assertMethodCall(
				() -> protocolMassOperationFacade.commitProtocolMassModificationCarModelTransaction(
						aProtocolMassModificationCarModelId,
						transactionId),
				protocolMassModificationCarModelTestParameter.getExpectedExceptions().getExpectedProtocolMassModificationCarModelDataModificationException());

		if (methodCallResult.isTestSkipped()) {
			return false;
		}

		Assert.assertNotNull(methodCallResult.getResult());

		return true;
	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolModificationDescriptorCarModelBrowseView(BCcDataId, BCiDataFilterITO)}
	 */
	@Test
	public void testGetProtocolModificationDescriptorCarModelBrowseView() {

		BCiProtocolModificationDescriptorTestParameter testParameter = protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		testBrowseViewMethod(
				(dataFilter) -> protocolMassOperationFacade.getProtocolModificationDescriptorCarModelBrowseView(
						testParameter.getProtocolModificationDescriptorId(),
						dataFilter),
				null,
				null,
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ID,
				testParameter.getExpectedProtocolModificationDescriptorCarModelCount(),
				testParameter.getExpectedExceptions().getExpectedProtocolModificationDescriptorCarModelBrowseViewException());

	}

	/**
	 * Tests {@link BCiProtocolMassOperationFacade#getProtocolModificationDescriptorCarModelBrowseExportAsyncProcess(BCcDataId, BCiExportDataFilterITO)}
	 */
	@Test
	public void testGetProtocolModificationDescriptorCarModelBrowseExportAsyncProcess() {

		BCiProtocolModificationDescriptorTestParameter testParameter = protocolMassOperationFacadeTestParameter.getProtocolModificationDescriptorTestParameter();

		testBrowseExportAsyncMethod(
				(dataFilter) -> protocolMassOperationFacade.getProtocolModificationDescriptorCarModelBrowseExportAsyncProcess(
						testParameter.getProtocolModificationDescriptorId(),
						dataFilter),
				null,
				List.of(
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ID,
						BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MODIFICATION_DESCRIPTOR_CAR_MODEL_ITEM_OTO.CAR_MODEL_UPDATE_RULE),
				testParameter.getExpectedExceptions().getExpectedProtocolModificationDescriptorCarModelExportException()
		);

	}

}
