package com.bcpraha.prj.psafs.dal.eo.extsys;

import java.util.Collection;

import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMarketMandantDependentEO;

/**
 * <p>
 * Title: {@link BCiExternalSystemDataEO}
 * </p>
 * <p>
 * Description: External data EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.10.2020 10:55
 */
public interface BCiExternalSystemDataEO<T extends BCiExternalSystemDataLogEO> extends BCiMarketMandantDependentEO {

	/**
	 * @return external system
	 */
	BCcExternalSystemEO getExternalSystem();

	/**
	 * @param aExternalSystemEO external system
	 */
	void setExternalSystem(BCcExternalSystemEO aExternalSystemEO);

	/**
	 * @param aMarketMandantEO the market mandant
	 */
	void setMarketMandant(BCcMarketMandantEO aMarketMandantEO);

	/**
	 * @return external log collection
	 */
	Collection<T> getExternalLogCollection();

}
