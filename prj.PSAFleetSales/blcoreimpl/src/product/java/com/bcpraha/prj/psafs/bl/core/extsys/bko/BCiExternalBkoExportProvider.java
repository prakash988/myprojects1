package com.bcpraha.prj.psafs.bl.core.extsys.bko;

import java.io.IOException;
import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCiExternalCommonExportProvider;
import com.healthmarketscience.jackcess.Database;

/**
 * <p>
 * Title: {@link BCiExternalBkoExportProvider}
 * </p>
 * <p>
 * Description: External BKO export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author jan.milota
 * @date 12. 2. 2014 12:24:49
 * @version $Rev$
 */
public interface BCiExternalBkoExportProvider extends BCiExternalCommonExportProvider {

	/**
	 * @param aCustomerIdBuffer customer ID batch
	 * @param aDb db
	 * @param aExternalSystemId external system ID
	 * @return b
	 * @throws IOException e
	 */
	int exportCustomerBatch(List<BCcDataId> aCustomerIdBuffer, Database aDb, BCcDataId aExternalSystemId) throws IOException;

	/**
	 * @param aDealerIdBuffer dealer ID batch
	 * @param aDb db
	 * @param aExternalSystemId external system ID
	 * @return b
	 * @throws IOException e
	 */
	int exportDealerBatch(List<BCcDataId> aDealerIdBuffer, Database aDb, BCcDataId aExternalSystemId) throws IOException;
}
