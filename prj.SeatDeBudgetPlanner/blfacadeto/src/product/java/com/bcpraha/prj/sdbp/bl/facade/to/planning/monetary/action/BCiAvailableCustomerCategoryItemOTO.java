package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAvailableCustomerCategoryItemOTO}
 * </p>
 * <p>
 * Description: Available customer category item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.02.2020 10:28
 */
@PlTO(idProperty = "customerCategoryId")
@Deprecated// use BCiCustomerCategorySelectableTreeItemOTO
public interface BCiAvailableCustomerCategoryItemOTO extends BCiOutputDataObject {

	/**
	 * @return customer category id
	 */
	BCcDataId getCustomerCategoryId();

	/**
	 * @return customer category name
	 */
	String getCustomerCategoryName();

	/**
	 * @return is item selectable
	 */
	boolean isSelectable();

	/**
	 * @return children list
	 */
	List<BCiAvailableCustomerCategoryItemOTO> getChildrenList();

}
