package com.bcpraha.prj.psafs.pl.to.dashboard;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.common.grid.BCiGridConfigDescriptorOTO;

/**
 * <p>
 * Title: {@link BCiPortletCountCodeOTO}
 * </p>
 * <p>
 * Description: OTO holding a pair value <code>count</code>/<code>code</code>. The
 * <code>count</code> is any number rendered as a sensitive link to a browse view identified by a
 * given <code>code</code>.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author roman.zakutny
 * @date 5.2.2013 17:51:29
 * @version $Rev: 69 $
 */
@PlTO
public interface BCiPortletCountCodeOTO<T> extends BCiOutputDataObject, BCiGridConfigDescriptorOTO<T> {

	/**
	 * @return count
	 */
	Integer getCount();

}
