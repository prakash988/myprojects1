package com.bcpraha.prj.psafs.bl.core.extsys;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.arcad.BCiExternalArcadProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.bodistri.BCiExternalBoDistriProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.c1st.BCiExternalC1stProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.carpool.BCiExternalCarPoolProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.contrib.BCiExternalContribProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.cronos.BCiExternalCronosProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.dialog.BCiExternalDialogProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.essor.BCiExternalEssorProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.fad.BCiExternalFadProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.fpc.BCiExternalFpcProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ft.BCiExternalFtProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.geos.BCiExternalGeosProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.BCiExternalIfdbProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.isis.BCiExternalIsisProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.BCiExternalProfleetsProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.BCiExternalReclidProvider;
import com.bcpraha.prj.psafs.bl.core.extsys.sdh.BCiExternalSdhProvider;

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
	 * @return the dialogProvider
	 */
	BCiExternalCronosProvider getCronosProvider();

	/**
	 * @return the isisProvider
	 */
	BCiExternalIsisProvider getIsisProvider();

	/**
	 * @return the profleetsProvider
	 */
	BCiExternalProfleetsProvider getProfleetsProvider();

	/**
	 * @return the Geos Provider
	 */
	BCiExternalGeosProvider getGeosProvider();

	/**
	 * @return fpc provider
	 */
	BCiExternalFpcProvider getFpcProvider();

	/**
	 * @return reclid provider
	 */
	BCiExternalReclidProvider getReclidProvider();

	/**
	 * @return ifdb provider
	 */
	BCiExternalIfdbProvider getIfdbProvider();

	/**
	 * @return ft provider
	 */
	BCiExternalFtProvider getFtProvider();

	/**
	 * @return fad provider
	 */
	BCiExternalFadProvider getFadProvider();

	/**
	 * @return sdh provider
	 */
	BCiExternalSdhProvider getSdhProvider();

	/**
	 * @return bo distri provider
	 */
	BCiExternalBoDistriProvider getBoDistriProvider();

	/**
	 * @return c1st provider
	 */
	BCiExternalC1stProvider getC1stProvider();

	/**
	 * @return contrib provider
	 */
	BCiExternalContribProvider getContribProvider();

	/**
	 * @return essor provider
	 */
	BCiExternalEssorProvider getEssorProvider();

	/**
	 * @return dialog provider
	 */
	BCiExternalDialogProvider getDialogProvider();

	/**
	 * @return car pool provider
	 */
	BCiExternalCarPoolProvider getCarPoolProvider();

}
