package com.bcpraha.prj.psafs.bl.facade.to.bonus.exclusions;

import java.util.List;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiBonusExclusionListConditionITO}
 * </p>
 * <p>
 * Description: Bonus exclusion list condition ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 06.08.2021 15:04
 */
@PlTO
public interface BCiBonusExclusionListConditionITO extends BCiBonusExclusionConditionITO {

	/**
	 * @return item id list
	 */
	@Nullable(false)
	@Valid
	List<BCiBonusExclusionConditionItemITO> getItemList();
}
