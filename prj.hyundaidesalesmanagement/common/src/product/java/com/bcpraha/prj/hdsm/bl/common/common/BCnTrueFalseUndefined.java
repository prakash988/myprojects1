package com.bcpraha.prj.hdsm.bl.common.common;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;

/**
 * <p>
 * Title: {@link BCnTrueFalseUndefined}
 * </p>
 * <p>
 * Description: Represents values of e.g. LB-Planer-Einstufung-Einzelfreigaben where true/opened is
 * requested to be distinguished
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Priyanka.Dwivedy
 * @version $Rev$
 * @date 27.06.2023 15.00.00
 */
@PlEnum(generateConstants = true)
public enum BCnTrueFalseUndefined implements BCiLocalizedEnumItem, BCiPersistentItem<String> {
    /* @formatter:off */
    TRUE("True", BCsResourceManagementUtils.createDummyResourceKey("$$common.enum.trueEinzelfreigabe.text||Ja##"), "T"),
    FALSE("False",  BCsResourceManagementUtils.createDummyResourceKey("$$common.enum.NeinEinzelfreigaben.text||Nein##"), "F"),
    UNDEFINED("Undefined",BCsResourceManagementUtils.createDummyResourceKey("$$common.enum.UndefinedEinzelfreigaben||Undefined##"), "U");
    /* @formatter:on */

    private final String text;
    private final String itemCode;
    private final BCiResourceKey localizationKey;

    private BCnTrueFalseUndefined(final String aText, final BCiResourceKey aLocalizationKey, final String aItemCode) {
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
    public static BCnTrueFalseUndefined findItem(String aItemCode) {
        for (BCnTrueFalseUndefined einzelfreigabeType : values()) {
            if (einzelfreigabeType.itemCode.equals(aItemCode)) {
                return einzelfreigabeType;
            }
        }
        return null;
    }
}
