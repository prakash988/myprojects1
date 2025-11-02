package com.bcpraha.prj.hdsm.common.to.admin;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>Title: {@link BCiRegionOTO}</p>
 * <p>
 * Description: Region OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @version $Rev$
 * @date 15.01.2019 16:41
 */

@PlTO(idProperty = "idRegion")
public interface BCiRegionOTO extends BCiRegionTO, BCiOutputDataObject {

}
