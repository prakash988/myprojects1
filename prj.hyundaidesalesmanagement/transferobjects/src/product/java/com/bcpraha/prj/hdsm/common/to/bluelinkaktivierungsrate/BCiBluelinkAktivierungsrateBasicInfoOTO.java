package com.bcpraha.prj.hdsm.common.to.bluelinkaktivierungsrate;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.hdsm.bl.common.bluelinkaktivierungsrate.BCnShowDelivered;

/**
 * <p>
 * Title: {@link BCiBluelinkAktivierungsrateBasicInfoOTO}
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
public interface BCiBluelinkAktivierungsrateBasicInfoOTO extends BCiOutputDataObject {

	/**
	 * return possible values for combobox
	 * @return
	 */
	List<Date> getPossibleValues();

	/**
	 * getMaxDate and is also default date
	 * @return
	 */
	Date getDefaultDate();

	/**
	 * @return show delivered default value
	 */
	BCnShowDelivered getShowDeliveredDefault();

}
