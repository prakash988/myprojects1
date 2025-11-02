package com.bcpraha.prj.hdsm.dal.common.system;

import com.bcpraha.prj.hdsm.bl.common.system.BCnMandant;
import com.bcpraha.prj.hdsm.dal.common.BCcCommonEnumBenutzerType;


/**
 * <p>Title: {@link BCcMandantEnumBenutzerType}</p>
 * <p>Description: User type for mandant enum</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 16:09:39
 * @version $Rev: 3176 $
 *
 */
public class BCcMandantEnumBenutzerType extends BCcCommonEnumBenutzerType<BCnMandant> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.system.BCcMandantEnumBenutzerType";
	
	/**
	 * Constructs {@link BCcMandantEnumBenutzerType}
	 */
	public BCcMandantEnumBenutzerType() {
		super(BCnMandant.class);
	}

	@Override
	protected boolean isNullSupported() {
		return false;
	}

}
