package com.bcpraha.prj.sdbp.bl.common.to.planning.monetary.action;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.resource.BCiDataDocumentItemOTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionDocumentItemOTO}
 * </p>
 * <p>
 * Description: Promote action document item.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @version $Rev$
 * @date 28.2.2017 22:10:00
 */
@PlTO
@BlTO
public interface BCiPromoteActionDocumentItemOTO extends BCiDataDocumentItemOTO, BCiOutputDataObject {

	/**
	 * @return version number
	 */
	Integer getVersionNumber();

	/**
	 * @return create date
	 */
	Date getCreatedAt();

	/**
	 * @return create user first name
	 */
	String getCreatedByUserName();
}
