package com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBonusCarModelItemITO}
 * </p>
 * <p>
 * Description: Bonus car model item ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 5.8.2021 21:10
 */
@BlTO
@PlTO(idProperty = "carModelId")
public interface BCiBonusCarModelItemITO extends BCiInputDataObject {

	/**
	 * @return the identifier of the car model
	 */
	BCcDataId getCarModelId();

	/**
	 * @return the target volume
	 */
	Integer getTargetVolume();

}
