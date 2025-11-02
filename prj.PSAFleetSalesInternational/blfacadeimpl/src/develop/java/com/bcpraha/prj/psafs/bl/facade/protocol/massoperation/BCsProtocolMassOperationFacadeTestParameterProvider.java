package com.bcpraha.prj.psafs.bl.facade.protocol.massoperation;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.util.datatype.BCsDateTimeUtils;
import com.bcpraha.common.util.exception.BCxLocalizableException;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCsCommonConsts;
import com.bcpraha.prj.psafs.bl.common.BCsCommonUtils;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelDiscountBasisType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassModificationCarModelUpdateRule;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationContext;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationGroupType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolMassOperationType;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.common.to.common.metadata.BCcgTOMetadata;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.protocol.massoperation.BCnProtocolMassOperationExecutionMode;

/**
 * <p>
 * Title: {@link BCsProtocolMassOperationFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Protocol mass operation facade test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.06.2023 12:46
 */
public class BCsProtocolMassOperationFacadeTestParameterProvider {

	/**
	 * Constructs {@link BCsProtocolMassOperationFacadeTestParameterProvider}}
	 */
	public BCsProtocolMassOperationFacadeTestParameterProvider() {
	}

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {
		BCcTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcFilterLogicalNode protocolMassOperationFilterCondition = BCsFilterUtils.createAnd();

		protocolMassOperationFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.MANDANTS,
				BCnComparisonOperator.EQUALS,
				BCnMandant.PEUGEOT));
		protocolMassOperationFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.OPERATION_GROUP_TYPE,
				BCnComparisonOperator.EQUALS,
				BCnProtocolMassOperationGroupType.PROTOCOL_BASE_CONDITION));
		protocolMassOperationFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgTOMetadata.PROTOCOL_MASSOPERATION_PROTOCOL_MASS_OPERATION_ITEM_OTO.PROMO_CODES,
				BCnComparisonOperator.EQUALS,
				"XA"));

		Date validSince;
		Date validUntil;
		try {
			validSince = BCsCommonUtils.normalizeValidSince(BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-01"));
			validUntil = BCsCommonUtils.normalizeValidUntil(BCsDateTimeUtils.parseDateStringInDefaultFormat("2024-12-31"));
		}
		catch (ParseException ex) {
			throw new IllegalStateException(ex);
		}

		// [0]
		parameterBag.add(new BCcProtocolMassOperationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolMassCreationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createCustomerId(4L),
						null,
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createProtocolTypeId(5001L),
						"protocol_mass_operation_import.xlsx",
						null,
						null,
						new BCcProtocolMassCreationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolMassOperationTestParameter(
						protocolMassOperationFilterCondition,
						BCnProtocolMassOperationContext.PROTOCOL_CREATION,
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createProtocolCreationDescriptorId(101L),
						BCnProtocolMassOperationExecutionMode.IMMEDIATE,
						null,
						2,
						0,
						2,
						null,
						List.of(BCnProtocolMassOperationExecutionMode.IMMEDIATE),
						false,
						List.of("IEPCMC"),
						new BCcProtocolMassOperationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								IllegalStateException.class,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)),
				new BCcProtocolMassModificationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						null,
						"internal comment",
						null,
						null,
						null,
						null,
						null,
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						List.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
						null,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
								: new BCcProtocolMassModificationExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolMassModificationCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(4L),
						BCsFacadeTestUtils.createProtocolMassModificationCarModelId(10501L),
						BCnProtocolMassModificationCarModelUpdateRule.CREATE_OR_REPLACE,
						BCnProtocolMassModificationCarModelDiscountBasisType.CURRENT,
						new BigDecimal(10),
						4,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)
								: new BCcProtocolMassModificationCarModelExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolModificationDescriptorTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						BCsFacadeTestUtils.createProtocolModificationDescriptorId(21L),
						0,
						0,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolModificationDescriptorExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
								: new BCcProtocolModificationDescriptorExpectedExceptions(
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										null,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class)),
				new BCcAvailableProtocolMassModificationProtocolTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						BCsFacadeTestUtils.createProtocolId(401L),
						5,
						3,
						2L,
						new BCcAvailableProtocolMassModificationProtocolExpectedExceptions(AccessDeniedException.class)
				)));

		// [1]
		parameterBag.add(new BCcProtocolMassOperationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolMassCreationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(513L),
						BCsFacadeTestUtils.createCustomerId(2L),
						null,
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createProtocolTypeId(5001L),
						"protocol_mass_operation_import.xlsx",
						null,
						null,
						new BCcProtocolMassCreationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolMassOperationTestParameter(
						protocolMassOperationFilterCondition,
						BCnProtocolMassOperationContext.GLOBAL,
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						null,
						BCsFacadeTestUtils.createProtocolCreationDescriptorId(101L),
						BCnProtocolMassOperationExecutionMode.IMMEDIATE,
						List.of("IEPCMC"),
						2,
						2,
						2,
						null,
						List.of(BCnProtocolMassOperationExecutionMode.IMMEDIATE),
						true,
						null,
						new BCcProtocolMassOperationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								IllegalStateException.class,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)),
				new BCcProtocolMassModificationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(513L),
						BCsFacadeTestUtils.createProtocolMassOperationId(2L),
						"operation name",
						"internal comment",
						null,
						null,
						null,
						null,
						validUntil,
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						List.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
						List.of(
								BCsFacadeTestUtils.createProtocolModificationDescriptorId(21L),
								BCsFacadeTestUtils.createProtocolModificationDescriptorId(22L)),
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
								: new BCcProtocolMassModificationExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolMassModificationCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(4L),
						BCsFacadeTestUtils.createProtocolMassModificationCarModelId(10502L),
						BCnProtocolMassModificationCarModelUpdateRule.REPLACE,
						BCnProtocolMassModificationCarModelDiscountBasisType.ABSOLUTE,
						new BigDecimal(10),
						4,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationCarModelExpectedExceptions(null)
								: new BCcProtocolMassModificationCarModelExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolModificationDescriptorTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(2L),
						BCsFacadeTestUtils.createProtocolModificationDescriptorId(21L),
						2,
						0,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolModificationDescriptorExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
								: new BCcProtocolModificationDescriptorExpectedExceptions(
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										null,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class)),
				new BCcAvailableProtocolMassModificationProtocolTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(2L),
						BCsFacadeTestUtils.createProtocolId(104L),
						12,
						8,
						7L,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcAvailableProtocolMassModificationProtocolExpectedExceptions(null)
								: new BCcAvailableProtocolMassModificationProtocolExpectedExceptions(AccessDeniedException.class)
				)));

		// [2]
		parameterBag.add(new BCcProtocolMassOperationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolMassCreationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(513L),
						BCsFacadeTestUtils.createCustomerId(1L),
						null,
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createProtocolTypeId(5001L),
						"protocol_mass_operation_import.xlsx",
						null,
						null,
						new BCcProtocolMassCreationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolMassOperationTestParameter(
						protocolMassOperationFilterCondition,
						BCnProtocolMassOperationContext.PROTOCOL_MODIFICATION,
						BCsFacadeTestUtils.createProtocolMassOperationId(2L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createProtocolCreationDescriptorId(101L),
						BCnProtocolMassOperationExecutionMode.IMMEDIATE,
						null,
						2,
						1,
						0,
						BCnProtocolMassOperationState.IN_PROCESS,
						List.of(BCnProtocolMassOperationExecutionMode.DELAYED, BCnProtocolMassOperationExecutionMode.IMMEDIATE),
						false,
						List.of("IEPUMC"),
						new BCcProtocolMassOperationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								BCxLocalizableException.class,
								null,
								AccessDeniedException.class)),
				new BCcProtocolMassModificationTestParameter(
						null,
						BCsFacadeTestUtils.createProtocolMassOperationId(3L),
						"operation name",
						"internal comment",
						null,
						validSince,
						validUntil,
						Arrays.asList(BCsFacadeTestUtils.createCustomerId(1002L), BCsFacadeTestUtils.createCustomerId(1003L)),
						null,
						BCnProtocolMassOperationType.ADD_LEASERS,
						List.of(BCnProtocolMassOperationType.ADD_LEASERS, BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE),
						List.of(
								BCsFacadeTestUtils.createProtocolModificationDescriptorId(31L),
								BCsFacadeTestUtils.createProtocolModificationDescriptorId(32L)),
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
								: new BCcProtocolMassModificationExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolMassModificationCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(4L),
						BCsFacadeTestUtils.createProtocolMassModificationCarModelId(10502L),
						BCnProtocolMassModificationCarModelUpdateRule.NONE,
						BCnProtocolMassModificationCarModelDiscountBasisType.ABSOLUTE,
						null,
						4,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationCarModelExpectedExceptions(null)
								: new BCcProtocolMassModificationCarModelExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolModificationDescriptorTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(3L),
						BCsFacadeTestUtils.createProtocolModificationDescriptorId(31L),
						3,
						0,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolModificationDescriptorExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
								: new BCcProtocolModificationDescriptorExpectedExceptions(
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										null,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class)),
				new BCcAvailableProtocolMassModificationProtocolTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(3L),
						BCsFacadeTestUtils.createProtocolId(104L),
						11,
						9,
						8L,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcAvailableProtocolMassModificationProtocolExpectedExceptions(null)
								: new BCcAvailableProtocolMassModificationProtocolExpectedExceptions(AccessDeniedException.class)
				)));

		// [3]
		parameterBag.add(new BCcProtocolMassOperationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolMassCreationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(513L),
						BCsFacadeTestUtils.createCustomerId(3L),
						null,
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createProtocolTypeId(5001L),
						"protocol_mass_operation_import.xlsx",
						null,
						null,
						new BCcProtocolMassCreationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolMassOperationTestParameter(
						protocolMassOperationFilterCondition,
						BCnProtocolMassOperationContext.PROTOCOL_MODIFICATION,
						BCsFacadeTestUtils.createProtocolMassOperationId(3L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createProtocolCreationDescriptorId(101L),
						BCnProtocolMassOperationExecutionMode.DELAYED,
						List.of("DEPUMC"),
						2,
						1,
						0,
						BCnProtocolMassOperationState.READY_FOR_EXECUTION,
						List.of(BCnProtocolMassOperationExecutionMode.DELAYED, BCnProtocolMassOperationExecutionMode.IMMEDIATE),
						true,
						null,
						new BCcProtocolMassOperationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolMassModificationTestParameter(
						null,
						BCsFacadeTestUtils.createProtocolMassOperationId(4L),
						"operation name",
						"internal comment",
						validSince,
						null,
						null,
						null,
						null,
						BCnProtocolMassOperationType.ADD_LEASERS,
						List.of(BCnProtocolMassOperationType.ADD_LEASERS, BCnProtocolMassOperationType.PROTOCOL_VALIDITY_UPDATE),
						List.of(
								BCsFacadeTestUtils.createProtocolModificationDescriptorId(31L),
								BCsFacadeTestUtils.createProtocolModificationDescriptorId(32L)),
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								null,
								null,
								null)
								: new BCcProtocolMassModificationExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolMassModificationCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(4L),
						BCsFacadeTestUtils.createProtocolMassModificationCarModelId(10502L),
						BCnProtocolMassModificationCarModelUpdateRule.TERMINATE,
						null,
						null,
						4,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class,
								null)
								: new BCcProtocolMassModificationCarModelExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolModificationDescriptorTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(3L),
						BCsFacadeTestUtils.createProtocolModificationDescriptorId(31L),
						3,
						0,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolModificationDescriptorExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
								: new BCcProtocolModificationDescriptorExpectedExceptions(
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class,
										null,
										AccessDeniedException.class,
										AccessDeniedException.class,
										AccessDeniedException.class)),
				new BCcAvailableProtocolMassModificationProtocolTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(3L),
						BCsFacadeTestUtils.createProtocolId(104L),
						11,
						9,
						8L,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcAvailableProtocolMassModificationProtocolExpectedExceptions(null)
								: new BCcAvailableProtocolMassModificationProtocolExpectedExceptions(AccessDeniedException.class)
				)));

		// [4]
		parameterBag.add(new BCcProtocolMassOperationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolMassCreationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createCustomerId(1001L),
						null,
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createProtocolTypeId(5001L),
						"protocol_mass_operation_import.xlsx",
						null,
						null,
						new BCcProtocolMassCreationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolMassOperationTestParameter(
						protocolMassOperationFilterCondition,
						BCnProtocolMassOperationContext.PROTOCOL_CREATION,
						BCsFacadeTestUtils.createProtocolMassOperationId(2L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createProtocolCreationDescriptorId(101L),
						BCnProtocolMassOperationExecutionMode.IMMEDIATE,
						List.of("IEPUMC"),
						2,
						0,
						0,
						BCnProtocolMassOperationState.IN_PROCESS,
						List.of(BCnProtocolMassOperationExecutionMode.DELAYED, BCnProtocolMassOperationExecutionMode.IMMEDIATE),
						true,
						null,
						new BCcProtocolMassOperationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								BCxLocalizableException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolMassModificationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						List.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
						null,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
								: new BCcProtocolMassModificationExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolMassModificationCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(4L),
						BCsFacadeTestUtils.createProtocolMassModificationCarModelId(10502L),
						BCnProtocolMassModificationCarModelUpdateRule.TERMINATE,
						null,
						null,
						4,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class,
								null)
								: new BCcProtocolMassModificationCarModelExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolModificationDescriptorTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						BCsFacadeTestUtils.createProtocolModificationDescriptorId(21L),
						0,
						0,
						new BCcProtocolModificationDescriptorExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcAvailableProtocolMassModificationProtocolTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						BCsFacadeTestUtils.createProtocolId(401L),
						5,
						3,
						2L,
						new BCcAvailableProtocolMassModificationProtocolExpectedExceptions(AccessDeniedException.class)
				)));

		// [5]
		parameterBag.add(new BCcProtocolMassOperationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolMassCreationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createCustomerId(1002L),
						null,
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createProtocolTypeId(5001L),
						"protocol_mass_operation_import.xlsx",
						null,
						null,
						new BCcProtocolMassCreationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolMassOperationTestParameter(
						protocolMassOperationFilterCondition,
						BCnProtocolMassOperationContext.PROTOCOL_CREATION,
						BCsFacadeTestUtils.createProtocolMassOperationId(3L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createProtocolCreationDescriptorId(101L),
						BCnProtocolMassOperationExecutionMode.DELAYED,
						null,
						2,
						0,
						0,
						BCnProtocolMassOperationState.READY_FOR_EXECUTION,
						List.of(BCnProtocolMassOperationExecutionMode.DELAYED, BCnProtocolMassOperationExecutionMode.IMMEDIATE),
						false,
						List.of("DEPUMC"),
						new BCcProtocolMassOperationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolMassModificationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						List.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
						null,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
								: new BCcProtocolMassModificationExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolMassModificationCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(4L),
						BCsFacadeTestUtils.createProtocolMassModificationCarModelId(10502L),
						BCnProtocolMassModificationCarModelUpdateRule.TERMINATE,
						null,
						null,
						4,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class,
								null)
								: new BCcProtocolMassModificationCarModelExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolModificationDescriptorTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						BCsFacadeTestUtils.createProtocolModificationDescriptorId(21L),
						0,
						0,
						new BCcProtocolModificationDescriptorExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcAvailableProtocolMassModificationProtocolTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						BCsFacadeTestUtils.createProtocolId(401L),
						5,
						3,
						2L,
						new BCcAvailableProtocolMassModificationProtocolExpectedExceptions(AccessDeniedException.class)
				)));

		// [6]
		parameterBag.add(new BCcProtocolMassOperationFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcProtocolMassCreationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createCustomerId(1003L),
						null,
						BCsFacadeTestUtils.createMandantId(1L),
						BCsFacadeTestUtils.createProtocolTypeId(5001L),
						"protocol_mass_operation_import.xlsx",
						null,
						null,
						new BCcProtocolMassCreationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcProtocolMassOperationTestParameter(
						protocolMassOperationFilterCondition,
						BCnProtocolMassOperationContext.PROTOCOL_CREATION,
						BCsFacadeTestUtils.createProtocolMassOperationId(4L),
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createProtocolCreationDescriptorId(101L),
						BCnProtocolMassOperationExecutionMode.DELAYED,
						List.of("DEPUMC"),
						2,
						0,
						0,
						BCnProtocolMassOperationState.IN_PROCESS,
						List.of(BCnProtocolMassOperationExecutionMode.DELAYED, BCnProtocolMassOperationExecutionMode.IMMEDIATE),
						true,
						null,
						new BCcProtocolMassOperationExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								null,
								null,
								null,
								null,
								AccessDeniedException.class)),
				new BCcProtocolMassModificationTestParameter(
						BCsFacadeTestUtils.createProtocolBaseConditionId(501L),
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						null,
						null,
						null,
						null,
						null,
						null,
						null,
						BCnProtocolMassOperationType.PROTOCOL_UPDATE,
						List.of(BCnProtocolMassOperationType.PROTOCOL_UPDATE),
						null,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)
								: new BCcProtocolMassModificationExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolMassModificationCarModelTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(4L),
						BCsFacadeTestUtils.createProtocolMassModificationCarModelId(10502L),
						BCnProtocolMassModificationCarModelUpdateRule.TERMINATE,
						null,
						null,
						4,
						BCsCommonConsts.IS_PROTOCOL_MASS_MODIFICATION_ENABLED
								? new BCcProtocolMassModificationCarModelExpectedExceptions(
								null,
								null,
								null,
								null,
								null,
								null,
								null,
								IllegalArgumentException.class,
								IllegalArgumentException.class,
								null)
								: new BCcProtocolMassModificationCarModelExpectedExceptions(AccessDeniedException.class)),
				new BCcProtocolModificationDescriptorTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						BCsFacadeTestUtils.createProtocolModificationDescriptorId(21L),
						0,
						0,
						new BCcProtocolModificationDescriptorExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcAvailableProtocolMassModificationProtocolTestParameter(
						BCsFacadeTestUtils.createProtocolMassOperationId(1L),
						BCsFacadeTestUtils.createProtocolId(401L),
						5,
						3,
						2L,
						new BCcAvailableProtocolMassModificationProtocolExpectedExceptions(AccessDeniedException.class)
				)));

		return parameterBag.getData();
	}
}
