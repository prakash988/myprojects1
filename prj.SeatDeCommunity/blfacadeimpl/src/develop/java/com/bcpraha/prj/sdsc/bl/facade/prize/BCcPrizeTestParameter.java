package com.bcpraha.prj.sdsc.bl.facade.prize;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCcPrizeTestParameter}
 * </p>
 * <p>
 * Description: Prize test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author sergio.kriz
 * @date 5/3/2019 1:01 PM
 */
public class BCcPrizeTestParameter extends BCcCommonTestParameter implements BCiPrizeTestParameter {

	private final BCcDataId prizeId;
	private final Integer year;
	private final List<BCnWidgetType> expectedSalesmanPrizeWidgetList;
	private final Integer expectedAcceptedPrizeCount;
	private final Integer expectedNewPrizeCount;
	private final Integer expectedRefusedPrizeCount;
	private final Integer expectedPrizeCount;
	private final List<BCnWidgetType> expectedPrizeWidgetList;
	private final BCiPrizeExpectedExceptions prizeExpectedExceptions;
	private final String expectedImportingPrizeFileName;
	private final BCiPrizeModificationTestParameter prizeITOTestParameter;

	/**
	 * Constructs {@link BCcPrizeTestParameter}
	 *
	 * @param aUserTestParameter user test parameter
	 * @param aPrizeId prize id
	 * @param aYear year
	 * @param aExpectedSalesmanPrizeWidgetList expected salesman prize overview widget list
	 * @param aExpectedAcceptedPrizeCount expected accepted prize count
	 * @param aExpectedNewPrizeCount expected new prize count
	 * @param aExpectedRefusedPrizeCount expected refused prize count
	 * @param aExpectedPrizeCount expected prize count
	 * @param aExpectedPrizeWidgetList expected prize overview widget list
	 * @param aExpectedImportingPrizeFileName expected importing prize file name
	 * @param aPrizeModificationTestParameter the prize modification test parameter
	 * @param aPrizeExpectedExceptions expected exceptions for the test case
	 */
	public BCcPrizeTestParameter(
			BCiUserTestParameter aUserTestParameter,
			BCcDataId aPrizeId,
			Integer aYear,
			List<BCnWidgetType> aExpectedSalesmanPrizeWidgetList,
			Integer aExpectedAcceptedPrizeCount,
			Integer aExpectedNewPrizeCount,
			Integer aExpectedRefusedPrizeCount,
			Integer aExpectedPrizeCount,
			List<BCnWidgetType> aExpectedPrizeWidgetList,
			String aExpectedImportingPrizeFileName,
			BCiPrizeModificationTestParameter aPrizeModificationTestParameter,
			BCiPrizeExpectedExceptions aPrizeExpectedExceptions) {
		super(aUserTestParameter);
		prizeId = aPrizeId;
		year = aYear;
		expectedSalesmanPrizeWidgetList = aExpectedSalesmanPrizeWidgetList;
		expectedAcceptedPrizeCount = aExpectedAcceptedPrizeCount;
		expectedNewPrizeCount = aExpectedNewPrizeCount;
		expectedRefusedPrizeCount = aExpectedRefusedPrizeCount;
		expectedPrizeCount = aExpectedPrizeCount;
		expectedPrizeWidgetList = aExpectedPrizeWidgetList;
		prizeExpectedExceptions = aPrizeExpectedExceptions;
		expectedImportingPrizeFileName = aExpectedImportingPrizeFileName;
		prizeITOTestParameter = aPrizeModificationTestParameter;
	}

	@Override
	public BCcDataId getPrizeId() {
		return prizeId;
	}

	@Override
	public Integer getYear() {
		return year;
	}

	@Override
	public BCiPrizeModificationTestParameter getPrizeModificationTestParameter() {
		return prizeITOTestParameter;
	}

	@Override
	public List<BCnWidgetType> getExpectedSalesmanPrizeWidgetList() {
		return expectedSalesmanPrizeWidgetList;
	}

	@Override
	public Integer getExpectedAcceptedPrizeCount() {
		return expectedAcceptedPrizeCount;
	}

	@Override
	public Integer getExpectedNewPrizeCount() {
		return expectedNewPrizeCount;
	}

	@Override
	public Integer getExpectedRefusedPrizeCount() {
		return expectedRefusedPrizeCount;
	}

	@Override
	public Integer getExpectedPrizeCount() {
		return expectedPrizeCount;
	}

	@Override
	public List<BCnWidgetType> getExpectedPrizeWidgetList() {
		return expectedPrizeWidgetList;
	}

	@Override
	public String getExpectedImportingPrizeFileName() {
		return expectedImportingPrizeFileName;
	}

	@Override
	public BCiPrizeExpectedExceptions getExpectedExceptions() {
		return prizeExpectedExceptions;
	}
}
