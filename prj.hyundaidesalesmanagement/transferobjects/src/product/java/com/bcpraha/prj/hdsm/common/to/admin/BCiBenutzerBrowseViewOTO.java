package com.bcpraha.prj.hdsm.common.to.admin;

import com.bcpraha.common.common.datalist.BCiBaseDataListOTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiBenutzerBrowseViewOTO}
 * </p>
 * <p>
 * Description: User browse view OTO
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @version $Rev$
 * @date 14.01.2019 10:24
 */
@PlTO
public interface BCiBenutzerBrowseViewOTO extends BCiBaseDataListOTO<BCiBenutzerBrowseViewItemOTO> {


    /* Action permissions */

    /**
     * Indicates whether a new user can be created or not
     *
     * @return permission level for the user creation
     */
    BCnPermissionLevel getBenutzerCreationPermissionLevel();

    /**
     * Indicates whether a list of users can be exported
     *
     * @return permission level for the user list exporting
     */
    BCnPermissionLevel getBenutzerListExportPermissionLevel();
}