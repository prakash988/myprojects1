package com.bcpraha.prj.psafs.bl.common.to.common;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiTreeItemOTO}
 * </p>
 * <p>
 * Description: Tree item OTO. This is representation of Extjs Node interface
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.06.2020 23:06
 */
@PlTO
public interface BCiTreeItemOTO<T extends BCiTreeItemOTO<T>> extends BCiOutputDataObject {

	/**
	 * @return the nested data
	 */
	@Valid
	List<T> getChildren();

	/**
	 * @return is leaf
	 */
	Boolean getLeaf();

	/**
	 * @return true if the node is not leaf and it should be expanded per default; false otherwise
	 */
	Boolean getExpanded();

}
