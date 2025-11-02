package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.retailforecast.BCnForecastWertNodeTyp;
import com.bcpraha.prj.hdsm.common.to.common.BCiModificableItemTO;

import java.util.List;
import java.util.Map;
@PlTO
public interface BCiLimitZielItemOTO extends BCiOutputDataObject {

    /**
     * @return Id Region, Distrikt, Haendler or VertriebKanale depending on the context
     */
    Long getIdItem();

    /**
     * @return Name Gesamt, Region, Distrikt, Haendler or VertriebKanale depending on the context
     */
    String getName();

    /**
     * @return line level (Gesamt, Region, Distrikt, Haendler or VertriebKanale)
     */
    BCnForecastWertNodeTyp getLimitZielMark();

    /**
     * @return mark node as leaf
     */
    Boolean getLeaf();

    /**
     * @return if node is expanded or not
     */
    Boolean getExpanded();

    /**
     * @return DistriktZiel
     */
    Integer getDistriktZiel();

    /**
     * @return HaendlerZiel
     */
    Integer getHaendlerZiel();

    /**
     * @return list of model set with values for Gesamt, Region, Distrikt, Haendler,kanal depending on the context
     * represent columns of modell set with values
     */
    Map<Long, BCiLimitModelSetOTO> getModelSetList();

    /**
     * @return children
     */
    List<BCiLimitZielItemOTO> getChildren();

    boolean getIsDistriktZielEditable();

    boolean getIsHaendlerZielEditable();


}
