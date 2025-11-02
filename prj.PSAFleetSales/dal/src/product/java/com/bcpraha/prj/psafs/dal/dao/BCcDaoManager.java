package com.bcpraha.prj.psafs.dal.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
 * @date 1.2.2013 20:27:47
 * @version $Rev$
 */
@Service
public class BCcDaoManager implements BCiDaoManager {

	@Autowired
	private BCiSystemDAO systemDAO;

	@Autowired
	private BCiExternalSystemDAO externalSystemDAO;
	
	@Autowired
	private BCiResourceDAO resourceDAO;

	@Autowired
	private BCiNewsDAO newsDAO;

	@Autowired
	private BCiDealerDAO dealerDAO;

	@Autowired
	private BCiCustomerDAO customerDAO;

	@Autowired
	private BCiCustomerSelectionDAO customerSelectionDAO;
	
	@Autowired
	private BCiTaskDAO taskDAO;

	@Autowired
	private BCiContactDAO contactDAO;

	@Autowired
	private BCiCarDAO carDAO;
	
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
	public BCiExternalSystemDAO getExternalSystemDAO() {
		return externalSystemDAO;
	}

	@Override
	public BCiResourceDAO getResourceDAO() {
		return resourceDAO;
	}

	@Override
	public BCiNewsDAO getNewsDAO() {
		return newsDAO;
	}

	@Override
	public BCiDealerDAO getDealerDAO() {
		return dealerDAO;
	}

	@Override
	public BCiCustomerDAO getCustomerDAO() {
		return customerDAO;
	}

	@Override
	public BCiCustomerSelectionDAO getCustomerSelectionDAO() {
		return customerSelectionDAO;
	}
	
	@Override
	public BCiTaskDAO getTaskDAO() {
		return taskDAO;
	}

	@Override
	public BCiContactDAO getContactDAO() {
		return contactDAO;
	}

	@Override
	public BCiCarDAO getCarDAO() {
		return carDAO;
	}
	
}
