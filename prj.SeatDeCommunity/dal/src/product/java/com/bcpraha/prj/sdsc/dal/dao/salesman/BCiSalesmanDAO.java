package com.bcpraha.prj.sdsc.dal.dao.salesman;

import java.util.Collection;
import java.util.List;

import org.hibernate.LockMode;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.dal.dao.common.BCiCommonDAO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanStatusHistoryEO;

/**
 * <p>
 * Title: {@link BCiSalesmanDAO}
 * </p>
 * <p>
 * Description: Salesman DAO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2016 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 30.01.2017 22:55
 */
public interface BCiSalesmanDAO extends BCiCommonDAO {

	/**
	 * Gets the salesman
	 *
	 * @param aSalesmanId the identifier of the salesman
	 * @param aLockMode the lock mode
	 * @return the salesman
	 */
	BCcSalesmanEO getSalesman(BCcDataId aSalesmanId, LockMode aLockMode);

	/**
	 * Inserts salesman
	 *
	 * @param aSalesmanEO the salesman
	 * @return inserted salesman
	 */
	BCcSalesmanEO insertSalesman(BCcSalesmanEO aSalesmanEO);

	/**
	 * Finds the salesman
	 *
	 * @param aSalesmanId the identifier of the salesman
	 * @return the salesman or <code>null</code>
	 */
	BCcSalesmanEO findSalesman(BCcDataId aSalesmanId);

	/**
	 * Gets list of salesman
	 *
	 * @param aSearchPattern Search pattern
	 * @param aUserStates user state list
	 * @param aUserAccountGroupId the user account group id
	 * @param aSlaveUserAccountExist Indicates whether the salesman is connected to slave user account
	 * @param aSalesmanGroupDefinitionIdCollection collection of the salesman group definition ids
	 * @return List of found salesmen
	 */
	List<BCcSalesmanEO> getSalesmanList(
			String aSearchPattern,
			BCnUserState[] aUserStates,
			BCcDataId aUserAccountGroupId,
			Boolean aSlaveUserAccountExist,
			Collection<BCcDataId> aSalesmanGroupDefinitionIdCollection);

	/**
	 * Gets id list of salesman ids
	 *
	 * @param aDealerId dealer id
	 * @param aSlaveUserAccountExist Indicates whether the salesman is connected to slave user account
	 * @param aMinimalSalesmanId minimal salesman id
	 * @param aRecordCount record count
	 * @return List of salesmen ids
	 */
	List<BCcDataId> getSalesmanIdList(
			BCcDataId aDealerId,
			Boolean aSlaveUserAccountExist,
			BCcDataId aMinimalSalesmanId,
			Integer aRecordCount);

	/**
	 * Inserts salesman status history
	 *
	 * @param aSalesmanStatusHistoryEO salesman status history
	 * @return inserted salesman status history
	 */
	BCcSalesmanStatusHistoryEO insertSalesmanStatusHistory(BCcSalesmanStatusHistoryEO aSalesmanStatusHistoryEO);

}
