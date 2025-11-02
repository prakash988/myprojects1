package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiVersionable;

import javax.validation.constraints.NotNull;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassDeleteRequestITO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 28.04.2023 12:57
 */
@PlTO(idProperty = "idAnfrageAnlass")
public interface BCiAnfrageAnlassDeleteRequestITO extends BCiInputDataObject, BCiVersionable {
    /**
     * @return identifier of the Anfrage-Anlass
     */
    @NotNull
    Long getIdAnfrageAnlass();

}
