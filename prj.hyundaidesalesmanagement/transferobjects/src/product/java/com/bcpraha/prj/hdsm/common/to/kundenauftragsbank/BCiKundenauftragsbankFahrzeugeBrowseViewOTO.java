package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.common.to.haendler.BCiHaendlerBrowseViewItemOTO;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankFahrzeugeBrowseViewOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 25.11.2022 9:35
 */
@PlTO
public interface BCiKundenauftragsbankFahrzeugeBrowseViewOTO extends BCiBaseDataListOTO<BCiKundenauftragsbankFahrzeugeBrowseViewItemOTO> {

	/**
	 * Indicates whether a list of haendlers can be exported
	 *
	 * @return permission level for the user list exporting
	 */
	BCnPermissionLevel getKundenauftragsbankFahrzeugeListExportPermissionLevel();
}

