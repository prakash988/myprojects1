package com.bcpraha.prj.sdsc.bl.core.extsys.dwh;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.spring.orm.concurrency.BCiTransactionalConcurrencyMediator;
import com.bcpraha.prj.sdsc.bl.core.extsys.common.BCcExternalCommonProvider;
import com.bcpraha.prj.sdsc.dal.dao.dealer.BCiDealerDAO;

/**
 * <p>
 * Title: {@link BCcExternalDwhProvider}
 * </p>
 * <p>
 * Description: External Dwh provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 07.12.2018 14:28
 */
@Service
public class BCcExternalDwhProvider extends BCcExternalCommonProvider implements BCiExternalDwhProvider {

	@Autowired
	private BCiExternalDwhDealerImportProvider dealerImportProvider;

	@Override
	public void importDealerData() {

		BCiDealerDAO dealerDAO = getDaoManager().getDealerDAO();

		List<BCcDataId> dealerIdList = getTransactionalConcurrencyMediator().execute(
				dealerDAO::getDealerIdList,
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Loads dealers id list.");
		dealerIdList.forEach(e -> getTransactionalConcurrencyMediator().execute(
				() -> dealerImportProvider.importDealerData(e, null, true),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Imports dealer [" + e + "] data."));

		List<String> externalGsDealerNumberList = getTransactionalConcurrencyMediator().execute(
				() -> dealerDAO.getExternalGsDealerNumberList(true, false),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Loads gs dealers number list.");
		externalGsDealerNumberList.forEach(e -> getTransactionalConcurrencyMediator().execute(
				() -> dealerImportProvider.importDealerData(null, e, true),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Imports Gs dealer [" + e + "] data."
		));

		List<BCcDataId> dealerPartnershipIdList = getTransactionalConcurrencyMediator().execute(
				dealerDAO::getDealerPartnershipIdList,
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"Loads dealer partnership id list."
		);
		dealerPartnershipIdList.forEach(e -> getTransactionalConcurrencyMediator().execute(
				() -> dealerImportProvider.importDealerPartnershipData(e),
				BCiTransactionalConcurrencyMediator.BCnCommandType.NO_TRANSACTIONAL_COMMAND,
				"The dealer [" + e + "] partnership data import."));
	}

	@Override
	public void importDealerData(BCcDataId aDealerId, String aDealerNumber) {
		dealerImportProvider.importDealerData(aDealerId, aDealerNumber, true);
	}
}
