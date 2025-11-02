package com.bcpraha.prj.hdsm.common.to.penetrationsRate;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPenetrationsRatePortletTableRowOTO}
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
 * @author radka.kolembusova
 * @date 28.06.2023
 */

@PlTO
public interface BCiPenetrationsRatePortletTableRowOTO extends BCiOutputDataObject {

	/**
	 * @return the first column (row name)
	 */
	String getRowName();

	/**
	 * @return column of stufe 2
	 */
	BCiPenetrationsRatePortletDataItemOTO getRowData();
}
