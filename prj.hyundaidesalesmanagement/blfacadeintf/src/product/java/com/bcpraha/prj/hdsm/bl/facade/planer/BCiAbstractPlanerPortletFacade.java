package com.bcpraha.prj.hdsm.bl.facade.planer;

import javax.validation.Valid;

import org.springframework.validation.annotation.Validated;

import com.bcpraha.common.common.BCiMessageOTO;
import com.bcpraha.common.common.datamng.BCiOutputDataObject;
import com.bcpraha.common.common.datamng.annotation.ValidTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletBasicInfoOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletDataOTO;
import com.bcpraha.prj.hdsm.common.to.planer.BCiPortletRequestITO;

/**
 * <p>
 * Title: {@link BCiAbstractPlanerPortletFacade}
 * </p>
 * <p>
 * Description: TODO: Add description
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @date 02.05.2020 11:48
 */
@Validated
public interface BCiAbstractPlanerPortletFacade {

	/**
	 * Gets portlet basic info
	 *
	 * @return BCiPortletBasicInfoOTO
	 */
	@ValidTO
	@Valid
	BCiPortletBasicInfoOTO getPortletBasicInfo();

	/**
	 * Gets data for portlet. Two types of object which can be return is possible {@link BCiPortletDataOTO} or {@link BCiMessageOTO}
	 *
	 * @param aRequestITO a request data
	 * @return {@link BCiPortletDataOTO} if data is available, otherwise{@link BCiMessageOTO} with message information
	 */
	@Valid
	@ValidTO
	BCiOutputDataObject getPortletData(@Valid @ValidTO BCiPortletRequestITO aRequestITO);

}
