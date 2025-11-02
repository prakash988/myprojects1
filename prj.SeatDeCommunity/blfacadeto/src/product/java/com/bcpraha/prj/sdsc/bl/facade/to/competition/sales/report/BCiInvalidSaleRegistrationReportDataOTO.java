package com.bcpraha.prj.sdsc.bl.facade.to.competition.sales.report;

import java.util.List;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;

/**
 * <p>
 * Title: {@link BCiInvalidSaleRegistrationReportDataOTO}
 * </p>
 * <p>
 * Description: Invalid sale registration report data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 04.02.2019 11:22
 */
public interface BCiInvalidSaleRegistrationReportDataOTO extends BCiOutputDataObject {

	/**
	 * @return competition name.
	 */
	String getCompetitionName();

	/**
	 * @return sale registration total count
	 */
	Integer getSaleRegistrationTotalCount();

	/**
	 * @return valid sale registration count
	 */
	Integer getValidSaleRegistrationCount();

	/**
	 * @return invalid sale registration count
	 */
	Integer getInvalidSaleRegistrationCount();

	/**
	 * @return salesman count
	 */
	Integer getSalesmanCount();

	/**
	 * @return report item list
	 */
	List<BCiInvalidSaleRegistrationReportItemOTO> getReportItemList();

}
