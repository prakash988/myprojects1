package com.bcpraha.prj.hdsm.common.to.planer;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiPlusMinAnzahlHhOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 13.02.2023 8:10
 */
public interface BCiPlusMinAnzahlHhOTO extends BCiOutputDataObject {
	Long getIdModelSet();

	int getCount();
}
