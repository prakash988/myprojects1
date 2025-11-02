package com.bcpraha.prj.hdsm.bl.common.anfrage;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;

/**
 * <p>
 * Title: {@link BCnAnfrageTypProgramCode}
 * </p>
 * <p>
 * Description: Kulanz type enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 11:22
 */
@PlEnum(generateConstants = true)
public enum BCnAnfrageTypProgramCode implements BCiLocalizedEnumItem, BCiPersistentItem<String> {

    PRAEMIENANTRAG("Prämienantrag", BCsResourceManagementUtils.createDummyResourceKey("$$PRAMIENANTRAG##"), "PRAEMIENANTRAG"),
    VFW_HALTUNG("VFW-Haltung", BCsResourceManagementUtils.createDummyResourceKey("$$VFW_HALTUNG##"), "VFW"),
    LW_HALTUNG("LW-Haltung", BCsResourceManagementUtils.createDummyResourceKey("$$LW_HALTUNG##"), "LW"),
    SONSTIGE("Sonstige", BCsResourceManagementUtils.createDummyResourceKey("SONSTIGE##"), "SONSTIGE");

    private final String text;
    private final String itemCode;
    private final BCiResourceKey localizationKey;

    BCnAnfrageTypProgramCode(final String aText, final BCiResourceKey aLocalizationKey, final String aItemCode) {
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
    public static BCnAnfrageTypProgramCode findItem(String aItemCode) {
        for (BCnAnfrageTypProgramCode enumItem : values()) {
            if (enumItem.itemCode.equals(aItemCode)) {
                return enumItem;
            }
        }
        return null;
    }
}
