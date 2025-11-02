package com.bcpraha.prj.hdsm.common.to.planer;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.prj.hdsm.bl.common.planer.BCnPlanerItemTyp;

/**
 * <p>
 * Title: {@link BCiPlanerItemOTO}
 * </p>
 * <p>
 * Description: Each object represents a Bestellung or Ausnahmegenehmigung.
 * In fact it corresponds to one row in the planer detail.
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 09.04.2020 16:51
 */
public interface BCiPlanerItemOTO extends BCiOutputDataObject {

	Long getIdModellSet();

	BCnPlanerItemTyp getPlanerItemTyp();

	List<BCiPlanerEventOTO> getPlanerEventList();

	Date getDatumVon();

	Date getDatumBis();

}
