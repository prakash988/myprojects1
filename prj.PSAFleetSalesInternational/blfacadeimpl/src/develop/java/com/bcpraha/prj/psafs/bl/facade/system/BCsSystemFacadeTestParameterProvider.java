package com.bcpraha.prj.psafs.bl.facade.system;

import java.util.Iterator;

import org.springframework.security.access.AccessDeniedException;
import org.testng.annotations.DataProvider;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.test.param.BCcTestParameterBag;
import com.bcpraha.common.test.param.BCiTestParameterBag;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.bl.facade.common.BCsFacadeTestUtils;

/**
 * <p>
 * Title: {@link BCsSystemFacadeTestParameterProvider}
 * </p>
 * <p>
 * Description: system facade test parameter provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 11/16/2021 2:01 PM
 */
public class BCsSystemFacadeTestParameterProvider {

	/**
	 * Gets test data provider
	 *
	 * @return test data provider
	 */
	@DataProvider(name = "dataProvider")
	public static Iterator<Object[]> dataProvider() {

		BCiTestParameterBag parameterBag = new BCcTestParameterBag();

		BCcDataId peugeotSystemMessageId = BCsFacadeTestUtils.createSystemMessageId(1L);
		BCcDataId citroenSystemMessageId = BCsFacadeTestUtils.createSystemMessageId(1001L);

		BCiSystemExpectedExceptions accessDeniedExceptions = new BCcSystemExpectedExceptions(
				AccessDeniedException.class,
				AccessDeniedException.class);

		// SUPERVISOR

		// [0]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"Brow",
				1,
				peugeotSystemMessageId,
				24,
				2,
				new BCcSystemExpectedExceptions(
						null,
						null)));

		// [1]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.SUPERVISOR_GERMANY,
				"Brow",
				1,
				citroenSystemMessageId,
				24,
				2,
				new BCcSystemExpectedExceptions(
						null,
						null)));

		// KAM

		// [2]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.KING_PEUGEOT,
				"Ki",
				2,
				peugeotSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// [3]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.KING_CITROEN,
				"Ki",
				2,
				citroenSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// BACK OFFICE

		// [4]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ASSMANN_PEUGEOT,
				"Ass",
				1,
				peugeotSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// [5]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ASSMANN_CITROEN,
				"Ass",
				1,
				citroenSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// HEAD OF KAM

		// [6]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.MANNS_PEUGEOT,
				"Man",
				1,
				peugeotSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// [7]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.MANNS_CITROEN,
				"Man",
				1,
				citroenSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// HEAD of B2B

		// [8]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.RIEBER_PEUGEOT,
				"Rieb",
				1,
				peugeotSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// [9]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.RIEBER_CITROEN,
				"Rieb",
				1,
				citroenSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// B2B

		// [10]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ZIMMER_PEUGEOT,
				"Zim",
				1,
				peugeotSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// [11]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.ZIMMER_CITROEN,
				"Zim",
				1,
				citroenSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// [12]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.TAUBE_PEUGEOT,
				"Zim",
				1,
				citroenSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// [13]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.CARL_PEUGEOT,
				"Zim",
				1,
				citroenSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// DEALER

		// [14]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.WOLF_PEUGEOT,
				"Wol",
				1,
				citroenSystemMessageId,
				24,
				2,
				accessDeniedExceptions));

		// [15]
		parameterBag.add(new BCcSystemTestParameter(
				BCsTestUserHelper.KOPAL_CITROEN,
				"Ko",
				1,
				citroenSystemMessageId,
				24,
				2,
				accessDeniedExceptions));
		return parameterBag.getData();
	}
}
