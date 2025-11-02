package com.bcpraha.prj.psafs.bl.facade.to.customer;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCiSalesAreaAssigmentOTO;
import com.bcpraha.prj.psafs.bl.facade.to.system.BCnSalesAreaAssigmentType;

/**
 * <p>
 * Title: {@link BCiCustomerSalesAreaAssigmentOTO}
 * </p>
 * <p>
 * Description: Customer sales area assigment OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.09.2020 8:24
 */
@PlTO
public interface BCiCustomerSalesAreaAssigmentOTO extends BCiSalesAreaAssigmentOTO {

	/**
	 * @return responsible since
	 */
	Date getResponsibleSince();

	/**
	 * @return assigment type
	 */
	@NotNull
	BCnSalesAreaAssigmentType getAssigmentType();

}
