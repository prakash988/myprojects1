package com.bcpraha.prj.hdsm.bl.core.anfrage;

import com.bcpraha.prj.hdsm.bl.core.common.BCcCommonTOHelper;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageAnlassBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCigdAnfrageAnlassBrowseViewOTO;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 * Title: {@link BCcAnfrageAnlassTOHelper}
 * </p>
 * <p>
 * Description: Anfrage Anlass TO Helper
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 27.04.2023 13:21
 */
@Service
public class BCcAnfrageAnlassTOHelper extends BCcCommonTOHelper implements BCiAnfrageAnlassTOHelper {
    @Override
    public BCigdAnfrageAnlassBrowseViewOTO fillBrowseOTO(BCigdAnfrageAnlassBrowseViewOTO aAnfrageAnlassBrowseViewOTO, List<BCiAnfrageAnlassBrowseViewItemOTO> aBrowseItemList, Long aTotalCount) {
        aAnfrageAnlassBrowseViewOTO.setData(aBrowseItemList);
        aAnfrageAnlassBrowseViewOTO.setTotalCount(aTotalCount);
        return aAnfrageAnlassBrowseViewOTO;
    }
}
