package com.bcpraha.prj.hdsm.dal.common.meinefzg;

import com.bcpraha.common.hibernate.type.BCcAbstractEnumStringUserType;
import com.bcpraha.prj.hdsm.bl.common.meinefzg.BCnMeineFzgBestellungPhase;

/**
 * <p>
 * Title: {@link BCcMeineFzgBestellungPhaseEnumUserType}
 * </p>
 * <p>
 * Description: Enum user type for Bestellung phase from Meine Fahrzeuge module
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Stefan Felber
 * @date 20.12.2019 11:32:51
 */
public class BCcMeineFzgBestellungPhaseEnumUserType  extends BCcAbstractEnumStringUserType<BCnMeineFzgBestellungPhase> {

	public static final String PATH = "com.bcpraha.prj.hdsm.dal.common.meinefzg.BCcMeineFzgBestellungPhaseEnumUserType";

	/**
	 * Constructs {@link BCcMeineFzgBestellungPhaseEnumUserType}
	 */
	public BCcMeineFzgBestellungPhaseEnumUserType() {
		super(BCnMeineFzgBestellungPhase.class);
	}

	@Override
	protected boolean isNullSupported() {
		return true;
	}
}
