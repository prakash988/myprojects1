package com.bcpraha.prj.hdsm.common.to.anfrage;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

import java.util.List;

import javax.validation.constraints.Size;

/**
 * <p>
 * Title: {@link BCigdKulanzTabInfoITO}
 * </p>
 * <p>
 * Description: Items for the grid of Freigaben in the Kulanz detail - subtab Freigabe.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Priyanka.Dwivedy
 * @version $Rev$
 * @date 22.06.2023 10.00
 */

@PlTO
public interface BCiKulanzTabInfoOTO extends BCiOutputDataObject {
    /**
     * @return list of Kulanz Freigaben
     */
    List<BCiAnfrageFreigabeItemOTO> getFreigabeList();

    /**
     * @return BCcKulanzEO#getKulanzAnlassLoesung()
     */
    BCiAnfrageLoesungItemOTO getKulanzAnlassLoesung();

    /**
     * Annotation for Nullable is omitted here due to dynamical calculation of that on PL according to the selected Kulanz-Anlass-Loesung
     *
     * @return {@link BCcKulanzEO#getLoesung()}
     */

    @Size(max = BCcgDbMetadata.KULANZ_ENTITY.LOESUNG__LENGTH)
    String getLoesung();

}
