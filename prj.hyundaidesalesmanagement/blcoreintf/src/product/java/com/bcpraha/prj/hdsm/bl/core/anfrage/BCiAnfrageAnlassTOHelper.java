package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageAnlassBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageAnlassBrowseViewOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageBrowseViewOTO;


import java.util.List;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassTOHelper}
 * </p>
 * <p>
 * Description: anfrage anlass TO helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 27.04.2023 13:18
 */
public interface BCiAnfrageAnlassTOHelper {
    /**
     * Method for filling browse data into OTO obejct.
     *
     * @param aAnfrageAnlassBrowseViewOTO anfrage anlass browse view OTO obejct to be filled
     * @param aBrowseItemList items in browse
     * @param aTotalCount total count of items
     * @return object with filled browse data
     */
    BCigdAnfrageAnlassBrowseViewOTO fillBrowseOTO(
            BCigdAnfrageAnlassBrowseViewOTO aAnfrageAnlassBrowseViewOTO,
            List<BCiAnfrageAnlassBrowseViewItemOTO> aBrowseItemList,
            Long aTotalCount);
}
