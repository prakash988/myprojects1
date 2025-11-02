package com.bcpraha.prj.hdsm.common.to.penetrationsRate;

import java.util.List;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.penetrationsRate.BCnPenetrationsRateNodeTyp;

/**
 * <p>
 * Title: {@link BCiPenetrationsRateItemTO}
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
public interface BCiPenetrationsRateItemTO {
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
    BCnPenetrationsRateNodeTyp getNodeTyp();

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
    List<BCiPenetrationsRateItemOTO> getChildren();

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

    Long getEndKundenAuslieferungenCount();

    Long getFinanceCount();

    Long getLeasingCount();

    Long getAndereCount();

    Float getPenetrationsRate();
}
