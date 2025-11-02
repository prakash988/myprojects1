package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsratePortletDataOTO}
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
public interface BCiBluelinkAktivierungsratePortletDataOTO extends BCiOutputDataObject {
	List<BCiBluelinkAktivierungsratePortletTableRowOTO> getTableData();
	BCiBluelinkAktivierungsratePortletDataItemOTO getIstHdlzulKfzNichtAktiv();
	BCiBluelinkAktivierungsratePortletDataItemOTO getIstKunzulKfzNichtAktiv();
	BCiBluelinkAktivierungsratePortletDataItemOTO getIstKunzulAppNichtAktiv();

}
