package com.bcpraha.prj.psafs.bl.facade.to.bonus.configuration;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBonusCarModelAdditionResultOTO}
 * </p>
 * <p>
 * Description: Bonus car model addition result
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.08.2021 9:58
 */
@PlTO
public interface BCiBonusCarModelAdditionResultOTO extends BCiOutputDataObject {

	/**
	 * @return is relevant car model
	 */
	boolean isRelevantCarModel();

	/**
	 * @return new bonus car model
	 */
	@Valid
	BCiBonusCarModelItemOTO getBonusCarModelItem();

}
