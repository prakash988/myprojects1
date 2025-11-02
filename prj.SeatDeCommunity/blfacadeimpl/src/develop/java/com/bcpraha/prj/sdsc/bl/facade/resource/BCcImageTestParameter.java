package com.bcpraha.prj.sdsc.bl.facade.resource;

import com.bcpraha.prj.sdsc.bl.common.param.BCcCommonTestParameter;
import com.bcpraha.prj.sdsc.bl.common.system.BCiUserTestParameter;

/**
 * <p>
 * Title: {@link BCcImageTestParameter}
 * </p>
 * <p>
 * Description: Image test parameter
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @date 19.10.2016 22:11:22
 * @version $Rev: 403 $
 */
public class BCcImageTestParameter extends BCcCommonTestParameter implements BCiImageTestParameter {

	private final byte[] imageData;

	/**
	 * Constructs {@link BCcImageTestParameter}
	 * 
	 * @param aUser Test user
	 * @param aImageData Image data
	 */
	public BCcImageTestParameter(BCiUserTestParameter aUser, byte[] aImageData) {
		super(aUser);
		imageData = aImageData;
	}

	@Override
	public byte[] getImageData() {
		return imageData;
	}

}
