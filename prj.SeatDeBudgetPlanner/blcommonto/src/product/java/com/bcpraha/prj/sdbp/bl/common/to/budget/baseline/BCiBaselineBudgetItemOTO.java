package com.bcpraha.prj.sdbp.bl.common.to.budget.baseline;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetItemOTO}
 * </p>
 * <p>
 * Description: Baseline budget item OTO.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 24.1.2021 17:00:00
 */
@PlTO(idProperty = "baselineBudgetId")
@BlTO
public interface BCiBaselineBudgetItemOTO extends BCiOutputDataObject {

	/**
	 * @return the identifier of the baseline budget
	 */
	BCcDataId getBaselineBudgetId();

	/**
	 * @return the year
	 */
	Integer getYear();

	/**
	 * @return the carBrand
	 */
	BCnCarBrand getCarBrand();

	/**
	 * @return the baseline budget name
	 */
	String getBaselineBudgetName();

	/**
	 * @return the version number
	 */
	Integer getVersionNumber();

	/**
	 * @return the description
	 */
	String getDescription();

	/**
	 * @return the name of the user who created the action
	 */
	String getCreatedByUserName();

	/**
	 * @return the date when the action was created
	 */
	Date getCreatedAt();

	/**
	 * @return the name of the user who modified the action
	 */
	String getChangedByUserName();

	/**
	 * @return the date when the action was modified
	 */
	Date getChangedAt();


}
