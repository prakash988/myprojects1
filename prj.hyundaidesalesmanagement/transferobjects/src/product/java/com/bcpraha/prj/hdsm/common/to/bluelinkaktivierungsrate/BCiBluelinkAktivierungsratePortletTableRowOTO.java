package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsratePortletTableRowOTO}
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
public interface BCiBluelinkAktivierungsratePortletTableRowOTO extends BCiOutputDataObject {

	/**
	 * @return the first column (row name)
	 */
	String getRowName();

	/**
	 * @return the row is bold
	 */
	boolean isBold();
	/**
	 * @return the row is transparent
	 */
	boolean getIsTransparent();

	/**
	 * @return column of stufe 1
	 */
	BCiBluelinkAktivierungsratePortletDataItemOTO getStufe1();

	/**
	 * @return column of stufe 2
	 */
	BCiBluelinkAktivierungsratePortletDataItemOTO getStufe2();


}
