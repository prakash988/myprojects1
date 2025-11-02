package com.bcpraha.prj.psafs.bl.core.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.ao.BCiExternalAOProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.BCiExternalArcadProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.bko.BCiExternalBkoProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.BCiExternalDialogProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.BCiExternalEssorProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.opv.BCiExternalOpvProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.BCiExternalProfleetsProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.psabank.BCiExternalPsaBankProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.pv.BCiExternalPvProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.sso.BCiExternalPsaSsoProvider;

/**
 * <p>
 * Title: {@link BCiExternalProviderManager}
 * </p>
 * <p>
 * Description: External system provider manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author jan.milota
 * @version $Rev$
 * @date 4. 4. 2014 10:10:08
 */
public interface BCiExternalProviderManager {

	/**
	 * Gets an external common provider for the given external system ID
	 *
	 * @param aExternalSystemId ID of the external system
	 * @return provider for the given ID (if it exists) or <code>null</code>
	 */
	BCiExternalCommonProvider getProvider(BCcDataId aExternalSystemId);

	/**
	 * @return the arcadProvider
	 */
	BCiExternalArcadProvider getArcadProvider();

	/**
	 * @return the bkoProvider
	 */
	BCiExternalBkoProvider getBkoProvider();

	/**
	 * @return the dialogProvider
	 */
	BCiExternalDialogProvider getDialogProvider();

	/**
	 * @return the essorProvider
	 */
	BCiExternalEssorProvider getEssorProvider();

	/**
	 * @return the psaSsoProvider
	 */
	BCiExternalPsaSsoProvider getPsaSsoProvider();

	/**
	 * @return the psaBankProvider
	 */
	BCiExternalPsaBankProvider getPsaBankProvider();

	/**
	 * @return the profleetsProvider
	 */
	BCiExternalProfleetsProvider getProfleetsProvider();

	/**
	 * @return the aoProvider
	 */
	BCiExternalAOProvider getAOProvider();

	/**
	 * @return the opvProvider
	 */
	BCiExternalOpvProvider getOpvProvider();

	BCiExternalPvProvider getPvProvider();

}
