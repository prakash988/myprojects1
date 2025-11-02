package com.bcpraha.prj.psafs.bl.facade.admin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.filter.BCiAbstractFilterNode;
import com.bcpraha.common.test.param.BCcExpectedExceptions;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiExpectedExceptions;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.filter.BCcFilterLogicalNode;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.common.util.filter.BCsFilterUtils;
import com.bcpraha.prj.psafs.bl.common.BCxInvalidDataException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelAttributeAssignmentType;
import com.bcpraha.prj.psafs.bl.facade.to.common.metadata.BCcgFacadeTOMetadata;

/**
 * <p>
 * Title: {@link BCsCarModelFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: Car Model test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Tomas Zvara
 * @version $Rev$
 * @date 31.5.2018 12:51
 */
public final class BCsCarModelFacadeTestParameterProvider {

	/**
	 * @return Test parameters
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		/* exceptions */

		BCiCarModelExpectedExceptions noExpectedExceptions = new BCcCarModelExpectedExceptions(null);
		BCiCarModelExpectedExceptions accessDeniedExpectedExceptions = new BCcCarModelExpectedExceptions(AccessDeniedException.class);
		BCiCarModelExpectedExceptions readOnlyCarModelExpectedExceptions = new BCcCarModelExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);
		BCcExpectedExceptions readOnlyCarModelVersionExpectedExceptions = new BCcExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		BCiCarModelSetExpectedExceptions noCarModelSetExpectedExceptions = new BCcCarModelSetExpectedExceptions(null);
		BCiCarModelSetExpectedExceptions accessDeniedCarModelSetExpectedExceptions = new BCcCarModelSetExpectedExceptions(AccessDeniedException.class);
		BCiCarModelSetExpectedExceptions readOnlyCarModelSetExpectedExceptions = new BCcCarModelSetExpectedExceptions(
				null,
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		BCiCarModelSetExpectedExceptions usedCarModelSetExpectedExceptions = new BCcCarModelSetExpectedExceptions(
				null,
				null,
				null,
				null,
				BCxInvalidDataException.class,
				AccessDeniedException.class,
				null,
				null,
				null);

		BCiExpectedExceptions capReferenceExpectedExceptions = new BCcExpectedExceptions(
				null,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		BCcDataId marketId = BCsFacadeTestUtils.createMarketId(2L);
		BCcDataId peugeotMandantId = BCsFacadeTestUtils.createMandantId(1L);
		BCcDataId citroenMandantId = BCsFacadeTestUtils.createMandantId(2L);

		/* test data */
		List<BCcDataId> carModelIdListForPeugeot = Stream.of(
				BCsFacadeTestUtils.createCarModelId(10101L),
				BCsFacadeTestUtils.createCarModelId(10102L),
				BCsFacadeTestUtils.createCarModelId(10103L),
				BCsFacadeTestUtils.createCarModelId(10104L)).collect(Collectors.toList());

		String nextPeugeotCarModelCode = "2018-M-DE-P00015";
		String nextPeugeotCarModelSetCode = "2018-M-DE-P004";
		String nextCitroenCarModelCode = "2018-M-DE-C00002";
		String nextCitroenCarModelSetCode = "2018-M-DE-C001";

		List<BCiCarModelAttributeTestParameter> peugeotCarModelAttributeTestParameterList = Stream.of(new BCcCarModelAttributeTestParameter(
				BCnCarModelAttributeAssignmentType.INCLUDE,
				BCnCarModelAttributeType.BODY,
				"A5")).collect(Collectors.toList());

		List<BCiCarModelAttributeTestParameter> citroenCarModelAttributeTestParameterList = Stream.of(new BCcCarModelAttributeTestParameter(
				BCnCarModelAttributeAssignmentType.INCLUDE,
				BCnCarModelAttributeType.BODY, "A5", "A3", "B3")).collect(Collectors.toList());

		/* Filter conditions */

		BCcFilterLogicalNode carModelFilterCondition = BCsFilterUtils.createAnd();

		carModelFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_BODY_CONDITION,
				BCnComparisonOperator.IS_NULL,
				null));
		carModelFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_DESIGN_CONDITION,
				BCnComparisonOperator.IS_NULL,
				null));
		carModelFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_ENGINE_CONDITION,
				BCnComparisonOperator.IS_NULL,
				null));
		carModelFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_FUEL_TYPE_CONDITION,
				BCnComparisonOperator.IS_NULL,
				null));
		carModelFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_GEAR_BOX_CONDITION,
				BCnComparisonOperator.IS_NULL,
				null));
		carModelFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_YEAR_CONDITION,
				BCnComparisonOperator.IS_NULL,
				null));
		carModelFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.COUNTRY_CONDITION,
				BCnComparisonOperator.IS_NULL,
				null));
		carModelFilterCondition.getChildList().add(BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CUSTOMER_SEGMENT_CONDITION,
				BCnComparisonOperator.IS_NULL,
				null));

		BCiAbstractFilterNode carModelFilterCondition2 = BCsFilterUtils.createCondition(
				BCcgFacadeTOMetadata.ADMIN_CAR_MODEL_ITEM_OTO.CAR_MODEL_CODE,
				BCnComparisonOperator.EQUALS,
				"2018-M-P00004");

		// [0]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(12L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A0"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A1"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								true),
						carModelFilterCondition,
						13,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						true,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(21001L),
						BCsFacadeTestUtils.createCarModelVersionId(1L),
						1,
						new BCcExpectedExceptions(null)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						marketId, peugeotMandantId, nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						noCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(2L),
						capReferenceExpectedExceptions)));

		// [1]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(12L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A0"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A0"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								true),
						carModelFilterCondition,
						13,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(null)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						noCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(1L),
						capReferenceExpectedExceptions)));

		// [2]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(12L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A0"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A1"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1D"))),
								true),
						carModelFilterCondition,
						13,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(12L),
						34,
						new BCcExpectedExceptions(null)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						noCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(1000912L),
						capReferenceExpectedExceptions)));

		// [3]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(1017L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A0"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Collections.singletonList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								false),
						carModelFilterCondition,
						13,
						null,
						marketId,
						citroenMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						false,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(13L),
						34,
						new BCcExpectedExceptions(null)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						citroenMandantId,
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						usedCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(1000913L),
						capReferenceExpectedExceptions)));

		// KAM

		// [4]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						readOnlyCarModelExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(15L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						readOnlyCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(440L),
						capReferenceExpectedExceptions)));

		// [5]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10201L),
						marketId,
						citroenMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						true,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						readOnlyCarModelExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(16L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						citroenMandantId,
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						readOnlyCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(1000914L),
						capReferenceExpectedExceptions)));

		// BACK_OFFICE

		// [6]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						readOnlyCarModelExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						readOnlyCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(322L),
						capReferenceExpectedExceptions)));

		// [7]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						null,
						marketId,
						citroenMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						false,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						readOnlyCarModelExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						citroenMandantId,
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						readOnlyCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(1000915L),
						capReferenceExpectedExceptions)));

		// HEAD OF KAM

		// [8]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						readOnlyCarModelExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						readOnlyCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(360L),
						capReferenceExpectedExceptions)));

		// [9]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.MANNS_CITROEN,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10201L),
						marketId,
						citroenMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						true,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						readOnlyCarModelExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						citroenMandantId,
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						readOnlyCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(1000915L),
						capReferenceExpectedExceptions)));

		// HEAD_OF_B2B_SMALL_FLEET

		// [10]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						readOnlyCarModelExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						readOnlyCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(480L),
						capReferenceExpectedExceptions)));

		// [11]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10201L),
						marketId,
						citroenMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						false,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						readOnlyCarModelExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						citroenMandantId,
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						readOnlyCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(1000916L),
						capReferenceExpectedExceptions)));

		// B2B

		// [12]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						readOnlyCarModelExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						readOnlyCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(494L),
						capReferenceExpectedExceptions)));

		// [13]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10201L),
						marketId,
						citroenMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						false,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						readOnlyCarModelExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						citroenMandantId,
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						readOnlyCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(1000917L),
						capReferenceExpectedExceptions)));

		// [14]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10201L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						false,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						new BCcCarModelExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(AccessDeniedException.class)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						peugeotMandantId,
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						new BCcCarModelSetExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(199L),
						new BCcExpectedExceptions(
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class))));

		// [15]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10201L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						false,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						new BCcCarModelExpectedExceptions(
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null)),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						readOnlyCarModelVersionExpectedExceptions),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						peugeotMandantId,
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						new BCcCarModelSetExpectedExceptions(
								null,
								null,
								null,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								AccessDeniedException.class)),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(222L),
						capReferenceExpectedExceptions)));

		// DEALER

		// [16]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false, nextPeugeotCarModelCode,
						"2018-M-P0005",
						accessDeniedExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(AccessDeniedException.class)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						accessDeniedCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(AccessDeniedException.class)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(10L),
						new BCcExpectedExceptions(AccessDeniedException.class))));

		// [17]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				new BCcCarModelTestParameter(
						null,
						carModelFilterCondition,
						0,
						BCsFacadeTestUtils.createCarModelId(10201L),
						marketId,
						citroenMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						false,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						accessDeniedExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(AccessDeniedException.class)),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						marketId,
						citroenMandantId,
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						accessDeniedCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(AccessDeniedException.class)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(1000914L),
						new BCcExpectedExceptions(AccessDeniedException.class))));

		// [18]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(12L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A1"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A1"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								false),
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false, nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(null)), new BCcCarModelSetTestParameter(
				8,
				BCsFacadeTestUtils.createCarModelSetId(2L),
				marketId,
				peugeotMandantId,
				nextPeugeotCarModelSetCode,
				"2018-M-P002",
				carModelIdListForPeugeot,
				new ArrayList<>(),
				true,
				noCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(8L),
						capReferenceExpectedExceptions)));

		// [19]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(12L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A1"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A1"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								false),
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(null)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						noCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(7L),
						capReferenceExpectedExceptions)));

		// [20]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(12L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A*"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A0"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								false),
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(null)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						noCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(6L),
						capReferenceExpectedExceptions)));

		// [21]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(12L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A*"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A0"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								false),
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(null)), new BCcCarModelSetTestParameter(
				8,
				BCsFacadeTestUtils.createCarModelSetId(2L),
				marketId,
				peugeotMandantId,
				nextPeugeotCarModelSetCode,
				"2018-M-P002",
				carModelIdListForPeugeot,
				new ArrayList<>(),
				true,
				noCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(5L),
						capReferenceExpectedExceptions)));

		// [22]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(12L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A*"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Collections.singletonList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								false),
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(null)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						noCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(16L),
						capReferenceExpectedExceptions)));

		// [23]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(12L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A*"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Collections.singletonList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								false),
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(null)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						noCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(26L),
						capReferenceExpectedExceptions)));

		// [24]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				new BCcCarModelTestParameter(
						new BCcValidateCarModelSetTestParameter(
								BCsFacadeTestUtils.createExternalCarLineId(12L),
								Arrays.asList(
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A*"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C")),
										Arrays.asList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.EXCLUDE,
														BCnCarModelAttributeType.MODEL_YEAR,
														"A*"),
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								false),
						carModelFilterCondition2,
						1,
						BCsFacadeTestUtils.createCarModelId(10104L),
						marketId,
						peugeotMandantId,
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						false,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelVersionTestParameter(
						BCsFacadeTestUtils.createCarModelId(10501L),
						BCsFacadeTestUtils.createCarModelVersionId(11L),
						34,
						new BCcExpectedExceptions(null)),
				new BCcCarModelSetTestParameter(
						8,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						marketId,
						peugeotMandantId,
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						noCarModelSetExpectedExceptions),
				new BCcCarModelHistoryTestParameter(
						BCsFacadeTestUtils.createCarModelId(10104L),
						0,
						new BCcExpectedExceptions(null)),
				new BCcCapReferenceTestParameter(
						0,
						BCsFacadeTestUtils.createExternalCarModelVersionId(33L),
						capReferenceExpectedExceptions)));

		// [25]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcCarModelTestParameter(
								new BCcValidateCarModelSetTestParameter(
										BCsFacadeTestUtils.createExternalCarLineId(12L),
										Arrays.asList(
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.EXCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A*"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C")),
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A0"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C")),
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A1"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C"))),
										true),
								carModelFilterCondition2,
								1,
								BCsFacadeTestUtils.createCarModelId(10104L),
								marketId,
								peugeotMandantId,
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								false,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelVersionTestParameter(
								BCsFacadeTestUtils.createCarModelId(10501L),
								BCsFacadeTestUtils.createCarModelVersionId(11L),
								34,
								new BCcExpectedExceptions(null)),
						new BCcCarModelSetTestParameter(
								8,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								marketId, peugeotMandantId, nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								noCarModelSetExpectedExceptions),
						new BCcCarModelHistoryTestParameter(
								BCsFacadeTestUtils.createCarModelId(10104L),
								0,
								new BCcExpectedExceptions(null)),
						new BCcCapReferenceTestParameter(
								0,
								BCsFacadeTestUtils.createExternalCarModelVersionId(36L),
								capReferenceExpectedExceptions)));

		// [26]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcCarModelTestParameter(
								new BCcValidateCarModelSetTestParameter(
										BCsFacadeTestUtils.createExternalCarLineId(12L),
										Arrays.asList(
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A*"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C")),
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.EXCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A*"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C"))),
										true),
								carModelFilterCondition,
								13,
								BCsFacadeTestUtils.createCarModelId(10104L),
								marketId,
								peugeotMandantId,
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								true,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelVersionTestParameter(
								BCsFacadeTestUtils.createCarModelId(10501L),
								BCsFacadeTestUtils.createCarModelVersionId(11L),
								34,
								new BCcExpectedExceptions(null)),
						new BCcCarModelSetTestParameter(
								8,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								marketId, peugeotMandantId, nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								noCarModelSetExpectedExceptions),
						new BCcCarModelHistoryTestParameter(
								BCsFacadeTestUtils.createCarModelId(10104L),
								0,
								new BCcExpectedExceptions(null)),
						new BCcCapReferenceTestParameter(
								0,
								BCsFacadeTestUtils.createExternalCarModelVersionId(46L),
								capReferenceExpectedExceptions)));

		// [27]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcCarModelTestParameter(
								new BCcValidateCarModelSetTestParameter(
										BCsFacadeTestUtils.createExternalCarLineId(12L),
										Arrays.asList(
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A*"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C")),
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.EXCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A1"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C"))),
										false),
								carModelFilterCondition2,
								1,
								BCsFacadeTestUtils.createCarModelId(10104L),
								marketId,
								peugeotMandantId,
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								false,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelVersionTestParameter(
								BCsFacadeTestUtils.createCarModelId(10501L),
								BCsFacadeTestUtils.createCarModelVersionId(11L),
								34,
								new BCcExpectedExceptions(null)),
						new BCcCarModelSetTestParameter(
								8,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								marketId, peugeotMandantId, nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								noCarModelSetExpectedExceptions),
						new BCcCarModelHistoryTestParameter(
								BCsFacadeTestUtils.createCarModelId(10104L),
								0,
								new BCcExpectedExceptions(null)),
						new BCcCapReferenceTestParameter(
								0,
								BCsFacadeTestUtils.createExternalCarModelVersionId(56L),
								capReferenceExpectedExceptions)));

		// [28]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcCarModelTestParameter(
								new BCcValidateCarModelSetTestParameter(
										BCsFacadeTestUtils.createExternalCarLineId(12L),
										Arrays.asList(
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A1", "A2"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C")),
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.EXCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A0", "A1"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C"))),
										false),
								carModelFilterCondition2,
								1,
								BCsFacadeTestUtils.createCarModelId(10104L),
								marketId,
								peugeotMandantId,
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								false,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelVersionTestParameter(
								BCsFacadeTestUtils.createCarModelId(10501L),
								BCsFacadeTestUtils.createCarModelVersionId(11L),
								34,
								new BCcExpectedExceptions(null)),
						new BCcCarModelSetTestParameter(
								8,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								marketId,
								peugeotMandantId,
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								noCarModelSetExpectedExceptions),
						new BCcCarModelHistoryTestParameter(
								BCsFacadeTestUtils.createCarModelId(10104L),
								0,
								new BCcExpectedExceptions(null)),
						new BCcCapReferenceTestParameter(
								0,
								BCsFacadeTestUtils.createExternalCarModelVersionId(89L),
								capReferenceExpectedExceptions)));

		// [29]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcCarModelTestParameter(
								new BCcValidateCarModelSetTestParameter(
										BCsFacadeTestUtils.createExternalCarLineId(12L),
										Arrays.asList(
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.CUSTOMER_SEGMENT,
																"CA", "A0"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C")),
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.EXCLUDE,
																BCnCarModelAttributeType.CUSTOMER_SEGMENT,
																"CA", "9T"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C"))),
										false),
								carModelFilterCondition2,
								1,
								BCsFacadeTestUtils.createCarModelId(10104L),
								marketId,
								peugeotMandantId,
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								false,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelVersionTestParameter(
								BCsFacadeTestUtils.createCarModelId(10501L),
								BCsFacadeTestUtils.createCarModelVersionId(11L),
								34,
								new BCcExpectedExceptions(null)),
						new BCcCarModelSetTestParameter(
								8,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								marketId,
								peugeotMandantId,
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								noCarModelSetExpectedExceptions),
						new BCcCarModelHistoryTestParameter(
								BCsFacadeTestUtils.createCarModelId(10104L),
								0,
								new BCcExpectedExceptions(null)),
						new BCcCapReferenceTestParameter(
								0,
								BCsFacadeTestUtils.createExternalCarModelVersionId(99L),
								capReferenceExpectedExceptions)));

		// [30]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcCarModelTestParameter(
								new BCcValidateCarModelSetTestParameter(
										BCsFacadeTestUtils.createExternalCarLineId(12L),
										Arrays.asList(
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A*"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C")),
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.EXCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"B1"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C"))),
										false),
								carModelFilterCondition2,
								1,
								BCsFacadeTestUtils.createCarModelId(10104L),
								marketId,
								peugeotMandantId,
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								false, nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelVersionTestParameter(
								BCsFacadeTestUtils.createCarModelId(10501L),
								BCsFacadeTestUtils.createCarModelVersionId(11L),
								34,
								new BCcExpectedExceptions(null)),
						new BCcCarModelSetTestParameter(
								8,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								marketId,
								peugeotMandantId,
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								noCarModelSetExpectedExceptions),
						new BCcCarModelHistoryTestParameter(
								BCsFacadeTestUtils.createCarModelId(10104L),
								0,
								new BCcExpectedExceptions(null)),
						new BCcCapReferenceTestParameter(
								0,
								BCsFacadeTestUtils.createExternalCarModelVersionId(333L),
								capReferenceExpectedExceptions)));

		// [31]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_GERMANY,
						new BCcCarModelTestParameter(
								new BCcValidateCarModelSetTestParameter(
										BCsFacadeTestUtils.createExternalCarLineId(12L),
										Arrays.asList(
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A1", "A2"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C")),
												Arrays.asList(
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.MODEL_YEAR,
																"A1", "A2"),
														new BCcCarModelAttributeTestParameter(
																BCnCarModelAttributeAssignmentType.INCLUDE,
																BCnCarModelAttributeType.BODY,
																"1C"))),
										false),
								carModelFilterCondition2,
								1,
								BCsFacadeTestUtils.createCarModelId(10104L),
								marketId,
								peugeotMandantId,
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								false,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelVersionTestParameter(
								BCsFacadeTestUtils.createCarModelId(10501L),
								BCsFacadeTestUtils.createCarModelVersionId(11L),
								34,
								new BCcExpectedExceptions(null)),
						new BCcCarModelSetTestParameter(
								8,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								marketId,
								peugeotMandantId,
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								noCarModelSetExpectedExceptions),
						new BCcCarModelHistoryTestParameter(
								BCsFacadeTestUtils.createCarModelId(10104L),
								0,
								new BCcExpectedExceptions(null)),
						new BCcCapReferenceTestParameter(
								0,
								BCsFacadeTestUtils.createExternalCarModelVersionId(345L),
								capReferenceExpectedExceptions)));

		return parameterBag.getData();
	}
}
