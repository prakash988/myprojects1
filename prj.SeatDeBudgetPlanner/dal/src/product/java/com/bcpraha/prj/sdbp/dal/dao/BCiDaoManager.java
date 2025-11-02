package com.bcpraha.prj.sdbp.dal.dao;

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
 * Title: {@link BCiDaoManager}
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
 * @date 1.2.2013 20:27:24
 */
public interface BCiDaoManager {

	/**
	 * Gets system DAO
	 *
	 * @return system DAO
	 */
	BCiSystemDAO getSystemDAO();

	/**
	 * Gets resource DAO
	 *
	 * @return resource DAO
	 */
	BCiResourceDAO getResourceDAO();

	/**
	 * Gets external system DAO
	 *
	 * @return external system DAO
	 */
	BCiExternalSystemDAO getExternalSystemDAO();

	/**
	 * Gets budget DAO
	 *
	 * @return budget DAO
	 */
	BCiBudgetDAO getBudgetDAO();

	/**
	 * @return planning DAO
	 */
	BCiPlanningDAO getPlanningDAO();

	/**
	 *
	 * @return planning parameter DAO
	 */
	BCiPlanningParameterDAO getPlanningParameterDAO();

	/**
	 * Gets promote action DAO
	 *
	 * @return promote action DAO
	 */
	BCiPromoteActionDAO getPromoteActionDAO();

	/**
	 * Gets car DAO
	 *
	 * @return car DAO
	 */
	BCiCarDAO getCarDAO();

	/**
	 * Gets customer DAO
	 *
	 * @return customer DAO
	 */
	BCiCustomerDAO getCustomerDAO();

	/**
	 * Gets toc text block DAO
	 *
	 * @return toc text block DAO
	 */
	BCiTocTextBlockDAO getTocTextBlockDAO();
}