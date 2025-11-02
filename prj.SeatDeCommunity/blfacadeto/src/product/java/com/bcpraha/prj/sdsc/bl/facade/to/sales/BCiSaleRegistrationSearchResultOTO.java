package com.bcpraha.prj.sdsc.bl.facade.to.sales;

import javax.validation.Valid;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.common.util.enums.BCnPermissionLevel;
import com.bcpraha.prj.sdsc.bl.common.sale.BCnSaleRegistrationFilterType;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiRecordPositionInResultSetOTO;

/**
 * <p>
 * Title: {@link BCiSaleRegistrationSearchResultOTO}
 * </p>
 * <p>
 * Description: Sale registration search result OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 08.02.2019 16:20
 */
@PlTO
public interface BCiSaleRegistrationSearchResultOTO extends BCiOutputDataObject {

	/**
	 * @return sale registration exist
	 */
	boolean isSaleRegistrationExist();

	/**
	 * @return is salesman context change needed
	 */
	boolean isSalesmanContextChangeNeeded();

	/**
	 * @return the identifier of the salesman
	 */
	BCcDataId getSalesmanId();

	/**
	 * @return year
	 */
	Integer getYear();

	/**
	 * @return sale registration filter type
	 */
	BCnSaleRegistrationFilterType getSaleRegistrationFilterType();

	/**
	 * @return sale registration position
	 */
	@Valid
	BCiRecordPositionInResultSetOTO getSaleRegistrationRecordPosition();

	/**
	 * @return get salesman context selection permission level
	 */
	BCnPermissionLevel getSalesmanContextSelectionPermissionLevel();

}
