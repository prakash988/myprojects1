package com.bcpraha.prj.psafs.bl.common.to.protocol;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnDiscountType;
import com.bcpraha.prj.psafs.bl.common.to.common.BCiCellValueOTO;

/**
 * <p>
 * Title: {@link BCiDiscountTypeCellValueOTO}
 * </p>
 * <p>
 * Description: discount type cell value
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 1/26/2022 2:04 PM
 */
@PlTO
public interface BCiDiscountTypeCellValueOTO extends BCiCellValueOTO<BCnDiscountType> {
}
