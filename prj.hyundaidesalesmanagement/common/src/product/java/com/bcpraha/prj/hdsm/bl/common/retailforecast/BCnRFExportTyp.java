package com.bcpraha.prj.hdsm.bl.common.retailforecast;

import com.bcpraha.common.common.enums.BCiPersistentItem;

public enum BCnRFExportTyp implements BCiPersistentItem<String> {
    /* @formatter:off */
    LIMIT("Limit", "L"),
    UEBERSICHT("Uebersicht", "U"),
    ERFASSUNG("Erfassung", "E");
    /* @formatter:on */

    private final String text;
    private final String itemCode;

    BCnRFExportTyp(final String aText, final String aItemCode) {
        this.text = aText;
        this.itemCode = aItemCode;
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
    public String getName() {
        return name();
    }

    /**
     * @param aItemCode type identifier
     * @return type corresponding to given identifier
     */
    public static BCnRFExportTyp findItem(String aItemCode) {
        for (BCnRFExportTyp evaluationNodeType : values()) {
            if (evaluationNodeType.itemCode.equals(aItemCode)) {
                return evaluationNodeType;
            }
        }
        return null;
    }
}
