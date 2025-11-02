package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.Date;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerEventTyp;

/**
 * <p>
 * Title: {@link BCiPlanerEventOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 09.04.2020 16:53
 */
public interface BCiPlanerEventOTO extends BCiOutputDataObject  {

	BCnPlanerEventTyp getPlanerEventTyp();

	Date getDatumVon();

	Date getDatumBis();

}
