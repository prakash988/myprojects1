package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;

import java.util.Date;

/**
 * <p>
 * Title: {@link BCiKulanzFreigabeItemOTO}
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
 * @date 22.06.2023 9:00
 */
@BlTO
@PlTO(idProperty = "idAnfrageEinzelfreigabe")
public interface BCiAnfrageFreigabeItemOTO extends BCiOutputDataObject, BCiAnfrageFreigabeItemTO<BCiCommonLongAndStringOTO> {
    /**
     * @return BCcKulanzEinzelfreigabeEO#getBenutzerAlsErfasstVon()
     */
    Long getIdBenutzerAlsErfasstVon();

    /**
     * @return BCcKulanzEinzelfreigabeEO#getBenutzerAlsErfasstVon()
     */
    String getBenutzerAlsErfasstVon();

    /**
     * @return BCcKulanzEinzelfreigabeEO#getDatumErfasstAm()
     */
    Date getDatumErfasstAm();

    /**
     * @return the right for modification of decision of this item
     */
    BCnPermissionLevel getModifyDecisionRight();

    /**
     * @return the right for deletion/modification of this item (complete removal/changing of BenutzerGrp)
     */
    BCnPermissionLevel getDeleteEditEinzelfreigabeRight();
}
