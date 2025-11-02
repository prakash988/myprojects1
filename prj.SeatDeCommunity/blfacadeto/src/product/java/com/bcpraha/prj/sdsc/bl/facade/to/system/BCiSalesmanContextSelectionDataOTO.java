package com.bcpraha.prj.sdsc.bl.facade.to.system;

import com.bcpraha.common.common.BCiKeyValueOTO;
import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;

/**
 * <p>
 * Title: {@link BCiSalesmanContextSelectionDataOTO}
 * </p>
 * <p>
 * Description: Salesman context selection data OTO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 10.01.2019 14:08
 */
@PlTO
public interface BCiSalesmanContextSelectionDataOTO extends BCiOutputDataObject {

	/**
	 * @return salesman
	 */
	BCiKeyValueOTO<BCcDataId, String> getSalesman();

	/**
	 * @return salesman group definition name
	 */
	String getSalesmanGroupDefinitionName();

}
