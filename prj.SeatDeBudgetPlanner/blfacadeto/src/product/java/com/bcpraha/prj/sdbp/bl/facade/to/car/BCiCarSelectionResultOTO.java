package com.bcpraha.prj.sdbp.bl.facade.to.car;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiCarSelectionResultOTO}
 * </p>
 * <p>
 * Description: The Car Selection Result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Vojtech Foret
 * @date 17.05.2019 11:29
 */
@PlTO
public interface BCiCarSelectionResultOTO extends BCiOutputDataObject {

	/**
	 * @return number of the selected cars
	 */
	Integer getSelectedCars();

	/**
	 * @return list of identifications not found in the database
	 */
	List<String> getNotFoundCarList();

}
