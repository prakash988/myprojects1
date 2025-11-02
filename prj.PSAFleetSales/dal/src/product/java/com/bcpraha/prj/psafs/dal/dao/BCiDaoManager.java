package com.bcpraha.prj.psafs.dal.dao;

import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.contact.BCiContactDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerSelectionDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.news.BCiNewsDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.task.BCiTaskDAO;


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
 * @date 1.2.2013 20:27:24
 * @version $Rev$
 */
public interface BCiDaoManager { 
	
	/**
	 * Gets system DAO
	 * @return system DAO
	 */
	BCiSystemDAO getSystemDAO();

	/**
	 * Gets external system DAO
	 * @return external system DAO
	 */
	BCiExternalSystemDAO getExternalSystemDAO();
	
	/**
	 * Gets resource DAO
	 * @return resource DAO
	 */
	BCiResourceDAO getResourceDAO();

	/**
	 * Gets news DAO
	 * @return news DAO
	 */
	BCiNewsDAO getNewsDAO();
	
	/**
	 * Gets dealer DAO
	 * @return dealer DAO
	 */
	BCiDealerDAO getDealerDAO();
	
	/**
	 * Gets customer DAO
	 * @return customer DAO
	 */
	BCiCustomerDAO getCustomerDAO();

	/**
	 * Gets customer selection DAO
	 * @return customer selection DAO
	 */
	BCiCustomerSelectionDAO getCustomerSelectionDAO();
	
	/**
	 * Gets task DAO
	 * @return task DAO
	 */
	BCiTaskDAO getTaskDAO();

	/**
	 * Gets contact DAO
	 * @return contact DAO
	 */
	BCiContactDAO getContactDAO();

	/**
	 * Gets car DAO
	 * @return car DAO
	 */
	BCiCarDAO getCarDAO();
	
}