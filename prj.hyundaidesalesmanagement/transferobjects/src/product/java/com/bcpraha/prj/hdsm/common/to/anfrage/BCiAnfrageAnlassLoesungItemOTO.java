package com.bcpraha.prj.hdsm.common.to.anfrage;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassLoesungItemOTO}
 * </p>
 * <p>
 * Description: Data for the grid Loesung in detail of Anfrage-Anlass
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 02.05.2023 09:51
 */
@PlTO(idProperty = "idAnfrageAnlassLoesung")
@BlTO
public interface BCiAnfrageAnlassLoesungItemOTO extends BCiOutputDataObject, BCiAnfrageAnlassLoesungItemTO {

    /**
     * @return permission level for deletion of this Loesung item
     */
    BCnPermissionLevel getDeletePermissionLevel();

    /**
     * @return permission level for modification of the flag "Aktiv" of this Loesung item
     */
    BCnPermissionLevel getModifyAktivPermissionLevel();

    /**
     * @return permission level for modification of text fields (Bezeichnung, Beschreibung, Loesung) of this Loesung item
     */
    BCnPermissionLevel getModifyTextsPermissionLevel();

}