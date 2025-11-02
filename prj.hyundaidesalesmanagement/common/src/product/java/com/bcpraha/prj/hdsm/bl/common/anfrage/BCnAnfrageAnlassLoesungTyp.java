package com.bcpraha.prj.hdsm.bl.common.anfrage;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;

/**
 * <p>
 * Title: {@link BCnAnfrageAnlassLoesungTyp}
 * </p>
 * <p>
 * Description: Kulanz Anlass Loesung Typ
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 11:42
 */
@PlEnum(generateConstants = true)
public enum BCnAnfrageAnlassLoesungTyp implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

    BEMERKUNG("Bemerkung", BCsResourceManagementUtils.createDummyResourceKey("$$BEMERKUNG##"), "B"),
    LOESUNG("Lösung", BCsResourceManagementUtils.createDummyResourceKey("$$LOESUNG##"), "L");


    private final String text;
    private final String itemCode;
    private final BCiResourceKey localizationKey;

    BCnAnfrageAnlassLoesungTyp(final String aText, final BCiResourceKey aLocalizationKey, final String aItemCode) {
        this.text = aText;
        this.itemCode = aItemCode;
        this.localizationKey = aLocalizationKey;
    }

    @Override
    public String getText() {
        return text;
    }

    @Override
    public String getItemCode() {
        return itemCode;
    }

    @Override
    public BCiResourceKey getLocalizationKey() {
        return localizationKey;
    }

    @Override
    public String getName() {
        return name();
    }

    /**
     * @param aItemCode type identifier
     * @return type corresponding to given identifier
     */
    public static BCnAnfrageAnlassLoesungTyp findItem(String aItemCode) {
        for (BCnAnfrageAnlassLoesungTyp enumItem: values()) {
            if (enumItem.itemCode.equals(aItemCode)) {
                return enumItem;
            }
        }
        return null;
    }
}
