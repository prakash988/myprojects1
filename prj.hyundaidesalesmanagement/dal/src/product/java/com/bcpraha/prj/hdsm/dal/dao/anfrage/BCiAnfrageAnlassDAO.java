package com.bcpraha.prj.hdsm.dal.dao.anfrage;
import com.bcpraha.common.common.filter.BCiDataFilterITO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageAnlassLoesungTyp;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageAnlassBrowseViewItemOTO;
import com.bcpraha.prj.hdsm.common.to.anfrage.BCiAnfrageLoesungItemOTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonString4ComboOTO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzAnlassLoesungEO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzTypEO;
import java.util.List;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassDAO}
 * </p>
 * <p>
 * Description: anfrage anlass DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 27.04.2023 13:13
 */
public interface BCiAnfrageAnlassDAO {

    /**
     * Get List of anfrage anlass
     *
     * @param aDataFilter filter
     * @return List of anfrage anlass
     */
    List<BCiAnfrageAnlassBrowseViewItemOTO> getBrowseItemList(BCiDataFilterITO<?> aDataFilter);

    /**
     * Get total count of anfrage anlass
     * @param aDataFilter a data filter
     * @return count of all anfrage anlass
     */
    Long getBrowseTotalCountOfItems(BCiDataFilterITO<?> aDataFilter);

    /**
     * @param aIdAnfrageAnlass {@link BCcKulanzAnlassEO#getIdKulanzAnlass()}
     * @return entity identified by the specified ID
     */
    BCcKulanzAnlassEO getAnfrageAnlassEntity(Long aIdAnfrageAnlass);

    /**
     * @param aAnfrageAnlassEntity entity to be updated
     */
    void updateAnfrageAnlass(BCcKulanzAnlassEO aAnfrageAnlassEntity);

    /**
     * @param aIdAnfrageAnlass identifier of Kulanz-Anlass
     * @return true if Kulanz-Anlass is already used by some Kulanz, false otherwise
     */
    boolean isAnfrageAnlassInUse(Long aIdAnfrageAnlass);

    /**
     * @param aAnfrageAnlassEO entity to be deleted
     */
    void deleteAnfrageAnlassEntity(BCcKulanzAnlassEO aAnfrageAnlassEO);

    /**
     * @param aIdAnfrageAnlassLoesung Anfrage-Anlass-Loesung identifier
     * @return true if Anfrage-Anlass-Loesung is already used by some Anfrage, false otherwise
     */
    Boolean isAnfrageAnlassLoesungInUse(Long aIdAnfrageAnlassLoesung);

    /**
     * @param aAnfrageTypProgramCode Kulanz-Typ program code
     * @return Kulanz-Typ entity
     */
    BCcKulanzTypEO getAnfrageTyp(BCnAnfrageTypProgramCode aAnfrageTypProgramCode);

    /**
     * @param aAnfrageAnlassEO entity to be inserted
     * @return identifier of the newly created entity
     */
    Long insertAnfrageAnlass(BCcKulanzAnlassEO aAnfrageAnlassEO);

    /**
     * @return list of Kulanz types for combo in browse list filter
     */
    List<BCiCommonString4ComboOTO> getKulanzTypList4Combo();

    /**
     * @param aKulanzAnlassEntity entity to be updated
     */
    void updateKulanzAnlass(BCcKulanzAnlassEO aKulanzAnlassEntity);

    /**
     * @param aKulanzAnlassEO entity to be inserted
     * @return identifier of the newly created entity
     */
    Long insertKulanzAnlass(BCcKulanzAnlassEO aKulanzAnlassEO);

    /**
     * @param aIdKulanzAnlass identifier of this Anfrage-Anlass
     * @param aKulanzTyp      tested Anfrage-Typ
     * @param aBezeichnung    tested Bezeichnung
     * @return true if there is different Anfrage-Anlass than this with the same  Kulanz-Typ and Bezeichnung
     */
    boolean existsAnfrageAnlassWithName(Long aIdKulanzAnlass, BCcKulanzTypEO aKulanzTyp, String aBezeichnung);

    /**
     * @param aIdAnfrageAnlass identifier of selected Anlass
     * @return list of options for combobox "Loesung"
     */
    List<BCiAnfrageLoesungItemOTO> getAnfrageAnlassLoesungList4Combo(Long aIdAnfrageAnlassLoesung, Long aIdAnfrageAnlass, BCnAnfrageAnlassLoesungTyp aTyp);

    /**
     * @param aIdKulanzAnlass {@link BCcKulanzAnlassEO#getIdKulanzAnlass()}
     * @return entity identified by the specified ID
     */
    BCcKulanzAnlassEO getKulanzAnlassEntity(Long aIdKulanzAnlass);

    /**
     * @param aIdKulanzAnlassLoesung identifier of Kulanz-Anlass-Loesung
     * @return entity of the given identifier
     */
    BCcKulanzAnlassLoesungEO getKulanzAnlassLoesungEntity(Long aIdKulanzAnlassLoesung);
}
