package com.bcpraha.prj.sdbp.bl.facade.to.planning.common;

import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPlanningSheetItemOTO}
 * </p>
 * <p>
 * Description: Planning sheet item OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 24.08.2021 8:45
 */
@PlTO(idProperty = "itemId")
public interface BCiPlanningSheetItemOTO extends BCiCommonPlanningSheetItemOTO, BCiPlanningTreeItemOTO {
}
