package com.bcpraha.prj.psafs.bl.core.extsys.profleets;

import java.io.OutputStream;
import java.util.Collection;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.datamng.parser.csv.BCiCsvSerializer;
import com.bcpraha.prj.psafs.bl.core.extsys.profleets.data.BCcProfleetsUserData;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcExternalSsoUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalProfleetsUserExportProvider}
 * </p>
 * <p>
 * Description: Profleets user export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 21.05.2018 10:48
 */
@Service
public class BCcExternalProfleetsUserExportProvider extends BCcExternalProfleetsCommonExportProvider<BCcProfleetsUserData>
		implements BCiExternalProfleetsUserExportProvider {

	@Override
	@Transactional(readOnly = true)
	public void exportData(
			OutputStream aOutputStream,
			Collection<BCcDataId> aDataIdCollection,
			BCiExportContextHolder aExportContextHolder,
			BCcDataId aExternalSystemLogId) throws Exception {

		BCiCsvSerializer<BCcProfleetsUserData> csvSerializer = createCsvSerializer();

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		List<BCcUserEO> userList = systemDAO.getUserList(aDataIdCollection);

		csvSerializer.serialize(aOutputStream, userList, userEO -> createUserData(userEO, aExportContextHolder));
	}

	private BCcProfleetsUserData createUserData(
			BCcUserEO aUserEO, BCiExportContextHolder aExportContextHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMandantEO mandantEO = systemDAO.getMandant(aExportContextHolder.getMandant());
		BCcExternalSsoUserEO externalSsoUserEO = systemDAO.findExternalSsoUser(mandantEO.getMandantId(), aUserEO.getUserId());

		if (externalSsoUserEO == null) {
			getLogger().warn("There is no external sso user for [" + aUserEO.getUserId() + " , " + mandantEO.getMandant() + "] !");
		}

		BCcProfleetsUserData profleetsUserData = new BCcProfleetsUserData();

		profleetsUserData.setCountryCode(BCcExternalProfleetsCommonExportProvider.COUNTRY_CODE);
		profleetsUserData.setBrandCode(resolveBrandCode(aExportContextHolder.getMandant()));

		profleetsUserData.setMovementCode(resolveMovementCode());
		profleetsUserData.setUserId(aUserEO.getUserId());
		profleetsUserData.setLastName(aUserEO.getLastName());
		profleetsUserData.setFirstName(aUserEO.getFirstName());
		profleetsUserData.setRpiUserIdentifier(externalSsoUserEO != null ? externalSsoUserEO.getUserIdent() : null);
		profleetsUserData.setManagerUserId(null);
		profleetsUserData.setFiller(StringUtils.EMPTY);

		return profleetsUserData;
	}

	@Override
	protected Class<BCcProfleetsUserData> getExportDataClass() {
		return BCcProfleetsUserData.class;
	}

	/**
	 * @return movement code
	 */
	@Override
	protected String resolveMovementCode() {
		return "USER";
	}
}
