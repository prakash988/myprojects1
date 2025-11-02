package com.bcpraha.prj.psafs.bl.facade.to.admin.centralaccount;

import java.util.List;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;

/**
 * <p>
 * Title: {@link BCiCentralAccountITO}
 * </p>
 * <p>
 * Description: Central account ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author martin.jurcik
 * @date 10.07.2024 14:40
 */
@PlTO
public interface BCiCentralAccountITO extends BCiInputDataObject {

	/**
	 * Retrieves selected sales type list
	 *
	 * @return selected sales type list
	 */
	@Size(min = 1)
	@NotNull
	List<BCnProtocolSalesType> getProtocolSalesTypeList();

}
