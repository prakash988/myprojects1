package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAnfrageInfoITO}
 * </p>
 * <p>
 * Description: Anfrage Info ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 05-07-2023 10:03
 */
@PlTO(idProperty = "idAnfrage")
public interface BCiAnfrageInfoITO extends BCiInputDataObject, BCiAbstractKulanzInfoITO, BCiAbstractAnfrageInfoITO {


}