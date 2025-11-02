package com.bcpraha.prj.hdsm.dal.common.orm;

import static com.bcpraha.common.util.common.BCsExceptionFactory.localizableException;

//import de.seat.praemien.common.co.i18n.BCrgSDPBundle;
//import de.seat.praemien.common.co.user.BCiUser;
//import de.seat.praemien.dal.common.BCiSystemOperationDAO;

import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.transaction.support.DefaultTransactionStatus;

import com.bcpraha.common.resmng.i18n.BCsLocalizator;
import com.bcpraha.common.spring.common.AutowiredLogger;
import com.bcpraha.common.spring.common.context.BCsApplicationContext;
import com.bcpraha.prj.hdsm.bl.common.i18n.BCrgHDSMBundle;
import com.bcpraha.prj.hdsm.dal.common.BCiCurrentBenutzerProvider;
import com.bcpraha.prj.hdsm.dal.common.BCiSystemOperationDAO;

/**
 * <p>
 * Title: {@link BCcHibernateTransactionManager}
 * </p>
 * <p>
 * Description: This transaction manager protocols the current user into a temporary table.
 * This information is then used by the triggers.
 * (This file was created as a copy and modification of the corresponding SDP file.)
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author ladislav.nagy
 * @version $Rev: 10273 $
 * @date 25.4.2019 19:22:20
 */
public class BCcHibernateTransactionManager extends HibernateTransactionManager {

	@AutowiredLogger
	private final Logger log = null;

	@Autowired
	private BCiSystemOperationDAO commonLoginDAO;

//	@Autowired
//	private BCiUser user;

	//@Autowired
	private BCiCurrentBenutzerProvider currentBenutzerProvider;

	@Override
	protected void doBegin(Object aTransaction, org.springframework.transaction.TransactionDefinition aDefinition) {

//		Long idUser = this.user.getIdUser();
		/* HPTASK ladislav.nagy 25.04.2019 23:46  Ensure it returns something, even in case o automated tests. */
		Long idBenutzer = getCurrentUserProvider().getCurrentIdBenutzer();

		super.doBegin(aTransaction, aDefinition);

		try {
			if (idBenutzer != null) {
				commonLoginDAO.loginUserToTemporaryTable(idBenutzer);
			}
			else {
				// temporal login - if the user is in logging process he has no IdUser assigned. From
				// this reason we use "system job" user for the user initialization.
				/* HPTASK ladislav.nagy 25.04.2019 23:46  Change. */
				commonLoginDAO.loginUserToTemporaryTable(1L);
			}

			if (log.isTraceEnabled()) {
				log.trace(String.format("Transaction began in thread [%d].", Thread.currentThread().getId()));
			}
		}
		catch (Exception e) {
			doCleanupAfterCompletion(aTransaction);
			throw localizableException(
					/* LPTASK ladislav.nagy 25.04.2019 20:38  localize */
					"Die Verbindung wurde abgebrochen.",
					e);
		}
	}

	@Override
	protected void doRollback(DefaultTransactionStatus aStatus) {
		super.doRollback(aStatus);

		if (log.isTraceEnabled()) {
			log.trace(String.format("Transaction rollback in thread [%d].", Thread.currentThread().getId()));
		}
	}

	@Override
	protected void doCommit(DefaultTransactionStatus aStatus) {
		super.doCommit(aStatus);

		if (log.isTraceEnabled()) {
			log.trace(String.format("Transaction commit in thread [%d].", Thread.currentThread().getId()));
		}
	}

	private BCiCurrentBenutzerProvider getCurrentUserProvider() {
		if (currentBenutzerProvider == null) {
			currentBenutzerProvider = BCsApplicationContext.getApplicationContext().getBean(BCiCurrentBenutzerProvider.class);
		}
		return currentBenutzerProvider;
	}

	private static final long serialVersionUID = 1L;
}
