package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnBluelinkAktivierungsrateColumnTyp;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsratePortletDataItemOTO}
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
 * @date 22.06.2023
 */
@PlTO
@BlTO
public interface BCiBluelinkAktivierungsratePortletDataItemOTO extends BCiOutputDataObject {

	/**
	 * @return value for sensitive link
	 */
	String getValue();

	/**
	 * @return column type (for sensitive link to fahrzeuge browse)
	 */
	BCnBluelinkAktivierungsrateColumnTyp getColumnType();

	/**
	 * @return "The value is here: {#$} and this is the end."
	 */
	String getFormat();

}
