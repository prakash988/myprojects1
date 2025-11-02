package com.bcpraha.prj.psafs.dal.dao.extsys.isis;

import java.util.List;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcIsisCoftEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.isis.BCcIsisEfftEO;

/**
 * <p>
 * Title: {@link BCiIsisDAO}
 * </p>
 * <p>
 * Description: ISIS dao
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author marketa.jarkovska
 * @date 3/30/2022 2:52 PM
 */
public interface BCiIsisDAO extends BCiCommonDAO {

	/**
	 * Finds isis coft
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aDoNumber do number
	 * @param aVin vin
	 * @return isis coft
	 */
	BCcIsisCoftEO findIsisCoft(BCcDataId aMarketMandantId, String aDoNumber, String aVin);

	/**
	 * Insert isis coft
	 *
	 * @param aIsisCoftEO the EO to insert
	 * @return the inserted EO
	 */
	BCcIsisCoftEO insertIsisCoft(BCcIsisCoftEO aIsisCoftEO);

	/**
	 * Finds isis efft
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aDoNumber do number
	 * @param aVin vin
	 * @param aCeElementCode ce element code
	 * @return isis efft
	 */
	BCcIsisEfftEO findIsisEfft(BCcDataId aMarketMandantId, String aDoNumber, String aVin, String aCeElementCode);

	/**
	 * Insert isis efft
	 *
	 * @param aIsisEfftEO the EO to insert
	 * @return the inserted EO
	 */
	BCcIsisEfftEO insertIsisEfft(BCcIsisEfftEO aIsisEfftEO);

	/**
	 * Gets Isis EFFT List
	 *
	 * @param aMarketMandantId market mandant id
	 * @param aOrderNumber order number
	 * @param aIsDeleted is deleted
	 * @return isis EFFT list
	 */
	List<BCcIsisEfftEO> getIsisEfftList(BCcDataId aMarketMandantId, String aOrderNumber, Boolean aIsDeleted);

}
