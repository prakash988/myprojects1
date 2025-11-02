package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.data.BCcReclidUser;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.data.BCiReclidUser;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalReclidUserExportProvider}
 * </p>
 * <p>
 * Description: Reclid user export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 22.10.2020 22:21
 */
@Service
public class BCcExternalReclidUserExportProvider extends BCcExternalReclidCommonExportProvider<BCiReclidUser, BCcUserEO>
		implements BCiExternalReclidUserExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalReclidExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		List<BCcDataId> userIdList = systemDAO.getUserIdList(marketMandantEO.getMarketId());
		return userIdList;
	}

	@Override
	protected BCcUserEO loadExportedData(BCcDataId aDataId) {
		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcUserEO userEO = systemDAO.getUser(aDataId, LockMode.NONE);
		return userEO;
	}

	@Override
	protected BCiReclidUser convertRecord(
			BCcUserEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalReclidExportContextHolder aExportContextHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		String mandantCode = resolveMandantCode(aExportContextHolder, marketMandantEO.getMandant().getMandant());
		String marketCode = resolveMarketCode(aExportContextHolder, marketMandantEO.getMarket().getMarketId());

		BCcReclidUser reclidUser = new BCcReclidUser();

		reclidUser.setUserCode(aDataEO.getUserCode());
		reclidUser.setFirstName(aDataEO.getFirstName());
		reclidUser.setLastName(aDataEO.getLastName());
		reclidUser.setMandantCode(mandantCode);
		reclidUser.setMarketCode(marketCode);
		reclidUser.setUserIdent(aDataEO.getUserIdent());
		reclidUser.setManagerUserId(null);

		return reclidUser;
	}

	@Override
	protected void processExportedEntity(
			BCcUserEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalReclidExportContextHolder aExportContextHolder) {
	}

	@Override
	public void performRollback(BCiExternalReclidExportContextHolder aExportContextHolder) {
	}

	@Override
	protected void rollbackExport(
			BCcUserEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalReclidExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException();
	}

	@Override
	protected boolean resolveIsExportedDataRelevant(int aRecordCount) {
		return false;
	}

	@Override
	protected String resolveExportContextCode() {
		return "USER";
	}

	@Override
	protected String resolveExportNameCode() {
		return "USERS_IFDB";
	}

	@Override
	protected boolean isOnlyPrimaryContextSupported() {
		return true;
	}

	@Override
	protected Class<BCiReclidUser> getExportDataClass() {
		return BCiReclidUser.class;
	}

}
