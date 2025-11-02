package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassLoesungItemITO}
 * </p>
 * <p>
 * Description: Data from the grid Loesung in detail of Anfrage-Anlass
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 03.05.2023 12:12
 */
@PlTO(idProperty = "idAnfrageAnlassLoesung")
public interface BCiAnfrageAnlassLoesungItemITO extends BCiInputDataObject, BCiAnfrageAnlassLoesungItemTO{
}
