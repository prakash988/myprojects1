package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnKundenauftragsbankNodeTyp;
import com.bcpraha.prj.hdsm.bl.common.kundenauftragsbank.BCnModellSetWerk;

import java.util.List;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankItemTO}
 * </p>
 * <p>
 * Description: TO for Kundenauftragsbank
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 09.11.2022 10:27
 */
public interface BCiKundenauftragsbankItemTO {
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
    BCnKundenauftragsbankNodeTyp getNodeTyp();

    /**
     * getModellSetWerk
     * @return
     */
    BCnModellSetWerk getModellSetWerk();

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
    List<BCiKundenauftragsbankItemOTO> getChildren();

    /**
     * getIdModellSet
     * @return
     */
    Long getIdModellSet();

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

    /**
     * @return the nwInProduction
     */
    Integer getNwInProduction();

    /**
     * @return the nwImTransit
     */
    Integer getNwImTransit();

    /**
     * @return the nwImHmdLager
     */
    Integer getNwImHmdLager();

    /**
     * @return the nwImHaendlerbestandFakturiert
     */
    Integer getNwImHaendlerbestandFakturiert();

    /**
     * @return the nwImHaendlerbestandFakturiertBestaetigt
     */
    Integer getNwImHaendlerbestandFakturiertBestaetigt();

    /**
     * @return the kundenauftragsbestand
     */
    Integer getKundenauftragsbestand();

    /**
     * @return the vfwImHaendlerbestand
     */
    Integer getVfwImHaendlerbestand();

    /**
     * @return the kundenauftragsbankTotal
     */
    Integer getKundenauftragsbankTotal();

    /**
     * @return the endkundenzulassungsziel
     */
    Double getEndkundenzulassungsziel();

    /**
     * @return the ezZielDate1
     */
    Integer getEzZielMonat1();

    /**
     * @return the ezZielDate2
     */
    Integer getEzZielMonat2();

    /**
     * @return the ezZielDate3
     */
    Integer getEzZielMonat3();

    /**
     * @return the kundenauftragsreichweite
     */
    Double getKundenauftragsreichweite();

    /**
     * @return the Region name
     */
    String getRegion();

    /**
     * @return the Distrikt name
     */
    String getDistrikt();

    /**
     * @return the Haendler name
     */
    String getHaendler();

    /**
     * @return the Modellset name
     */
    String getModellset();
}
