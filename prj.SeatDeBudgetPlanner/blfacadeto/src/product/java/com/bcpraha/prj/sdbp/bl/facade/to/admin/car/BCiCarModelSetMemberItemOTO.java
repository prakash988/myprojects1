package com.bcpraha.prj.sdbp.bl.facade.to.admin.car;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.car.BCnCarBrand;

/**
 * <p>
 * Title: {@link BCiCarModelSetMemberItemOTO}
 * </p>
 * <p>
 * Description: Car model set member item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 17.07.2023 10:06
 */
@PlTO(idProperty = "carModelId")
public interface BCiCarModelSetMemberItemOTO extends BCiOutputDataObject {

	/**
	 * @return car model id
	 */
	BCcDataId getCarModelId();

	/**
	 * @return carModelCode
	 */
	String getCarModelCode();

	/**
	 * @return carModelSetName
	 */
	String getCarModelName();

	/**
	 * @return car brand
	 */
	BCnCarBrand getCarBrand();

}
