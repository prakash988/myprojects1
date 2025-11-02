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
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.common.util.exception.BCxValidationException;
import com.bcpraha.prj.psafs.bl.common.car.BCnCarModelAttributeType;
import com.bcpraha.prj.psafs.bl.common.customer.BCnCustomerContractConditionTemplateType;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;
import com.bcpraha.prj.psafs.bl.facade.to.admin.BCnCarModelAttributeAssignmentType;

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

		BCiCarModelSetExpectedExceptions noCarModelSetExpectedExceptions = new BCcCarModelSetExpectedExceptions(null);
		BCiCarModelSetExpectedExceptions accessDeniedCarModelSetExpectedExceptions = new BCcCarModelSetExpectedExceptions(AccessDeniedException.class);

		BCiCarModelSetExpectedExceptions wrongMandantForModelSetExpectedExceptions = new BCcCarModelSetExpectedExceptions(
				null,
				null,
				AccessDeniedException.class,
				null,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class,
				AccessDeniedException.class);

		/* test data */
		List<BCcDataId> carModelIdListForPeugeot = Stream.of(
				BCsFacadeTestUtils.createCarModelId(10101L),
				BCsFacadeTestUtils.createCarModelId(10102L),
				BCsFacadeTestUtils.createCarModelId(10103L),
				BCsFacadeTestUtils.createCarModelId(10104L)).collect(Collectors.toList());

		String nextPeugeotCarModelCode = "2018-M-P00015";
		String nextPeugeotCarModelSetCode = "2018-M-P004";
		String nextCitroenCarModelCode = "2018-M-C00002";
		String nextCitroenCarModelSetCode = "2018-M-C001";

		List<BCiCarModelAttributeTestParameter> peugeotCarModelAttributeTestParameterList = Stream.of(new BCcCarModelAttributeTestParameter(
				BCnCarModelAttributeAssignmentType.INCLUDE,
				BCnCarModelAttributeType.BODY,
				"A5")).collect(Collectors.toList());

		List<BCiCarModelAttributeTestParameter> citroenCarModelAttributeTestParameterList = Stream.of(new BCcCarModelAttributeTestParameter(
				BCnCarModelAttributeAssignmentType.INCLUDE,
				BCnCarModelAttributeType.BODY, "A5", "A3", "B3")).collect(Collectors.toList());

		// [0]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						new BCcCarModelSetConditionTemplateTestParameter(
								BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
								Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
						noCarModelSetExpectedExceptions)));

		// [1]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						null,
						noCarModelSetExpectedExceptions)));

		// [2]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						null,
						noCarModelSetExpectedExceptions)));

		// [3]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_CITROEN,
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
						0,
						null,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						null,
						wrongMandantForModelSetExpectedExceptions)));

		// KAM

		// [4]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// [5]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10201L),
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// MANAGEMENT

		// [6]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.TEKEDERELI_PEUGEOT,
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
								false),
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						new ArrayList<>(Arrays.asList(
								BCsFacadeTestUtils.createCarModelId(10105L),
								BCsFacadeTestUtils.createCarModelId(10106L),
								BCsFacadeTestUtils.createCarModelId(10107L),
								BCsFacadeTestUtils.createCarModelId(10108L)
						)),
						new ArrayList<>(Arrays.asList(
								BCsFacadeTestUtils.createCarModelId(10108L),
								BCsFacadeTestUtils.createCarModelId(10107L)
						)),
						false,
						null,
						new BCcCarModelSetExpectedExceptions(
								null,
								null,
								null,
								BCxValidationException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null))));

		// [7]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.TEKEDERELI_CITROEN,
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
						0,
						null,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						null,
						wrongMandantForModelSetExpectedExceptions)));

		// BACK_OFFICE

		// [8]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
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
										Collections.singletonList(
												new BCcCarModelAttributeTestParameter(
														BCnCarModelAttributeAssignmentType.INCLUDE,
														BCnCarModelAttributeType.BODY,
														"1C"))),
								false),
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						Stream.of(
								BCsFacadeTestUtils.createCarModelId(10109L),
								BCsFacadeTestUtils.createCarModelId(10110L),
								BCsFacadeTestUtils.createCarModelId(10111L),
								BCsFacadeTestUtils.createCarModelId(10112L),
								BCsFacadeTestUtils.createCarModelId(10113L))
								.collect(Collectors.toList()),
						Stream.of(
								BCsFacadeTestUtils.createCarModelId(10110L),
								BCsFacadeTestUtils.createCarModelId(10111L),
								BCsFacadeTestUtils.createCarModelId(10112L),
								BCsFacadeTestUtils.createCarModelId(10113L))
								.collect(Collectors.toList()),
						false,
						null,
						new BCcCarModelSetExpectedExceptions(
								null,
								null,
								null,
								BCxValidationException.class,
								AccessDeniedException.class,
								AccessDeniedException.class,
								null,
								null))));

		// [9]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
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
						0,
						null,
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						null,
						wrongMandantForModelSetExpectedExceptions)));

		// HEAD OF KAM

		// [10]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// [11]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.MANNS_CITROEN,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10201L),
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// HEAD_OF_B2B_SMALL_FLEET

		// [12]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// [13]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10201L),
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// B2B

		// [14]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// [15]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10201L),
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// DEALER

		// [16]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P0005",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// [17]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10201L),
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						citroenCarModelAttributeTestParameterList,
						nextCitroenCarModelCode,
						"2018-M-C00001",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextCitroenCarModelSetCode,
						"2018-M-C001",
						new ArrayList<>(),
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// CUSTOMER

		// [18]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.BERGMANN_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// [19]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.WERNER_PEUGEOT,
				new BCcCarModelTestParameter(
						null,
						20,
						BCsFacadeTestUtils.createCarModelId(10201L),
						BCsFacadeTestUtils.createExternalCarLineId(1001L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						accessDeniedExpectedExceptions),
				new BCcCarModelSetTestParameter(
						0,
						BCsFacadeTestUtils.createCarModelSetId(1L),
						nextPeugeotCarModelSetCode,
						"2018-M-P001",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						null,
						accessDeniedCarModelSetExpectedExceptions)));

		// [20]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						new BCcCarModelSetConditionTemplateTestParameter(
								BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
								Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
						noCarModelSetExpectedExceptions)));

		// [21]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						new BCcCarModelSetConditionTemplateTestParameter(
								BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
								Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
						noCarModelSetExpectedExceptions)));

		// [22]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						new BCcCarModelSetConditionTemplateTestParameter(
								BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
								Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
						noCarModelSetExpectedExceptions)));

		// [23]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						new BCcCarModelSetConditionTemplateTestParameter(
								BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
								Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
						noCarModelSetExpectedExceptions)));

		// [24]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						new BCcCarModelSetConditionTemplateTestParameter(
								BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
								Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
						noCarModelSetExpectedExceptions)));

		// [25]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						new BCcCarModelSetConditionTemplateTestParameter(
								BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
								Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
						noCarModelSetExpectedExceptions)));

		// [26]
		parameterBag.add(new BCcCarModelFacadeTestParameter(
				BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
						5,
						BCsFacadeTestUtils.createCarModelId(10104L),
						BCsFacadeTestUtils.createExternalCarLineId(9L),
						peugeotCarModelAttributeTestParameterList,
						nextPeugeotCarModelCode,
						"2018-M-P00004",
						noExpectedExceptions),
				new BCcCarModelSetTestParameter(
						4,
						BCsFacadeTestUtils.createCarModelSetId(2L),
						nextPeugeotCarModelSetCode,
						"2018-M-P002",
						carModelIdListForPeugeot,
						new ArrayList<>(),
						true,
						new BCcCarModelSetConditionTemplateTestParameter(
								BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
								Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
						noCarModelSetExpectedExceptions)));

		// [27]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
								5,
								BCsFacadeTestUtils.createCarModelId(10104L),
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelSetTestParameter(
								4,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								new BCcCarModelSetConditionTemplateTestParameter(
										BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
										Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
								noCarModelSetExpectedExceptions)));

		// [28]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
								5,
								BCsFacadeTestUtils.createCarModelId(10104L),
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelSetTestParameter(
								4,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								new BCcCarModelSetConditionTemplateTestParameter(
										BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
										Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
								noCarModelSetExpectedExceptions)));

		// [29]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
								5,
								BCsFacadeTestUtils.createCarModelId(10104L),
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelSetTestParameter(
								4,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								new BCcCarModelSetConditionTemplateTestParameter(
										BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
										Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
								noCarModelSetExpectedExceptions)));

		// [30]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
								5,
								BCsFacadeTestUtils.createCarModelId(10104L),
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelSetTestParameter(
								4,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								new BCcCarModelSetConditionTemplateTestParameter(
										BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
										Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
								noCarModelSetExpectedExceptions)));

		// [31]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
								5,
								BCsFacadeTestUtils.createCarModelId(10104L),
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelSetTestParameter(
								4,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								new BCcCarModelSetConditionTemplateTestParameter(
										BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
										Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
								noCarModelSetExpectedExceptions)));

		// [32]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
								5,
								BCsFacadeTestUtils.createCarModelId(10104L),
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelSetTestParameter(
								4,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								new BCcCarModelSetConditionTemplateTestParameter(
										BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
										Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
								noCarModelSetExpectedExceptions)));

		// [33]
		parameterBag.add(
				new BCcCarModelFacadeTestParameter(
						BCsTestUserHelper.SUPERVISOR_PEUGEOT,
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
								5,
								BCsFacadeTestUtils.createCarModelId(10104L),
								BCsFacadeTestUtils.createExternalCarLineId(9L),
								peugeotCarModelAttributeTestParameterList,
								nextPeugeotCarModelCode,
								"2018-M-P00004",
								noExpectedExceptions),
						new BCcCarModelSetTestParameter(
								4,
								BCsFacadeTestUtils.createCarModelSetId(2L),
								nextPeugeotCarModelSetCode,
								"2018-M-P002",
								carModelIdListForPeugeot,
								new ArrayList<>(),
								true,
								new BCcCarModelSetConditionTemplateTestParameter(
										BCnCustomerContractConditionTemplateType.CAR_MODEL_SET_PEU_1,
										Collections.singletonList(BCsFacadeTestUtils.createCustomerContractTypeId(1L))),
								noCarModelSetExpectedExceptions)));

		return parameterBag.getData();
	}
}
