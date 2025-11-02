package com.bcpraha.prj.psafs.bl.facade.to.admin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.psafs.bl.common.to.admin.BCiCapReferenceItemOTO;

/**
 * <p>
 * Title: {@link BCiCapReferenceBrowseViewOTO}
 * </p>
 * <p>
 * Description: CAP Reference Browse View OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Hynek Noll
 * @date 08.02.2022 11:49
 */
@PlTO
public interface BCiCapReferenceBrowseViewOTO extends BCiBaseDataListOTO<BCiCapReferenceItemOTO> {

	/**
	 * Indicates whether a list of CAP references can be exported
	 *
	 * @return permission level for the CAP reference list exporting
	 */
	BCnPermissionLevel getCapReferenceListExportPermissionLevel();
}
