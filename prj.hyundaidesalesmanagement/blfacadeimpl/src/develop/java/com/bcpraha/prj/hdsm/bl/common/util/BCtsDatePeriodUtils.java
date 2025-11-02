package com.bcpraha.prj.hdsm.bl.common.util;

import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.bcpraha.common.util.common.BCsDateUtils;
import com.bcpraha.prj.hdsm.bl.common.BCcDatePeriod;
import com.bcpraha.prj.hdsm.bl.common.BCiDatePeriod;

/**
 * <p>
 * Title: {@link BCtsDatePeriodUtils}
 * </p>
 * <p>
 * Description: Class for testing of BCsDatePeriodUtils
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 29.04.2020 9:17
 */
@Test
public class BCtsDatePeriodUtils {

	private void doTestGetInversePeriodList(List<BCiDatePeriod> aSortedPeriodList, List<BCiDatePeriod> aExpectedInversePeriodList) {
		List<BCiDatePeriod> inverseDatePeriodList = BCsDatePeriodUtils.getInversePeriodList(aSortedPeriodList, 2020);

		int expectedSize = aExpectedInversePeriodList.size();
		Assert.assertEquals(expectedSize, inverseDatePeriodList.size());

		for (int i = 0; i < expectedSize; i++) {
			Assert.assertEquals(aExpectedInversePeriodList.get(i).getBegin(), inverseDatePeriodList.get(i).getBegin());
			Assert.assertEquals(aExpectedInversePeriodList.get(i).getEnd(), inverseDatePeriodList.get(i).getEnd());
		}
	}

	public void testGetInversePeriodList1() {

		final List<BCiDatePeriod> sortedList = Arrays.asList(new BCiDatePeriod[] {
				new BCcDatePeriod(BCsDateUtils.resolveDate("04.04.2019"), BCsDateUtils.resolveDate("17.03.2020")),
				new BCcDatePeriod(BCsDateUtils.resolveDate("01.05.2020"), BCsDateUtils.resolveDate("25.11.2020"))
		});

		final List<BCiDatePeriod> expectedInverseList = Arrays.asList(new BCiDatePeriod[] {
				new BCcDatePeriod(BCsDateUtils.resolveDate("18.03.2020"), BCsDateUtils.resolveDate("30.04.2020")),
				new BCcDatePeriod(BCsDateUtils.resolveDate("26.11.2020"), BCsDateUtils.resolveDate("31.12.2020"))
		});

		doTestGetInversePeriodList(sortedList, expectedInverseList);
	}

	public void testGetInversePeriodList2() {

		final List<BCiDatePeriod> sortedList = Arrays.asList(new BCiDatePeriod[] {
				new BCcDatePeriod(BCsDateUtils.resolveDate("02.02.2020"), BCsDateUtils.resolveDate("06.06.2020")),
				new BCcDatePeriod(BCsDateUtils.resolveDate("08.08.2020"), BCsDateUtils.resolveDate("09.09.2020"))
		});

		final List<BCiDatePeriod> expectedInverseList = Arrays.asList(new BCiDatePeriod[] {
				new BCcDatePeriod(BCsDateUtils.resolveDate("01.01.2020"), BCsDateUtils.resolveDate("01.02.2020")),
				new BCcDatePeriod(BCsDateUtils.resolveDate("07.06.2020"), BCsDateUtils.resolveDate("07.08.2020")),
				new BCcDatePeriod(BCsDateUtils.resolveDate("10.09.2020"), BCsDateUtils.resolveDate("31.12.2020"))
		});

		doTestGetInversePeriodList(sortedList, expectedInverseList);
	}

	public void testGetInversePeriodList3() {

		final List<BCiDatePeriod> sortedList = Arrays.asList(new BCiDatePeriod[] {});

		final List<BCiDatePeriod> expectedInverseList = Arrays.asList(new BCiDatePeriod[] {
				new BCcDatePeriod(BCsDateUtils.resolveDate("01.01.2020"), BCsDateUtils.resolveDate("31.12.2020"))
		});

		doTestGetInversePeriodList(sortedList, expectedInverseList);
	}

	public void testGetInversePeriodList4() {

		final List<BCiDatePeriod> sortedList = Arrays.asList(new BCiDatePeriod[] {
				new BCcDatePeriod(BCsDateUtils.resolveDate("31.12.2020"), BCsDateUtils.resolveDate("06.06.2021"))
		});

		final List<BCiDatePeriod> expectedInverseList = Arrays.asList(new BCiDatePeriod[] {
				new BCcDatePeriod(BCsDateUtils.resolveDate("01.01.2020"), BCsDateUtils.resolveDate("30.12.2020"))
		});

		doTestGetInversePeriodList(sortedList, expectedInverseList);
	}
}
