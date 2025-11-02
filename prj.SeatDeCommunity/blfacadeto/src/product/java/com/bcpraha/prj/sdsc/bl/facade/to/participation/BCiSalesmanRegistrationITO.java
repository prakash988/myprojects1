package com.bcpraha.prj.sdsc.bl.facade.to.participation;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanType;
import com.bcpraha.prj.sdsc.bl.common.to.metadata.BCcgTOConstraintMetadata;

/**
 * <p>
 * Title: {@link BCiSalesmanRegistrationITO}
 * </p>
 * <p>
 * Description: Salesman registration data ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 14.01.2019 16:54
 */
@PlTO
public interface BCiSalesmanRegistrationITO extends BCiTocUserAgreementITO {

	/**
	 * Gets salesman type
	 *
	 * @return type of the salesman
	 */
	@Nullable(value = BCcgTOConstraintMetadata.DSY_SALESMAN_ENTITY.SALESMAN_TYPE_NULLABLE)
	BCnSalesmanType getSalesmanType();

}
