package com.bcpraha.prj.psafs.bl.core.extsys.reclid;

import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.LockMode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.util.BCsObjectUtils;
import com.bcpraha.prj.psafs.bl.common.context.BCsLocaleContextHolder;
import com.bcpraha.prj.psafs.bl.common.extsys.BCnExternalSystemType;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolLevel;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolSalesType;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.data.BCcReclidProtocol;
import com.bcpraha.prj.psafs.bl.core.extsys.reclid.data.BCiReclidProtocol;
import com.bcpraha.prj.psafs.bl.core.protocol.BCiProtocolCoreService;
import com.bcpraha.prj.psafs.dal.dao.BCiDaoManager;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.dao.system.BCiSystemDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.extsys.BCcExternalSystemLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolLogEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolTypeEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;

/**
 * <p>
 * Title: {@link BCcExternalReclidProtocolExportProvider}
 * </p>
 * <p>
 * Description: External reclid protocol export provider
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 24.10.2020 15:04
 */
@Service
public class BCcExternalReclidProtocolExportProvider extends BCcExternalReclidCommonExportProvider<BCiReclidProtocol, BCcExternalProtocolEO>
		implements BCiExternalReclidProtocolExportProvider {

	@Autowired
	private BCiProtocolCoreService protocolCoreService;

	@Override
	protected List<BCcDataId> resolveExportedEntityIdList(
			BCcDataId aMarketMandantId,
			BCiExternalReclidExportContextHolder aExportContextHolder,
			Boolean aIsExportRequired,
			BCcDataId aLastExportLogId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcDataId> protocolIdList = protocolDAO.getExternalProtocolIdList(
				aMarketMandantId,
				BCnExternalSystemType.RECLID.getItemCode(),
				aIsExportRequired,
				aLastExportLogId);

		return protocolIdList;
	}

	@Override
	protected BCcExternalProtocolEO loadExportedData(BCcDataId aDataId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcExternalProtocolEO externalProtocolEO = protocolDAO.getExternalProtocol(aDataId, LockMode.PESSIMISTIC_WRITE);
		return externalProtocolEO;
	}

	@Override
	protected boolean validateExportedEntity(BCcExternalProtocolEO aDataEO) {
		return aDataEO.isExportRequired();
	}

	@Override
	protected BCiReclidProtocol convertRecord(
			BCcExternalProtocolEO aDataEO,
			BCcDataId aMarketMandantId,
			BCiExternalReclidExportContextHolder aExportContextHolder) {

		BCiSystemDAO systemDAO = getDaoManager().getSystemDAO();

		BCcProtocolEO protocolEO = aDataEO.getProtocol();
		BCcCustomerEO customerEO = protocolEO.getCustomer();
		BCcProtocolTypeEO protocolTypeEO = protocolEO.getProtocolBaseCondition().getProtocolType();

		String rrdiNumber = customerEO.getCustomerRrdiNumberCollection().stream()
				.filter(e -> BCsObjectUtils.objectsEqual(e.getMarketMandant(), protocolTypeEO.getMarketMandant()))
				.filter(BCcCustomerRrdiNumberEO::isActive)
				.map(BCcCustomerRrdiNumberEO::getRrdiNumber)
				.findFirst()
				.orElse(null);

		BCcDataId userId = protocolCoreService.resolveProtocolOwner(protocolEO.getProtocolId());
		String ownerUserCode = null;
		if (userId != null) {
			BCcUserEO userEO = systemDAO.getUser(userId, LockMode.NONE);
			ownerUserCode = userEO.getUserCode();
		}

		String customerCode = resolveCustomerCode(customerEO, protocolTypeEO.getMarketMandant(), aExportContextHolder);

		BCcDataValidityPeriod protocolValidityPeriod = resolveProtocolBasedDataValidityPeriod(
				protocolEO,
				protocolEO.getValidSince(),
				protocolEO.getValidUntil(),
				false);

		BCcReclidProtocol reclidProtocol = new BCcReclidProtocol();
		reclidProtocol.setProtocolCode(protocolEO.getProtocolCode());
		reclidProtocol.setCustomerCode(customerCode);
		reclidProtocol.setCountryCode(resolveCountryCode(aExportContextHolder, protocolTypeEO.getMarketId()));
		reclidProtocol.setValidSince(protocolValidityPeriod.getValidSince());
		reclidProtocol.setValidUntil(protocolValidityPeriod.getValidUntil());
		reclidProtocol.setMasterProtocolCode(null);
		reclidProtocol.setMandantCode(resolveMandantCode(aExportContextHolder, null));
		reclidProtocol.setInvoiceCode(resolveInvoiceCode(protocolTypeEO));
		reclidProtocol.setOwnerUserCode(ownerUserCode);
		reclidProtocol.setRrdiNumber(rrdiNumber);
		reclidProtocol.setProtocolName(resolveProtocolName(protocolEO, aExportContextHolder));
		reclidProtocol.setUrl(null);
		reclidProtocol.setDocumentName(null);
		reclidProtocol.setCreatedAt(protocolEO.getCreatedAt());
		reclidProtocol.setProtocolTypeCode(resolveProtocolTypeCode(protocolEO));
		reclidProtocol.setBuyBackCode(resolveBuyBackCode(protocolTypeEO));
		reclidProtocol.setServi2(BCnProtocolSalesType.INDIRECT.equals(protocolTypeEO.getProtocolSalesType()));

		return reclidProtocol;
	}

	private String resolveProtocolLevelShortCode(BCnProtocolLevel aProtocolLevel) {
		if (BCnProtocolLevel.NATIONAL.equals(aProtocolLevel)) {
			return "NAT";
		}
		if (BCnProtocolLevel.LOCAL.equals(aProtocolLevel)) {
			return "LOC";
		}
		if (BCnProtocolLevel.DELEGATION_GRID.equals(aProtocolLevel)) {
			return "DG";
		}
		/* HPTASK simon.kohout 05.11.2020 11:54  */
		return "";
	}

	private String resolveProtocolName(BCcProtocolEO aProtocolEO, BCiExternalReclidExportContextHolder aExportContextHolder) {

		BCcProtocolTypeEO protocolTypeEO = aProtocolEO.getProtocolBaseCondition().getProtocolType();

		SimpleDateFormat format = new SimpleDateFormat("MM/yy", BCsLocaleContextHolder.getLocale());
		format.setTimeZone(BCsLocaleContextHolder.getTimeZone());

		String promoCodes = aProtocolEO.getProtocolPromoCodeCollection().stream().map(e -> e.getPromoCode().getPromoCode()).sorted(
				Comparator.naturalOrder()).collect(Collectors.joining("-"));

		String protocolName = String.join(
				"-",
				format.format(aProtocolEO.getValidSince()),
				format.format(aProtocolEO.getValidUntil()),
				resolveMandantCode(aExportContextHolder, protocolTypeEO.getMandant().getMandant()),
				resolveProtocolLevelShortCode(protocolTypeEO.getProtocolLevel()),
				promoCodes,
				resolveCountryCode(aExportContextHolder, protocolTypeEO.getMarketId()),
				protocolTypeEO.getProtocolTypeName());

		return protocolName;
	}

	@Override
	protected void processExportedEntity(
			BCcExternalProtocolEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalReclidExportContextHolder aExportContextHolder) {

		BCiDaoManager daoManager = getDaoManager();
		BCiProtocolDAO protocolDAO = daoManager.getProtocolDAO();

		aDataEO.setExportRequired(false);

		BCcExternalProtocolLogEO externalProtocolLogEO = new BCcExternalProtocolLogEO();
		externalProtocolLogEO.setExternalProtocol(aDataEO);
		externalProtocolLogEO.setExternalSystemLog(aExternalSystemLogEO);

		externalProtocolLogEO = protocolDAO.insertExternalProtocolLog(externalProtocolLogEO);
		aDataEO.setLastExternalExportLog(externalProtocolLogEO);

	}

	@Override
	protected void rollbackExport(
			BCcExternalProtocolEO aDataEO,
			BCcExternalSystemLogEO aExternalSystemLogEO,
			BCiExternalReclidExportContextHolder aExportContextHolder) {

		revertExternalSystemExportableData(
				aDataEO,
				aExternalSystemLogEO,
				e -> getDaoManager().getProtocolDAO().deleteExternalProtocolLog(e));

	}

	@Override
	protected String resolveExportContextCode() {
		return "PROTOCOLS";
	}

	@Override
	protected String resolveExportNameCode() {
		return "OPPORTUNITY_DIRECT_IFDB";
	}

	@Override
	protected Class<BCiReclidProtocol> getExportDataClass() {
		return BCiReclidProtocol.class;
	}
}
