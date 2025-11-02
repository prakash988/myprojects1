package com.bcpraha.prj.sdbp.bl.facade.to.car;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarModelSelectableTreeItemOTO}
 * </p>
 * <p>
 * Description: Car model selectable tree item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 24.08.2021 21:50
 */
@PlTO(idProperty = "carModelId")
public interface BCiCarModelSelectableTreeItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return car model name
	 */
	String getCarModelName();

	/**
	 * @return is item selectable
	 */
	boolean isSelectable();

	/**
	 * @return is item a leaf in the car model structure
	 */
	boolean isLeaf();

	/**
	 * @return children list
	 */
	List<BCiCarModelSelectableTreeItemOTO> getChildrenList();

}
