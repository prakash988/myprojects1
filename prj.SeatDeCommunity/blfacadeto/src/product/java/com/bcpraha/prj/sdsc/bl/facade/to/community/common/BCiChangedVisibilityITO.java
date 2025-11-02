package com.bcpraha.prj.sdsc.bl.facade.to.community.common;

import java.util.Date;

import javax.validation.constraints.NotNull;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.BCiInputDataObject;
import com.bcpraha.common.common.datamng.annotation.PlTO;
import com.bcpraha.prj.sdsc.bl.common.to.common.BCiVersionable;

/**
 * <p>
 * Title: {@link BCiChangedVisibilityITO}
 * </p>
 * <p>
 * Description: The changed visibility ITO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 4. 11. 2016 11:33:48
 * @version $Rev$
 */
@PlTO
public interface BCiChangedVisibilityITO extends BCiInputDataObject, BCiVersionable {

	/**
	 * @return the identifier of the data
	 */
	@NotNull
	BCcDataId getDataId();
	
	/**
	 * @return the visibility flag
	 */
	boolean isVisible();

	/**
	 * @return the optional condition for the case when the "data" is set to visible. 
	 */
	Date getVisibleSince();
}

