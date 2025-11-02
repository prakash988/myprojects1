package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsrateNodeTyp;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateItemTO}
 * </p>
 * <p>
 * Description: TO for BluelinkAktivierungsrate
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author radka.kolembusova
 * @date 22.06.2023
 */
@PlTO
public interface BCiBluelinkAktivierungsrateItemTO {
    /**
     * @return Id Region, Distrikt, Haendler or VertriebKanale depending on the context
     */
    Long getIdItem();

    /**
     * @return Name Gesamt, Region, Distrikt, Haendler depending on the context
     */
    String getName();

    /**
     * @return line level (Gesamt, Region, Distrikt, Haendler)
     */
    BCnBluelinkAktivierungsrateNodeTyp getNodeTyp();

    /**
     * @return mark node as leaf
     */
    Boolean getLeaf();

    /**
     * @return if node is expanded or not
     */
    Boolean getExpanded();

    /**
     * @return children
     */
    List<BCiBluelinkAktivierungsrateItemOTO> getChildren();

    /**
     * getIdRegion
     * @return
     */
    Long getIdRegion();

    /**
     * getIdDistrikt
     * @return
     */
    Long getIdDistrikt();

    /**
     * getIdHaendler
     * @return
     */
    Long getIdHaendler();

    //----------- Fields
    //info about the bluelink activation: Stuf 1 (Aktivierungen im Fahrzeug) and Stuf 2 (Aktivirungen in der App)

    /**
     * @return Stuf 1 (Aktivierungen im Fahrzeug) - Zullassung Count
     */
    Long getStuf1ZullassungCount();
    /**
     * @return Stuf 1 (Aktivierungen im Fahrzeug) - Aktivierung Count
     */
    Long getStuf1AktivierungCount();
    /**
     * @return Stuf 1 (Aktivierungen im Fahrzeug) - Nicht aktiviert Count
     */
    Long getStuf1NichtAktivierungCount();

    /**
     * @return Stuf 1 (Aktivierungen im Fahrzeug) - Quote
     */
    Float getStuf1Quote();

    /**
     * @return Stuf 2 (Aktivirungen in der App) - Zullassung Count
     */
    Long getStuf2ZullassungCount();
    /**
     * @return Stuf 2 (Aktivirungen in der App) - Aktivierung Count
     */
    Long getStuf2AktivierungCount();
    /**
     * @return Stuf 2 (Aktivirungen in der App) - Nicht aktiviert Count
     */
    Long getStuf2NichtAktivierungCount();

    /**
     * @return Stuf 2 (Aktivierungen im Fahrzeug) - Quote
     */
    Float getStuf2Quote();

    /**
     * 1st row in portlet (under table)
     * bluelink noch nicht im Fahrzeug aktiviert
     * @return
     */
    Long getIstHdlzulKfzNichtAktiv();

    /**
     * 2nd row in portlet (under table)
     * bluelink not active neither in Fahrzeug,
     * neither in app
     * @return
     */
    Long getIstKunzulKfzNichtAktiv();

    /**
     * 3rd row in portlet (under table)
     * bluelink noch nicht in App aktiviert
     * @return
     */
    Long getIstKunzulAppNichtAktiv();
}
