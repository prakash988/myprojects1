package com.bcpraha.prj.psafs.dal.dao;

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
	 * Gets external system DAO
	 *
	 * @return external system DAO
	 */
	BCiExternalSystemDAO getExternalSystemDAO();

	/**
	 * @return arcad DAO
	 */
	BCiArcadDAO getArcadDAO();

	/**
	 * @return cronos DAO
	 */
	BCiCronosDAO getCronosDAO();

	/**
	 * @return isis DAO
	 */
	BCiIsisDAO getIsisDAO();

	/**
	 * @return fpc DAO
	 */
	BCiFpcDAO getFpcDAO();

	/**
	 * Gets resource DAO
	 *
	 * @return resource DAO
	 */
	BCiResourceDAO getResourceDAO();

	/**
	 * Gets dealer DAO
	 *
	 * @return dealer DAO
	 */
	BCiDealerDAO getDealerDAO();

	/**
	 * Gets customer DAO
	 *
	 * @return customer DAO
	 */
	BCiCustomerDAO getCustomerDAO();

	/**
	 * Gets protocol DAO
	 *
	 * @return protocol DAO
	 */
	BCiProtocolDAO getProtocolDAO();

	/**
	 * Gets contact DAO
	 *
	 * @return contact DAO
	 */
	BCiContactDAO getContactDAO();

	/**
	 * Gets car DAO
	 *
	 * @return car DAO
	 */
	BCiCarDAO getCarDAO();

	/**
	 * Gets car model DAO
	 *
	 * @return car model DAO
	 */
	BCiCarModelDAO getCarModelDAO();

	/**
	 * Gets sales DAO
	 *
	 * @return sales DAO
	 */
	BCiSalesDAO getSalesDAO();

	/**
	 * Gets bonus DAO
	 *
	 * @return bonus DAO
	 */
	BCiBonusDAO getBonusDAO();

	/**
	 * Gets finance DAO
	 *
	 * @return finance DAO
	 */
	BCiFinanceDAO getFinanceDAO();

}