package com.bcpraha.prj.psafs.bl.facade.to.customer;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.system.BCnMandant;

/**
 * <p>
 * Title: {@link BCiCustomerProtocolInfoOTO}
 * </p>
 * <p>
 * Description: customer protocol info OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 2/18/2021 3:39 PM
 */
@PlTO
public interface BCiCustomerProtocolInfoOTO extends BCiOutputDataObject {

	/**
	 * @return mandant
	 */
	@NotNull
	BCnMandant getMandant();

	/**
	 * @return the mandant code
	 */
	@NotNull
	String getMandantCode();

	/**
	 * @return last protocol remaining days
	 */
	Integer getLastProtocolRemainingDays();
}
