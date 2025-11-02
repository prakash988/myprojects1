package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.document;

import java.util.Date;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.facade.to.resource.BCiDataDocumentDetailOTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionDocumentDetailOTO}
 * </p>
 * <p>
 * Description: Promote action document detail.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date Nov 3, 2014 11:10:32 AM
 */
@PlTO
public interface BCiPromoteActionDocumentDetailOTO extends BCiDataDocumentDetailOTO {

	/**
	 * @return promote action id
	 */
	BCcDataId getPromoteActionId();

	/**
	 * @return promote action version
	 */
	BCiKeyValueOTO<BCcDataId, String> getPromoteActionVersion();

	/**
	 * @return create date
	 */
	Date getCreateDate();

	/**
	 * @return create user name
	 */
	String getCreateUserName();
}
