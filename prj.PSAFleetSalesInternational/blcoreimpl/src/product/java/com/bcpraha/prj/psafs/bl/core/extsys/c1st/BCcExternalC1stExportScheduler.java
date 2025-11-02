package com.bcpraha.prj.psafs.bl.core.extsys.c1st;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockMode;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestState;
import com.bcpraha.prj.psafs.bl.common.protocol.BCnProtocolRequestType;
import com.bcpraha.prj.psafs.bl.core.extsys.common.BCcExternalCommonExportScheduler;
import com.bcpraha.prj.psafs.dal.dao.customer.BCiCustomerDAO;
import com.bcpraha.prj.psafs.dal.dao.protocol.BCiProtocolDAO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcCustomerRrdiNumberEO;
import com.bcpraha.prj.psafs.dal.eo.customer.BCcExternalCustomerEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcExternalProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcOpportunityEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolCarModelEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolDealerAccessEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolPromoCodeEO;
import com.bcpraha.prj.psafs.dal.eo.protocol.BCcProtocolRequestEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMarketEO;

/**
 * <p>
 * Title: {@link BCcExternalC1stExportScheduler}
 * </p>
 * <p>
 * Description: External c1st export scheduler
 * </p>
 * <p>
 * Copyright: Copyright (c) 2022 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 09.09.2022 16:41
 */
@Component
@Scope(value = "prototype")
public class BCcExternalC1stExportScheduler extends BCcExternalCommonExportScheduler implements BCiExternalC1stExportScheduler {

	/**
	 * @param aExternalSystemId external system id
	 */
	public BCcExternalC1stExportScheduler(BCcDataId aExternalSystemId) {
		super(aExternalSystemId, true);
	}

	@Override
	public void scheduleCustomerExport(BCcDataId aCustomerId) {

		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerEO customerEO = customerDAO.getCustomer(aCustomerId, LockMode.NONE);

		boolean exportSupported = isExportSupported(customerEO.getMarket());
		if (!exportSupported) {
			return;
		}

		BCcExternalCustomerEO externalCustomerEO = findOrCreateExternalCustomer(customerEO, null);
		boolean customerValid = validateCustomer(externalCustomerEO);
		if (customerValid) {
			externalCustomerEO.setExportRequired(true);
		}
	}

	@Override
	public void scheduleCustomerRrdiNumberExport(BCcDataId aCustomerRrdiNumberId) {
		BCiCustomerDAO customerDAO = getDaoManager().getCustomerDAO();
		BCcCustomerRrdiNumberEO customerRrdiNumberEO = customerDAO.getCustomerRrdiNumber(aCustomerRrdiNumberId, LockMode.NONE);

		scheduleCustomerExport(customerRrdiNumberEO.getCustomer().getCustomerId());
	}

	@Override
	public void scheduleProtocolExport(BCcDataId aProtocolId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolEO protocolEO = protocolDAO.getProtocol(aProtocolId, LockMode.NONE);

		scheduleProtocolExport(protocolEO);
	}

	@Override
	public void scheduleProtocolCarModelExport(BCcDataId aProtocolCarModelId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolCarModelEO protocolCarModelEO = protocolDAO.getProtocolCarModel(aProtocolCarModelId, LockMode.NONE);

		scheduleProtocolExport(protocolCarModelEO.getProtocol());
	}

	@Override
	public void scheduleProtocolPromoCodeExport(BCcDataId aProtocolPromoCodeId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolPromoCodeEO protocolPromoCodeEO = protocolDAO.getProtocolPromoCode(aProtocolPromoCodeId, LockMode.NONE);

		scheduleProtocolExport(protocolPromoCodeEO.getProtocol());
	}

	@Override
	public void scheduleProtocolDealerAccessExport(BCcDataId aProtocolDealerAccessId) {

		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolDealerAccessEO protocolDealerAccessEO = protocolDAO.getProtocolDealerAccess(aProtocolDealerAccessId, LockMode.NONE);

		scheduleProtocolExport(protocolDealerAccessEO.getProtocol());
	}

