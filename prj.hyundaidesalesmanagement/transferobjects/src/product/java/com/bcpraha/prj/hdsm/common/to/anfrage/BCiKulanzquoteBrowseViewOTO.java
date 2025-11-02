package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiKulanzquoteBrowseViewOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappl
 * @date 29-05-2023 08:34
 */
@PlTO
public interface BCiKulanzquoteBrowseViewOTO extends BCiBaseDataListOTO<BCiKulanzquoteBrowseViewItemOTO> {
	/**
	 * Indicates whether a list of kulanzquote can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getKulanzquoteListExportPermissionLevel();
}
