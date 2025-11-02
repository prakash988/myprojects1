package com.bcpraha.prj.sdbp.bl.facade.to.admin.car;

import java.util.List;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiAvailableCarModelSetMemberItemOTO}
 * </p>
 * <p>
 * Description: Available car model set member item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.07.2023 10:15
 */
@PlTO(idProperty = "itemIdentifier")
public interface BCiAvailableCarModelSetMemberItemOTO extends BCiCarModelSetMemberItemOTO {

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
	 * @return is item a leaf in the car model structure
	 */
	boolean isLeaf();

	/**
	 * @return children list
	 */
	List<BCiAvailableCarModelSetMemberItemOTO> getChildrenList();

	/**
	 * @return modification permission level
	 */
	BCnPermissionLevel getModificationPermissionLevel();

}