	@Override
	public void scheduleProtocolRequestExport(BCcDataId aProtocolRequestId) {
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		BCcProtocolRequestEO protocolRequestEO = protocolDAO.getProtocolRequest(aProtocolRequestId, LockMode.NONE);

		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		boolean exportSupported = isExportSupported(protocolEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		if (!BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())) {
			return;
		}

		BCcExternalProtocolRequestEO externalProtocolRequestEO = findOrCreateExternalProtocolRequest(protocolRequestEO);
		if (externalProtocolRequestEO.isExportRequired()) {
			return;
		}

		boolean isProtocolRequestValid = validateProtocolRequest(externalProtocolRequestEO);
		if (isProtocolRequestValid) {
			externalProtocolRequestEO.setExportRequired(true);
		}

	}

	private boolean validateProtocolRequest(BCcExternalProtocolRequestEO aExternalProtocolRequestEO) {
		BCcProtocolRequestEO protocolRequestEO = aExternalProtocolRequestEO.getProtocolRequest();
		BCcProtocolEO protocolEO = protocolRequestEO.getProtocol();
		boolean isProtocolValid = validateProtocol(protocolEO);
		if (!isProtocolValid) {
			return false;
		}

		if (!BCnProtocolRequestType.SOLICITATION.equals(protocolRequestEO.getProtocolRequestType())) {
			return false;
		}
		BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
		List<BCcOpportunityEO> opportunityList = protocolDAO.getOpportunityList(
				null,
				null,
				null,
				null,
				null,
				protocolRequestEO.getProtocolRequestId(),
				null,
				null,
				null);
		if (!opportunityList.isEmpty()) {
			return false;
		}

		boolean isFirstExport = resolveIsFirstExport(aExternalProtocolRequestEO);
		BCnProtocolRequestState protocolRequestState = protocolRequestEO.getProtocolRequestState();
		if (isFirstExport) {
			return true;
		}
		if (BCnProtocolRequestState.APPROVED.equals(protocolRequestState) || BCnProtocolRequestState.REJECTED.equals(protocolRequestState)) {
			return true;
		}

		return false;
	}

	private void scheduleProtocolExport(BCcProtocolEO aProtocolEO) {
		boolean exportSupported = isExportSupported(aProtocolEO.getMarketMandantId());
		if (!exportSupported) {
			return;
		}

		boolean protocolValid = validateProtocol(aProtocolEO);
		if (protocolValid) {
			BCcExternalProtocolEO externalProtocolEO = findOrCreateExternalProtocol(aProtocolEO);
			externalProtocolEO.setExportRequired(true);
		}
	}

	private boolean validateProtocol(BCcProtocolEO aProtocolEO) {

		BCcExternalCustomerEO externalCustomerEO = findOrCreateExternalCustomer(aProtocolEO.getCustomer(), null);
		boolean customerValid = validateCustomer(externalCustomerEO);
		if (!customerValid) {
			return false;
		}

		if (aProtocolEO.isConfidential()) {
			/* HPTASK simon.kohout 11.01.2024 10:50 is this correct? do we need to even send it in this case? */
			BCcExternalProtocolEO externalProtocolEO = findOrCreateExternalProtocol(aProtocolEO);
			if (externalProtocolEO.getLastExternalExportLog() == null) {
				return false;
			}
		}

		return customerValid;
	}

	private boolean isExportSupported(BCcMarketEO aMarketEO) {
		boolean exportSupported = getExternalSystemConfigurationHelper().isExportSupportedForMarket(
				getExternalSystemId(),
				aMarketEO.getMarketId());
		return exportSupported;
	}

	private boolean validateCustomer(BCcExternalCustomerEO aExternalCustomerEO) {
		return StringUtils.isNotEmpty(aExternalCustomerEO.getExternalDataIdent());
	}

	protected final BCcExternalProtocolRequestEO findOrCreateExternalProtocolRequest(BCcProtocolRequestEO aProtocolRequestEO) {

		BCcExternalProtocolRequestEO externalProtocolRequestEO = findOrCreateExternalData(
				aProtocolRequestEO.getExternalProtocolRequestCollection(),
				aProtocolRequestEO.getProtocol().getMarketMandant(),
				BCcExternalProtocolRequestEO::new,
				null,
				aExternalProtocolRequestEO -> {
					BCiProtocolDAO protocolDAO = getDaoManager().getProtocolDAO();
					aExternalProtocolRequestEO.setProtocolRequest(aProtocolRequestEO);
					return protocolDAO.insertExternalProtocolRequest(aExternalProtocolRequestEO);
				});

		return externalProtocolRequestEO;
	}

}
