package com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.report;

import java.util.Date;
import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.util.filter.BCnComparisonOperator;
import com.bcpraha.prj.sdbp.bl.common.common.BCnConditionAssignmentType;
import com.bcpraha.prj.sdbp.bl.facade.to.planning.volume.potential.BCiPotentialVolumePlanCarModelDataOTO;

/**
 * <p>
 * Title: {@link BCiPotentialVolumePlanningSectionReportDataOTO}
 * </p>
 * <p>
 * Description: Potential Volume Planning Report Sheet Data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author vojtech.foret
 * @date 18.10.2021 12:22
 */
public interface BCiPotentialVolumePlanningSectionReportDataOTO extends BCiOutputDataObject {

	/**
	 * Gets name.
	 *
	 * @return the name
	 */
	String getName();

	/**
	 * Gets importer arrival date comparison operator.
	 *
	 * @return the importer arrival date comparison operator
	 */
	BCnComparisonOperator getImporterArrivalDateComparisonOperator();

	/**
	 * Gets importer arrival date.
	 *
	 * @return the importer arrival date
	 */
	Date getImporterArrivalDate();

	/**
	 * Gets stock arrival date comparison operator.
	 *
	 * @return the stock arrival date comparison operator
	 */
	BCnComparisonOperator getStockArrivalDateComparisonOperator();

	/**
	 * Gets dealer arrival date.
	 *
	 * @return the dealer arrival date
	 */
	Date getStockArrivalDate();

	/**
	 * Gets nadin action condition assignment type.
	 *
	 * @return the nadin action condition assignment type
	 */
	BCnConditionAssignmentType getNadinActionConditionAssignmentType();

	/**
	 * Gets nadin action code list.
	 *
	 * @return the nadin action code list
	 */
	List<String> getNadinActionCodeList();

	/**
	 * Gets customer category condition assignment type.
	 *
	 * @return the customer category condition assignment type
	 */
	BCnConditionAssignmentType getCustomerCategoryConditionAssignmentType();

	/**
	 * Gets customer category code list.
	 *
	 * @return the customer category code list
	 */
	List<String> getCustomerCategoryCodeList();

	/**
	 * Gets selling dealer condition assignment type.
	 *
	 * @return the selling dealer condition assignment type
	 */
	BCnConditionAssignmentType getSellingDealerConditionAssignmentType();

	/**
	 * Gets selling dealer number list.
	 *
	 * @return the selling dealer number list
	 */
	List<String> getSellingDealerNumberList();

	/**
	 * Gets supplier dealer condition assignment type.
	 *
	 * @return the supplier dealer condition assignment type
	 */
	BCnConditionAssignmentType getSupplierDealerConditionAssignmentType();

	/**
	 * Gets supplier dealer number list.
	 *
	 * @return the supplier dealer number list
	 */
	List<String> getSupplierDealerNumberList();

	/**
	 * Gets car model data.
	 *
	 * @return the car model data
	 */
	BCiPotentialVolumePlanCarModelDataOTO getCarModelData();

}
