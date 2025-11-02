package com.bcpraha.prj.sdsc.bl.core.common;

import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.common.core.BCcAbstractCommonCore;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.sdsc.dal.dao.BCiDaoManager;
import com.bcpraha.prj.sdsc.dal.dao.salesman.BCiSalesmanDAO;
import com.bcpraha.prj.sdsc.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.sdsc.dal.eo.salesman.BCcSalesmanEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserAccountGroupEO;
import com.bcpraha.prj.sdsc.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcCommonCoreService}
 * </p>
 * <p>
 * Description: Common core service
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev:$
 * @date 16.3.2013 21:12:16
 */
public abstract class BCcCommonCoreService extends BCcAbstractCommonCore {

	@Autowired
	private BCiDaoManager daoManager;

	@Autowired
	private BCiTransactionalConcurrencyMediator transactionalConcurrencyMediator;

	/**
	 * Gets DAO manager
	 *
	 * @return DAO manager
	 */
	protected final BCiDaoManager getDaoManager() {
		return daoManager;
	}

	/**
	 * Gets transactional Concurrency Mediator
	 *
	 * @return transactional Concurrency Mediator
	 */
	protected final BCiTransactionalConcurrencyMediator getTransactionalConcurrencyMediator() {
		return transactionalConcurrencyMediator;
	}

	protected final Set<BCcDataId> resolveGroupedSalesmanIdSet(
			BCcDataId aDepartmentId,
			BCcSalesmanEO aSalesmanEO,
			boolean aConsiderParentGroups) {

		if (aDepartmentId == null) {
			throw new IllegalArgumentException("Department can not be null!");
		}

		BCiDaoManager daoManager = getDaoManager();
		BCiSalesmanDAO salesmanDAO = daoManager.getSalesmanDAO();
		BCiSystemDAO systemDAO = daoManager.getSystemDAO();

		BCcUserEO userEO = aSalesmanEO.getUser();

		BCcDataId masterUserId;
		Set<BCcDataId> userIdSet;
		if (aConsiderParentGroups) {
			masterUserId = null;
			userIdSet = Set.of(userEO.getUserId());
		}
		else {
			masterUserId = userEO.getUserId();
			userIdSet = null;
		}

		List<BCcUserAccountGroupEO> userAccountGroupList = systemDAO.getUserAccountGroupList(
				aDepartmentId,
				masterUserId,
				userIdSet,
				null,
				null,
				null);
		BCcUserAccountGroupEO userAccountGroupEO = userAccountGroupList.stream().
				max(Comparator.comparing(e -> e.getUserAccountGroupItemCollection().size()))
				.orElse(null);

		if (userAccountGroupEO == null) {
			return Set.of(aSalesmanEO.getSalesmanId());
		}

		List<BCcSalesmanEO> salesmanList = salesmanDAO.getSalesmanList(null, null, userAccountGroupEO.getUserAccountGroupId(), null, null);
		Set<BCcDataId> salesmanIdSet = salesmanList.stream().map(BCcSalesmanEO::getSalesmanId).collect(Collectors.toUnmodifiableSet());

		return salesmanIdSet;
	}
}
