package com.bcpraha.prj.psafs.bl.facade.to.common;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnDataOriginType;

/**
 * <p>
 * Title: {@link BCiDataOriginTypeAwareOTO}
 * </p>
 * <p>
 * Description: Data Origin Type Aware OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 06.09.2021 09:22
 */
@PlTO
public interface BCiDataOriginTypeAwareOTO extends BCiOutputDataObject {

	/**
	 * Gets Data Origin Type
	 *
	 * @return data origin type
	 */
	BCnDataOriginType getOriginType();

}
