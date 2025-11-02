package com.bcpraha.prj.hdsm.bl.common.common;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.common.common.resmng.BCiResourceKey;
import com.bcpraha.common.common.resmng.enums.BCiLocalizedEnumItem;
import com.bcpraha.common.resmng.i18n.BCsResourceManagementUtils;

/**
 * <p>
 * Title: {@link BCnAdminInternAllClassification}
 * </p>
 * <p>
 * Description: Admin Intern All Classification enum
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 10:53
 */
@PlEnum(generateConstants = true)
public enum BCnAdminInternAllClassification implements BCiLocalizedEnumItem, BCiPersistentItem<String> {
    ALL("All", BCsResourceManagementUtils.createDummyResourceKey("$$Common enum hyundai internal classification all##"), "A"),
    INTERN("Intern", BCsResourceManagementUtils.createDummyResourceKey("$$Common enum hyundai internal classification internal##"), "I"),
    ADMIN("Admin", BCsResourceManagementUtils.createDummyResourceKey("$$Common enum hyundai internal classification admin##"), "V");

    private final String text;
    private final String itemCode;
    private final BCiResourceKey localizationKey;

    BCnAdminInternAllClassification(final String aText, final BCiResourceKey aLocalizationKey, final String aItemCode) {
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
    public static BCnAdminInternAllClassification findItem(String aItemCode) {
        for (BCnAdminInternAllClassification enumItem : values()) {
            if (enumItem.itemCode.equals(aItemCode)) {
                return enumItem;
            }
        }
        return null;
    }
}
