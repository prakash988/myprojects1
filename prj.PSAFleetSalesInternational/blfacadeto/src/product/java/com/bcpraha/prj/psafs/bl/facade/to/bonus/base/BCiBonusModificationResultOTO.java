package com.bcpraha.prj.psafs.bl.facade.to.bonus.base;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBonusModificationResultOTO}
 * </p>
 * <p>
 * Description: Bonus modification OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.01.2022 16:38
 */
@PlTO
public interface BCiBonusModificationResultOTO extends BCiOutputDataObject {

	/**
	 * @return invalidated profitability study list
	 */
	List<String> getInvalidatedProfitabilityStudyList();

}
