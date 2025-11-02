package com.bcpraha.prj.sdbp.bl.facade.to.customer;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCustomerCategorySelectableTreeItemOTO}
 * </p>
 * <p>
 * Description: Customer category tree item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.06.2021 16:21
 */
@PlTO(idProperty = "customerCategoryId")
public interface BCiCustomerCategorySelectableTreeItemOTO extends BCiOutputDataObject {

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
	 * @return is item a leaf in the customer category structure
	 */
	boolean isLeaf();

	/**
	 * @return children list
	 */
	List<BCiCustomerCategorySelectableTreeItemOTO> getChildrenList();

}
