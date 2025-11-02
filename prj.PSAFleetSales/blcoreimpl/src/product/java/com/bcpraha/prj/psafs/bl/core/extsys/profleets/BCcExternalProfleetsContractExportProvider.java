package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.io.OutputStream;
import java.util.Collection;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCcProfleetsContractData;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCiProfleetsContractData;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractHistoryEO;
import com.bcpraha.prj.psafs.dal.eo.customer.contract.BCcCustomerContractTypeEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsContractExportProvider}
 * </p>
 * <p>
 * Description:
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 16.05.2018 10:53
 */
@Service
public class BCcExternalProfleetsContractExportProvider extends BCcExternalProfleetsCommonExportProvider<BCiProfleetsContractData>
		implements BCiExternalProfleetsContractExportProvider {

	@Override
	@Transactional(readOnly = true)
	public void exportData(
			OutputStream aOutputStream,
			Collection<BCcDataId> aDataIdCollection,
			BCiExportContextHolder aExportContextHolder,
			BCcDataId aExternalSystemLogId) throws Exception {

		BCiCsvSerializer<BCiProfleetsContractData> serializer = createCsvSerializer();

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		List<BCcCustomerContractEO> customerContractList = customerDAO.getCustomerContractList(aDataIdCollection);

		serializer.serialize(
				aOutputStream,
				customerContractList,
				(aCustomerContractEO) -> createContractData(aCustomerContractEO, aExportContextHolder));
	}

	private BCiProfleetsContractData createContractData(
			BCcCustomerContractEO aCustomerContractEO,
			BCiExportContextHolder aExportContextHolder) {

		BCcDealerEO dealerEO = aCustomerContractEO.getDealer();
		BCcCustomerContractHistoryEO customerContractHistoryEO = aCustomerContractEO.getLastCustomerContractHistory();
		BCcCustomerContractTypeEO contractTypeEO = customerContractHistoryEO.getContractType();

		BCcDataId userId = resolveUserId(aCustomerContractEO, aExportContextHolder.getUserIdSet());

		BCcProfleetsContractData profleetsContractData = new BCcProfleetsContractData();
		profleetsContractData.setCountryCode(COUNTRY_CODE);
		profleetsContractData.setBrandCode(resolveBrandCode(dealerEO));
		profleetsContractData.setMovementCode(resolveMovementCode());
		profleetsContractData.setContractId(aCustomerContractEO.getCustomerContractId());
		profleetsContractData.setCustomerId(aCustomerContractEO.getCustomerId());
		profleetsContractData.setContractTypeId(contractTypeEO.getCustomerContractTypeId());
		profleetsContractData.setValidStartDate(aCustomerContractEO.getValidSince());
		profleetsContractData.setValidEndDate(aCustomerContractEO.getValidUntil());
		profleetsContractData.setUserId(userId);
		profleetsContractData.setFiller(StringUtils.EMPTY);

		return profleetsContractData;
	}

	@Override
	protected Class<BCiProfleetsContractData> getExportDataClass() {
		return BCiProfleetsContractData.class;
	}

	@Override
	protected String resolveMovementCode() {
		return "CONT";
	}
}
