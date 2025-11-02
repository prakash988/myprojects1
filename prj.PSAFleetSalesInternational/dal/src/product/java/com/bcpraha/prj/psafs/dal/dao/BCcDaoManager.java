package com.bcpraha.prj.psafs.dal.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.prj.psafs.dal.dao.bonus.BCiBonusDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarDAO;
import com.bcpraha.prj.psafs.dal.dao.car.BCiCarModelDAO;
import com.bcpraha.prj.psafs.dal.dao.contact.BCiContactDAO;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.dealer.BCiDealerDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.BCiExternalSystemDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.arcad.BCiArcadDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.cronos.BCiCronosDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.fpc.BCiFpcDAO;
import com.bcpraha.prj.psafs.dal.dao.extsys.isis.BCiIsisDAO;
import com.bcpraha.prj.psafs.dal.dao.finance.BCiFinanceDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.resource.BCiResourceDAO;
import com.bcpraha.prj.psafs.dal.dao.sales.BCiSalesDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;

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
	private BCiExternalSystemDAO externalSystemDAO;

	@Autowired
	private BCiArcadDAO arcadDAO;

	@Autowired
	private BCiCronosDAO cronosDAO;

	@Autowired
	private BCiIsisDAO isisDAO;

	@Autowired
	private BCiFpcDAO fpcDAO;

	@Autowired
	private BCiResourceDAO resourceDAO;

	@Autowired
	private BCiDealerDAO dealerDAO;

	@Autowired
	private BCiCustomerDAO customerDAO;

	@Autowired
	private BCiProtocolDAO protocolDAO;

	@Autowired
	private BCiContactDAO contactDAO;

	@Autowired
	private BCiCarDAO carDAO;

	@Autowired
	private BCiCarModelDAO carModelDAO;

	@Autowired
	private BCiSalesDAO salesDAO;

	@Autowired
	private BCiBonusDAO bonusDAO;

	@Autowired
	private BCiFinanceDAO financeDAO;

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
	public BCiArcadDAO getArcadDAO() {
		return arcadDAO;
	}

	@Override
	public BCiCronosDAO getCronosDAO() {
		return cronosDAO;
	}

	@Override
	public BCiIsisDAO getIsisDAO() {
		return isisDAO;
	}

	@Override
	public BCiFpcDAO getFpcDAO() {
		return fpcDAO;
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
	public BCiDealerDAO getDealerDAO() {
		return dealerDAO;
	}

	@Override
	public BCiCustomerDAO getCustomerDAO() {
		return customerDAO;
	}

	@Override
	public BCiProtocolDAO getProtocolDAO() {
		return protocolDAO;
	}

	@Override
	public BCiContactDAO getContactDAO() {
		return contactDAO;
	}

	@Override
	public BCiCarDAO getCarDAO() {
		return carDAO;
	}

	@Override
	public BCiCarModelDAO getCarModelDAO() {
		return carModelDAO;
	}

	@Override
	public BCiSalesDAO getSalesDAO() {
		return salesDAO;
	}

	@Override
	public BCiBonusDAO getBonusDAO() {
		return bonusDAO;
	}

	@Override
	public BCiFinanceDAO getFinanceDAO() {
		return financeDAO;
	}
}
