package com.bcpraha.prj.sdbp.bl.facade.to.admin.planning;

import java.util.Date;
import java.util.List;

import javax.validation.Valid;
import javax.validation.constraints.Min;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.BlTO;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdbp.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiStockPlanningParameterITO}
 * </p>
 * <p>
 * Description: Stock planning parameter ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 13.05.2021 12:48
 */
@PlTO
@BlTO
public interface BCiStockPlanningParameterITO extends BCiInputDataObject {

	/**
	 * @return car model list
	 */
	@Valid
	List<BCcDataId> getCarModelList();

	/**
	 * @return car model list
	 */
	@Valid
	List<BCcDataId> getCustomerCategoryList();

	/**
	 * @return valid since
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_STOCK_PP_ENTITY.VALID_SINCE_NULLABLE)
	Date getValidSince();

	/**
	 * @return valid until
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_STOCK_PP_ENTITY.VALID_UNTIL_NULLABLE)
	Date getValidUntil();

	/**
	 * @return stock in days
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DPL_STOCK_PP_ENTITY.STOCK_IN_DAYS_NULLABLE)
	@Min(0)
	Integer getStockInDays();

	/**
	 * @return active
	 */
	boolean isActive();

}
