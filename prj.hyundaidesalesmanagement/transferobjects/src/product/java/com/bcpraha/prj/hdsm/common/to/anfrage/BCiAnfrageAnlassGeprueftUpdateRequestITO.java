package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiVersionable;

import javax.validation.constraints.NotNull;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassGeprueftUpdateRequestITO}
 * </p>
 * <p>
 * Description: Anfrage Anlass Geprueft Update Request ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 28.04.2023 10:01
 */
@PlTO
public interface BCiAnfrageAnlassGeprueftUpdateRequestITO extends BCiInputDataObject, BCiVersionable {
    /**
     * @return identifier of the Anfrage-Anlass
     */
    @NotNull
    Long getIdAnfrageAnlass();

    /**
     * @return <code>true</code> if the value should be changed to "Ja", <code>false</code> otherwise
     */
    @NotNull
    Boolean getIstGeprueft();
}
