package com.bcpraha.prj.hdsm.common.to.anfrage;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringOTO;

/**
 * <p>
 * Title: {@link BCiAnfrageAnlassComboOTO}
 * </p>
 * <p>
 * Description: AnfrageAnlassComboOTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 04-07-2023 17:22
 */
@BlTO
@PlTO(idProperty = "id")
public interface BCiAnfrageAnlassComboOTO extends BCiCommonLongAndStringOTO, BCiOutputDataObject {

//	/**
//	 * getIstAbweichungMatchFreigegeben
//	 * @return
//	 */
//	Boolean getIstAbweichungMatchFreigegeben();

}
