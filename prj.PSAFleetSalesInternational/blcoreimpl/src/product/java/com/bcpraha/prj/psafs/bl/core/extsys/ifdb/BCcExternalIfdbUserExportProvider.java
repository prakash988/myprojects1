package com.bcpraha.prj.psafs.bl.core.extsys.ifdb;

import java.util.List;

import org.hibernate.LockMode;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCcIfdbUser;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCiIfdbUser;
import com.bcpraha.prj.psafs.bl.core.extsys.ifdb.data.BCnIfdbDataType;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalIfdbUserExportProvider}
 * </p>
 * <p>
 * Description: Ifdb user export provider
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
public class BCcExternalIfdbUserExportProvider extends BCcExternalIfdbCommonExportProvider<BCiIfdbUser, BCcUserEO>
		implements BCiExternalIfdbUserExportProvider {

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder,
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
	protected BCiIfdbUser convertRecord(
			BCcUserEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();
		BCcMarketMandantEO marketMandantEO = systemDAO.getMarketMandant(aMarketMandantId);

		String mandantCode = resolveMandantCode(aExportContextHolder, marketMandantEO.getMandant().getMandant());
		String marketCode = resolveMarketCode(aExportContextHolder, marketMandantEO.getMarket().getMarketId());

		BCcIfdbUser ifdbUser = new BCcIfdbUser();

		ifdbUser.setUserCode(aDataEO.getUserCode());
		ifdbUser.setFirstName(aDataEO.getFirstName());
		ifdbUser.setLastName(aDataEO.getLastName());
		ifdbUser.setMandantCode(mandantCode);
		ifdbUser.setMarketCode(marketCode);
		ifdbUser.setUserIdent(aDataEO.getUserIdent());
		ifdbUser.setManagerUserId(null);

		return ifdbUser;
	}

	@Override
	protected void processExportedEntity(
			BCcUserEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
	}

	@Override
	public void performRollback(BCiExternalIfdbExportContextHolder aExportContextHolder) {
	}

	@Override
	protected void rollbackExport(
			BCcUserEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalIfdbExportContextHolder aExportContextHolder) {
		throw new UnsupportedOperationException();
	}

	@Override
	protected boolean isOnlyPrimaryContextSupported() {
		return true;
	}

	@Override
	protected Class<BCiIfdbUser> getExportDataClass() {
		return BCiIfdbUser.class;
	}

	@Override
	protected BCnIfdbDataType getDataType() {
		return BCnIfdbDataType.USER;
	}
}
