package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.anfrage.BCnAnfrageTypProgramCode;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassTemplateRequestITO}
 * </p>
 * <p>
 * Description: Request for Anfrage-Anlass template
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 02.05.2023 11:21
 */
@PlTO
public interface BCiAnfrageAnlassTemplateRequestITO extends BCiInputDataObject {

    /**
     * @return identifier of Anfrage-Anlass as source for template (used in case of copying); null otherwise (simple insert)
     */
    Long getIdAnfrageAnlass();

    /**
     * @return Kulanz-Typ program code
     */
    BCnAnfrageTypProgramCode getAnfrageTypProgramCode();

}
