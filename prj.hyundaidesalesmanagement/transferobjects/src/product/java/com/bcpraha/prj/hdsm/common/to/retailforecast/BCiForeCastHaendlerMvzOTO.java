package com.bcpraha.prj.hdsm.common.to.retailforecast;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiForeCastHaendlerMvzOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 8/17/2021 7:26 PM
 */
public interface BCiForeCastHaendlerMvzOTO extends BCiOutputDataObject {

	Long getIdHaendler();
	Integer getMvz();

}
