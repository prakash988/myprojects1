package com.bcpraha.prj.hdsm.common.to.anfrage;

import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.common.to.common.BCiCommonLongAndStringITO;
import com.bcpraha.prj.hdsm.dal.eo.anfrage.BCcKulanzEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCiAbstractKulanzInfoITO}
 * </p>
 * <p>
 * Description: Kulanz Info ITO 
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author nishanth.valappil
 * @date 05-07-2023 10:11
 */
public interface BCiAbstractKulanzInfoITO extends BCiInputDataObject, BCiAbstractSimpleKulanzInfoITO {

	/**
	 * @return
	 */
	BCiCommonLongAndStringITO getZustaendig();

	/**
	 * @return {@link BCcKulanzEO#getBenutzerAlsVkfBearbeiter()}
	 */
	BCiCommonLongAndStringITO getBearbeiter();

}