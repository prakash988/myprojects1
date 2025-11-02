package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiSmartDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.common.BCnTrueFalseUndefined;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiVersionable;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCiAnfrageFreigabeItemTO}
 * </p>
 * <p>
 * Description: Common properties for {@link BCiAnfrageFreigabeItemTO} and
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Priyanka.Dwivedy
 * @version $Rev$
 * @date 21.06.2023 12:40
 */
public interface BCiAnfrageFreigabeItemTO<CommonLongAndString extends BCiCommonLongAndStringTO>
        extends BCiSmartDataObject{

    /**
     * @return user group for which the Freigabe is defined. This property is read just by Freigabe
     * insertion - it is ignored at Freigabe update (there can be changed only a value of
     * Einzelfreigabe).
     */
    @Nullable(value = BCcgDbMetadata.KULANZ_ENTITY.ID_BENUTZER_GRP__NULLABLE)
    CommonLongAndString getBenutzerGrp();


    Long getIdAnfrageEinzelfreigabe();

    BCnTrueFalseUndefined getEinzelfreigabe();

    @Nullable(value = true)
    Long getChangeTimestamp();


}

