package com.bcpraha.prj.hdsm.bl.common.system;

import com.bcpraha.common.common.enums.BCiPersistentItem;
import com.bcpraha.common.common.enums.annotation.PlEnum;
import com.bcpraha.prj.hdsm.bl.common.BCsCommonUtils;

/**
 * <p>
 * Title: {@link BCnAnfrageAnlassRecht}
 * </p>
 * <p>
 * Description: Anfrage anlass recht
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 26.04.2023 15:54
 */
@PlEnum(generateConstants = true)
public enum BCnAnfrageAnlassRecht implements BCiPersistentItem<String> {
    BROWSE("BROWSE");

    private static final String RECHT_MODULE_TYPE = "BCnAnfrageAnlassRecht";

    private final String itemCode;

    BCnAnfrageAnlassRecht(String aItemCode) {
        itemCode = aItemCode;
    }

    @Override
    public String getItemCode() {
        return itemCode;
    }

    @Override
    public String getText() {
        return itemCode;
    }

    @Override
    public String getName() {
        return itemCode;
    }

    public static BCnAnfrageAnlassRecht findItem(String aItemCode) {
        return BCsCommonUtils.findItem(BCnAnfrageAnlassRecht.values(), aItemCode);
    }

    /**
     * @return the rechtType
     */
    public static String getRechtModuleType() {
        return RECHT_MODULE_TYPE;
    }
}
