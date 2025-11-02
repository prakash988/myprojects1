package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action;

import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAvailableCarModelItemOTO}
 * </p>
 * <p>
 * Description: available car model item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 5/26/2020 1:33 PM
 */
@PlTO(idProperty = "itemIdentifier")
public interface BCiAvailableCarModelItemOTO extends BCiOutputDataObject {

	/**
	 * @return unique item identifier. if isCarModelId==null the identifier is car model id
	 */
	@NotNull
	BCcDataId getItemIdentifier();

	/**
	 * @return item name
	 */
	String getItemName();

	/**
	 * @return is car model
	 */
	boolean isCarModel();

	/**
	 * @return children list
	 */
	@NotNull
	@Valid
	List<BCiAvailableCarModelItemOTO> getChildrenList();

}
