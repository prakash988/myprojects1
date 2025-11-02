package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;

/**
 * <p>
 * Title: {@link BCiAnfrageLoesungItemOTO}
 * </p>
 * <p>
 * Description: TO holding items for Loesung combobox (common {@link com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO}) with additional information about
 * selected Loesung. We don't expect this additional info in ITO - that's why there is simple
 * {@link com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO} in ITO for insertion/updating of Kulanz.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Priyanka.Dwivedy
 * @date 21.06.2023 11.20.30
 */
@BlTO
@PlTO
public interface BCiAnfrageLoesungItemOTO extends BCiOutputDataObject, BCiCommonLongAndStringOTO {
    /**
     * @return @BCcKulanzAnlassLoesungEo #getBeschreibung()
     */
    String getBeschreibung();
}

