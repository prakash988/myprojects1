package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.facade.to.common.view.BCiWidgetContextDataOTO;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationListContextDataOTO}
 * </p>
 * <p>
 * Description: Sale registration list context data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 01.03.2019 15:33
 */
@PlTO
public interface BCiSaleRegistrationListContextDataOTO extends BCiWidgetContextDataOTO {

	/**
	 * @return sale registration id
	 */
	BCcDataId getSaleRegistrationId();

	/**
	 * @return year
	 */
	Integer getYear();

	/**
	 * @return sale registration filter type
	 */
	BCnSaleRegistrationFilterType getSaleRegistrationFilterType();

}
