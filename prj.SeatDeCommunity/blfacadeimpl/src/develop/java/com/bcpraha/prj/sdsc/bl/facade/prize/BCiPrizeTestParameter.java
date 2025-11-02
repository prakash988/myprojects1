package com.bcpraha.prj.sdsc.bl.facade.prize;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.param.BCiCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.view.BCnWidgetType;

/**
 * <p>
 * Title: {@link BCiPrizeTestParameter}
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
 * @date 5/3/2019 12:46 PM
 */
public interface BCiPrizeTestParameter extends BCiCommonTestParameter {

	/**
	 * @return prize id
	 */
	BCcDataId getPrizeId();

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @return the prize ito
	 */
	BCiPrizeModificationTestParameter getPrizeModificationTestParameter();

	/**
	 * @return expected widget list.
	 */
	List<BCnWidgetType> getExpectedSalesmanPrizeWidgetList();

	/**
	 * @return expected accepted prize count.
	 */
	Integer getExpectedAcceptedPrizeCount();

	/**
	 * @return expected new prize count.
	 */
	Integer getExpectedNewPrizeCount();

	/**
	 * @return expected refused prize count
	 */
	Integer getExpectedRefusedPrizeCount();

	/**
	 * @return expected prize count
	 */
	Integer getExpectedPrizeCount();

	/**
	 * @return expected widget list.
	 */
	List<BCnWidgetType> getExpectedPrizeWidgetList();

	/**
	 * @return expected importing prize file name
	 */
	String getExpectedImportingPrizeFileName();

	/**
	 * @return expected exceptions.
	 */
	BCiPrizeExpectedExceptions getExpectedExceptions();
}
