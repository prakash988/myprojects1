package com.bcpraha.prj.sdbp.bl.facade.budget.baseline.parser;

import java.io.InputStream;

import com.bcpraha.prj.sdbp.bl.facade.to.budget.baseline.BCiBaselineBudgetPlanDataITO;

/**
 * <p>
 * Title: {@link BCiBaselineBudgetPlanParser}
 * </p>
 * <p>
 * Description: The baseline budget plan parser
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 18.03.2021 20:28
 */
public interface BCiBaselineBudgetPlanParser {

	/**
	 * @param aInputStream input stream
	 * @return parsed ITO
	 */
	BCiBaselineBudgetPlanDataITO parse(InputStream aInputStream);

}
