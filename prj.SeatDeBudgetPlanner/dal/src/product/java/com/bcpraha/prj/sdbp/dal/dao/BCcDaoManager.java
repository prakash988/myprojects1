package com.bcpraha.prj.sdbp.dal.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.sdbp.dal.dao.budget.BCiBudgetDAO;
import com.bcpraha.prj.sdbp.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.sdbp.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.sdbp.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.BCiPlanningDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiPromoteActionDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.monetary.BCiTocTextBlockDAO;
import com.bcpraha.prj.sdbp.dal.dao.planning.parameter.BCiPlanningParameterDAO;
import com.bcpraha.prj.sdbp.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.sdbp.dal.dao.system.BCiSystemDAO;

/**
 * <p>
 * Title: {@link BCcDaoManager}
 * </p>
 * <p>
 * Description: DAO manager
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev$
 * @date 1.2.2013 20:27:47
 */
@Service
public class BCcDaoManager implements BCiDaoManager {

	@Autowired
	private BCiSystemDAO systemDAO;

	@Autowired
	private BCiResourceDAO resourceDAO;

	@Autowired
	private BCiExternalSystemDAO externalSystemDAO;

	@Autowired
	private BCiBudgetDAO budgetDAO;

	@Autowired
	private BCiPlanningDAO planningDAO;

	@Autowired
	private BCiPlanningParameterDAO planningParameterDAO;

	@Autowired
	private BCiPromoteActionDAO promoteActionDAO;

	@Autowired
	private BCiCarDAO carDAO;

	@Autowired
	private BCiCustomerDAO customerDAO;

	@Autowired
	private BCiTocTextBlockDAO tocTextBlockDAO;

	/**
	 * Constructs {@link BCcDaoManager}
	 */
	public BCcDaoManager() {
		super();
	}

	@Override
	public BCiSystemDAO getSystemDAO() {
		return systemDAO;
	}

	@Override
	public BCiResourceDAO getResourceDAO() {
		return resourceDAO;
	}

	@Override
	public BCiExternalSystemDAO getExternalSystemDAO() {
		return externalSystemDAO;
	}

	@Override
	public BCiBudgetDAO getBudgetDAO() {
		return budgetDAO;
	}

	@Override
	public BCiPlanningDAO getPlanningDAO() {
		return planningDAO;
	}

	@Override
	public BCiPlanningParameterDAO getPlanningParameterDAO() {
		return planningParameterDAO;
	}

	@Override
	public BCiPromoteActionDAO getPromoteActionDAO() {
		return promoteActionDAO;
	}

	@Override
	public BCiCarDAO getCarDAO() {
		return carDAO;
	}

	@Override
	public BCiCustomerDAO getCustomerDAO() {
		return customerDAO;
	}

	@Override
	public BCiTocTextBlockDAO getTocTextBlockDAO() {
		return tocTextBlockDAO;
	}
}
