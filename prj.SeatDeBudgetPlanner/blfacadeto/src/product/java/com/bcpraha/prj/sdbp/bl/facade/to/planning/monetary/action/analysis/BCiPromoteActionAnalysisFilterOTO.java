package com.bcpraha.prj.sdbp.bl.facade.to.planning.monetary.action.analysis;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiPromoteActionAnalysisFilterOTO}
 * </p>
 * <p>
 * Description: The promote action analysis filter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 26.03.2023 22:13
 */
@PlTO
public interface BCiPromoteActionAnalysisFilterOTO extends BCiInputDataObject {

//	/**
//	 * Gets planning sheet a id
//	 *
//	 * @return planning sheet a id
//	 */
//	BCcDataId getPlanningSheetAId();
//
//	/**
//	 * Gets planning sheet b id
//	 *
//	 * @return planning sheet b id
//	 */
//	BCcDataId getPlanningSheetBId();

	/**
	 * Gets baseline budget list
	 *
	 * @return baseline budget list
	 */
	List<BCiPromoteActionAnalysisFilterBaselineBudgetOTO> getBaselineBudgetList();

//	/**
//	 * @return the list of the promote actions
//	 */
//	List<BCcDataId> getPromoteActionIdList();
//
//	/**
//	 * @return the list of the car models
//	 */
//	List<BCcDataId> getCarModelIdList();
//
//	/**
//	 * @return the list of the selected customer categories
//	 */
//	List<BCcDataId> getCustomerCategoryIdList();
//
//	/**
//	 * @return the promote action valid since (filter)
//	 */
//	@NotNull
//	Date getValidSince();
//
//	/**
//	 * @return the promote action valid until (filter)
//	 */
//	@NotNull
//	Date getValidUntil();
//
//	/**
//	 * @return the list of selected data source types
//	 */
//	List<BCnDataSourceType> getDataSourceTypeList();
//
//	/**
//	 * @return the list of selected promote action type groups
//	 */
//	List<BCcDataId> getPromoteActionTypeGroupIdList();
//
//	/***
//	 * @return the list of selected items
//	 */
//	List<BCcDataId> getSelectedItemIdList();
//
//	/***
//	 * @return the list of selected items
//	 */
//	boolean isShowOnlySelectedItems();

}
