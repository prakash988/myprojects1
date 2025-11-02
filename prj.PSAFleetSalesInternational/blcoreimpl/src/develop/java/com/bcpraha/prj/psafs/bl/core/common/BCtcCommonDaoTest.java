package com.bcpraha.prj.psafs.bl.core.common;

import java.util.Arrays;
import java.util.Collection;

import org.hibernate.LockMode;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.bcpraha.common.test.BCiMethodCallResult;
import com.bcpraha.common.test.BCsAssert;
import com.bcpraha.prj.psafs.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.psafs.bl.common.system.BCsTestUserHelper;
import com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils;
import com.bcpraha.prj.psafs.dal.eo.car.BCcCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.car.BCiCarModelEO;

/**
 * <p>
 * Title: {@link BCtcCommonDaoTest}
 * </p>
 * <p>
 * Description: Tests the DAO services
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 3. 1. 2019 21:38:24
 */
public class BCtcCommonDaoTest extends BCcAbstractCommonTransactionalCoreTest {

	private final BCiUserTestParameter userTestParam = BCsTestUserHelper.SUPERVISOR_GERMANY;

	/**
	 * Tests{@link com.bcpraha.prj.psafs.dal.dao.common.BCsCommonDaoUtils#resolveIsSameCarModel(BCiCarModelEO, BCiCarModelEO)}
	 */
	@Test
	public void testResolveIsSameCarModel() {
		Collection<Long> ids = Arrays.asList(
				10101L, 10102L, 10103L, 10104L, 10105L, 10106L, 10107L, 10108L, 10109L, 10110L,
				10111L, 10112L, 10113L, 10114L, 10201L);

		for (Long id1 : ids) {
			for (Long id2 : ids) {
				BCcCarModelEO carModel1EO = getDaoManager().getCarModelDAO().getCarModel(BCsCoreTestUtils.createCarModelId(id1), LockMode.NONE);
				BCcCarModelEO carModel2EO = getDaoManager().getCarModelDAO().getCarModel(BCsCoreTestUtils.createCarModelId(id2), LockMode.NONE);

				BCiMethodCallResult<Boolean> methodCallResult = BCsAssert.assertMethodCall(
						() -> BCsCommonDaoUtils.resolveIsSameCarModel(carModel1EO, carModel2EO));

				if (methodCallResult.isTestSkipped()) {
					return;
				}

				Boolean result = methodCallResult.getResult();
				Assert.assertNotNull(result);
				if (id1.equals(id2)) {
					Assert.assertTrue(result);
				}
				else {
					Assert.assertFalse(result);
				}
			}
		}
	}

	@Override
	protected BCiUserTestParameter getUserTestParameter() {
		return this.userTestParam;
	}

}
