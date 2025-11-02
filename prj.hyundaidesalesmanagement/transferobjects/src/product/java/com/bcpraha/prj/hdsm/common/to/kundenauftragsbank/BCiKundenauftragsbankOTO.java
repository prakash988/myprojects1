package com.bcpraha.prj.hdsm.common.to.kundenauftragsbank;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiKundenauftragsbankOTO}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vaclav.pustejovsky
 * @date 09.11.2022 10:04
 */

@PlTO
public interface BCiKundenauftragsbankOTO extends BCiOutputDataObject {

	/**
	 * last 3 months for treeview column titles 
	 * @return
	 */
	List<String> getLast3MonthsNames();

	/**
	 * data
	 * @return
	 */
	List<BCiKundenauftragsbankItemOTO> getData();
}
